package android.net.connectivity.org.chromium.net.impl;

import android.content.Context;
import android.net.connectivity.org.chromium.net.impl.CronetLogger;
import android.util.Log;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public final class CronetLoggerFactory {
    private static final String CRONET_LOGGER_IMPL_CLASS = "com.google.net.cronet.telemetry.CronetLoggerImpl";
    private static final int SAMPLE_RATE_PER_SECOND = 1;
    private static final String TAG = CronetLoggerFactory.class.getSimpleName();
    private static final CronetLogger sDefaultLogger = new NoOpLogger();
    private static CronetLogger sTestingLogger;

    private CronetLoggerFactory() {
    }

    public static CronetLogger createNoOpLogger() {
        return sDefaultLogger;
    }

    public static CronetLogger createLogger(Context ctx, CronetLogger.CronetSource source) {
        CronetLogger cronetLogger = sTestingLogger;
        if (cronetLogger != null) {
            return cronetLogger;
        }
        if (!CronetManifest.isAppOptedInForTelemetry(ctx, source)) {
            return sDefaultLogger;
        }
        Class<? extends CronetLogger> cronetLoggerImplClass = fetchLoggerImplClass();
        if (cronetLoggerImplClass == null) {
            return sDefaultLogger;
        }
        try {
            return cronetLoggerImplClass.getConstructor(Integer.TYPE).newInstance(1);
        } catch (Exception e) {
            Log.e(TAG, "Exception creating an instance of CronetLoggerImpl", e);
            return sDefaultLogger;
        }
    }

    public static void setLoggerForTesting(CronetLogger testingLogger) {
        sTestingLogger = testingLogger;
    }

    private static Class<? extends CronetLogger> fetchLoggerImplClass() {
        ClassLoader loader = CronetLoggerFactory.class.getClassLoader();
        try {
            return loader.loadClass(CRONET_LOGGER_IMPL_CLASS).asSubclass(CronetLogger.class);
        } catch (Exception e) {
            Log.e(TAG, "Exception fetching LoggerImpl class", e);
            return null;
        }
    }
}
