package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.ImportantFileWriterAndroid;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class ImportantFileWriterAndroidJni implements ImportantFileWriterAndroid.Natives {
    public static final JniStaticTestMocker<ImportantFileWriterAndroid.Natives> TEST_HOOKS = new JniStaticTestMocker<ImportantFileWriterAndroid.Natives>() { // from class: android.net.connectivity.org.chromium.base.ImportantFileWriterAndroidJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(ImportantFileWriterAndroid.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static ImportantFileWriterAndroid.Natives testInstance;

    ImportantFileWriterAndroidJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.ImportantFileWriterAndroid.Natives
    public boolean writeFileAtomically(String fileName, byte[] data) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_ImportantFileWriterAndroid_writeFileAtomically(fileName, data);
    }

    public static ImportantFileWriterAndroid.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new ImportantFileWriterAndroidJni();
    }
}
