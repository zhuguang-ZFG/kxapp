package w0;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class s3 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f5730a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f5731c;

    public s3() {
    }

    public s3(double d5, double d6) {
        this.f5730a = d5;
        this.f5731c = d6;
    }

    public static double i(s3 s3Var, s3 s3Var2) {
        double d5 = s3Var.f5730a - s3Var2.f5730a;
        double d6 = s3Var.f5731c - s3Var2.f5731c;
        return (d6 * d6) + (d5 * d5);
    }

    public final double b(s3 s3Var) {
        return Math.abs(this.f5731c * s3Var.f5731c) + Math.abs(this.f5730a * s3Var.f5730a);
    }

    public final int c() {
        double d5 = this.f5730a;
        if (d5 > 0.0d) {
            return this.f5731c >= 0.0d ? 1 : 4;
        }
        if (this.f5731c > 0.0d) {
            return 2;
        }
        return d5 == 0.0d ? 4 : 3;
    }

    public final int d(s3 s3Var) {
        double d5 = this.f5731c;
        double d6 = s3Var.f5731c;
        if (d5 < d6) {
            return -1;
        }
        if (d5 <= d6) {
            double d7 = this.f5730a;
            double d8 = s3Var.f5730a;
            if (d7 < d8) {
                return -1;
            }
            if (d7 <= d8) {
                return 0;
            }
        }
        return 1;
    }

    public final double e(s3 s3Var) {
        return (this.f5731c * s3Var.f5731c) + (this.f5730a * s3Var.f5730a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) obj;
        return this.f5730a == s3Var.f5730a && this.f5731c == s3Var.f5731c;
    }

    public final boolean f(s3 s3Var) {
        return this.f5730a == s3Var.f5730a && this.f5731c == s3Var.f5731c;
    }

    public final double g() {
        double d5 = this.f5730a;
        double d6 = this.f5731c;
        return Math.sqrt((d6 * d6) + (d5 * d5));
    }

    public final void h() {
        this.f5730a = Double.NaN;
        this.f5731c = Double.NaN;
    }

    public final int hashCode() {
        return c.a.M(c.a.K(this.f5730a), this.f5731c);
    }

    public final void j(s3 s3Var, s3 s3Var2) {
        this.f5730a = s3Var.f5730a - s3Var2.f5730a;
        this.f5731c = s3Var.f5731c - s3Var2.f5731c;
    }

    public final String toString() {
        return "(" + this.f5730a + " , " + this.f5731c + ")";
    }

    public static final int a(s3 s3Var, s3 s3Var2) {
        int iC = s3Var.c();
        int iC2 = s3Var2.c();
        if (iC2 == iC) {
            double d5 = (s3Var.f5730a * s3Var2.f5731c) - (s3Var.f5731c * s3Var2.f5730a);
            if (d5 < 0.0d) {
                return 1;
            }
            if (d5 > 0.0d) {
                return -1;
            }
            return 0;
        }
        if (iC >= iC2) {
            return 1;
        }
        return -1;
    }
}
