package android.net.connectivity.org.chromium.base.memory;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.net.connectivity.org.chromium.base.ContextUtils;
import android.net.connectivity.org.chromium.base.MemoryPressureListener;
import android.net.connectivity.org.chromium.base.ThreadUtils;
import android.net.connectivity.org.chromium.base.supplier.Supplier;
import android.net.connectivity.org.chromium.build.annotations.MainDex;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@MainDex
public class MemoryPressureMonitor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DEFAULT_THROTTLING_INTERVAL_MS = 60000;
    public static final MemoryPressureMonitor INSTANCE = new MemoryPressureMonitor(DEFAULT_THROTTLING_INTERVAL_MS);
    private boolean mIsInsideThrottlingInterval;
    private boolean mPollingEnabled;
    private Integer mThrottledPressure;
    private final int mThrottlingIntervalMs;
    private int mLastReportedPressure = 0;
    private Supplier<Integer> mCurrentPressureSupplier = new Supplier() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPressureMonitor$$ExternalSyntheticLambda0
        @Override // android.net.connectivity.org.chromium.base.supplier.Supplier
        public final Object get() {
            return MemoryPressureMonitor.getCurrentMemoryPressure();
        }
    };
    private MemoryPressureCallback mReportingCallback = new MemoryPressureCallback() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPressureMonitor$$ExternalSyntheticLambda1
        @Override // android.net.connectivity.org.chromium.base.memory.MemoryPressureCallback
        public final void onPressure(int i) {
            MemoryPressureListener.notifyMemoryPressure(i);
        }
    };
    private final Runnable mThrottlingIntervalTask = new Runnable() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPressureMonitor$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.onThrottlingIntervalFinished();
        }
    };

    protected MemoryPressureMonitor(int throttlingIntervalMs) {
        this.mThrottlingIntervalMs = throttlingIntervalMs;
    }

    public void registerComponentCallbacks() {
        ThreadUtils.assertOnUiThread();
        ContextUtils.getApplicationContext().registerComponentCallbacks(new ComponentCallbacks2() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPressureMonitor.1
            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int level) {
                Integer pressure = MemoryPressureMonitor.memoryPressureFromTrimLevel(level);
                if (pressure != null) {
                    MemoryPressureMonitor.this.notifyPressure(pressure.intValue());
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
                MemoryPressureMonitor.this.notifyPressure(2);
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }
        });
    }

    public void enablePolling() {
        ThreadUtils.assertOnUiThread();
        if (this.mPollingEnabled) {
            return;
        }
        this.mPollingEnabled = true;
        if (!this.mIsInsideThrottlingInterval) {
            reportCurrentPressure();
        }
    }

    public void disablePolling() {
        ThreadUtils.assertOnUiThread();
        if (this.mPollingEnabled) {
            this.mPollingEnabled = false;
        }
    }

    public void notifyPressure(int pressure) {
        ThreadUtils.assertOnUiThread();
        if (this.mIsInsideThrottlingInterval) {
            this.mThrottledPressure = Integer.valueOf(pressure);
        } else {
            reportPressure(pressure);
        }
    }

    public int getLastReportedPressure() {
        ThreadUtils.assertOnUiThread();
        return this.mLastReportedPressure;
    }

    private void reportPressure(int pressure) {
        startThrottlingInterval();
        this.mLastReportedPressure = pressure;
        this.mReportingCallback.onPressure(pressure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onThrottlingIntervalFinished() {
        this.mIsInsideThrottlingInterval = false;
        Integer num = this.mThrottledPressure;
        if (num != null && this.mLastReportedPressure != num.intValue()) {
            int throttledPressure = this.mThrottledPressure.intValue();
            this.mThrottledPressure = null;
            reportPressure(throttledPressure);
        } else if (this.mPollingEnabled && this.mLastReportedPressure == 2) {
            reportCurrentPressure();
        }
    }

    private void reportCurrentPressure() {
        Integer pressure = this.mCurrentPressureSupplier.get();
        if (pressure != null) {
            reportPressure(pressure.intValue());
        }
    }

    private void startThrottlingInterval() {
        ThreadUtils.postOnUiThreadDelayed(this.mThrottlingIntervalTask, this.mThrottlingIntervalMs);
        this.mIsInsideThrottlingInterval = true;
    }

    public void setCurrentPressureSupplierForTesting(Supplier<Integer> supplier) {
        this.mCurrentPressureSupplier = supplier;
    }

    public void setReportingCallbackForTesting(MemoryPressureCallback callback) {
        this.mReportingCallback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Integer getCurrentMemoryPressure() {
        try {
            ActivityManager.RunningAppProcessInfo processInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(processInfo);
            return memoryPressureFromTrimLevel(processInfo.lastTrimLevel);
        } catch (Exception e) {
            return null;
        }
    }

    public static Integer memoryPressureFromTrimLevel(int level) {
        if (level >= 80 || level == 15) {
            return 2;
        }
        if (level >= 40) {
            return 1;
        }
        return null;
    }
}
