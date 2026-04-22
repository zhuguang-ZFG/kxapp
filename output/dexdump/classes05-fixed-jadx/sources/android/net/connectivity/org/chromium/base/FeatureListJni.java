package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.FeatureList;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class FeatureListJni implements FeatureList.Natives {
    public static final JniStaticTestMocker<FeatureList.Natives> TEST_HOOKS = new JniStaticTestMocker<FeatureList.Natives>() { // from class: android.net.connectivity.org.chromium.base.FeatureListJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(FeatureList.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static FeatureList.Natives testInstance;

    @Override // android.net.connectivity.org.chromium.base.FeatureList.Natives
    public boolean isInitialized() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FeatureList_isInitialized();
    }

    public static FeatureList.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new FeatureListJni();
    }
}
