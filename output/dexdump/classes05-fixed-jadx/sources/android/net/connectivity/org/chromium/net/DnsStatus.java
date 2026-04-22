package android.net.connectivity.org.chromium.net;

import android.net.ProxyInfo;
import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("net::android")
public class DnsStatus {
    private final List<InetAddress> mDnsServers;
    private final boolean mPrivateDnsActive;
    private final String mPrivateDnsServerName;
    private final String mSearchDomains;

    public DnsStatus(List<InetAddress> dnsServers, boolean privateDnsActive, String privateDnsServerName, String searchDomains) {
        this.mDnsServers = dnsServers;
        this.mPrivateDnsActive = privateDnsActive;
        String str = ProxyInfo.LOCAL_EXCL_LIST;
        this.mPrivateDnsServerName = privateDnsServerName != null ? privateDnsServerName : ProxyInfo.LOCAL_EXCL_LIST;
        this.mSearchDomains = searchDomains != null ? searchDomains : str;
    }

    public byte[][] getDnsServers() {
        byte[][] dnsServers = new byte[this.mDnsServers.size()][];
        for (int i = 0; i < this.mDnsServers.size(); i++) {
            dnsServers[i] = this.mDnsServers.get(i).getAddress();
        }
        return dnsServers;
    }

    public boolean getPrivateDnsActive() {
        return this.mPrivateDnsActive;
    }

    public String getPrivateDnsServerName() {
        return this.mPrivateDnsServerName;
    }

    public String getSearchDomains() {
        return this.mSearchDomains;
    }
}
