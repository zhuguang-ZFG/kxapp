package android.net.connectivity.org.chromium.base.library_loader;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.net.ProxyInfo;
import android.net.connectivity.org.chromium.base.BaseSwitches;
import android.net.connectivity.org.chromium.base.CommandLine;
import android.net.connectivity.org.chromium.base.ContextUtils;
import android.net.connectivity.org.chromium.base.Log;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.StrictModeContext;
import android.net.connectivity.org.chromium.base.TimeUtils;
import android.net.connectivity.org.chromium.base.TraceEvent;
import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import android.net.connectivity.org.chromium.base.metrics.RecordHistogram;
import android.net.connectivity.org.chromium.base.metrics.UmaRecorderHolder;
import android.net.connectivity.org.chromium.build.BuildConfig;
import android.net.connectivity.org.chromium.build.NativeLibraries;
import android.net.connectivity.org.chromium.build.annotations.MainDex;
import android.os.Build;
import android.os.Bundle;
import android.system.Os;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base::android")
@MainDex
public class LibraryLoader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean ALLOW_CHROMIUM_LINKER_IN_ZYGOTE = true;
    private static final String BACKGROUND_THREAD_POOL_KEY = "background_thread_pool_enabled";
    static final boolean DEBUG = false;
    private static final int DEFAULT_REACHED_CODE_SAMPLING_INTERVAL_US = 10000;
    private static final String DEPRECATED_REACHED_CODE_PROFILER_KEY = "reached_code_profiler_enabled";
    private static final String REACHED_CODE_SAMPLING_INTERVAL_KEY = "reached_code_sampling_interval";
    private static final String TAG = "LibraryLoader";
    private static boolean sBrowserStartupBlockedForTesting;
    private static boolean sEnableStateForTesting;
    private static LibraryLoader sInstance = new LibraryLoader();
    private boolean mCommandLineSwitched;
    private boolean mFallbackToSystemLinker;
    private volatile boolean mInitialized;
    private boolean mInitializedForTesting;
    private NativeLibraryPreloader mLibraryPreloader;
    private boolean mLibraryPreloaderCalled;
    private int mLibraryProcessType;
    private Linker mLinker;
    private volatile int mLoadState;
    private int mLoadStateForTesting;
    private boolean mLoadedByZygote;
    private boolean mUseChromiumLinker = NativeLibraries.sUseLinker;
    private final MultiProcessMediator mMediator = new MultiProcessMediator();
    private final Object mLock = new Object();

    @Retention(RetentionPolicy.SOURCE)
    private @interface CreatedIn {
        public static final int CHILD_WITHOUT_ZYGOTE = 2;
        public static final int MAIN = 0;
        public static final int ZYGOTE = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface LoadState {
        public static final int LOADED = 2;
        public static final int MAIN_DEX_LOADED = 1;
        public static final int NOT_LOADED = 0;
    }

    interface Natives {
        boolean libraryLoaded(int i);
    }

    public static boolean mainProcessIntendsToProvideRelroFd() {
        if (Build.VERSION.SDK_INT <= 30) {
            return ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
        }
        return false;
    }

    public class MultiProcessMediator {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final String LINKER_HISTOGRAM_PREFIX = "ChromiumAndroidLinker.";
        private volatile int mCreatedIn = 0;
        private volatile boolean mInitDone;
        private long mLoadAddress;

        public MultiProcessMediator() {
        }

        public void takeLoadAddressFromBundle(Bundle bundle) {
            this.mLoadAddress = Linker.extractLoadAddressFromBundle(bundle);
        }

        private long getLoadAddress() {
            long j;
            synchronized (LibraryLoader.this.mLock) {
                j = this.mLoadAddress;
            }
            return j;
        }

        public void ensureInitializedInMainProcess() {
            if (this.mInitDone) {
                return;
            }
            if (LibraryLoader.this.useChromiumLinker()) {
                boolean attemptProduceRelro = LibraryLoader.mainProcessIntendsToProvideRelroFd();
                int preferAddress = attemptProduceRelro ? 2 : 0;
                LibraryLoader.this.getLinker().ensureInitialized(attemptProduceRelro, preferAddress, 0L);
            }
            this.mCreatedIn = 0;
            this.mInitDone = LibraryLoader.ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
        }

        public void putLoadAddressToBundle(Bundle bundle) {
            if (LibraryLoader.this.useChromiumLinker()) {
                LibraryLoader.this.getLinker().putLoadAddressToBundle(bundle);
            }
        }

        public void initInAppZygote() {
            if (LibraryLoader.this.useChromiumLinker() && !LibraryLoader.mainProcessIntendsToProvideRelroFd()) {
                LibraryLoader.this.getLinker().ensureInitialized(LibraryLoader.ALLOW_CHROMIUM_LINKER_IN_ZYGOTE, 0, 0L);
            } else {
                LibraryLoader.this.mFallbackToSystemLinker = LibraryLoader.ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
            }
            this.mCreatedIn = 1;
        }

        public void initInChildProcess() {
            if (!LibraryLoader.this.useChromiumLinker()) {
                this.mInitDone = LibraryLoader.ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
                return;
            }
            if (LibraryLoader.mainProcessIntendsToProvideRelroFd()) {
                LibraryLoader.this.getLinker().ensureInitialized(false, 1, getLoadAddress());
            } else if (!LibraryLoader.this.isLoadedByZygote()) {
                if (this.mCreatedIn == 1) {
                    LibraryLoader.this.getLinker().ensureInitialized(false, 1, getLoadAddress());
                } else {
                    LibraryLoader.this.getLinker().ensureInitialized(false, 0, getLoadAddress());
                }
            }
            if (this.mCreatedIn != 1) {
                this.mCreatedIn = 2;
            }
            this.mInitDone = LibraryLoader.ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
        }

        public void takeSharedRelrosFromBundle(Bundle bundle) {
            if (LibraryLoader.this.useChromiumLinker()) {
                LibraryLoader.this.getLinker().takeSharedRelrosFromBundle(bundle);
            }
        }

        public void putSharedRelrosToBundle(Bundle bundle) {
            if (LibraryLoader.this.useChromiumLinker()) {
                LibraryLoader.this.getLinker().putSharedRelrosToBundle(bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recordLinkerHistogramsAfterLibraryLoad() {
            if (LibraryLoader.this.useChromiumLinker()) {
                LibraryLoader.this.getLinker().recordHistograms(creationAsString());
            }
        }

        private String creationAsString() {
            switch (this.mCreatedIn) {
                case 0:
                    return "Browser";
                case 1:
                    return "Zygote";
                case 2:
                    return "Child";
                default:
                    return ProxyInfo.LOCAL_EXCL_LIST;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recordLoadTimeHistogram(long loadTimeMs) {
            RecordHistogram.recordTimesHistogram(LINKER_HISTOGRAM_PREFIX + creationAsString() + "LoadTime2", loadTimeMs);
        }

        public void recordLoadThreadTimeHistogram(long threadLoadTimeMs) {
            RecordHistogram.recordTimesHistogram(LINKER_HISTOGRAM_PREFIX + creationAsString() + "ThreadLoadTime", threadLoadTimeMs);
        }
    }

    public final MultiProcessMediator getMediator() {
        return this.mMediator;
    }

    public static LibraryLoader getInstance() {
        return sInstance;
    }

    protected LibraryLoader() {
        if (BuildConfig.ENABLE_ASSERTS) {
            NativeLibraryLoadedStatus.setProvider(new NativeLibraryLoadedStatus.NativeLibraryLoadedStatusProvider() { // from class: android.net.connectivity.org.chromium.base.library_loader.LibraryLoader.1
                @Override // android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus.NativeLibraryLoadedStatusProvider
                public boolean areNativeMethodsReady() {
                    return LibraryLoader.this.isMainDexLoaded();
                }
            });
        }
    }

    public void setLibraryProcessType(int type) {
        int i = this.mLibraryProcessType;
        if (type == i) {
            return;
        }
        if (i != 0) {
            throw new IllegalStateException(String.format("Trying to change the LibraryProcessType from %d to %d", Integer.valueOf(this.mLibraryProcessType), Integer.valueOf(type)));
        }
        this.mLibraryProcessType = type;
    }

    public void setNativeLibraryPreloader(NativeLibraryPreloader loader) {
        synchronized (this.mLock) {
            this.mLibraryPreloader = loader;
        }
    }

    public void setLinkerImplementation(boolean useChromiumLinker) {
        this.mUseChromiumLinker = useChromiumLinker;
    }

    private void logLinkerUsed() {
        Log.i(TAG, "Configuration: useChromiumLinker() = %b", Boolean.valueOf(useChromiumLinker()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean useChromiumLinker() {
        return this.mUseChromiumLinker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Linker getLinker() {
        Linker linker;
        synchronized (this.mLock) {
            if (this.mLinker == null) {
                this.mLinker = new Linker();
            }
            linker = this.mLinker;
        }
        return linker;
    }

    public boolean isLoadedByZygote() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mLoadedByZygote;
        }
        return z;
    }

    public void ensureInitialized() {
        if (isInitialized()) {
            return;
        }
        ensureMainDexInitialized();
        loadNonMainDex();
    }

    public void ensureMainDexInitialized() {
        synchronized (this.mLock) {
            loadMainDexAlreadyLocked(ContextUtils.getApplicationContext().getApplicationInfo(), false);
            initializeAlreadyLocked();
        }
    }

    public void preloadNow() {
        preloadNowOverridePackageName(ContextUtils.getApplicationContext().getApplicationInfo().packageName);
    }

    public void preloadNowOverridePackageName(String packageName) {
        synchronized (this.mLock) {
            if (useChromiumLinker()) {
                return;
            }
            preloadAlreadyLocked(packageName, false);
        }
    }

    private void preloadAlreadyLocked(String packageName, boolean inZygote) {
        TraceEvent te = TraceEvent.scoped("LibraryLoader.preloadAlreadyLocked");
        try {
            NativeLibraryPreloader nativeLibraryPreloader = this.mLibraryPreloader;
            if (nativeLibraryPreloader != null && !this.mLibraryPreloaderCalled) {
                nativeLibraryPreloader.loadLibrary(packageName);
                this.mLibraryPreloaderCalled = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
            }
            if (te != null) {
                te.close();
            }
        } catch (Throwable th) {
            if (te != null) {
                try {
                    te.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Deprecated
    public boolean isLoaded() {
        if (this.mLoadState != 2 || (sEnableStateForTesting && this.mLoadStateForTesting != 2)) {
            return false;
        }
        return ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMainDexLoaded() {
        if (this.mLoadState < 1 || (sEnableStateForTesting && this.mLoadStateForTesting < 1)) {
            return false;
        }
        return ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
    }

    @Deprecated
    public boolean isInitialized() {
        if (this.mInitialized && isLoaded() && (!sEnableStateForTesting || this.mInitializedForTesting)) {
            return ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
        }
        return false;
    }

    public void loadNow() {
        loadNowOverrideApplicationContext(ContextUtils.getApplicationContext());
    }

    public void resetForTesting() {
        this.mLoadStateForTesting = 0;
        this.mInitializedForTesting = false;
        sEnableStateForTesting = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
    }

    public void loadNowOverrideApplicationContext(Context appContext) {
        synchronized (this.mLock) {
            if (this.mLoadState != 0 && appContext != ContextUtils.getApplicationContext()) {
                throw new IllegalStateException("Attempt to load again from alternate context.");
            }
            loadMainDexAlreadyLocked(appContext.getApplicationInfo(), false);
        }
        loadNonMainDex();
    }

    public void loadNowInZygote(ApplicationInfo appInfo) {
        synchronized (this.mLock) {
            loadMainDexAlreadyLocked(appInfo, ALLOW_CHROMIUM_LINKER_IN_ZYGOTE);
            loadNonMainDex();
            this.mLoadedByZygote = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
        }
    }

    public void initialize() {
        synchronized (this.mLock) {
            initializeAlreadyLocked();
        }
    }

    public static void setReachedCodeProfilerEnabledOnNextRuns(boolean enabled, int samplingIntervalUs) {
        if (enabled && samplingIntervalUs == 0) {
            samplingIntervalUs = DEFAULT_REACHED_CODE_SAMPLING_INTERVAL_US;
        } else if (!enabled) {
            samplingIntervalUs = 0;
        }
        SharedPreferences.Editor editor = ContextUtils.getAppSharedPreferences().edit();
        editor.remove(DEPRECATED_REACHED_CODE_PROFILER_KEY);
        editor.putInt(REACHED_CODE_SAMPLING_INTERVAL_KEY, samplingIntervalUs).apply();
    }

    public static int getReachedCodeSamplingIntervalUs() {
        StrictModeContext ignored = StrictModeContext.allowDiskReads();
        try {
            if (!ContextUtils.getAppSharedPreferences().getBoolean(DEPRECATED_REACHED_CODE_PROFILER_KEY, false)) {
                int i = ContextUtils.getAppSharedPreferences().getInt(REACHED_CODE_SAMPLING_INTERVAL_KEY, 0);
                if (ignored != null) {
                    ignored.close();
                }
                return i;
            }
            if (ignored != null) {
                ignored.close();
                return DEFAULT_REACHED_CODE_SAMPLING_INTERVAL_US;
            }
            return DEFAULT_REACHED_CODE_SAMPLING_INTERVAL_US;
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

    public static void setBackgroundThreadPoolEnabledOnNextRuns(boolean enabled) {
        SharedPreferences.Editor editor = ContextUtils.getAppSharedPreferences().edit();
        editor.putBoolean(BACKGROUND_THREAD_POOL_KEY, enabled).apply();
    }

    public static boolean isBackgroundThreadPoolEnabled() {
        StrictModeContext ignored = StrictModeContext.allowDiskReads();
        try {
            boolean z = ContextUtils.getAppSharedPreferences().getBoolean(BACKGROUND_THREAD_POOL_KEY, false);
            if (ignored != null) {
                ignored.close();
            }
            return z;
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

    private void loadWithChromiumLinker(ApplicationInfo appInfo, String library) {
        Linker linker = getLinker();
        String sourceDir = appInfo.sourceDir;
        Log.i(TAG, "Loading %s from within %s", library, sourceDir);
        linker.loadLibrary(library);
        getMediator().recordLinkerHistogramsAfterLibraryLoad();
    }

    private void loadWithSystemLinkerAlreadyLocked(ApplicationInfo appInfo, boolean inZygote) {
        setEnvForNative();
        preloadAlreadyLocked(appInfo.packageName, inZygote);
        for (String library : NativeLibraries.LIBRARIES) {
            System.loadLibrary(library);
        }
    }

    protected void loadMainDexAlreadyLocked(ApplicationInfo appInfo, boolean inZygote) {
        if (this.mLoadState >= 1) {
            if (sEnableStateForTesting && this.mLoadStateForTesting == 0) {
                this.mLoadStateForTesting = 1;
                return;
            }
            return;
        }
        try {
            TraceEvent te = TraceEvent.scoped("LibraryLoader.loadMainDexAlreadyLocked");
            try {
                TimeUtils.UptimeMillisTimer uptimeTimer = new TimeUtils.UptimeMillisTimer();
                TimeUtils.CurrentThreadTimeMillisTimer threadTimeTimer = new TimeUtils.CurrentThreadTimeMillisTimer();
                if (useChromiumLinker() && !this.mFallbackToSystemLinker) {
                    String library = NativeLibraries.LIBRARIES[0];
                    loadWithChromiumLinker(appInfo, library);
                } else {
                    loadWithSystemLinkerAlreadyLocked(appInfo, inZygote);
                }
                long loadTimeMs = uptimeTimer.getElapsedMillis();
                this.mLoadState = 1;
                if (sEnableStateForTesting) {
                    this.mLoadStateForTesting = 1;
                }
                getMediator().recordLoadTimeHistogram(loadTimeMs);
                getMediator().recordLoadThreadTimeHistogram(threadTimeTimer.getElapsedMillis());
                if (te != null) {
                    te.close();
                }
            } finally {
            }
        } catch (UnsatisfiedLinkError e) {
            throw new ProcessInitException(2, e);
        }
    }

    protected void loadNonMainDex() {
        this.mLoadState = 2;
        if (sEnableStateForTesting) {
            this.mLoadStateForTesting = 2;
        }
    }

    public void switchCommandLineForWebView() {
        synchronized (this.mLock) {
            ensureCommandLineSwitchedAlreadyLocked();
        }
    }

    private void ensureCommandLineSwitchedAlreadyLocked() {
        if (this.mCommandLineSwitched) {
            return;
        }
        CommandLine.enableNativeProxy();
        this.mCommandLineSwitched = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
    }

    public void assertCompatibleProcessType(int libraryProcessType) {
    }

    private void initializeAlreadyLocked() {
        if (this.mInitialized) {
            if (sEnableStateForTesting) {
                this.mInitializedForTesting = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
                return;
            }
            return;
        }
        if (this.mLibraryProcessType == 1) {
            int reachedCodeSamplingIntervalUs = getReachedCodeSamplingIntervalUs();
            if (reachedCodeSamplingIntervalUs > 0) {
                CommandLine.getInstance().appendSwitch(BaseSwitches.ENABLE_REACHED_CODE_PROFILER);
                CommandLine.getInstance().appendSwitchWithValue(BaseSwitches.REACHED_CODE_SAMPLING_INTERVAL_US, Integer.toString(reachedCodeSamplingIntervalUs));
            }
            if (isBackgroundThreadPoolEnabled()) {
                CommandLine.getInstance().appendSwitch(BaseSwitches.ENABLE_BACKGROUND_THREAD_POOL);
            }
        }
        ensureCommandLineSwitchedAlreadyLocked();
        if (!LibraryLoaderJni.get().libraryLoaded(this.mLibraryProcessType)) {
            Log.e(TAG, "error calling LibraryLoaderJni.get().libraryLoaded");
            throw new ProcessInitException(1);
        }
        Log.i(TAG, "Successfully loaded native library");
        UmaRecorderHolder.onLibraryLoaded();
        TraceEvent.onNativeTracingReady();
        this.mInitialized = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
        if (sEnableStateForTesting) {
            this.mInitializedForTesting = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
        }
    }

    @Deprecated
    public static void setLibraryLoaderForTesting(LibraryLoader loader) {
        sInstance = loader;
    }

    public static void setEnvForNative() {
        if (BuildConfig.IS_UBSAN) {
            try {
                Os.setenv("UBSAN_OPTIONS", "print_stacktrace=1 stack_trace_format='#%n pc %o %m' handle_segv=0 handle_sigbus=0 handle_sigfpe=0", ALLOW_CHROMIUM_LINKER_IN_ZYGOTE);
            } catch (Exception e) {
                Log.w(TAG, "failed to set UBSAN_OPTIONS", (Throwable) e);
            }
        }
    }

    protected static void setLibrariesLoadedForNativeTests() {
        LibraryLoader self = getInstance();
        self.mLoadState = 2;
        self.mInitialized = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
        if (sEnableStateForTesting) {
            self.mInitializedForTesting = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
            self.mLoadStateForTesting = 2;
        }
    }

    public static void setBrowserProcessStartupBlockedForTesting() {
        sBrowserStartupBlockedForTesting = ALLOW_CHROMIUM_LINKER_IN_ZYGOTE;
    }

    public static boolean isBrowserProcessStartupBlockedForTesting() {
        return sBrowserStartupBlockedForTesting;
    }
}
