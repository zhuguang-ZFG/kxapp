package android.net.connectivity.org.chromium.base.library_loader;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.library_loader.LibraryLoader;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class LibraryLoaderJni implements LibraryLoader.Natives {
    public static final JniStaticTestMocker<LibraryLoader.Natives> TEST_HOOKS = new JniStaticTestMocker<LibraryLoader.Natives>() { // from class: android.net.connectivity.org.chromium.base.library_loader.LibraryLoaderJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(LibraryLoader.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static LibraryLoader.Natives testInstance;

    LibraryLoaderJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.LibraryLoader.Natives
    public boolean libraryLoaded(int processType) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_library_1loader_LibraryLoader_libraryLoaded(processType);
    }

    public static LibraryLoader.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new LibraryLoaderJni();
    }
}
