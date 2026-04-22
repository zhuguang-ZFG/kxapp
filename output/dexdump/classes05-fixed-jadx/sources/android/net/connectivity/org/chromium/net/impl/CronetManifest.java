package android.net.connectivity.org.chromium.net.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.connectivity.com.android.net.module.util.NetworkStackConstants;
import android.net.connectivity.org.chromium.net.impl.CronetLogger;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public final class CronetManifest {
    static final String TELEMETRY_OPT_IN_META_DATA_STR = "org.chromium.net.EnableCronetTelemetry";

    private CronetManifest() {
    }

    public static boolean isAppOptedInForTelemetry(Context ctx, CronetLogger.CronetSource source) {
        try {
            ApplicationInfo info = ctx.getPackageManager().getApplicationInfo(ctx.getPackageName(), NetworkStackConstants.ICMPV6_ECHO_REQUEST_TYPE);
            if (info.metaData == null) {
                return false;
            }
            return info.metaData.getBoolean(TELEMETRY_OPT_IN_META_DATA_STR);
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }
}
