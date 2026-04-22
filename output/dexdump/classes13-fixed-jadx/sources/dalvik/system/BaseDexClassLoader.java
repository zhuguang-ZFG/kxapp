package dalvik.system;

import android.annotation.SystemApi;
import android.system.ErrnoException;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sun.misc.CompoundEnumeration;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public class BaseDexClassLoader extends ClassLoader {
    private static volatile Reporter reporter = null;
    private final DexPathList pathList;
    protected final ClassLoader[] sharedLibraryLoaders;
    protected final ClassLoader[] sharedLibraryLoadersAfter;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public interface Reporter {
        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void report(Map<String, String> map);
    }

    private native String[] computeClassLoaderContextsNative();

    public BaseDexClassLoader(String dexPath, File optimizedDirectory, String librarySearchPath, ClassLoader parent) {
        this(dexPath, librarySearchPath, parent, null, null, false);
    }

    public BaseDexClassLoader(String dexPath, File optimizedDirectory, String librarySearchPath, ClassLoader parent, boolean isTrusted) {
        this(dexPath, librarySearchPath, parent, null, null, isTrusted);
    }

    public BaseDexClassLoader(String dexPath, String librarySearchPath, ClassLoader parent, ClassLoader[] libraries) {
        this(dexPath, librarySearchPath, parent, libraries, null, false);
    }

    public BaseDexClassLoader(String dexPath, String librarySearchPath, ClassLoader parent, ClassLoader[] libraries, ClassLoader[] librariesAfter) {
        this(dexPath, librarySearchPath, parent, libraries, librariesAfter, false);
    }

    public BaseDexClassLoader(String dexPath, String librarySearchPath, ClassLoader parent, ClassLoader[] sharedLibraryLoaders, ClassLoader[] sharedLibraryLoadersAfter, boolean isTrusted) {
        ClassLoader[] classLoaderArr;
        super(parent);
        if (sharedLibraryLoaders == null) {
            classLoaderArr = null;
        } else {
            classLoaderArr = (ClassLoader[]) Arrays.copyOf(sharedLibraryLoaders, sharedLibraryLoaders.length);
        }
        this.sharedLibraryLoaders = classLoaderArr;
        DexPathList dexPathList = new DexPathList(this, dexPath, librarySearchPath, null, isTrusted);
        this.pathList = dexPathList;
        this.sharedLibraryLoadersAfter = sharedLibraryLoadersAfter != null ? (ClassLoader[]) Arrays.copyOf(sharedLibraryLoadersAfter, sharedLibraryLoadersAfter.length) : null;
        dexPathList.maybeRunBackgroundVerification(this);
        reportClassLoaderChain();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void reportClassLoaderChain() {
        if (reporter == null) {
            return;
        }
        String[] classPathAndClassLoaderContexts = computeClassLoaderContextsNative();
        if (classPathAndClassLoaderContexts.length == 0) {
            return;
        }
        Map<String, String> dexFileMapping = new HashMap<>(classPathAndClassLoaderContexts.length / 2);
        for (int i = 0; i < classPathAndClassLoaderContexts.length; i += 2) {
            dexFileMapping.put(classPathAndClassLoaderContexts[i], classPathAndClassLoaderContexts[i + 1]);
        }
        reporter.report(Collections.unmodifiableMap(dexFileMapping));
    }

    public BaseDexClassLoader(ByteBuffer[] dexFiles, String librarySearchPath, ClassLoader parent) throws IOException {
        super(parent);
        this.sharedLibraryLoaders = null;
        this.sharedLibraryLoadersAfter = null;
        DexPathList dexPathList = new DexPathList(this, librarySearchPath);
        this.pathList = dexPathList;
        dexPathList.initByteBufferDexPath(dexFiles);
        dexPathList.maybeRunBackgroundVerification(this);
    }

    @Override // java.lang.ClassLoader
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        ClassLoader[] classLoaderArr = this.sharedLibraryLoaders;
        if (classLoaderArr != null) {
            int length = classLoaderArr.length;
            for (int i = 0; i < length; i++) {
                ClassLoader loader = classLoaderArr[i];
                try {
                    return loader.loadClass(name);
                } catch (ClassNotFoundException e) {
                }
            }
        }
        List<Throwable> suppressedExceptions = new ArrayList<>();
        Class<?> clsFindClass = this.pathList.findClass(name, suppressedExceptions);
        if (clsFindClass != null) {
            return clsFindClass;
        }
        ClassLoader[] classLoaderArr2 = this.sharedLibraryLoadersAfter;
        if (classLoaderArr2 != null) {
            for (ClassLoader loader2 : classLoaderArr2) {
                try {
                    return loader2.loadClass(name);
                } catch (ClassNotFoundException e2) {
                }
            }
        }
        if (clsFindClass == null) {
            ClassNotFoundException cnfe = new ClassNotFoundException("Didn't find class \"" + name + "\" on path: " + this.pathList);
            for (Throwable t : suppressedExceptions) {
                cnfe.addSuppressed(t);
            }
            throw cnfe;
        }
        return clsFindClass;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void addDexPath(String dexPath) throws ErrnoException {
        addDexPath(dexPath, false);
    }

    public void addDexPath(String dexPath, boolean isTrusted) throws ErrnoException {
        this.pathList.addDexPath(dexPath, null, isTrusted);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void addNativePath(Collection<String> libPaths) {
        this.pathList.addNativePath(libPaths);
    }

    @Override // java.lang.ClassLoader
    protected URL findResource(String name) {
        ClassLoader[] classLoaderArr = this.sharedLibraryLoaders;
        if (classLoaderArr != null) {
            for (ClassLoader loader : classLoaderArr) {
                URL url = loader.getResource(name);
                if (url != null) {
                    return url;
                }
            }
        }
        URL url2 = this.pathList.findResource(name);
        if (url2 != null) {
            return url2;
        }
        ClassLoader[] classLoaderArr2 = this.sharedLibraryLoadersAfter;
        if (classLoaderArr2 != null) {
            for (ClassLoader loader2 : classLoaderArr2) {
                URL url22 = loader2.getResource(name);
                if (url22 != null) {
                    return url22;
                }
            }
            return null;
        }
        return null;
    }

    @Override // java.lang.ClassLoader
    protected Enumeration<URL> findResources(String name) {
        Enumeration<URL> myResources = this.pathList.findResources(name);
        ClassLoader[] classLoaderArr = this.sharedLibraryLoaders;
        if (classLoaderArr == null && this.sharedLibraryLoadersAfter == null) {
            return myResources;
        }
        int sharedLibraryLoadersCount = classLoaderArr != null ? classLoaderArr.length : 0;
        ClassLoader[] classLoaderArr2 = this.sharedLibraryLoadersAfter;
        int sharedLibraryLoadersAfterCount = classLoaderArr2 != null ? classLoaderArr2.length : 0;
        Enumeration<URL>[] tmp = new Enumeration[sharedLibraryLoadersCount + sharedLibraryLoadersAfterCount + 1];
        int i = 0;
        while (i < sharedLibraryLoadersCount) {
            try {
                tmp[i] = this.sharedLibraryLoaders[i].getResources(name);
            } catch (IOException e) {
            }
            i++;
        }
        int i2 = i + 1;
        tmp[i] = myResources;
        for (int j = 0; j < sharedLibraryLoadersAfterCount; j++) {
            try {
                tmp[i2] = this.sharedLibraryLoadersAfter[j].getResources(name);
            } catch (IOException e2) {
            }
            i2++;
        }
        return new CompoundEnumeration(tmp);
    }

    @Override // java.lang.ClassLoader
    public String findLibrary(String name) {
        return this.pathList.findLibrary(name);
    }

    @Override // java.lang.ClassLoader
    protected synchronized Package getPackage(String name) {
        if (name != null) {
            if (!name.isEmpty()) {
                Package pack = super.getPackage(name);
                if (pack == null) {
                    pack = definePackage(name, "Unknown", "0.0", "Unknown", "Unknown", "0.0", "Unknown", null);
                }
                return pack;
            }
        }
        return null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public String getLdLibraryPath() {
        StringBuilder result = new StringBuilder();
        for (File directory : this.pathList.getNativeLibraryDirectories()) {
            if (result.length() > 0) {
                result.append(':');
            }
            result.append(directory);
        }
        return result.toString();
    }

    public String toString() {
        return getClass().getName() + "[" + this.pathList + "]";
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setReporter(Reporter newReporter) {
        reporter = newReporter;
    }

    public static Reporter getReporter() {
        return reporter;
    }
}
