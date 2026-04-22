package libcore.net.http;

import android.annotation.SystemApi;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public interface Dns extends com.android.okhttp.internalandroidapi.Dns {
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    List<InetAddress> lookup(String str) throws UnknownHostException;
}
