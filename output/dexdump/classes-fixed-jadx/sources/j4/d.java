package j4;

import java.net.InetAddress;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InetAddress f3524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h4.a f3525e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f3521a.equals(dVar.f3521a)) {
            return this.f3522b.equals(dVar.f3522b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3522b.hashCode() + (this.f3521a.hashCode() * 31);
    }

    public final String toString() {
        return "SsdpService{serialNumber='" + this.f3521a + "', serviceType='" + this.f3522b + "', location='" + this.f3523c + "', remoteIp=" + this.f3524d + '}';
    }

    public d(h4.a aVar) {
        HashMap map = new HashMap(aVar.f3373a);
        this.f3521a = (String) map.get("USN");
        this.f3522b = (String) map.get("ST");
        String str = (String) map.get("LOCATION");
        this.f3523c = str;
        if (str == null) {
            this.f3523c = (String) map.get("AL");
        }
        this.f3524d = aVar.f3375c;
        this.f3525e = aVar;
    }
}
