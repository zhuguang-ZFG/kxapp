/*
 * Frida hook script for com.kvenjoy.kdraw
 *
 * Purpose:
 * 1. Catch 360 shell bootstrap flow
 * 2. Log real Application class resolution
 * 3. Log dynamic dex/native loading
 * 4. Dump dex/search paths that can later be pulled manually
 *
 * Usage:
 *   frida -U -f com.kvenjoy.kdraw -l frida-dump.js
 */

"use strict";

const TARGET_PKG = "com.kvenjoy.kdraw";
const interestingClassPrefixes = [
    "com.kvenjoy",
    "entryRunApplication",
    "com.stub",
];
const interestingApplications = {};
const dumpedDexKeys = {};
const MAX_DEX_DUMPS = 24;
let dumpDirPath = null;
let dumpAttemptCount = 0;
let libartHooked = false;

function log(msg) {
    console.log("[*] " + msg);
}

function logHit(msg) {
    console.log("[+] " + msg);
}

function logErr(msg) {
    console.log("[-] " + msg);
}

function safeString(obj) {
    try {
        if (obj === null || obj === undefined) {
            return "null";
        }
        return obj.toString();
    } catch (e) {
        return "<toString failed: " + e + ">";
    }
}

function captureStack(tag) {
    try {
        const Thread = Java.use("java.lang.Thread");
        const traces = Thread.currentThread().getStackTrace();
        log(tag + " stack:");
        for (let i = 0; i < traces.length && i < 16; i++) {
            log("    at " + safeString(traces[i]));
        }
    } catch (e) {
        logErr(tag + " captureStack failed: " + e);
    }
}

function getAppDumpDir() {
    if (dumpDirPath) {
        return dumpDirPath;
    }

    try {
        const ActivityThread = Java.use("android.app.ActivityThread");
        const app = ActivityThread.currentApplication();
        if (!app) {
            return null;
        }

        const File = Java.use("java.io.File");
        const dir = File.$new(app.getFilesDir().getAbsolutePath().toString() + "/frida_dumps");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        dumpDirPath = dir.getAbsolutePath().toString();
        logHit("DEX dump directory=" + dumpDirPath);
        return dumpDirPath;
    } catch (e) {
        logErr("getAppDumpDir failed: " + e);
        return null;
    }
}

function readDexSize(addr) {
    try {
        const magic = Memory.readUtf8String(addr, 4);
        if (magic !== "dex\n" && magic !== "cdex") {
            return 0;
        }

        const size = Memory.readU32(addr.add(0x20));
        if (size < 0x70 || size > 0x6400000) {
            return 0;
        }
        return size;
    } catch (e) {
        return 0;
    }
}

function dumpDexAtAddress(addr, reason) {
    const key = addr.toString();
    if (dumpedDexKeys[key]) {
        return false;
    }

    if (Object.keys(dumpedDexKeys).length >= MAX_DEX_DUMPS) {
        return false;
    }

    const size = readDexSize(addr);
    if (!size) {
        return false;
    }

    const dir = getAppDumpDir();
    if (!dir) {
        return false;
    }

    try {
        const path = dir + "/" + reason + "_" + addr.toString().replace("0x", "") + "_" + size + ".dex";
        const fp = new File(path, "wb");
        fp.write(Memory.readByteArray(addr, size));
        fp.flush();
        fp.close();
        dumpedDexKeys[key] = path;
        logHit("DEX dumped reason=" + reason + " addr=" + addr + " size=" + size + " path=" + path);
        return true;
    } catch (e) {
        logErr("dumpDexAtAddress failed at " + addr + ": " + e);
        return false;
    }
}

function scanDexRanges(reason) {
    if (dumpAttemptCount >= 6) {
        return;
    }
    dumpAttemptCount++;

    const protections = ["r--", "rw-", "r-x"];
    const seen = {};
    let hits = 0;

    for (let p = 0; p < protections.length; p++) {
        let ranges = [];
        try {
            ranges = Process.enumerateRangesSync(protections[p]);
        } catch (e) {
            continue;
        }

        for (let i = 0; i < ranges.length; i++) {
            const range = ranges[i];
            const rangeKey = range.base.toString() + ":" + range.size;
            if (seen[rangeKey]) {
                continue;
            }
            seen[rangeKey] = true;

            if (range.size < 0x1000 || range.size > 0x6400000) {
                continue;
            }

            try {
                Memory.scanSync(range.base, range.size, "64 65 78 0a").forEach(function (match) {
                    if (dumpDexAtAddress(match.address, reason)) {
                        hits++;
                    }
                });
                Memory.scanSync(range.base, range.size, "63 64 65 78").forEach(function (match) {
                    if (dumpDexAtAddress(match.address, reason + "_cdex")) {
                        hits++;
                    }
                });
            } catch (e) {
            }

            if (Object.keys(dumpedDexKeys).length >= MAX_DEX_DUMPS) {
                log("Reached MAX_DEX_DUMPS=" + MAX_DEX_DUMPS);
                return;
            }
        }
    }

    log("scanDexRanges(" + reason + ") newHits=" + hits + " totalDumped=" + Object.keys(dumpedDexKeys).length);
}

function maybeDumpDexFromPtr(ptrValue, reason) {
    try {
        if (!ptrValue || ptr(ptrValue).isNull()) {
            return;
        }
        dumpDexAtAddress(ptr(ptrValue), reason);
    } catch (e) {
    }
}

function hookNativeFileAccess() {
    const targets = [
        ["open", "libc.so"],
        ["openat", "libc.so"],
        ["android_dlopen_ext", null],
        ["dlopen", null],
    ];

    targets.forEach(function (item) {
        const name = item[0];
        const moduleName = item[1];
        let addr = null;
        try {
            addr = moduleName ? Module.findExportByName(moduleName, name) : Module.findExportByName(null, name);
        } catch (e) {
            addr = null;
        }

        if (!addr) {
            return;
        }

        Interceptor.attach(addr, {
            onEnter: function (args) {
                try {
                    if (name === "open") {
                        this.path = Memory.readCString(args[0]);
                    } else if (name === "openat") {
                        this.path = Memory.readCString(args[1]);
                    } else {
                        this.path = Memory.readCString(args[0]);
                    }

                    if (this.path && (
                        this.path.indexOf(".dex") >= 0 ||
                        this.path.indexOf(".vdex") >= 0 ||
                        this.path.indexOf(".odex") >= 0 ||
                        this.path.indexOf(".jar") >= 0 ||
                        this.path.indexOf("jiagu") >= 0
                    )) {
                        logHit(name + " -> " + this.path);
                    }
                } catch (e) {
                }
            },
            onLeave: function () {
                if (this.path && (this.path.indexOf(".dex") >= 0 || this.path.indexOf("jiagu") >= 0)) {
                    scanDexRanges(name);
                }
            }
        });
    });
}

function hookLibartDefineClass() {
    if (libartHooked) {
        return;
    }

    let libart = null;
    try {
        libart = Process.getModuleByName("libart.so");
    } catch (e) {
        libart = null;
    }

    if (!libart) {
        logErr("libart.so not loaded yet");
        return;
    }

    let symbol = null;
    try {
        const symbols = libart.enumerateSymbols();
        for (let i = 0; i < symbols.length; i++) {
            const name = symbols[i].name || "";
            if (name.indexOf("ClassLinker") >= 0 && name.indexOf("DefineClass") >= 0) {
                symbol = symbols[i];
                break;
            }
        }
    } catch (e) {
        logErr("enumerate libart symbols failed: " + e);
        return;
    }

    if (!symbol) {
        logErr("libart DefineClass symbol not found");
        return;
    }

    logHit("Hooking libart DefineClass -> " + symbol.name);
    libartHooked = true;
    Interceptor.attach(symbol.address, {
        onEnter: function (args) {
            this.className = null;
            try {
                this.className = Memory.readCString(args[1]);
            } catch (e) {
            }

            if (this.className && (
                this.className.indexOf("entryRunApplication") >= 0 ||
                this.className.indexOf("com/kvenjoy") >= 0 ||
                this.className.indexOf("com/stub") >= 0
            )) {
                logHit("libart DefineClass -> " + this.className);
            }

            for (let i = 0; i < 8; i++) {
                maybeDumpDexFromPtr(args[i], "defineclass_arg" + i);
            }
        },
        onLeave: function () {
            if (this.className && this.className.indexOf("entryRunApplication") >= 0) {
                scanDexRanges("defineclass_entry");
            }
        }
    });
}

function isInterestingClass(name) {
    if (!name) {
        return false;
    }
    for (let i = 0; i < interestingClassPrefixes.length; i++) {
        if (name.indexOf(interestingClassPrefixes[i]) === 0) {
            return true;
        }
    }
    return false;
}

function dumpDexElements(tag) {
    Java.perform(function () {
        try {
            const ActivityThread = Java.use("android.app.ActivityThread");
            const app = ActivityThread.currentApplication();
            if (!app) {
                logErr(tag + " currentApplication() is null");
                return;
            }

            const loader = app.getClassLoader();
            logHit(tag + " app=" + app.getClass().getName());
            logHit(tag + " classLoader=" + safeString(loader));

            let current = loader;
            let depth = 0;

            while (current && depth < 8) {
                try {
                    const currentCls = current.getClass();
                    const currentName = currentCls.getName().toString();
                    logHit(tag + " loader[" + depth + "]=" + currentName);
                    const superCls = currentCls.getSuperclass();

                    if (currentName.indexOf("BaseDexClassLoader") >= 0 || (superCls && superCls.getName().toString().indexOf("BaseDexClassLoader") >= 0)) {
                        const pathListField = (superCls && superCls.getName().toString().indexOf("BaseDexClassLoader") >= 0)
                            ? superCls.getDeclaredField("pathList")
                            : currentCls.getDeclaredField("pathList");
                        pathListField.setAccessible(true);
                        const pathList = pathListField.get(current);

                        const elementsField = pathList.getClass().getDeclaredField("dexElements");
                        elementsField.setAccessible(true);
                        const elements = elementsField.get(pathList);

                        logHit(tag + " dexElements=" + elements.length);
                        for (let i = 0; i < elements.length; i++) {
                            try {
                                const element = elements[i];
                                const elementText = safeString(element);
                                logHit(tag + " dexElement[" + i + "]=" + elementText);

                                const dexFileField = element.getClass().getDeclaredField("dexFile");
                                dexFileField.setAccessible(true);
                                const dexFile = dexFileField.get(element);
                                if (dexFile) {
                                    logHit(tag + " dexFile[" + i + "]=" + safeString(dexFile));
                                }
                            } catch (inner) {
                                logErr(tag + " dexElement[" + i + "] parse failed: " + inner);
                            }
                        }
                    }
                } catch (e) {
                    logErr(tag + " walk classloader failed: " + e);
                }

                try {
                    current = current.getParent();
                } catch (e2) {
                    break;
                }
                depth++;
            }
        } catch (e) {
            logErr(tag + " dumpDexElements failed: " + e);
        }
    });
}

setImmediate(function () {
    try {
        hookNativeFileAccess();
        hookLibartDefineClass();
        setTimeout(function () {
            hookLibartDefineClass();
            scanDexRanges("startup");
        }, 3000);
    } catch (e) {
        logErr("native hook setup failed: " + e);
    }

    Java.perform(function () {
        log("script loaded for " + TARGET_PKG);

        try {
            const StubApp = Java.use("com.stub.StubApp");
            const attachBaseContext = StubApp.attachBaseContext.overload("android.content.Context");
            attachBaseContext.implementation = function (context) {
                logHit("StubApp.attachBaseContext context=" + safeString(context));
                try {
                    logHit("StubApp.strEntryApplication(before)=" + StubApp.strEntryApplication.value);
                } catch (e) {
                    logErr("read strEntryApplication before attach failed: " + e);
                }

                const ret = attachBaseContext.call(this, context);

                try {
                    logHit("StubApp.strEntryApplication(after)=" + StubApp.strEntryApplication.value);
                } catch (e2) {
                    logErr("read strEntryApplication after attach failed: " + e2);
                }

                setTimeout(function () {
                    dumpDexElements("post-attach");
                    scanDexRanges("post_attach");
                }, 1500);

                return ret;
            };

            try {
                const resolveApp = StubApp.a.overload("android.content.Context");
                resolveApp.implementation = function (context) {
                    logHit("StubApp.a(Context) resolving real Application with strEntryApplication=" + StubApp.strEntryApplication.value);
                    const ret = resolveApp.call(this, context);
                    if (ret) {
                        const appClass = ret.getClass().getName().toString();
                        logHit("StubApp.a(Context) -> " + appClass);
                        interestingApplications[appClass] = true;
                        captureStack("StubApp.a(Context)");
                    } else {
                        logErr("StubApp.a(Context) returned null");
                    }
                    return ret;
                };
            } catch (inner) {
                logErr("hook StubApp.a(Context) failed: " + inner);
            }

            const onCreate = StubApp.onCreate.overload();
            onCreate.implementation = function () {
                logHit("StubApp.onCreate()");
                const ret = onCreate.call(this);
                setTimeout(function () {
                    dumpDexElements("post-onCreate");
                    scanDexRanges("post_onCreate");
                }, 1000);
                return ret;
            };
        } catch (e) {
            logErr("hook StubApp failed: " + e);
        }

        try {
            const Application = Java.use("android.app.Application");
            const attach = Application.attach.overload("android.content.Context");
            attach.implementation = function (context) {
                const cls = this.getClass().getName().toString();
                if (isInterestingClass(cls) || cls.indexOf(TARGET_PKG) >= 0) {
                    logHit("Application.attach -> " + cls);
                    interestingApplications[cls] = true;
                }
                return attach.call(this, context);
            };

            const onCreateApp = Application.onCreate.overload();
            onCreateApp.implementation = function () {
                const cls = this.getClass().getName().toString();
                if (isInterestingClass(cls) || cls.indexOf(TARGET_PKG) >= 0 || interestingApplications[cls]) {
                    logHit("Application.onCreate -> " + cls);
                    dumpDexElements("application-onCreate");
                    scanDexRanges("application_onCreate");
                }
                return onCreateApp.call(this);
            };
        } catch (e) {
            logErr("hook Application failed: " + e);
        }

        try {
            const LoadedApk = Java.use("android.app.LoadedApk");
            const makeApplication = LoadedApk.makeApplication.overload("boolean", "android.app.Instrumentation");
            makeApplication.implementation = function (forceDefaultAppClass, instrumentation) {
                logHit("LoadedApk.makeApplication forceDefaultAppClass=" + forceDefaultAppClass + " pkg=" + safeString(this.getPackageName()));
                const ret = makeApplication.call(this, forceDefaultAppClass, instrumentation);
                if (ret) {
                    const appClass = ret.getClass().getName().toString();
                    logHit("LoadedApk.makeApplication -> " + appClass);
                    interestingApplications[appClass] = true;
                }
                return ret;
            };
        } catch (e) {
            logErr("hook LoadedApk.makeApplication failed: " + e);
        }

        try {
            const Instrumentation = Java.use("android.app.Instrumentation");
            const newApplication = Instrumentation.newApplication.overload("java.lang.ClassLoader", "java.lang.String", "android.content.Context");
            newApplication.implementation = function (cl, className, context) {
                if (className && (isInterestingClass(className) || className.indexOf(TARGET_PKG) >= 0 || className.indexOf("entryRunApplication") >= 0)) {
                    logHit("Instrumentation.newApplication className=" + className);
                    captureStack("Instrumentation.newApplication");
                }
                const ret = newApplication.call(this, cl, className, context);
                if (ret) {
                    interestingApplications[ret.getClass().getName().toString()] = true;
                }
                return ret;
            };

            const callApplicationOnCreate = Instrumentation.callApplicationOnCreate.overload("android.app.Application");
            callApplicationOnCreate.implementation = function (app) {
                const cls = app ? app.getClass().getName().toString() : "null";
                if (app && (isInterestingClass(cls) || cls.indexOf(TARGET_PKG) >= 0 || interestingApplications[cls])) {
                    logHit("Instrumentation.callApplicationOnCreate -> " + cls);
                    dumpDexElements("instrumentation-callApplicationOnCreate");
                    scanDexRanges("instrumentation_callApplicationOnCreate");
                }
                return callApplicationOnCreate.call(this, app);
            };
        } catch (e) {
            logErr("hook Instrumentation failed: " + e);
        }

        try {
            const Runtime = Java.use("java.lang.Runtime");
            const load0 = Runtime.load0.overload("java.lang.Class", "java.lang.String");
            load0.implementation = function (fromClass, filename) {
                logHit("Runtime.load0 from=" + safeString(fromClass) + " file=" + filename);
                return load0.call(this, fromClass, filename);
            };

            const loadLibrary0 = Runtime.loadLibrary0.overload("java.lang.ClassLoader", "java.lang.Class", "java.lang.String");
            loadLibrary0.implementation = function (loader, fromClass, libname) {
                logHit("Runtime.loadLibrary0 lib=" + libname + " loader=" + safeString(loader));
                return loadLibrary0.call(this, loader, fromClass, libname);
            };
        } catch (e) {
            logErr("hook Runtime load failed: " + e);
        }

        try {
            const DexFile = Java.use("dalvik.system.DexFile");

            const initString = DexFile.$init.overload("java.lang.String");
            initString.implementation = function (fileName) {
                logHit("DexFile(String) -> " + fileName);
                return initString.call(this, fileName);
            };

            const initFile = DexFile.$init.overload("java.io.File");
            initFile.implementation = function (file) {
                logHit("DexFile(File) -> " + file.getAbsolutePath());
                return initFile.call(this, file);
            };
        } catch (e) {
            logErr("hook DexFile failed: " + e);
        }

        try {
            const DexClassLoader = Java.use("dalvik.system.DexClassLoader");
            const initDexLoader = DexClassLoader.$init.overload(
                "java.lang.String",
                "java.lang.String",
                "java.lang.String",
                "java.lang.ClassLoader"
            );
            initDexLoader.implementation = function (dexPath, optimizedDir, librarySearchPath, parent) {
                logHit("DexClassLoader dexPath=" + dexPath);
                logHit("DexClassLoader optDir=" + optimizedDir);
                logHit("DexClassLoader libPath=" + librarySearchPath);
                return initDexLoader.call(this, dexPath, optimizedDir, librarySearchPath, parent);
            };
        } catch (e) {
            logErr("hook DexClassLoader failed: " + e);
        }

        try {
            const PathClassLoader = Java.use("dalvik.system.PathClassLoader");
            const initPathLoader = PathClassLoader.$init.overload(
                "java.lang.String",
                "java.lang.ClassLoader"
            );
            initPathLoader.implementation = function (dexPath, parent) {
                logHit("PathClassLoader dexPath=" + dexPath);
                return initPathLoader.call(this, dexPath, parent);
            };
        } catch (e) {
            logErr("hook PathClassLoader(2 args) failed: " + e);
        }

        try {
            const ClassLoader = Java.use("java.lang.ClassLoader");
            const loadClass1 = ClassLoader.loadClass.overload("java.lang.String");
            loadClass1.implementation = function (name) {
                const ret = loadClass1.call(this, name);
                if (isInterestingClass(name) || name.indexOf(TARGET_PKG) >= 0) {
                    logHit("ClassLoader.loadClass -> " + name);
                    if (name.indexOf("entryRunApplication") >= 0) {
                        captureStack("ClassLoader.loadClass(entryRunApplication)");
                    }
                }
                return ret;
            };

            const loadClass2 = ClassLoader.loadClass.overload("java.lang.String", "boolean");
            loadClass2.implementation = function (name, resolve) {
                const ret = loadClass2.call(this, name, resolve);
                if (isInterestingClass(name) || name.indexOf(TARGET_PKG) >= 0) {
                    logHit("ClassLoader.loadClass(resolve=" + resolve + ") -> " + name);
                }
                return ret;
            };
        } catch (e) {
            logErr("hook ClassLoader.loadClass failed: " + e);
        }

        try {
            const Class = Java.use("java.lang.Class");
            const forName = Class.forName.overload("java.lang.String", "boolean", "java.lang.ClassLoader");
            forName.implementation = function (name, initialize, loader) {
                if (name && (isInterestingClass(name) || name.indexOf(TARGET_PKG) >= 0)) {
                    logHit("Class.forName -> " + name + " initialize=" + initialize);
                }
                return forName.call(this, name, initialize, loader);
            };
        } catch (e) {
            logErr("hook Class.forName failed: " + e);
        }

        setTimeout(function () {
            Java.perform(function () {
                try {
                    Java.enumerateLoadedClasses({
                        onMatch: function (name) {
                            if (name.indexOf("entryRunApplication") >= 0 || name.indexOf(TARGET_PKG) >= 0) {
                                logHit("enumerateLoadedClasses -> " + name);
                            }
                        },
                        onComplete: function () {
                            log("enumerateLoadedClasses complete");
                        }
                    });
                } catch (e) {
                    logErr("enumerateLoadedClasses failed: " + e);
                }
            });
        }, 8000);

        setTimeout(function () {
            dumpDexElements("delayed-scan");
            scanDexRanges("delayed_scan");
        }, 5000);
    });
});
