package android.net.connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.IBinder;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class TiramisuConnectivityInternalApiUtil {
    public static IBinder getCompanionDeviceManagerProxyService(Context ctx) {
        ConnectivityManager cm = (ConnectivityManager) ctx.getSystemService(ConnectivityManager.class);
        return cm.getCompanionDeviceManagerProxyService();
    }
}
