package android.net.connectivity.org.chromium.base.memory;

import android.net.connectivity.org.chromium.base.Log;
import android.os.Debug;
import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public final class JavaHeapDumpGenerator {
    private static final String TAG = "JavaHprofGenerator";

    private JavaHeapDumpGenerator() {
    }

    public static boolean generateHprof(String filePath) {
        try {
            Debug.dumpHprofData(filePath);
            return true;
        } catch (IOException e) {
            Log.i(TAG, "Error writing to file " + filePath + ". Error: " + e.getMessage());
            return false;
        }
    }
}
