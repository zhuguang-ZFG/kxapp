package android.net.connectivity.org.chromium.base;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.net.connectivity.org.chromium.build.BuildConfig;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import dalvik.system.BaseDexClassLoader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class BundleUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String LOADED_SPLITS_KEY = "split_compat_loaded_splits";
    private static final String TAG = "BundleUtils";
    private static Boolean sIsBundle;
    private static SplitCompatClassLoader sSplitCompatClassLoaderInstance;
    private static ArrayList<String> sSplitsToRestore;
    private static final Object sSplitLock = new Object();
    private static final ArrayMap<String, ClassLoader> sCachedClassLoaders = new ArrayMap<>();
    private static final Map<String, ClassLoader> sInflationClassLoaders = Collections.synchronizedMap(new ArrayMap());

    public static void resetForTesting() {
        sIsBundle = null;
        sCachedClassLoaders.clear();
        sInflationClassLoaders.clear();
        sSplitCompatClassLoaderInstance = null;
        sSplitsToRestore = null;
    }

    public static boolean isBundleForNative() {
        return isBundle();
    }

    public static boolean isBundle() {
        if (!BuildConfig.BUNDLES_SUPPORTED) {
            return false;
        }
        return sIsBundle.booleanValue();
    }

    public static void setIsBundle(boolean isBundle) {
        sIsBundle = Boolean.valueOf(isBundle);
    }

    public static boolean isolatedSplitsEnabled() {
        return BuildConfig.ISOLATED_SPLITS_ENABLED;
    }

    private static String getSplitApkPath(String splitName) {
        int idx;
        ApplicationInfo appInfo = ContextUtils.getApplicationContext().getApplicationInfo();
        String[] splitNames = appInfo.splitNames;
        if (splitNames != null && (idx = Arrays.binarySearch(splitNames, splitName)) >= 0) {
            return appInfo.splitSourceDirs[idx];
        }
        return null;
    }

    public static boolean isIsolatedSplitInstalled(String splitName) {
        return getSplitApkPath(splitName) != null;
    }

    public static Object getSplitContextLock() {
        return sSplitLock;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:22:0x0049, B:24:0x004f, B:25:0x005f, B:27:0x0067, B:29:0x0071, B:31:0x007d, B:30:0x0076), top: B:43:0x0049, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:22:0x0049, B:24:0x004f, B:25:0x005f, B:27:0x0067, B:29:0x0071, B:31:0x007d, B:30:0x0076), top: B:43:0x0049, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Context createIsolatedSplitContext(android.content.Context r8, java.lang.String r9) {
        /*
            boolean r0 = isApplicationContext(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            if (r0 == 0) goto Lc
            android.content.Context r0 = android.net.connectivity.org.chromium.base.compat.ApiHelperForO.createContextForSplit(r8, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            goto L17
        Lc:
            java.lang.Object r0 = getSplitContextLock()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            monitor-enter(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            android.content.Context r1 = android.net.connectivity.org.chromium.base.compat.ApiHelperForO.createContextForSplit(r8, r9)     // Catch: java.lang.Throwable -> L98
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L98
            r0 = r1
        L17:
            java.lang.ClassLoader r1 = r0.getClassLoader()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            java.lang.ClassLoader r1 = r1.getParent()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            android.content.Context r2 = android.net.connectivity.org.chromium.base.ContextUtils.getApplicationContext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            boolean r3 = isolatedSplitsEnabled()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            if (r3 == 0) goto L43
            java.lang.Class<android.net.connectivity.org.chromium.base.BundleUtils> r3 = android.net.connectivity.org.chromium.base.BundleUtils.class
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            boolean r3 = r1.equals(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            if (r3 != 0) goto L43
            if (r2 == 0) goto L43
            java.lang.ClassLoader r3 = r2.getClassLoader()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            boolean r3 = r1.equals(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            if (r3 != 0) goto L43
            r3 = 1
            goto L44
        L43:
            r3 = 0
        L44:
            android.util.ArrayMap<java.lang.String, java.lang.ClassLoader> r4 = android.net.connectivity.org.chromium.base.BundleUtils.sCachedClassLoaders     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            monitor-enter(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            if (r3 == 0) goto L5f
            boolean r5 = r4.containsKey(r9)     // Catch: java.lang.Throwable -> L95
            if (r5 != 0) goto L5f
            java.lang.String r5 = getSplitApkPath(r9)     // Catch: java.lang.Throwable -> L95
            dalvik.system.PathClassLoader r6 = new dalvik.system.PathClassLoader     // Catch: java.lang.Throwable -> L95
            java.lang.ClassLoader r7 = r2.getClassLoader()     // Catch: java.lang.Throwable -> L95
            r6.<init>(r5, r7)     // Catch: java.lang.Throwable -> L95
            r4.put(r9, r6)     // Catch: java.lang.Throwable -> L95
        L5f:
            java.lang.Object r5 = r4.get(r9)     // Catch: java.lang.Throwable -> L95
            java.lang.ClassLoader r5 = (java.lang.ClassLoader) r5     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L76
            java.lang.ClassLoader r6 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L95
            boolean r6 = r5.equals(r6)     // Catch: java.lang.Throwable -> L95
            if (r6 != 0) goto L7d
            r3 = 1
            replaceClassLoader(r0, r5)     // Catch: java.lang.Throwable -> L95
            goto L7d
        L76:
            java.lang.ClassLoader r6 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L95
            r4.put(r9, r6)     // Catch: java.lang.Throwable -> L95
        L7d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L95
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            r4.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            java.lang.String r5 = "Android.IsolatedSplits.ClassLoaderReplaced."
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            java.lang.StringBuilder r4 = r4.append(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            java.lang.String r4 = r4.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            android.net.connectivity.org.chromium.base.metrics.RecordHistogram.recordBooleanHistogram(r4, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            return r0
        L95:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L95
            throw r5     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
        L98:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L98
            throw r1     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
        L9b:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.org.chromium.base.BundleUtils.createIsolatedSplitContext(android.content.Context, java.lang.String):android.content.Context");
    }

    public static void replaceClassLoader(Context baseContext, ClassLoader classLoader) {
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        try {
            Field classLoaderField = baseContext.getClass().getDeclaredField("mClassLoader");
            classLoaderField.setAccessible(true);
            classLoaderField.set(baseContext, classLoader);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Error setting ClassLoader.", e);
        }
    }

    public static String getNativeLibraryPath(String libraryName, String splitName) {
        StrictModeContext ignored = StrictModeContext.allowDiskReads();
        try {
            String path = ((BaseDexClassLoader) BundleUtils.class.getClassLoader()).findLibrary(libraryName);
            if (path == null) {
                ClassLoader classLoader = ContextUtils.getApplicationContext().getClassLoader();
                if (classLoader instanceof BaseDexClassLoader) {
                    path = ((BaseDexClassLoader) classLoader).findLibrary(libraryName);
                } else if (classLoader instanceof WrappedClassLoader) {
                    path = ((WrappedClassLoader) classLoader).findLibrary(libraryName);
                }
                if (path == null) {
                    String splitApkLibraryPath = getSplitApkLibraryPath(libraryName, splitName);
                    if (ignored != null) {
                        ignored.close();
                    }
                    return splitApkLibraryPath;
                }
                if (ignored != null) {
                    ignored.close();
                }
                return path;
            }
            if (ignored != null) {
                ignored.close();
            }
            return path;
        } catch (Throwable th) {
            if (ignored != null) {
                try {
                    ignored.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void checkContextClassLoader(Context baseContext, Activity activity) {
        ClassLoader activityClassLoader = activity.getClass().getClassLoader();
        ClassLoader contextClassLoader = baseContext.getClassLoader();
        if (activityClassLoader != contextClassLoader) {
            Log.w(TAG, "Mismatched ClassLoaders between Activity and context (fixing): %s", activity.getClass());
            replaceClassLoader(baseContext, activityClassLoader);
        }
    }

    public static Object newInstance(Context context, String className) {
        Context appContext = ContextUtils.getApplicationContext();
        if (appContext != null && canLoadClass(appContext.getClassLoader(), className)) {
            context = appContext;
        }
        try {
            return context.getClassLoader().loadClass(className).newInstance();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public static Context createContextForInflation(Context context, String splitName) {
        if (!isIsolatedSplitInstalled(splitName)) {
            return context;
        }
        final ClassLoader splitClassLoader = registerSplitClassLoaderForInflation(splitName);
        return new ContextWrapper(context) { // from class: android.net.connectivity.org.chromium.base.BundleUtils.1
            @Override // android.content.ContextWrapper, android.content.Context
            public ClassLoader getClassLoader() {
                return splitClassLoader;
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public Object getSystemService(String name) {
                Object ret = super.getSystemService(name);
                if ("layout_inflater".equals(name)) {
                    return ((LayoutInflater) ret).cloneInContext(this);
                }
                return ret;
            }
        };
    }

    public static ClassLoader getOrCreateSplitClassLoader(String splitName) {
        ClassLoader ret;
        ArrayMap<String, ClassLoader> arrayMap = sCachedClassLoaders;
        synchronized (arrayMap) {
            ret = arrayMap.get(splitName);
        }
        if (ret == null) {
            createIsolatedSplitContext(ContextUtils.getApplicationContext(), splitName);
            synchronized (arrayMap) {
                ret = arrayMap.get(splitName);
            }
        }
        return ret;
    }

    public static ClassLoader registerSplitClassLoaderForInflation(String splitName) {
        ClassLoader splitClassLoader = getOrCreateSplitClassLoader(splitName);
        sInflationClassLoaders.put(splitName, splitClassLoader);
        return splitClassLoader;
    }

    public static boolean canLoadClass(ClassLoader classLoader, String className) {
        try {
            Class.forName(className, false, classLoader);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public static ClassLoader getSplitCompatClassLoader() {
        if (sSplitCompatClassLoaderInstance == null) {
            sSplitCompatClassLoaderInstance = new SplitCompatClassLoader();
        }
        return sSplitCompatClassLoaderInstance;
    }

    public static void saveLoadedSplits(Bundle outState) {
        outState.putStringArrayList(LOADED_SPLITS_KEY, new ArrayList<>(sInflationClassLoaders.keySet()));
    }

    public static void restoreLoadedSplits(Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            return;
        }
        sSplitsToRestore = savedInstanceState.getStringArrayList(LOADED_SPLITS_KEY);
    }

    private static class SplitCompatClassLoader extends ClassLoader {
        private static final String TAG = "SplitCompatClassLoader";

        public SplitCompatClassLoader() {
            super(ContextUtils.getApplicationContext().getClassLoader());
            Log.i(TAG, "Splits: %s", BundleUtils.sSplitsToRestore);
        }

        private Class<?> checkSplitsClassLoaders(String className) throws ClassNotFoundException {
            Iterator it = BundleUtils.sInflationClassLoaders.values().iterator();
            while (it.hasNext()) {
                ClassLoader cl = (ClassLoader) it.next();
                try {
                    return cl.loadClass(className);
                } catch (ClassNotFoundException e) {
                }
            }
            return null;
        }

        @Override // java.lang.ClassLoader
        public Class<?> findClass(String cn) throws ClassNotFoundException {
            Class<?> foundClass = checkSplitsClassLoaders(cn);
            if (foundClass != null) {
                return foundClass;
            }
            if (BundleUtils.sSplitsToRestore != null && !cn.startsWith("android.")) {
                restoreSplitsClassLoaders();
                Class<?> foundClass2 = checkSplitsClassLoaders(cn);
                if (foundClass2 != null) {
                    return foundClass2;
                }
            }
            Log.w(TAG, "No class %s amongst %s", cn, BundleUtils.sInflationClassLoaders.keySet());
            throw new ClassNotFoundException(cn);
        }

        private void restoreSplitsClassLoaders() {
            for (String splitName : BundleUtils.sSplitsToRestore) {
                if (!BundleUtils.sInflationClassLoaders.containsKey(splitName)) {
                    BundleUtils.registerSplitClassLoaderForInflation(splitName);
                }
            }
            BundleUtils.sSplitsToRestore = null;
        }
    }

    private static String getSplitApkLibraryPath(String libraryName, String splitName) {
        String apkPath = getSplitApkPath(splitName);
        if (apkPath == null) {
            return null;
        }
        try {
            ApplicationInfo info = ContextUtils.getApplicationContext().getApplicationInfo();
            String primaryCpuAbi = (String) info.getClass().getField("primaryCpuAbi").get(info);
            return apkPath + "!/lib/" + primaryCpuAbi + "/" + System.mapLibraryName(libraryName);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean isApplicationContext(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Application) {
                return true;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return false;
    }
}
