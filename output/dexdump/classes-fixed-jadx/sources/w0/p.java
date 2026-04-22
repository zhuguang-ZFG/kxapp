package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f5681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double[] f5682e;

    public p() {
        o oVar = new o();
        this.f5681d = oVar;
        this.f5687a = c.a.F();
        oVar.n();
    }

    public p(o4 o4Var) {
        o oVar = new o();
        this.f5681d = oVar;
        if (o4Var == null) {
            throw new IllegalArgumentException();
        }
        this.f5687a = o4Var;
        oVar.n();
        u();
    }

    public static int w(int i5, o4 o4Var) {
        return (o4Var.f5676c - 2) * i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f5687a != pVar.f5687a) {
            return false;
        }
        if (o()) {
            return pVar.o();
        }
        if (!this.f5681d.equals(pVar.f5681d)) {
            return false;
        }
        int i5 = (this.f5687a.f5676c - 2) * 2;
        for (int i6 = 0; i6 < i5; i6++) {
            if (!c.a.R(this.f5682e[i6], pVar.f5682e[i6])) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.q
    public final q i() {
        return new p(this.f5687a);
    }

    @Override // w0.q
    public final int k() {
        return 2;
    }

    @Override // w0.q
    public final int m() {
        return 4;
    }

    @Override // w0.q
    public final boolean o() {
        return this.f5681d.g();
    }

    @Override // w0.q
    public final void r(o oVar) {
        o oVar2 = this.f5681d;
        oVar.f5666a = oVar2.f5666a;
        oVar.f5667c = oVar2.f5667c;
        oVar.f5668d = oVar2.f5668d;
        oVar.f5669e = oVar2.f5669e;
    }

    @Override // w0.q
    public final void t() {
        c();
        this.f5681d.n();
    }

    @Override // w0.q
    public final String toString() {
        if (o()) {
            return "Envelope: []";
        }
        StringBuilder sb = new StringBuilder("Envelope: [");
        o oVar = this.f5681d;
        sb.append(oVar.f5666a);
        sb.append(", ");
        sb.append(oVar.f5667c);
        sb.append(", ");
        sb.append(oVar.f5668d);
        sb.append(", ");
        sb.append(oVar.f5669e);
        sb.append("]");
        return sb.toString();
    }

    public final n y(int i5, int i6) {
        n nVar = new n();
        nVar.b(v(0, i5, 0), v(1, i5, 0));
        return nVar;
    }

    @Override // w0.q
    public final void a(o4 o4Var) {
        int i5 = 2;
        if (o4Var.f5676c > 2) {
            int[] iArrT = c.a.T(o4Var, this.f5687a);
            int i6 = o4Var.f5676c;
            double[] dArr = new double[(i6 - 2) * 2];
            int iW = w(0, this.f5687a);
            int iW2 = w(1, this.f5687a);
            int i7 = (i6 - 2) * 0;
            int i8 = (i6 - 2) * 1;
            int i9 = 0;
            for (int i10 = 1; i10 < o4Var.f5674a; i10++) {
                int i11 = o4Var.f[i10];
                int i12 = o4.f5673l[i11];
                int i13 = iArrT[i10];
                if (i13 == -1) {
                    double d5 = o4.f5670i[i11];
                    for (int i14 = 0; i14 < i12; i14++) {
                        dArr[i7 + i9] = d5;
                        dArr[i8 + i9] = d5;
                        i9++;
                    }
                } else {
                    int i15 = this.f5687a.f5679g[i13] - i5;
                    int i16 = 0;
                    while (i16 < i12) {
                        double[] dArr2 = this.f5682e;
                        dArr[i7 + i9] = dArr2[iW + i15];
                        dArr[i8 + i9] = dArr2[iW2 + i15];
                        i9++;
                        i15++;
                        i16++;
                        i5 = 2;
                    }
                }
            }
            this.f5682e = dArr;
        } else {
            this.f5682e = null;
        }
        this.f5687a = o4Var;
    }

    public final int hashCode() {
        int iN = c.a.N(this.f5687a.f5677d, this.f5681d.hashCode());
        if (!o()) {
            int i5 = (this.f5687a.f5676c - 2) * 2;
            for (int i6 = 0; i6 < i5; i6++) {
                iN = c.a.M(iN, this.f5682e[i6]);
            }
        }
        return iN;
    }

    public final double v(int i5, int i6, int i7) {
        o oVar = this.f5681d;
        if (oVar.g()) {
            throw new r("This operation was performed on an Empty Geometry.");
        }
        if (i6 == 0) {
            return i5 != 0 ? i7 != 0 ? oVar.f5669e : oVar.f5668d : i7 != 0 ? oVar.f5667c : oVar.f5666a;
        }
        if (i7 >= o4.f5673l[i6]) {
            throw new IndexOutOfBoundsException();
        }
        return this.f5687a.f5678e[i6] >= 0 ? this.f5682e[((w(i5, r0) + this.f5687a.f5679g[r1]) - 2) + i7] : o4.f5670i[i6];
    }

    @Override // w0.q
    public final void h(q qVar) {
        if (qVar.m() == 4) {
            p pVar = (p) qVar;
            qVar.c();
            pVar.f5687a = this.f5687a;
            pVar.f5681d.m(this.f5681d);
            pVar.f5682e = null;
            if (this.f5682e != null) {
                pVar.u();
                System.arraycopy(this.f5682e, 0, pVar.f5682e, 0, (this.f5687a.f5676c - 2) * 2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void u() {
        o4 o4Var;
        int i5;
        c();
        if (this.f5682e == null && (i5 = (o4Var = this.f5687a).f5676c) > 2) {
            int i6 = i5 - 2;
            this.f5682e = new double[i6 * 2];
            int iW = w(0, o4Var);
            int iW2 = w(1, this.f5687a);
            System.arraycopy(this.f5687a.f5680h, 2, this.f5682e, iW, i6);
            System.arraycopy(this.f5687a.f5680h, 2, this.f5682e, iW2, i6);
        }
    }

    public final void x(double d5, int i5, int i6, int i7) {
        c();
        if (i6 == 0) {
            o oVar = this.f5681d;
            if (i5 != 0) {
                if (i7 != 0) {
                    oVar.f5669e = d5;
                    return;
                } else {
                    oVar.f5668d = d5;
                    return;
                }
            }
            if (i7 != 0) {
                oVar.f5667c = d5;
                return;
            } else {
                oVar.f5666a = d5;
                return;
            }
        }
        if (i7 < o4.f5673l[i6]) {
            if (!n(i6)) {
                d(i6);
            }
            o4 o4Var = this.f5687a;
            this.f5682e[((w(i5, o4Var) + this.f5687a.f5679g[o4Var.f5678e[i6]]) - 2) + i7] = d5;
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public final void z(o oVar) {
        boolean z5;
        c();
        if (!oVar.g() && (oVar.f5666a > oVar.f5668d || oVar.f5667c > oVar.f5669e)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            this.f5681d.m(oVar);
            return;
        }
        throw new IllegalArgumentException();
    }
}
