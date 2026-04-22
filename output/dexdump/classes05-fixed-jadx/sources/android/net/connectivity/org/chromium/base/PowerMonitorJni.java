package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.PowerMonitor;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class PowerMonitorJni implements PowerMonitor.Natives {
    public static final JniStaticTestMocker<PowerMonitor.Natives> TEST_HOOKS = new JniStaticTestMocker<PowerMonitor.Natives>() { // from class: android.net.connectivity.org.chromium.base.PowerMonitorJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(PowerMonitor.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static PowerMonitor.Natives testInstance;

    PowerMonitorJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.PowerMonitor.Natives
    public void onBatteryChargingChanged() {
        GEN_JNI.android_net_connectivity_org_chromium_base_PowerMonitor_onBatteryChargingChanged();
    }

    @Override // android.net.connectivity.org.chromium.base.PowerMonitor.Natives
    public void onThermalStatusChanged(int thermalStatus) {
        GEN_JNI.android_net_connectivity_org_chromium_base_PowerMonitor_onThermalStatusChanged(thermalStatus);
    }

    public static PowerMonitor.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new PowerMonitorJni();
    }
}
