package android.net.connectivity.org.chromium.base.metrics;

import android.net.connectivity.org.chromium.base.TimeUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class RecordUserAction {
    public static void record(String action) {
        UmaRecorderHolder.get().recordUserAction(action, TimeUtils.elapsedRealtimeMillis());
    }
}
