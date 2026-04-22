package android.net.connectivity.org.chromium.base.metrics;

import android.net.connectivity.org.chromium.base.Callback;
import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class NativeUmaRecorderJni implements NativeUmaRecorder.Natives {
    public static final JniStaticTestMocker<NativeUmaRecorder.Natives> TEST_HOOKS = new JniStaticTestMocker<NativeUmaRecorder.Natives>() { // from class: android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorderJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(NativeUmaRecorder.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static NativeUmaRecorder.Natives testInstance;

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long recordBooleanHistogram(String name, long nativeHint, boolean sample) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordBooleanHistogram(name, nativeHint, sample);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long recordExponentialHistogram(String name, long nativeHint, int sample, int min, int max, int numBuckets) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordExponentialHistogram(name, nativeHint, sample, min, max, numBuckets);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long recordLinearHistogram(String name, long nativeHint, int sample, int min, int max, int numBuckets) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordLinearHistogram(name, nativeHint, sample, min, max, numBuckets);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long recordSparseHistogram(String name, long nativeHint, int sample) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordSparseHistogram(name, nativeHint, sample);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public void recordUserAction(String name, long millisSinceEvent) {
        GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordUserAction(name, millisSinceEvent);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public int getHistogramValueCountForTesting(String name, int sample, long snapshotPtr) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramValueCountForTesting(name, sample, snapshotPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public int getHistogramTotalCountForTesting(String name, long snapshotPtr) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramTotalCountForTesting(name, snapshotPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long[] getHistogramSamplesForTesting(String name) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramSamplesForTesting(name);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long createHistogramSnapshotForTesting() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_createHistogramSnapshotForTesting();
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public void destroyHistogramSnapshotForTesting(long snapshotPtr) {
        GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_destroyHistogramSnapshotForTesting(snapshotPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long addActionCallbackForTesting(Callback<String> callback) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_addActionCallbackForTesting(callback);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public void removeActionCallbackForTesting(long callbackId) {
        GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_removeActionCallbackForTesting(callbackId);
    }

    public static NativeUmaRecorder.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new NativeUmaRecorderJni();
    }
}
