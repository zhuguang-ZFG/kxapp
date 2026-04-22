package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t3 extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f5735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f5736e;
    public double[] f;

    public t3() {
        this.f5687a = c.a.F();
        this.f5735d = Double.NaN;
        this.f5736e = Double.NaN;
    }

    public t3(o4 o4Var) {
        if (o4Var == null) {
            throw new IllegalArgumentException();
        }
        this.f5687a = o4Var;
        int i5 = o4Var.f5676c - 2;
        if (i5 != 0) {
            double[] dArr = this.f;
            if (dArr == null || dArr.length != i5) {
                this.f = new double[i5];
            }
            System.arraycopy(o4Var.f5680h, 2, this.f, 0, i5);
        } else {
            this.f = null;
        }
        this.f5735d = Double.NaN;
        this.f5736e = Double.NaN;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t3)) {
            return false;
        }
        t3 t3Var = (t3) obj;
        if (this.f5687a != t3Var.f5687a) {
            return false;
        }
        if (w()) {
            return t3Var.w();
        }
        if (this.f5735d != t3Var.f5735d || this.f5736e != t3Var.f5736e) {
            return false;
        }
        int i5 = this.f5687a.f5676c - 2;
        for (int i6 = 0; i6 < i5; i6++) {
            if (!c.a.R(this.f[i6], t3Var.f[i6])) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.q
    public final q i() {
        return new t3(this.f5687a);
    }

    @Override // w0.q
    public final int k() {
        return 0;
    }

    @Override // w0.q
    public final int m() {
        return 2;
    }

    @Override // w0.q
    public final boolean o() {
        return w();
    }

    @Override // w0.q
    public final void r(o oVar) {
        if (w()) {
            oVar.n();
            return;
        }
        double d5 = this.f5735d;
        oVar.f5666a = d5;
        double d6 = this.f5736e;
        oVar.f5667c = d6;
        oVar.f5668d = d5;
        oVar.f5669e = d6;
    }

    @Override // w0.q
    public final void a(o4 o4Var) {
        int[] iArrT = c.a.T(o4Var, this.f5687a);
        int i5 = o4Var.f5676c - 2;
        if (i5 > 0) {
            double[] dArr = new double[i5];
            int i6 = 0;
            for (int i7 = 1; i7 < o4Var.f5674a; i7++) {
                int i8 = o4Var.f[i7];
                int i9 = o4.f5673l[i8];
                int i10 = iArrT[i7];
                if (i10 == -1) {
                    double d5 = o4.f5670i[i8];
                    for (int i11 = 0; i11 < i9; i11++) {
                        dArr[i6] = d5;
                        i6++;
                    }
                } else {
                    int i12 = this.f5687a.f5679g[i10] - 2;
                    for (int i13 = 0; i13 < i9; i13++) {
                        dArr[i6] = this.f[i12];
                        i6++;
                        i12++;
                    }
                }
            }
            this.f = dArr;
        } else {
            this.f = null;
        }
        this.f5687a = o4Var;
    }

    public final int hashCode() {
        int iM = this.f5687a.f5677d;
        if (!w()) {
            iM = c.a.M(c.a.M(iM, this.f5735d), this.f5736e);
            int i5 = this.f5687a.f5676c - 2;
            for (int i6 = 0; i6 < i5; i6++) {
                long jDoubleToLongBits = Double.doubleToLongBits(this.f[i6]);
                iM = c.a.N(iM, (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
            }
        }
        return iM;
    }

    public final double u(int i5, int i6) {
        if (i5 == 0) {
            if (i6 == 0) {
                return this.f5735d;
            }
            if (i6 == 1) {
                return this.f5736e;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i6 >= o4.f5673l[i5]) {
            throw new IndexOutOfBoundsException();
        }
        return this.f5687a.f5678e[i5] >= 0 ? this.f[(r0.f5679g[r1] - 2) + i6] : o4.f5670i[i5];
    }

    public final s3 v() {
        s3 s3Var = new s3();
        double d5 = this.f5735d;
        double d6 = this.f5736e;
        s3Var.f5730a = d5;
        s3Var.f5731c = d6;
        return s3Var;
    }

    public final boolean w() {
        return Double.isNaN(this.f5735d) || Double.isNaN(this.f5736e);
    }

    @Override // w0.q
    public final void h(q qVar) {
        if (qVar.m() == 2) {
            if (this == qVar) {
                return;
            }
            qVar.c();
            t3 t3Var = (t3) qVar;
            qVar.f5687a = this.f5687a;
            t3Var.f5735d = this.f5735d;
            t3Var.f5736e = this.f5736e;
            int i5 = this.f5687a.f5676c - 2;
            if (i5 == 0) {
                t3Var.f = null;
                return;
            }
            double[] dArr = t3Var.f;
            if (dArr == null || dArr.length != i5) {
                t3Var.f = new double[i5];
            }
            System.arraycopy(this.f, 0, t3Var.f, 0, i5);
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void x(double d5, int i5, int i6) {
        c();
        if (i5 == 0) {
            if (i6 == 0) {
                this.f5735d = d5;
                return;
            } else {
                if (i6 == 1) {
                    this.f5736e = d5;
                    return;
                }
                throw new IndexOutOfBoundsException();
            }
        }
        if (o4.f5673l[i5] >= i6) {
            int i7 = this.f5687a.f5678e[i5];
            if (i7 < 0) {
                d(i5);
                i7 = this.f5687a.f5678e[i5];
            }
            this.f[(this.f5687a.f5679g[i7] - 2) + i6] = d5;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
