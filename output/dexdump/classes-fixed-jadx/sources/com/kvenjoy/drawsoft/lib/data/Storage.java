package com.kvenjoy.drawsoft.lib.data;

import b2.i;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k2.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class Storage {
    private static List<Class<?>> globalList = new ArrayList();
    private static Map<Class<?>, Object> storeCache = new HashMap();

    public static void closeQuietly(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (IOException unused) {
        }
    }

    public static void closeQuietly(InputStreamReader inputStreamReader) {
        if (inputStreamReader == null) {
            return;
        }
        try {
            inputStreamReader.close();
        } catch (IOException unused) {
        }
    }

    public static void closeQuietly(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (IOException unused) {
        }
    }

    public static void delete(Class<?> cls) {
        new File(getStorageDir(cls), cls.getSimpleName().concat(".json")).delete();
        storeCache.remove(cls);
    }

    public static void flashAll() {
        Iterator<Object> it = storeCache.values().iterator();
        while (it.hasNext()) {
            flashStore(it.next());
        }
    }

    public static boolean flashStore(Object obj) {
        if (storeCache.containsKey(obj.getClass())) {
            storeCache.put(obj.getClass(), obj);
        }
        String simpleName = obj.getClass().getSimpleName();
        FileOutputStream fileOutputStream = null;
        try {
            i iVar = new i();
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(getStorageDir(obj.getClass()), simpleName.concat(".json")));
            try {
                fileOutputStream2.write(iVar.i(obj).getBytes("utf-8"));
                closeQuietly(fileOutputStream2);
                return true;
            } catch (Exception unused) {
                fileOutputStream = fileOutputStream2;
                closeQuietly(fileOutputStream);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                closeQuietly(fileOutputStream);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v2, types: [b2.i] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.InputStreamReader] */
    public static <T> T getStore(Class<T> cls) throws Throwable {
        File file;
        FileOutputStream fileOutputStream;
        T tNewInstance;
        ?? r3;
        ?? r12;
        ?? fileInputStream = ".json";
        if (storeCache.containsKey(cls)) {
            return (T) storeCache.get(cls);
        }
        ?? iVar = new i();
        ?? simpleName = cls.getSimpleName();
        FileOutputStream fileOutputStream2 = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                file = new File(getStorageDir(cls), simpleName.concat(".json"));
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Exception unused) {
                    fileInputStream = 0;
                    simpleName = 0;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = 0;
                simpleName = 0;
            }
            try {
                simpleName = new InputStreamReader((InputStream) fileInputStream, "utf-8");
                try {
                    tNewInstance = (T) iVar.d(simpleName, cls);
                } catch (Exception unused2) {
                    try {
                    } catch (Exception e5) {
                        e = e5;
                        fileOutputStream = null;
                    }
                    if (cls.isArray()) {
                        closeQuietly((OutputStream) null);
                        closeQuietly((InputStreamReader) simpleName);
                        closeQuietly((InputStream) fileInputStream);
                        return null;
                    }
                    tNewInstance = cls.newInstance();
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        try {
                            fileOutputStream.write(iVar.j(tNewInstance, cls).getBytes("utf-8"));
                            storeCache.put((Class<?>) cls, tNewInstance);
                            closeQuietly(fileOutputStream);
                            r12 = fileInputStream;
                            r3 = simpleName;
                        } catch (Exception e6) {
                            e = e6;
                            e.printStackTrace();
                            closeQuietly(fileOutputStream);
                            closeQuietly((InputStreamReader) simpleName);
                            closeQuietly((InputStream) fileInputStream);
                            return null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream2 = fileOutputStream;
                        closeQuietly(fileOutputStream2);
                        closeQuietly((InputStreamReader) simpleName);
                        closeQuietly((InputStream) fileInputStream);
                        throw th;
                    }
                    e.printStackTrace();
                    closeQuietly(fileOutputStream);
                    closeQuietly((InputStreamReader) simpleName);
                    closeQuietly((InputStream) fileInputStream);
                    return null;
                }
            } catch (Exception unused3) {
                simpleName = 0;
            } catch (Throwable th4) {
                th = th4;
                simpleName = 0;
                closeQuietly(fileOutputStream2);
                closeQuietly((InputStreamReader) simpleName);
                closeQuietly((InputStream) fileInputStream);
                throw th;
            }
        } catch (Exception unused4) {
            fileInputStream = 0;
            simpleName = 0;
            file = null;
        }
        if (tNewInstance == null) {
            throw new Exception();
        }
        storeCache.put((Class<?>) cls, tNewInstance);
        closeQuietly((OutputStream) null);
        r12 = fileInputStream;
        r3 = simpleName;
        closeQuietly((InputStreamReader) r3);
        closeQuietly((InputStream) r12);
        return tNewInstance;
    }

    public static void markGlobal(Class<?> cls) {
        if (globalList.contains(cls)) {
            return;
        }
        globalList.add(cls);
    }

    private static File getStorageDir(Class<?> cls) {
        return globalList.contains(cls) ? b.f3558a.getSettingsDirectory() : b.f3558a.getMachineSettingsDirectory();
    }
}
