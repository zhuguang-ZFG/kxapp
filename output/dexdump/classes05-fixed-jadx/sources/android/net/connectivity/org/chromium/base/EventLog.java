package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base::android")
public class EventLog {
    public static void writeEvent(int tag, int value) {
        android.util.EventLog.writeEvent(tag, value);
    }
}
