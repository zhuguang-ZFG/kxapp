package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.FieldTrialList;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class FieldTrialListJni implements FieldTrialList.Natives {
    public static final JniStaticTestMocker<FieldTrialList.Natives> TEST_HOOKS = new JniStaticTestMocker<FieldTrialList.Natives>() { // from class: android.net.connectivity.org.chromium.base.FieldTrialListJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(FieldTrialList.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static FieldTrialList.Natives testInstance;

    FieldTrialListJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public String findFullName(String trialName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_findFullName(trialName);
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public boolean trialExists(String trialName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_trialExists(trialName);
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public String getVariationParameter(String trialName, String parameterKey) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_getVariationParameter(trialName, parameterKey);
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public void logActiveTrials() {
        GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_logActiveTrials();
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public boolean createFieldTrial(String trialName, String groupName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_createFieldTrial(trialName, groupName);
    }

    public static FieldTrialList.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new FieldTrialListJni();
    }
}
