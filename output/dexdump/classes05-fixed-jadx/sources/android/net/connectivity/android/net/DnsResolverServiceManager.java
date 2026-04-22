package android.net.connectivity.android.net;

import android.os.IBinder;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class DnsResolverServiceManager {
    public static final String DNS_RESOLVER_SERVICE = "dnsresolver";
    private final IBinder mResolver;

    public DnsResolverServiceManager(IBinder resolver) {
        this.mResolver = resolver;
    }

    public IBinder getService() {
        return this.mResolver;
    }
}
