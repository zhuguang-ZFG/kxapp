package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v extends z3 {
    public v() {
        this.f5687a = c.a.F();
    }

    public v(o4 o4Var) {
        this.f5687a = o4Var;
    }

    @Override // w0.z3
    public final double K(double d5, double d6) {
        double d7 = this.f5804g;
        double d8 = this.f5803e;
        double d9 = d7 - d8;
        if (d9 != 0.0d) {
            double d10 = (d5 - d8) / d9;
            return d10 == 1.0d ? this.f : v.a.k(this.f5802d, this.f, d10);
        }
        if (d5 == d7) {
            return d6;
        }
        return Double.NaN;
    }

    @Override // w0.z3
    public final boolean M(double d5) {
        double d6 = this.f5802d - this.f;
        double d7 = this.f5803e - this.f5804g;
        return Math.sqrt((d7 * d7) + (d6 * d6)) <= d5;
    }

    @Override // w0.z3
    public final boolean N(double d5, s3 s3Var) {
        return z(d5, s3Var, false);
    }

    @Override // w0.z3
    public final double P(double d5) {
        return g() * d5;
    }

    public final double X(s3 s3Var) {
        double d5 = this.f;
        double d6 = this.f5802d;
        double d7 = d5 - d6;
        double d8 = this.f5804g;
        double d9 = this.f5803e;
        double d10 = d8 - d9;
        double d11 = (d10 * d10) + (d7 * d7);
        if (d11 == 0.0d) {
            return 0.5d;
        }
        double d12 = s3Var.f5730a - d6;
        double d13 = (((s3Var.f5731c - d9) * d10) + (d12 * d7)) / d11;
        if (d13 < 0.0d) {
            return 0.0d;
        }
        if (d13 > 1.0d) {
            return 1.0d;
        }
        return d13;
    }

    @Override // w0.q
    public final void e(m4 m4Var) {
        c();
        s3 s3Var = new s3();
        s3Var.f5730a = this.f5802d;
        s3Var.f5731c = this.f5803e;
        m4Var.b(s3Var, s3Var);
        this.f5802d = s3Var.f5730a;
        this.f5803e = s3Var.f5731c;
        s3Var.f5730a = this.f;
        s3Var.f5731c = this.f5804g;
        m4Var.b(s3Var, s3Var);
        this.f = s3Var.f5730a;
        this.f5804g = s3Var.f5731c;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != v.class) {
            return false;
        }
        z3 z3Var = (z3) obj;
        if (this.f5687a != z3Var.f5687a || this.f5802d != z3Var.f5802d || this.f != z3Var.f || this.f5803e != z3Var.f5803e || this.f5804g != z3Var.f5804g) {
            return false;
        }
        for (int i5 = 0; i5 < (this.f5687a.f5676c - 2) * 2; i5++) {
            if (!c.a.R(this.f5805h[i5], z3Var.f5805h[i5])) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.q
    public final double g() {
        double d5 = this.f5802d - this.f;
        double d6 = this.f5803e - this.f5804g;
        return Math.sqrt((d6 * d6) + (d5 * d5));
    }

    @Override // w0.z3
    public final int hashCode() {
        return super.hashCode();
    }

    @Override // w0.q
    public final q i() {
        return new v(this.f5687a);
    }

    @Override // w0.q
    public final int m() {
        return 3;
    }

    @Override // w0.q
    public final void r(o oVar) {
        oVar.l(this.f5802d, this.f5803e, this.f, this.f5804g);
        oVar.k();
    }

    @Override // w0.q
    public final String toString() {
        return "Line: [" + this.f5802d + ", " + this.f5803e + ", " + this.f + ", " + this.f5804g + "]";
    }

    @Override // w0.z3
    public final double u(double d5, double d6) {
        return ((this.f5803e - d6) + (this.f5804g - d6)) * ((this.f - d5) - (this.f5802d - d5)) * 0.5d;
    }

    @Override // w0.z3
    public final void v() {
    }

    @Override // w0.z3
    public final boolean z(double d5, s3 s3Var, boolean z5) {
        return R(d5, s3Var, z5) >= 0.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int Q(v vVar, v vVar2, double[] dArr, double[] dArr2, double d5) {
        int i5;
        double dX;
        double dX2;
        double d6;
        s3 s3Var;
        double dR = vVar.R(d5, vVar2.I(), false);
        double dR2 = vVar.R(d5, vVar2.H(), false);
        double dR3 = vVar2.R(d5, vVar.I(), false);
        double dR4 = vVar2.R(d5, vVar.H(), false);
        if (Double.isNaN(dR)) {
            i5 = 0;
        } else {
            if (dArr != null) {
                dArr[0] = dR;
            }
            if (dArr2 != null) {
                dArr2[0] = 0.0d;
            }
            i5 = 1;
        }
        if (!Double.isNaN(dR2)) {
            if (dArr != null) {
                dArr[i5] = dR2;
            }
            if (dArr2 != null) {
                dArr2[i5] = 1.0d;
            }
            i5++;
        }
        if (i5 != 2 && !Double.isNaN(dR3) && ((dR != 0.0d || dR3 != 0.0d) && (dR2 != 0.0d || dR3 != 1.0d))) {
            if (dArr != null) {
                dArr[i5] = 0.0d;
            }
            if (dArr2 != null) {
                dArr2[i5] = dR3;
            }
            i5++;
        }
        if (i5 != 2 && !Double.isNaN(dR4) && ((dR != 1.0d || dR4 != 0.0d) && (dR2 != 1.0d || dR4 != 1.0d))) {
            if (dArr != null) {
                dArr[i5] = 1.0d;
            }
            if (dArr2 != null) {
                dArr2[i5] = dR4;
            }
            i5++;
        }
        if (i5 > 0) {
            if (i5 == 2 && dArr != null) {
                double d7 = dArr[0];
                double d8 = dArr[1];
                if (d7 > d8) {
                    dArr[0] = d8;
                    dArr[1] = d7;
                    if (dArr2 != null) {
                        double d9 = dArr2[0];
                        dArr2[0] = dArr2[1];
                        dArr2[1] = d9;
                    }
                }
            }
            return i5;
        }
        double d10 = vVar.f - vVar.f5802d;
        double d11 = vVar.f5804g - vVar.f5803e;
        double d12 = vVar2.f - vVar2.f5802d;
        double d13 = vVar2.f5804g - vVar2.f5803e;
        double d14 = d12 * d11;
        double d15 = d10 * d13;
        double d16 = d14 - d15;
        if (d16 == 0.0d) {
            dX = Double.NaN;
            dX2 = Double.NaN;
        } else {
            double dAbs = (Math.abs(d15) + Math.abs(d14)) * 8.881784197001252E-16d;
            double d17 = vVar2.f5802d - vVar.f5802d;
            double d18 = vVar2.f5803e - vVar.f5803e;
            double d19 = d12 * d18;
            double d20 = d13 * d17;
            double d21 = d19 - d20;
            double dAbs2 = (Math.abs(d20) + Math.abs(d19)) * 8.881784197001252E-16d;
            dX2 = d21 / d16;
            double dAbs3 = Math.abs(d16);
            double dAbs4 = (Math.abs(d21) * dAbs) + (dAbs2 * dAbs3);
            double d22 = d16 * d16;
            double dAbs5 = (Math.abs(dX2) * 2.220446049250313E-16d) + (dAbs4 / d22);
            if (dX2 >= (-dAbs5) && dX2 <= dAbs5 + 1.0d) {
                double d23 = d10 * d18;
                double d24 = d17 * d11;
                double d25 = d23 - d24;
                dX = d25 / d16;
                double dAbs6 = (Math.abs(dX) * 2.220446049250313E-16d) + (((Math.abs(d25) * dAbs) + (((Math.abs(d24) + Math.abs(d23)) * 8.881784197001252E-16d) * dAbs3)) / d22);
                if (dX >= (-dAbs6) && dX <= dAbs6 + 1.0d) {
                    if (dX2 < 0.0d) {
                        dX2 = 0.0d;
                    } else if (dX2 > 1.0d) {
                        dX2 = 1.0d;
                    }
                    if (dX < 0.0d) {
                        d6 = 0.0d;
                    } else {
                        if (dX > 1.0d) {
                            d6 = 1.0d;
                        }
                        s3 s3VarF = vVar.F(dX2);
                        s3 s3VarF2 = vVar2.F(dX);
                        s3Var = new s3();
                        s3Var.j(s3VarF, s3VarF2);
                        if (s3Var.g() > d5) {
                            double d26 = s3VarF.f5730a + s3VarF2.f5730a;
                            double d27 = s3VarF.f5731c + s3VarF2.f5731c;
                            s3Var.f5730a = d26 * 0.5d;
                            s3Var.f5731c = d27 * 0.5d;
                            dX2 = vVar.X(s3Var);
                            dX = vVar2.X(s3Var);
                            s3 s3VarF3 = vVar.F(dX2);
                            s3 s3VarF4 = vVar2.F(dX);
                            s3VarF3.f5730a -= s3VarF4.f5730a;
                            s3VarF3.f5731c -= s3VarF4.f5731c;
                            if (s3VarF3.g() > d5) {
                            }
                        }
                    }
                    dX = d6;
                    s3 s3VarF5 = vVar.F(dX2);
                    s3 s3VarF22 = vVar2.F(dX);
                    s3Var = new s3();
                    s3Var.j(s3VarF5, s3VarF22);
                    if (s3Var.g() > d5) {
                    }
                }
            }
        }
        if (Double.isNaN(dX2)) {
            return 0;
        }
        if (dArr != null) {
            dArr[0] = dX2;
        }
        if (dArr2 != null) {
            dArr2[0] = dX;
        }
        return 1;
    }

    @Override // w0.z3
    public final v E(double d5, double d6) {
        a4 a4Var = new a4();
        V(d5, d6, a4Var);
        return a4Var.f5403c;
    }

    @Override // w0.z3
    public final void G(double d5, s3 s3Var) {
        double d6;
        double d7 = this.f5802d;
        double d8 = this.f5803e;
        double d9 = this.f;
        double d10 = this.f5804g;
        if (d5 <= 0.5d) {
            s3Var.f5730a = ((d9 - d7) * d5) + d7;
            d6 = ((d10 - d8) * d5) + d8;
        } else {
            double d11 = 1.0d - d5;
            s3Var.f5730a = d9 - ((d9 - d7) * d11);
            d6 = d10 - ((d10 - d8) * d11);
        }
        s3Var.f5731c = d6;
    }

    @Override // w0.z3
    public final int L(boolean z5, double d5, double[] dArr, double[] dArr2) {
        if (z5) {
            double d6 = this.f5804g;
            double d7 = this.f5803e;
            double d8 = d6 - d7;
            if (d8 == 0.0d) {
                return d5 == d6 ? -1 : 0;
            }
            double d9 = (d5 - d7) / d8;
            if (d9 < 0.0d || d9 > 1.0d) {
                return 0;
            }
            if (dArr != null) {
                dArr[0] = v.a.k(this.f5802d, this.f, d9);
            }
            if (dArr2 != null) {
                dArr2[0] = d9;
            }
            return 1;
        }
        double d10 = this.f;
        double d11 = this.f5802d;
        double d12 = d10 - d11;
        if (d12 == 0.0d) {
            return d5 == d10 ? -1 : 0;
        }
        double d13 = (d5 - d11) / d12;
        if (d13 < 0.0d || d13 > 1.0d) {
            return 0;
        }
        if (dArr != null) {
            dArr[0] = v.a.k(this.f5803e, this.f5804g, d13);
        }
        if (dArr2 != null) {
            dArr2[0] = d13;
        }
        return 1;
    }

    public final double R(double d5, s3 s3Var, boolean z5) {
        s3 s3Var2 = new s3();
        s3 s3Var3 = new s3();
        double d6 = this.f5802d;
        double d7 = this.f5803e;
        s3Var3.f5730a = d6;
        s3Var3.f5731c = d7;
        s3Var2.j(s3Var, s3Var3);
        double dG = s3Var2.g();
        if (dG <= Math.max(d5, dG * 3.0d * 2.220446049250313E-16d)) {
            return (z5 && dG == 0.0d) ? Double.NaN : 0.0d;
        }
        s3 s3VarH = H();
        s3Var2.j(s3Var, s3VarH);
        double dG2 = s3Var2.g();
        if (dG2 <= Math.max(d5, 3.0d * dG2 * 2.220446049250313E-16d)) {
            return (z5 && dG2 == 0.0d) ? Double.NaN : 1.0d;
        }
        double d8 = this.f - this.f5802d;
        double d9 = this.f5804g - this.f5803e;
        s3Var2.f5730a = d8;
        s3Var2.f5731c = d9;
        double dG3 = s3Var2.g();
        if (dG3 <= 0.0d) {
            return Double.NaN;
        }
        double d10 = 1.0d / dG3;
        s3Var2.f5730a *= d10;
        s3Var2.f5731c *= d10;
        s3 s3Var4 = new s3();
        s3Var4.j(s3Var, s3Var3);
        double dE = s3Var4.e(s3Var2);
        double dB = s3Var4.b(s3Var2) * 8.0d * 2.220446049250313E-16d;
        double d11 = s3Var2.f5730a;
        s3Var2.f5730a = -s3Var2.f5731c;
        s3Var2.f5731c = d11;
        double dE2 = s3Var4.e(s3Var2);
        double dB2 = s3Var4.b(s3Var2) * 8.0d * 2.220446049250313E-16d;
        double dMax = Math.max(d5, dB);
        if (dE < (-dMax) || dE > dG3 + dMax) {
            return Double.NaN;
        }
        if (Math.abs(dE2) > Math.max(d5, dB2)) {
            return Double.NaN;
        }
        double d12 = dE * d10;
        if (d12 < 0.0d) {
            d12 = 0.0d;
        } else if (d12 > 1.0d) {
            d12 = 1.0d;
        }
        s3 s3Var5 = new s3();
        G(d12, s3Var5);
        if (Math.sqrt(s3.i(s3Var5, s3Var)) > d5) {
            return Double.NaN;
        }
        if (d12 < 0.5d) {
            if (Math.sqrt(s3.i(s3Var5, s3Var3)) <= d5) {
                return 0.0d;
            }
        } else if (Math.sqrt(s3.i(s3Var5, s3VarH)) <= d5) {
            return 1.0d;
        }
        return d12;
    }

    public final boolean S(v vVar) {
        s3 s3Var = new s3();
        s3Var.f5730a = this.f - this.f5802d;
        s3Var.f5731c = this.f5804g - this.f5803e;
        if (!T(vVar, s3Var, false)) {
            return false;
        }
        s3Var.f5730a = -s3Var.f5730a;
        s3Var.f5731c = -s3Var.f5731c;
        return T(vVar, s3Var, true);
    }

    public final boolean T(v vVar, s3 s3Var, boolean z5) {
        double d5 = z5 ? this.f5802d : this.f;
        double d6 = z5 ? this.f5803e : this.f5804g;
        s3 s3Var2 = new s3();
        s3Var2.f5730a = vVar.f - d5;
        s3Var2.f5731c = vVar.f5804g - d6;
        if (s3Var.e(s3Var2) <= s3Var.b(s3Var2) * 6.661338147750939E-16d) {
            return true;
        }
        s3Var2.f5730a = vVar.f5802d - d5;
        s3Var2.f5731c = vVar.f5803e - d6;
        return s3Var.e(s3Var2) <= s3Var.b(s3Var2) * 6.661338147750939E-16d;
    }

    public final void V(double d5, double d6, a4 a4Var) {
        if (a4Var == null) {
            throw new IllegalArgumentException();
        }
        if (a4Var.f5402a == null) {
            a4Var.f5402a = new v();
        }
        v vVar = a4Var.f5402a;
        a4Var.f5403c = vVar;
        vVar.f(this.f5687a);
        s3 s3Var = new s3();
        G(d5, s3Var);
        double d7 = s3Var.f5730a;
        double d8 = s3Var.f5731c;
        vVar.f5802d = d7;
        vVar.f5803e = d8;
        G(d6, s3Var);
        double d9 = s3Var.f5730a;
        double d10 = s3Var.f5731c;
        vVar.f = d9;
        vVar.f5804g = d10;
        int i5 = this.f5687a.f5674a;
        for (int i6 = 1; i6 < i5; i6++) {
            int i7 = this.f5687a.f[i6];
            int i8 = o4.f5673l[i7];
            int i9 = 0;
            while (i9 < i8) {
                int i10 = i9;
                vVar.C(W(d5, i7, i9), 0, i7, i9);
                vVar.C(W(d6, i7, i10), 1, i7, i10);
                i9 = i10 + 1;
            }
        }
    }

    public final double W(double d5, int i5, int i6) {
        if (i5 == 0) {
            s3 s3VarF = F(d5);
            return i6 == 0 ? s3VarF.f5730a : s3VarF.f5731c;
        }
        int i7 = o4.f5671j[i5];
        if (i7 == 0) {
            return d5 < 0.5d ? x(0, i5, i6) : x(1, i5, i6);
        }
        if (i7 == 1) {
            return v.a.k(x(0, i5, i6), x(1, i5, i6), d5);
        }
        if (i7 != 2) {
            throw r.a();
        }
        throw new r("not implemented");
    }

    public final void Y() {
        double d5 = this.f5804g;
        double d6 = this.f5803e;
        if (d5 < d6 || (d5 == d6 && this.f < this.f5802d)) {
            double d7 = this.f5802d;
            this.f5802d = this.f;
            this.f = d7;
            this.f5803e = d5;
            this.f5804g = d6;
            int i5 = this.f5687a.f5676c - 2;
            for (int i6 = 0; i6 < i5; i6++) {
                double[] dArr = this.f5805h;
                double d8 = dArr[i6];
                int i7 = i6 + i5;
                dArr[i6] = dArr[i7];
                dArr[i7] = d8;
            }
        }
    }

    public final int U(double d5, double d6) {
        s3 s3VarI = I();
        double d7 = d5 - s3VarI.f5730a;
        double d8 = d6 - s3VarI.f5731c;
        s3 s3Var = new s3();
        s3Var.j(H(), I());
        double d9 = (s3Var.f5730a * d8) - (s3Var.f5731c * d7);
        double dAbs = (Math.abs(s3Var.f5731c * d7) + Math.abs(s3Var.f5730a * d8)) * 8.881784197001252E-16d;
        if (d9 > dAbs) {
            return -1;
        }
        if (d9 < (-dAbs)) {
            return 1;
        }
        return 0;
    }
}
