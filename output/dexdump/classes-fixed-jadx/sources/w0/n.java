package w0;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f5644a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f5645c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (a() && nVar.a()) {
            return true;
        }
        return this.f5644a == nVar.f5644a && this.f5645c == nVar.f5645c;
    }

    public final int hashCode() {
        return a() ? c.a.K(Double.NaN) : c.a.M(c.a.K(this.f5644a), this.f5645c);
    }

    public final boolean a() {
        return Double.isNaN(this.f5644a) || Double.isNaN(this.f5645c);
    }

    public final void b(double d5, double d6) {
        this.f5644a = d5;
        this.f5645c = d6;
        if (Double.isNaN(d5)) {
            return;
        }
        double d7 = this.f5644a;
        double d8 = this.f5645c;
        if (d7 > d8) {
            this.f5644a = d8;
            this.f5645c = d7;
        }
        if (Double.isNaN(this.f5645c)) {
            this.f5644a = Double.NaN;
            this.f5645c = Double.NaN;
        }
    }
}
