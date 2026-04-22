package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.BaseFeatureList;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class BaseFeatureListJni implements BaseFeatureList.Natives {
    public static final JniStaticTestMocker<BaseFeatureList.Natives> TEST_HOOKS = new JniStaticTestMocker<BaseFeatureList.Natives>() { // from class: android.net.connectivity.org.chromium.base.BaseFeatureListJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(BaseFeatureList.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static BaseFeatureList.Natives testInstance;

    BaseFeatureListJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.BaseFeatureList.Natives
    public boolean isEnabled(String featureName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_BaseFeatureList_isEnabled(featureName);
    }

    public static BaseFeatureList.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new BaseFeatureListJni();
    }
}
