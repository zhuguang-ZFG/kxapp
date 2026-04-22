package android.net.connectivity.org.chromium.base.metrics;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.metrics.StatisticsRecorderAndroid;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class StatisticsRecorderAndroidJni implements StatisticsRecorderAndroid.Natives {
    public static final JniStaticTestMocker<StatisticsRecorderAndroid.Natives> TEST_HOOKS = new JniStaticTestMocker<StatisticsRecorderAndroid.Natives>() { // from class: android.net.connectivity.org.chromium.base.metrics.StatisticsRecorderAndroidJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(StatisticsRecorderAndroid.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static StatisticsRecorderAndroid.Natives testInstance;

    StatisticsRecorderAndroidJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.StatisticsRecorderAndroid.Natives
    public String toJson(int verbosityLevel) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_StatisticsRecorderAndroid_toJson(verbosityLevel);
    }

    public static StatisticsRecorderAndroid.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new StatisticsRecorderAndroidJni();
    }
}
