package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.SysUtils;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class SysUtilsJni implements SysUtils.Natives {
    public static final JniStaticTestMocker<SysUtils.Natives> TEST_HOOKS = new JniStaticTestMocker<SysUtils.Natives>() { // from class: android.net.connectivity.org.chromium.base.SysUtilsJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(SysUtils.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static SysUtils.Natives testInstance;

    SysUtilsJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.SysUtils.Natives
    public void logPageFaultCountToTracing() {
        GEN_JNI.android_net_connectivity_org_chromium_base_SysUtils_logPageFaultCountToTracing();
    }

    public static SysUtils.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new SysUtilsJni();
    }
}
