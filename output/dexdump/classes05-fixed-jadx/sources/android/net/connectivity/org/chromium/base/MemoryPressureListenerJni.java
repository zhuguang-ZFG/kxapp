package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.MemoryPressureListener;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class MemoryPressureListenerJni implements MemoryPressureListener.Natives {
    public static final JniStaticTestMocker<MemoryPressureListener.Natives> TEST_HOOKS = new JniStaticTestMocker<MemoryPressureListener.Natives>() { // from class: android.net.connectivity.org.chromium.base.MemoryPressureListenerJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(MemoryPressureListener.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static MemoryPressureListener.Natives testInstance;

    MemoryPressureListenerJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.MemoryPressureListener.Natives
    public void onMemoryPressure(int pressure) {
        GEN_JNI.android_net_connectivity_org_chromium_base_MemoryPressureListener_onMemoryPressure(pressure);
    }

    public static MemoryPressureListener.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new MemoryPressureListenerJni();
    }
}
