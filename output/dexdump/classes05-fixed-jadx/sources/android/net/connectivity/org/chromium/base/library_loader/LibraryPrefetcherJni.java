package android.net.connectivity.org.chromium.base.library_loader;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.library_loader.LibraryPrefetcher;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class LibraryPrefetcherJni implements LibraryPrefetcher.Natives {
    public static final JniStaticTestMocker<LibraryPrefetcher.Natives> TEST_HOOKS = new JniStaticTestMocker<LibraryPrefetcher.Natives>() { // from class: android.net.connectivity.org.chromium.base.library_loader.LibraryPrefetcherJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(LibraryPrefetcher.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static LibraryPrefetcher.Natives testInstance;

    LibraryPrefetcherJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.LibraryPrefetcher.Natives
    public void forkAndPrefetchNativeLibrary() {
        GEN_JNI.android_net_connectivity_org_chromium_base_library_1loader_LibraryPrefetcher_forkAndPrefetchNativeLibrary();
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.LibraryPrefetcher.Natives
    public int percentageOfResidentNativeLibraryCode() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_library_1loader_LibraryPrefetcher_percentageOfResidentNativeLibraryCode();
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.LibraryPrefetcher.Natives
    public void periodicallyCollectResidency() {
        GEN_JNI.android_net_connectivity_org_chromium_base_library_1loader_LibraryPrefetcher_periodicallyCollectResidency();
    }

    public static LibraryPrefetcher.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new LibraryPrefetcherJni();
    }
}
