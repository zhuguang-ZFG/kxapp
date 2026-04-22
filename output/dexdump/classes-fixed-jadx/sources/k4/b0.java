package k4;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f3582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f3583c;

    public b0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f3581a = aVar;
        this.f3582b = proxy;
        this.f3583c = inetSocketAddress;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (b0Var.f3581a.equals(this.f3581a) && b0Var.f3582b.equals(this.f3582b) && b0Var.f3583c.equals(this.f3583c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3583c.hashCode() + ((this.f3582b.hashCode() + ((this.f3581a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f3583c + "}";
    }
}
