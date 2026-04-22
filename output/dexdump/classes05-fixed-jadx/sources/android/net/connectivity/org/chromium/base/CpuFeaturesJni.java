package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.CpuFeatures;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class CpuFeaturesJni implements CpuFeatures.Natives {
    public static final JniStaticTestMocker<CpuFeatures.Natives> TEST_HOOKS = new JniStaticTestMocker<CpuFeatures.Natives>() { // from class: android.net.connectivity.org.chromium.base.CpuFeaturesJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(CpuFeatures.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static CpuFeatures.Natives testInstance;

    CpuFeaturesJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.CpuFeatures.Natives
    public int getCoreCount() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_CpuFeatures_getCoreCount();
    }

    @Override // android.net.connectivity.org.chromium.base.CpuFeatures.Natives
    public long getCpuFeatures() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_CpuFeatures_getCpuFeatures();
    }

    public static CpuFeatures.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new CpuFeaturesJni();
    }
}
