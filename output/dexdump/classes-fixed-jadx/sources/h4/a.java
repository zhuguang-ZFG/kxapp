package h4;

import java.net.InetAddress;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f3373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetAddress f3375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3377e;

    public a(int i5, HashMap map, byte[] bArr, long j5, InetAddress inetAddress) {
        this.f3377e = i5;
        this.f3373a = map;
        this.f3374b = bArr;
        this.f3376d = j5;
        this.f3375c = inetAddress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f3373a.equals(aVar.f3373a)) {
            return Arrays.equals(this.f3374b, aVar.f3374b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3374b) + (this.f3373a.hashCode() * 31);
    }

    public final String toString() {
        return "SsdpResponse{, headers=" + this.f3373a + ", body=" + Arrays.toString(this.f3374b) + '}';
    }
}
