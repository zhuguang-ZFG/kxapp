package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.FileUtils;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class FileUtilsJni implements FileUtils.Natives {
    public static final JniStaticTestMocker<FileUtils.Natives> TEST_HOOKS = new JniStaticTestMocker<FileUtils.Natives>() { // from class: android.net.connectivity.org.chromium.base.FileUtilsJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(FileUtils.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static FileUtils.Natives testInstance;

    @Override // android.net.connectivity.org.chromium.base.FileUtils.Natives
    public String getAbsoluteFilePath(String filePath) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FileUtils_getAbsoluteFilePath(filePath);
    }

    public static FileUtils.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new FileUtilsJni();
    }
}
