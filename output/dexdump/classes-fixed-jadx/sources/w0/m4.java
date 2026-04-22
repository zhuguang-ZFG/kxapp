package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f5640a = 1.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f5641b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f5642c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f5643d = 1.0d;

    public final void a() {
        this.f5640a = 0.0d;
        this.f5641b = 1.0d;
        this.f5642c = 1.0d;
        this.f5643d = 0.0d;
    }

    public final void b(s3 s3Var, s3 s3Var2) {
        double d5 = this.f5640a;
        double d6 = s3Var.f5730a;
        double d7 = this.f5641b;
        double d8 = s3Var.f5731c;
        double d9 = (d7 * d8) + (d5 * d6) + 0.0d;
        double d10 = (this.f5643d * d8) + (this.f5642c * d6) + 0.0d;
        s3Var2.f5730a = d9;
        s3Var2.f5731c = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m4)) {
            return false;
        }
        m4 m4Var = (m4) obj;
        return this.f5640a == m4Var.f5640a && this.f5641b == m4Var.f5641b && this.f5642c == m4Var.f5642c && this.f5643d == m4Var.f5643d;
    }

    public final int hashCode() {
        return c.a.M(c.a.M(c.a.M(c.a.M(c.a.M(c.a.K(this.f5640a), this.f5641b), 0.0d), this.f5642c), this.f5643d), 0.0d);
    }
}
