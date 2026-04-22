package w0;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f5666a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f5667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f5668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f5669e;

    public o() {
        n();
    }

    public final int a(s3 s3Var) {
        double d5 = s3Var.f5730a;
        int i5 = d5 < this.f5666a ? 1 : 0;
        int i6 = d5 > this.f5668d ? 1 : 0;
        double d6 = s3Var.f5731c;
        return ((d6 < this.f5667c ? 1 : 0) << 2) | (i6 << 1) | i5 | ((d6 > this.f5669e ? 1 : 0) << 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(s3 s3Var, s3 s3Var2) {
        int iA = a(s3Var);
        int iA2 = a(s3Var2);
        if ((iA & iA2) != 0) {
            return 0;
        }
        if ((iA | iA2) == 0) {
            return 4;
        }
        int i5 = (iA != 0 ? 1 : 0) | (iA2 != 0 ? 2 : 0);
        do {
            double d5 = s3Var2.f5730a;
            double d6 = s3Var.f5730a;
            double d7 = d5 - d6;
            double d8 = s3Var2.f5731c;
            double d9 = s3Var.f5731c;
            double d10 = d8 - d9;
            if (d7 > d10) {
                if ((iA & 3) != 0) {
                    double d11 = (iA & 1) != 0 ? this.f5666a : this.f5668d;
                    s3Var.f5731c = (((d11 - d6) * d10) / d7) + d9;
                    s3Var.f5730a = d11;
                    iA = a(s3Var);
                } else if ((iA2 & 3) != 0) {
                    double d12 = (iA2 & 1) != 0 ? this.f5666a : this.f5668d;
                    s3Var2.f5731c = (((d12 - d5) * d10) / d7) + d8;
                    s3Var2.f5730a = d12;
                    iA2 = a(s3Var2);
                } else if (iA != 0) {
                    double d13 = (iA & 4) != 0 ? this.f5667c : this.f5669e;
                    s3Var.f5730a = (((d13 - d9) * d7) / d10) + d6;
                    s3Var.f5731c = d13;
                    iA = a(s3Var);
                } else {
                    double d14 = (iA2 & 4) != 0 ? this.f5667c : this.f5669e;
                    s3Var2.f5730a = (((d14 - d8) * d7) / d10) + d5;
                    s3Var2.f5731c = d14;
                    iA2 = a(s3Var2);
                }
            } else if ((iA & 12) != 0) {
                if ((iA & 4) != 0) {
                }
                s3Var.f5730a = (((d13 - d9) * d7) / d10) + d6;
                s3Var.f5731c = d13;
                iA = a(s3Var);
            } else if ((iA2 & 12) != 0) {
                if ((iA2 & 4) != 0) {
                }
                s3Var2.f5730a = (((d14 - d8) * d7) / d10) + d5;
                s3Var2.f5731c = d14;
                iA2 = a(s3Var2);
            } else if (iA != 0) {
                if ((iA & 1) != 0) {
                }
                s3Var.f5731c = (((d11 - d6) * d10) / d7) + d9;
                s3Var.f5730a = d11;
                iA = a(s3Var);
            } else {
                if ((iA2 & 1) != 0) {
                }
                s3Var2.f5731c = (((d12 - d5) * d10) / d7) + d8;
                s3Var2.f5730a = d12;
                iA2 = a(s3Var2);
            }
            if ((iA & iA2) != 0) {
                return 0;
            }
        } while ((iA | iA2) != 0);
        return i5;
    }

    public final boolean c(o oVar) {
        return oVar.f5666a >= this.f5666a && oVar.f5668d <= this.f5668d && oVar.f5667c >= this.f5667c && oVar.f5669e <= this.f5669e;
    }

    public final void e(double d5, double d6) {
        if (g()) {
            return;
        }
        double d7 = this.f5666a - d5;
        this.f5666a = d7;
        double d8 = this.f5668d + d5;
        this.f5668d = d8;
        double d9 = this.f5667c - d6;
        this.f5667c = d9;
        double d10 = this.f5669e + d6;
        this.f5669e = d10;
        if (d7 > d8 || d9 > d10) {
            n();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (g() && oVar.g()) {
            return true;
        }
        return this.f5666a == oVar.f5666a && this.f5667c == oVar.f5667c && this.f5668d == oVar.f5668d && this.f5669e == oVar.f5669e;
    }

    public final boolean f(o oVar) {
        boolean z5 = false;
        if (g() || oVar.g()) {
            n();
            return false;
        }
        double d5 = oVar.f5666a;
        if (d5 > this.f5666a) {
            this.f5666a = d5;
        }
        double d6 = oVar.f5668d;
        if (d6 < this.f5668d) {
            this.f5668d = d6;
        }
        double d7 = oVar.f5667c;
        if (d7 > this.f5667c) {
            this.f5667c = d7;
        }
        double d8 = oVar.f5669e;
        if (d8 < this.f5669e) {
            this.f5669e = d8;
        }
        if (this.f5666a <= this.f5668d && this.f5667c <= this.f5669e) {
            z5 = true;
        }
        if (!z5) {
            n();
        }
        return z5;
    }

    public final boolean h(o oVar) {
        double d5 = this.f5666a;
        double d6 = oVar.f5666a;
        if (d5 <= d6) {
            if (this.f5668d < d6) {
                return false;
            }
        } else if (oVar.f5668d < d5) {
            return false;
        }
        double d7 = this.f5667c;
        double d8 = oVar.f5667c;
        return d7 <= d8 ? this.f5669e >= d8 : oVar.f5669e >= d7;
    }

    public final int hashCode() {
        return g() ? c.a.K(Double.NaN) : c.a.M(c.a.M(c.a.M(c.a.K(this.f5666a), this.f5668d), this.f5667c), this.f5669e);
    }

    public final void i(double d5, double d6) {
        if (g()) {
            this.f5666a = d5;
            this.f5667c = d6;
            this.f5668d = d5;
        } else {
            if (this.f5666a > d5) {
                this.f5666a = d5;
            } else if (this.f5668d < d5) {
                this.f5668d = d5;
            }
            if (this.f5667c > d6) {
                this.f5667c = d6;
                return;
            } else if (this.f5669e >= d6) {
                return;
            }
        }
        this.f5669e = d6;
    }

    public final void j(o oVar) {
        if (oVar.g()) {
            return;
        }
        i(oVar.f5666a, oVar.f5667c);
        i(oVar.f5668d, oVar.f5669e);
    }

    public final void k() {
        if (g()) {
            return;
        }
        double dMin = Math.min(this.f5666a, this.f5668d);
        double dMax = Math.max(this.f5666a, this.f5668d);
        this.f5666a = dMin;
        this.f5668d = dMax;
        double dMin2 = Math.min(this.f5667c, this.f5669e);
        double dMax2 = Math.max(this.f5667c, this.f5669e);
        this.f5667c = dMin2;
        this.f5669e = dMax2;
    }

    public final void l(double d5, double d6, double d7, double d8) {
        this.f5666a = d5;
        this.f5667c = d6;
        this.f5668d = d7;
        this.f5669e = d8;
        k();
    }

    public final void m(o oVar) {
        l(oVar.f5666a, oVar.f5667c, oVar.f5668d, oVar.f5669e);
    }

    public final void n() {
        this.f5666a = Double.NaN;
        this.f5667c = Double.NaN;
        this.f5668d = Double.NaN;
        this.f5669e = Double.NaN;
    }

    public final boolean d(s3 s3Var) {
        double d5 = s3Var.f5730a;
        double d6 = s3Var.f5731c;
        return d5 >= this.f5666a && d5 <= this.f5668d && d6 >= this.f5667c && d6 <= this.f5669e;
    }

    public final boolean g() {
        return Double.isNaN(this.f5666a) || Double.isNaN(this.f5667c) || Double.isNaN(this.f5668d) || Double.isNaN(this.f5669e);
    }
}
