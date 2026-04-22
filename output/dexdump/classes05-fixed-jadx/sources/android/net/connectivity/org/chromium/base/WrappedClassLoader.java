package android.net.connectivity.org.chromium.base;

import dalvik.system.BaseDexClassLoader;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class WrappedClassLoader extends ClassLoader {
    private final ClassLoader mPrimaryClassLoader;
    private final ClassLoader mSecondaryClassLoader;

    public WrappedClassLoader(ClassLoader primary, ClassLoader secondary) {
        this.mPrimaryClassLoader = primary;
        this.mSecondaryClassLoader = secondary;
    }

    @Override // java.lang.ClassLoader
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        try {
            return this.mPrimaryClassLoader.loadClass(name);
        } catch (ClassNotFoundException e) {
            try {
                return this.mSecondaryClassLoader.loadClass(name);
            } catch (ClassNotFoundException e2) {
                e.addSuppressed(e2);
                throw e;
            }
        }
    }

    @Override // java.lang.ClassLoader
    public String findLibrary(String name) {
        String path = null;
        ClassLoader classLoader = this.mPrimaryClassLoader;
        if ((classLoader instanceof BaseDexClassLoader) && (path = ((BaseDexClassLoader) classLoader).findLibrary(name)) != null) {
            return path;
        }
        ClassLoader classLoader2 = this.mSecondaryClassLoader;
        if (classLoader2 instanceof BaseDexClassLoader) {
            String path2 = ((BaseDexClassLoader) classLoader2).findLibrary(name);
            return path2;
        }
        return path;
    }
}
