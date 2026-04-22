package android.net.connectivity.org.chromium.base.library_loader;

import android.net.ProxyInfo;
import android.net.connectivity.org.chromium.base.Log;
import android.net.connectivity.org.chromium.base.StreamUtil;
import android.net.connectivity.org.chromium.base.TimeUtils;
import android.net.connectivity.org.chromium.base.metrics.RecordHistogram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class Linker {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String BASE_LOAD_ADDRESS = "org.chromium.base.android.linker.base_load_address";
    private static final boolean DEBUG = false;
    private static final String DETAILED_LOAD_TIME_HISTOGRAM_PREFIX = "ChromiumAndroidLinker.ModernLinkerDetailedLoadTime.";
    private static final String DETAILED_LOAD_TIME_HISTOGRAM_PREFIX_BLKIO_CGROUP = "ChromiumAndroidLinker.ModernLinkerDetailedLoadTimeByBlkioCgroup.";
    private static final String LINKER_JNI_LIBRARY = "chromium_android_linker";
    private static final String SELF_CGROUP_FILE_NAME = "/proc/self/cgroup";
    static final String SHARED_RELROS = "org.chromium.base.android.linker.shared_relros";
    private static final String SUFFIX_UNKNOWN = "Unknown";
    private static final String TAG = "Linker";
    private static Linker sLinkerForAssert;
    private static Natives sNativesInstance;
    protected LibInfo mLocalLibInfo;
    private LibInfo mRemoteLibInfo;
    WebViewReservationSearchResult mWebviewReservationSearchResult;
    private final Object mLock = new Object();
    boolean mRelroProducer = true;
    private int mState = 0;

    interface Natives {
        void findMemoryRegionAtRandomAddress(LibInfo libInfo);

        boolean findRegionReservedByWebViewZygote(LibInfo libInfo);

        int getRelroSharingResult();

        boolean loadLibrary(String str, LibInfo libInfo, boolean z);

        void reserveMemoryForLibrary(LibInfo libInfo);

        boolean useRelros(long j, LibInfo libInfo);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PreferAddress {
        public static final int FIND_RESERVED = 0;
        public static final int RESERVE_HINT = 1;
        public static final int RESERVE_RANDOM = 2;
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface RelroSharingMode {
        public static final int CONSUME = 2;
        public static final int NO_SHARING = 0;
        public static final int PRODUCE = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface State {
        public static final int DONE = 3;
        public static final int DONE_PROVIDE_RELRO = 2;
        public static final int INITIALIZED = 1;
        public static final int UNINITIALIZED = 0;
    }

    void pretendLibraryIsLoadedForTesting() {
        synchronized (this.mLock) {
            this.mState = 3;
        }
    }

    Linker() {
        sLinkerForAssert = this;
    }

    private String preferAddressToString(int a) {
        switch (a) {
            case 0:
                return "FIND_RESERVED";
            case 1:
                return "RESERVE_HINT";
            case 2:
                return "RESERVE_RANDOM";
            default:
                return String.valueOf(a);
        }
    }

    private static class WebViewReservationSearchResult {
        private final long mDurationMs;
        private final boolean mSuccess;

        WebViewReservationSearchResult(boolean searchSucceeded, long searchDurationMs) {
            this.mSuccess = searchSucceeded;
            this.mDurationMs = searchDurationMs;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recordHistograms(String suffix) {
            String successAsString = this.mSuccess ? "Found" : "NotFound";
            RecordHistogram.recordTimesHistogram("ChromiumAndroidLinker.TimeToFindWebViewReservation." + successAsString + "." + suffix, this.mDurationMs);
        }
    }

    boolean isNonZeroLoadAddress(LibInfo libInfo) {
        return (libInfo == null || libInfo.mLoadAddress == 0) ? false : true;
    }

    final void ensureInitialized(boolean asRelroProducer, int preference, long addressHint) {
        synchronized (this.mLock) {
            if (this.mState != 0) {
                return;
            }
            chooseAndReserveMemoryRange(asRelroProducer, preference, addressHint);
            this.mState = 1;
        }
    }

    private void chooseAndReserveMemoryRange(boolean asRelroProducer, int preference, long addressHint) {
        this.mLocalLibInfo = new LibInfo();
        this.mRelroProducer = asRelroProducer;
        loadLinkerJniLibraryLocked();
        switch (preference) {
            case 0:
                TimeUtils.UptimeMillisTimer timer = new TimeUtils.UptimeMillisTimer();
                boolean reservationFound = getLinkerJni().findRegionReservedByWebViewZygote(this.mLocalLibInfo);
                saveWebviewReservationSearchStats(reservationFound, timer.getElapsedMillis());
                if (reservationFound && (addressHint == 0 || addressHint == this.mLocalLibInfo.mLoadAddress)) {
                }
            case 1:
                this.mLocalLibInfo.mLoadAddress = addressHint;
                if (addressHint != 0) {
                    getLinkerJni().reserveMemoryForLibrary(this.mLocalLibInfo);
                    if (this.mLocalLibInfo.mLoadAddress != 0) {
                    }
                }
            case 2:
                getLinkerJni().findMemoryRegionAtRandomAddress(this.mLocalLibInfo);
                break;
        }
    }

    private void saveWebviewReservationSearchStats(boolean succeeded, long durationMs) {
        this.mWebviewReservationSearchResult = new WebViewReservationSearchResult(succeeded, durationMs);
    }

    void recordHistograms(String suffix) {
        synchronized (this.mLock) {
            WebViewReservationSearchResult webViewReservationSearchResult = this.mWebviewReservationSearchResult;
            if (webViewReservationSearchResult == null) {
                return;
            }
            webViewReservationSearchResult.recordHistograms(suffix);
        }
    }

    static long extractLoadAddressFromBundle(Bundle bundle) {
        return bundle.getLong(BASE_LOAD_ADDRESS, 0L);
    }

    void putLoadAddressToBundle(Bundle bundle) {
        synchronized (this.mLock) {
            LibInfo libInfo = this.mLocalLibInfo;
            if (libInfo != null && libInfo.mLoadAddress != 0) {
                bundle.putLong(BASE_LOAD_ADDRESS, this.mLocalLibInfo.mLoadAddress);
            }
        }
    }

    private boolean shouldAtomicallyReplaceRelroAfterLoad() {
        return (this.mRemoteLibInfo == null || this.mState != 3 || this.mLocalLibInfo.mLoadAddress == 0) ? false : true;
    }

    private void attemptLoadLibraryLocked(String library, int relroMode) {
        loadLibraryImplLocked(library, relroMode);
        if (shouldAtomicallyReplaceRelroAfterLoad()) {
            atomicReplaceRelroLocked(true);
        }
    }

    final void loadLibrary(String library) {
        synchronized (this.mLock) {
            try {
                ensureInitializedImplicitlyAsLastResort();
                attemptLoadLibraryLocked(library, this.mRelroProducer ? 1 : 2);
            } catch (UnsatisfiedLinkError e) {
                Log.w(TAG, "Failed to load native library with shared RELRO, retrying without");
                try {
                    this.mLocalLibInfo.mLoadAddress = 0L;
                    attemptLoadLibraryLocked(library, 0);
                } catch (UnsatisfiedLinkError e2) {
                    Log.w(TAG, "Failed to load native library without RELRO sharing");
                    throw e2;
                }
            }
        }
    }

    void putSharedRelrosToBundle(Bundle bundle) {
        Bundle relros = null;
        synchronized (this.mLock) {
            if (this.mState == 2) {
                relros = this.mLocalLibInfo.toBundle();
            }
            bundle.putBundle(SHARED_RELROS, relros);
        }
    }

    void takeSharedRelrosFromBundle(Bundle bundle) {
        LibInfo newRemote;
        Bundle relros = bundle.getBundle(SHARED_RELROS);
        if (relros == null || (newRemote = LibInfo.fromBundle(relros)) == null) {
            return;
        }
        synchronized (this.mLock) {
            LibInfo libInfo = this.mRemoteLibInfo;
            if (libInfo == null || libInfo.mRelroFd == -1) {
                this.mRemoteLibInfo = newRemote;
                if (this.mState == 3) {
                    atomicReplaceRelroLocked(false);
                }
            }
        }
    }

    private void loadWithoutProducingRelro(String libFilePath) {
        if (!getLinkerJni().loadLibrary(libFilePath, this.mLocalLibInfo, false)) {
            resetAndThrow(String.format("Unable to load library: %s", libFilePath));
        }
    }

    private void loadAndProduceSharedRelro(String libFilePath) {
        this.mLocalLibInfo.mLibFilePath = libFilePath;
        if (!getLinkerJni().loadLibrary(libFilePath, this.mLocalLibInfo, true)) {
            Log.e(TAG, "Unable to load with Linker, using the system linker instead");
            this.mLocalLibInfo.mRelroFd = -1;
        }
        RecordHistogram.recordBooleanHistogram("ChromiumAndroidLinker.RelroProvidedSuccessfully", this.mLocalLibInfo.mRelroFd != -1);
    }

    private void loadLibraryImplLocked(String library, int relroMode) {
        if (!"monochrome".equals(library)) {
            Log.i(TAG, "loadLibraryImplLocked: %s, relroMode=%d", library, Integer.valueOf(relroMode));
        }
        String backgroundStateBeforeLoad = readBackgroundStateFromCgroups();
        TimeUtils.UptimeMillisTimer timer = new TimeUtils.UptimeMillisTimer();
        String libFilePath = System.mapLibraryName(library);
        boolean performedModernLoad = true;
        if (relroMode == 0) {
            performedModernLoad = false;
            this.mState = 3;
        } else if (relroMode == 1) {
            loadAndProduceSharedRelro(libFilePath);
            this.mState = 2;
        } else {
            loadWithoutProducingRelro(libFilePath);
            this.mState = 3;
        }
        String backgroundStateAfterLoad = readBackgroundStateFromCgroups();
        if (!backgroundStateBeforeLoad.equals(backgroundStateAfterLoad)) {
            if (backgroundStateBeforeLoad.equals(SUFFIX_UNKNOWN) || backgroundStateAfterLoad.equals(SUFFIX_UNKNOWN)) {
                backgroundStateBeforeLoad = SUFFIX_UNKNOWN;
            } else {
                backgroundStateBeforeLoad = "Mixed";
            }
        }
        if (performedModernLoad) {
            recordDetailedLoadTimeSince(timer, relroMode == 1 ? "Produce" : "Consume", backgroundStateBeforeLoad);
        }
        TimeUtils.UptimeMillisTimer timer2 = new TimeUtils.UptimeMillisTimer();
        try {
            System.loadLibrary(library);
        } catch (UnsatisfiedLinkError e) {
            resetAndThrow("Failed at System.loadLibrary()");
        }
        recordDetailedLoadTimeSince(timer2, performedModernLoad ? "Second" : "NoSharing", backgroundStateBeforeLoad);
    }

    private void atomicReplaceRelroLocked(boolean relroAvailableImmediately) {
        if (this.mRemoteLibInfo.mRelroFd == -1 || this.mLocalLibInfo == null) {
            return;
        }
        getLinkerJni().useRelros(this.mLocalLibInfo.mLoadAddress, this.mRemoteLibInfo);
        RecordHistogram.recordBooleanHistogram("ChromiumAndroidLinker.RelroAvailableImmediately", relroAvailableImmediately);
        int status = getLinkerJni().getRelroSharingResult();
        RecordHistogram.recordEnumeratedHistogram("ChromiumAndroidLinker.RelroSharingStatus2", status, 9);
    }

    void loadLinkerJniLibraryLocked() {
        LibraryLoader.setEnvForNative();
        System.loadLibrary(LINKER_JNI_LIBRARY);
    }

    private void ensureInitializedImplicitlyAsLastResort() {
        ensureInitialized(true, 2, 0L);
    }

    private static String extractBlkioCgroupFromLine(String line) {
        int blkioStartsAt = line.indexOf(":blkio:");
        return blkioStartsAt == -1 ? ProxyInfo.LOCAL_EXCL_LIST : line.substring(blkioStartsAt + 7);
    }

    private String readBackgroundStateFromCgroups() {
        String groupName = null;
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(SELF_CGROUP_FILE_NAME)));
            do {
                try {
                    String line = reader.readLine();
                    if (line == null) {
                        break;
                    }
                    groupName = extractBlkioCgroupFromLine(line);
                } finally {
                }
            } while (groupName.equals(ProxyInfo.LOCAL_EXCL_LIST));
            if (groupName != null) {
                if (!groupName.equals(ProxyInfo.LOCAL_EXCL_LIST)) {
                    reader.close();
                    if (groupName.equals("/")) {
                        return "Foreground";
                    }
                    if (groupName.equals("/background")) {
                        return "Background";
                    }
                    Log.e(TAG, "blkio cgroup with unexpected name: '%s'", groupName);
                    return SUFFIX_UNKNOWN;
                }
            }
            reader.close();
            return SUFFIX_UNKNOWN;
        } catch (IOException e) {
            Log.e(TAG, "IOException while reading %s", SELF_CGROUP_FILE_NAME);
            return SUFFIX_UNKNOWN;
        }
    }

    private void recordDetailedLoadTimeSince(TimeUtils.UptimeMillisTimer timer, String suffix, String backgroundStateSuffix) {
        long durationMs = timer.getElapsedMillis();
        RecordHistogram.recordTimesHistogram(DETAILED_LOAD_TIME_HISTOGRAM_PREFIX + suffix, durationMs);
        RecordHistogram.recordTimesHistogram(DETAILED_LOAD_TIME_HISTOGRAM_PREFIX_BLKIO_CGROUP + suffix + "." + backgroundStateSuffix, durationMs);
    }

    private void resetAndThrow(String message) {
        this.mState = 1;
        Log.e(TAG, message);
        throw new UnsatisfiedLinkError(message);
    }

    public static void reportDlopenExtTime(long millis) {
        RecordHistogram.recordTimesHistogram("ChromiumAndroidLinker.ModernLinkerDlopenExtTime", millis);
    }

    public static void reportIteratePhdrTime(long millis) {
        RecordHistogram.recordTimesHistogram("ChromiumAndroidLinker.ModernLinkerIteratePhdrTime", millis);
    }

    static class LibInfo implements Parcelable {
        public static final Parcelable.Creator<LibInfo> CREATOR = new Parcelable.Creator<LibInfo>() { // from class: android.net.connectivity.org.chromium.base.library_loader.Linker.LibInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LibInfo createFromParcel(Parcel in) {
                return new LibInfo(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LibInfo[] newArray(int size) {
                return new LibInfo[size];
            }
        };
        private static final String EXTRA_LINKER_LIB_INFO = "libinfo";
        public String mLibFilePath;
        public long mLoadAddress;
        public long mLoadSize;
        public int mRelroFd;
        public long mRelroSize;
        public long mRelroStart;

        LibInfo() {
            this.mRelroFd = -1;
        }

        LibInfo(Parcel in) {
            this.mRelroFd = -1;
            this.mLibFilePath = in.readString();
            this.mLoadAddress = in.readLong();
            this.mLoadSize = in.readLong();
            this.mRelroStart = in.readLong();
            this.mRelroSize = in.readLong();
            boolean hasRelroFd = in.readInt() != 0;
            if (hasRelroFd) {
                ParcelFileDescriptor fd = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(in);
                if (fd != null) {
                    this.mRelroFd = fd.detachFd();
                    return;
                }
                return;
            }
            this.mRelroFd = -1;
        }

        public void close() {
            int i = this.mRelroFd;
            if (i >= 0) {
                StreamUtil.closeQuietly(ParcelFileDescriptor.adoptFd(i));
                this.mRelroFd = -1;
            }
        }

        public static LibInfo fromBundle(Bundle bundle) {
            bundle.setClassLoader(Linker.class.getClassLoader());
            return (LibInfo) bundle.getParcelable(EXTRA_LINKER_LIB_INFO);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(EXTRA_LINKER_LIB_INFO, this);
            return bundle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            out.writeString(this.mLibFilePath);
            out.writeLong(this.mLoadAddress);
            out.writeLong(this.mLoadSize);
            out.writeLong(this.mRelroStart);
            out.writeLong(this.mRelroSize);
            out.writeInt(this.mRelroFd >= 0 ? 1 : 0);
            int i = this.mRelroFd;
            if (i >= 0) {
                try {
                    ParcelFileDescriptor fd = ParcelFileDescriptor.fromFd(i);
                    fd.writeToParcel(out, 0);
                    fd.close();
                } catch (IOException e) {
                    Log.e(Linker.TAG, "Can't write LibInfo file descriptor to parcel", (Throwable) e);
                }
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }
    }

    static void setLinkerNativesForTesting(Natives instance) {
        sNativesInstance = instance;
        sLinkerForAssert = null;
    }

    static Natives getLinkerJni() {
        Natives natives = sNativesInstance;
        return natives != null ? natives : new LinkerJni();
    }
}
