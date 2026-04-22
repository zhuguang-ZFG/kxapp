package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.PathService;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class PathServiceJni implements PathService.Natives {
    public static final JniStaticTestMocker<PathService.Natives> TEST_HOOKS = new JniStaticTestMocker<PathService.Natives>() { // from class: android.net.connectivity.org.chromium.base.PathServiceJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(PathService.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static PathService.Natives testInstance;

    PathServiceJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.PathService.Natives
    public void override(int what, String path) {
        GEN_JNI.android_net_connectivity_org_chromium_base_PathService_override(what, path);
    }

    public static PathService.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new PathServiceJni();
    }
}
