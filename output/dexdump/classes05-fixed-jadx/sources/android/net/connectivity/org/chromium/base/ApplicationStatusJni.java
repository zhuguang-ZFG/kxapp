package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.ApplicationStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class ApplicationStatusJni implements ApplicationStatus.Natives {
    public static final JniStaticTestMocker<ApplicationStatus.Natives> TEST_HOOKS = new JniStaticTestMocker<ApplicationStatus.Natives>() { // from class: android.net.connectivity.org.chromium.base.ApplicationStatusJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(ApplicationStatus.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static ApplicationStatus.Natives testInstance;

    ApplicationStatusJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.ApplicationStatus.Natives
    public void onApplicationStateChange(int newState) {
        GEN_JNI.android_net_connectivity_org_chromium_base_ApplicationStatus_onApplicationStateChange(newState);
    }

    public static ApplicationStatus.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new ApplicationStatusJni();
    }
}
