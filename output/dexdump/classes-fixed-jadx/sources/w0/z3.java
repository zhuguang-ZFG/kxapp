package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class z3 extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f5802d = 0.0d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f5803e = 0.0d;
    public double f = 0.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f5804g = 0.0d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double[] f5805h = null;

    public final void A(int i5) {
        int i6;
        c();
        double[] dArr = this.f5805h;
        if (dArr == null && i5 > 0) {
            this.f5805h = new double[i5 * 2];
        } else {
            if (dArr == null || dArr.length >= (i6 = i5 * 2)) {
                return;
            }
            double[] dArr2 = new double[i6];
            System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
            this.f5805h = dArr2;
        }
    }

    public final void D(int i5, s3 s3Var) {
        double d5 = s3Var.f5730a;
        if (i5 != 0) {
            this.f = d5;
            this.f5804g = s3Var.f5731c;
        } else {
            this.f5802d = d5;
            this.f5803e = s3Var.f5731c;
        }
    }

    public abstract v E(double d5, double d6);

    public final s3 F(double d5) {
        s3 s3Var = new s3();
        G(d5, s3Var);
        return s3Var;
    }

    public abstract void G(double d5, s3 s3Var);

    public final int J(v vVar, double[] dArr, double d5) {
        int iE = androidx.activity.b.e(m());
        vVar.getClass();
        int iE2 = androidx.activity.b.e(3);
        if (iE != 322) {
            throw r.a();
        }
        if (iE2 == 322) {
            return v.Q((v) this, vVar, dArr, null, d5);
        }
        throw r.a();
    }

    public abstract double K(double d5, double d6);

    public abstract int L(boolean z5, double d5, double[] dArr, double[] dArr2);

    public abstract boolean M(double d5);

    public boolean N(double d5, s3 s3Var) {
        return z(d5, s3Var, false);
    }

    public abstract double P(double d5);

    @Override // w0.q
    public final int k() {
        return 1;
    }

    @Override // w0.q
    public final boolean o() {
        return false;
    }

    public abstract double u(double d5, double d6);

    public abstract void v();

    public abstract boolean z(double d5, s3 s3Var, boolean z5);

    public final s3 H() {
        return new s3(this.f, this.f5804g);
    }

    public final s3 I() {
        return new s3(this.f5802d, this.f5803e);
    }

    public final n O(int i5, int i6) {
        n nVar = new n();
        double dX = x(0, i5, i6);
        nVar.f5644a = dX;
        nVar.f5645c = dX;
        double dX2 = x(1, i5, i6);
        if (dX2 < nVar.f5644a) {
            nVar.f5644a = dX2;
        } else if (dX2 > nVar.f5645c) {
            nVar.f5645c = dX2;
        }
        return nVar;
    }

    @Override // w0.q
    public final void a(o4 o4Var) {
        if (this.f5805h == null) {
            this.f5687a = o4Var;
            return;
        }
        int[] iArrT = c.a.T(o4Var, this.f5687a);
        int i5 = o4Var.f5676c - 2;
        double[] dArr = new double[i5 * 2];
        int i6 = this.f5687a.f5676c;
        int i7 = (i6 - 2) * 0;
        int i8 = (i6 - 2) * 1;
        int i9 = i5 * 0;
        int i10 = i5 * 1;
        int i11 = 0;
        for (int i12 = 1; i12 < o4Var.f5674a; i12++) {
            int i13 = o4Var.f[i12];
            int i14 = o4.f5673l[i13];
            int i15 = iArrT[i12];
            if (i15 == -1) {
                double d5 = o4.f5670i[i13];
                for (int i16 = 0; i16 < i14; i16++) {
                    dArr[i9 + i11] = d5;
                    dArr[i10 + i11] = d5;
                    i11++;
                }
            } else {
                int i17 = this.f5687a.f5679g[i15] - 2;
                for (int i18 = 0; i18 < i14; i18++) {
                    double[] dArr2 = this.f5805h;
                    dArr[i9 + i11] = dArr2[i7 + i17];
                    dArr[i10 + i11] = dArr2[i8 + i17];
                    i11++;
                    i17++;
                }
            }
        }
        this.f5805h = dArr;
        this.f5687a = o4Var;
    }

    public int hashCode() {
        int iM = c.a.M(c.a.M(c.a.M(c.a.M(this.f5687a.f5677d, this.f5802d), this.f5803e), this.f), this.f5804g);
        for (int i5 = 0; i5 < (this.f5687a.f5676c - 2) * 2; i5++) {
            iM = c.a.M(iM, this.f5805h[i5]);
        }
        return iM;
    }

    public final void w(int i5, t3 t3Var) {
        t3Var.f(this.f5687a);
        int i6 = 0;
        while (true) {
            o4 o4Var = this.f5687a;
            if (i6 >= o4Var.f5674a) {
                return;
            }
            int i7 = o4Var.f[i6];
            int i8 = o4.f5673l[i7];
            for (int i9 = 0; i9 < i8; i9++) {
                t3Var.x(x(i5, i7, i9), i7, i9);
            }
            i6++;
        }
    }

    public final double x(int i5, int i6, int i7) {
        if (i6 == 0) {
            return i5 != 0 ? i7 != 0 ? this.f5804g : this.f : i7 != 0 ? this.f5803e : this.f5802d;
        }
        if (i7 >= o4.f5673l[i6]) {
            throw new IndexOutOfBoundsException();
        }
        if (this.f5687a.f5678e[i6] < 0) {
            return o4.f5670i[i6];
        }
        if (this.f5805h != null) {
            A(r0.f5676c - 2);
        }
        double[] dArr = this.f5805h;
        o4 o4Var = this.f5687a;
        return dArr[((((o4Var.f5676c - 2) * i5) + o4Var.f5679g[r1]) - 2) + i7];
    }

    public final void B(int i5, t3 t3Var) {
        c();
        if (!t3Var.w()) {
            o4 o4Var = t3Var.f5687a;
            int i6 = o4Var.f5674a;
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = o4Var.f[i7];
                int i9 = o4.f5673l[i8];
                for (int i10 = 0; i10 < i9; i10++) {
                    C(t3Var.u(i8, i10), i5, i8, i10);
                }
            }
            return;
        }
        throw new r("empty_Geometry");
    }

    public final void C(double d5, int i5, int i6, int i7) {
        c();
        if (i7 < o4.f5673l[i6]) {
            int i8 = this.f5687a.f5678e[i6];
            if (i8 < 0) {
                d(i6);
                i8 = this.f5687a.f5678e[i6];
            }
            if (i6 == 0) {
                if (i5 != 0) {
                    if (i7 != 0) {
                        this.f5804g = d5;
                        return;
                    } else {
                        this.f = d5;
                        return;
                    }
                }
                if (i7 != 0) {
                    this.f5803e = d5;
                    return;
                } else {
                    this.f5802d = d5;
                    return;
                }
            }
            if (this.f5805h == null) {
                A(this.f5687a.f5676c - 2);
            }
            double[] dArr = this.f5805h;
            o4 o4Var = this.f5687a;
            dArr[((((o4Var.f5676c - 2) * i5) + o4Var.f5679g[i8]) - 2) + i7] = d5;
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // w0.q
    public final void h(q qVar) {
        if (qVar.m() == m()) {
            z3 z3Var = (z3) qVar;
            z3Var.f5687a = this.f5687a;
            z3Var.A(this.f5687a.f5676c - 2);
            double[] dArr = this.f5805h;
            double[] dArr2 = z3Var.f5805h;
            int i5 = (this.f5687a.f5676c - 2) * 2;
            if (i5 > 0) {
                System.arraycopy(dArr, 0, dArr2, 0, i5);
            }
            z3Var.f5802d = this.f5802d;
            z3Var.f5803e = this.f5803e;
            z3Var.f = this.f;
            z3Var.f5804g = this.f5804g;
            qVar.c();
            v();
            return;
        }
        throw new IllegalArgumentException();
    }

    public final int y(z3 z3Var, double d5) {
        int i5;
        int iE = androidx.activity.b.e(m());
        int iE2 = androidx.activity.b.e(z3Var.m());
        if (iE == 322) {
            if (iE2 == 322) {
                v vVar = (v) this;
                v vVar2 = (v) z3Var;
                double d6 = vVar.f5802d;
                double d7 = vVar2.f5802d;
                if ((d6 == d7 && vVar.f5803e == vVar2.f5803e) || (d6 == vVar2.f && vVar.f5803e == vVar2.f5804g)) {
                    i5 = 1;
                } else {
                    i5 = 0;
                }
                double d8 = vVar.f;
                if (((d8 == d7 && vVar.f5804g == vVar2.f5803e) || (d8 == vVar2.f && vVar.f5804g == vVar2.f5804g)) && (i5 = i5 + 1) == 2) {
                    return 2;
                }
                if (vVar2.z(d5, vVar.I(), true) || vVar2.z(d5, vVar.H(), true) || vVar.z(d5, vVar2.I(), true) || vVar.z(d5, vVar2.H(), true)) {
                    return 1;
                }
                if (i5 != 0) {
                    return 0;
                }
                int iU = vVar.U(vVar2.f5802d, vVar2.f5803e);
                int iU2 = vVar.U(vVar2.f, vVar2.f5804g);
                if (iU < 0 && iU2 < 0) {
                    return 0;
                }
                if (iU > 0 && iU2 > 0) {
                    return 0;
                }
                int iU3 = vVar2.U(vVar.f5802d, vVar.f5803e);
                int iU4 = vVar2.U(vVar.f, vVar.f5804g);
                if (iU3 < 0 && iU4 < 0) {
                    return 0;
                }
                if (iU3 <= 0 || iU4 <= 0) {
                    return vVar.g() > vVar2.g() ? vVar.S(vVar2) ? 1 : 0 : vVar2.S(vVar) ? 1 : 0;
                }
                return 0;
            }
            throw r.a();
        }
        throw r.a();
    }
}
