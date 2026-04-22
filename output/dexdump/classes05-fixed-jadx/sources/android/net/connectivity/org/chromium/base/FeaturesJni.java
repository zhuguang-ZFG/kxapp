package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.Features;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class FeaturesJni implements Features.Natives {
    public static final JniStaticTestMocker<Features.Natives> TEST_HOOKS = new JniStaticTestMocker<Features.Natives>() { // from class: android.net.connectivity.org.chromium.base.FeaturesJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(Features.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static Features.Natives testInstance;

    FeaturesJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.Features.Natives
    public boolean isEnabled(long featurePointer) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_Features_isEnabled(featurePointer);
    }

    @Override // android.net.connectivity.org.chromium.base.Features.Natives
    public boolean getFieldTrialParamByFeatureAsBoolean(long featurePointer, String paramName, boolean defaultValue) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_Features_getFieldTrialParamByFeatureAsBoolean(featurePointer, paramName, defaultValue);
    }

    public static Features.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new FeaturesJni();
    }
}
