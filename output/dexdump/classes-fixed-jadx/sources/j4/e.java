package j4;

import java.net.InetAddress;
import java.util.HashMap;
import java.util.Objects;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InetAddress f3530e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return Objects.equals(this.f3526a, eVar.f3526a) && Objects.equals(this.f3527b, eVar.f3527b) && this.f3529d == eVar.f3529d;
    }

    public final int hashCode() {
        String str = this.f3526a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f3527b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        int i5 = this.f3529d;
        return iHashCode2 + (i5 != 0 ? f.d(i5) : 0);
    }

    public final String toString() {
        return "SsdpServiceAnnouncement{serialNumber='" + this.f3526a + "', serviceType='" + this.f3527b + "', location='" + this.f3528c + "', status=" + androidx.activity.b.u(this.f3529d) + ", remoteIp=" + this.f3530e + '}';
    }

    public e(h4.a aVar) {
        int i5;
        HashMap map = new HashMap(aVar.f3373a);
        this.f3526a = (String) map.get("USN");
        this.f3527b = (String) map.get("NT");
        String str = (String) map.get("NTS");
        if ("ssdp:alive".equals(str)) {
            i5 = 1;
        } else if ("ssdp:byebye".equals(str)) {
            i5 = 2;
        } else if ("ssdp:update".equals(str)) {
            i5 = 3;
        } else {
            i5 = 0;
        }
        this.f3529d = i5;
        String str2 = (String) map.get("LOCATION");
        this.f3528c = str2;
        if (str2 == null) {
            this.f3528c = (String) map.get("AL");
        }
        this.f3530e = aVar.f3375c;
    }
}
