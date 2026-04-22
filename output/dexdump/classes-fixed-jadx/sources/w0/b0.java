package w0;

import com.hoho.android.usbserial.driver.FtdiSerialDriver;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class b0 extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a[] f5406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f5407e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f5410i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5409h = 65535;
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5408g = -1;

    public abstract void D();

    public final s3 H(int i5) {
        s3 s3Var = new s3();
        I(i5, s3Var);
        return s3Var;
    }

    public final boolean J() {
        return this.f == 0;
    }

    public final void K(int i5) {
        if (i5 == 16777215) {
            this.f5408g = -1;
            x();
        }
        this.f5409h = i5 | this.f5409h;
        c();
    }

    public final void O(double d5, int i5) {
        this.f5410i = d5;
        if (i5 == -1) {
            z(1, true);
            z(8, true);
            return;
        }
        z(1, false);
        z(8, true);
        if (i5 == 0) {
            z(2, false);
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    throw r.a();
                }
                z(2, true);
                z(4, true);
                return;
            }
            z(2, true);
        }
        z(4, false);
    }

    public final void R() {
        if (J()) {
            throw new r("This operation was performed on an Empty Geometry.");
        }
    }

    @Override // w0.a0, w0.q
    public final void a(o4 o4Var) {
        a[] aVarArr;
        if (this.f5406d != null) {
            int[] iArrT = c.a.T(o4Var, this.f5687a);
            int i5 = o4Var.f5674a;
            aVarArr = new a[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = iArrT[i6];
                if (i7 != -1) {
                    aVarArr[i6] = this.f5406d[i7];
                }
            }
        } else {
            aVarArr = null;
        }
        this.f5687a = o4Var;
        this.f5406d = aVarArr;
        this.f5408g = -1;
        K(16777215);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        o4 o4Var = this.f5687a;
        o4 o4Var2 = b0Var.f5687a;
        o4Var.getClass();
        if (!(o4Var == o4Var2) || J() != b0Var.J()) {
            return false;
        }
        if (J()) {
            return true;
        }
        int i5 = this.f;
        if (i5 != b0Var.f) {
            return false;
        }
        int i6 = 0;
        while (true) {
            o4 o4Var3 = this.f5687a;
            if (i6 >= o4Var3.f5674a) {
                return true;
            }
            int i7 = o4Var3.f[i6];
            if (!F(i7).c(b0Var.F(i7), o4.f5673l[i7] * i5)) {
                return false;
            }
            i6++;
        }
    }

    @Override // w0.q
    public final boolean o() {
        return J();
    }

    @Override // w0.q
    public final void r(o oVar) {
        A(true);
        this.f5407e.r(oVar);
    }

    @Override // w0.q
    public final void s(o oVar) {
        A(false);
        this.f5407e.r(oVar);
    }

    @Override // w0.q
    public final String toString() {
        return "MultiVertexGeometryImpl";
    }

    @Override // w0.a0
    public final int u() {
        return this.f;
    }

    public abstract void v(b0 b0Var);

    public final boolean w(int i5) {
        return (i5 & this.f5409h) != 0;
    }

    public abstract void x();

    public final void y(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException();
        }
        if (i5 == this.f) {
            return;
        }
        this.f = i5;
        K(65535);
    }

    public final void z(int i5, boolean z5) {
        int i6;
        if (z5) {
            i6 = i5 | this.f5409h;
        } else {
            i6 = (~i5) & this.f5409h;
        }
        this.f5409h = i6;
    }

    public final void A(boolean z5) {
        C();
        if (!w(FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE)) {
            return;
        }
        p pVar = this.f5407e;
        if (pVar == null) {
            this.f5407e = new p(this.f5687a);
        } else {
            pVar.f(this.f5687a);
        }
        if (J()) {
            this.f5407e.t();
            return;
        }
        B(z5);
        int i5 = 1;
        while (true) {
            o4 o4Var = this.f5687a;
            if (i5 >= o4Var.f5674a) {
                if (z5) {
                    z(FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE, false);
                    return;
                }
                return;
            }
            int i6 = o4Var.f[i5];
            int i7 = o4.f5673l[i6];
            a aVar = this.f5406d[i5];
            for (int i8 = 0; i8 < i7; i8++) {
                n nVar = new n();
                nVar.f5644a = Double.NaN;
                nVar.f5645c = Double.NaN;
                for (int i9 = 0; i9 < this.f; i9++) {
                    double dG = aVar.g((i9 * i7) + i8);
                    if (nVar.a()) {
                        nVar.f5644a = dG;
                        nVar.f5645c = dG;
                    } else if (dG < nVar.f5644a) {
                        nVar.f5644a = dG;
                    } else if (dG > nVar.f5645c) {
                        nVar.f5645c = dG;
                    }
                }
                p pVar2 = this.f5407e;
                pVar2.c();
                if (i6 == 0) {
                    o oVar = pVar2.f5681d;
                    if (i8 == 0) {
                        oVar.f5666a = nVar.f5644a;
                        oVar.f5668d = nVar.f5645c;
                    } else {
                        if (i8 != 1) {
                            throw new IndexOutOfBoundsException();
                        }
                        oVar.f5667c = nVar.f5644a;
                        oVar.f5669e = nVar.f5645c;
                    }
                } else {
                    int i10 = i8;
                    pVar2.x(nVar.f5644a, 0, i6, i10);
                    pVar2.x(nVar.f5645c, 1, i6, i10);
                }
            }
            i5++;
        }
    }

    public void B(boolean z5) {
        this.f5407e.t();
        b bVar = (b) this.f5406d[0];
        s3 s3Var = new s3();
        for (int i5 = 0; i5 < this.f; i5++) {
            bVar.l(i5 * 2, s3Var);
            p pVar = this.f5407e;
            pVar.c();
            o oVar = pVar.f5681d;
            oVar.getClass();
            oVar.i(s3Var.f5730a, s3Var.f5731c);
        }
    }

    public final void C() {
        if (w(32)) {
            if (this.f5408g < this.f) {
                if (this.f5406d == null) {
                    this.f5406d = new a[this.f5687a.f5674a];
                }
                this.f5408g = Integer.MAX_VALUE;
                int i5 = 0;
                while (true) {
                    o4 o4Var = this.f5687a;
                    if (i5 >= o4Var.f5674a) {
                        break;
                    }
                    int i6 = o4Var.f[i5];
                    a[] aVarArr = this.f5406d;
                    a aVar = aVarArr[i5];
                    if (aVar != null) {
                        int i7 = o4.f5673l[i6];
                        int iJ = aVar.j() / i7;
                        int i8 = this.f;
                        if (iJ < i8) {
                            if (this.f5408g > i8 + 5) {
                                i8 = ((i8 * 5) + 3) / 4;
                            }
                            iJ = i8;
                            this.f5406d[i5].h(i7 * iJ, o4.f5670i[i6]);
                        }
                        if (iJ < this.f5408g) {
                            this.f5408g = iJ;
                        }
                    } else {
                        aVarArr[i5] = a.b(i6, this.f);
                        this.f5408g = this.f;
                    }
                    i5++;
                }
            }
            D();
            z(32, false);
        }
    }

    public final double E(int i5, int i6, int i7) {
        if (i6 < 0 || i6 >= this.f) {
            throw new IndexOutOfBoundsException();
        }
        int i8 = o4.f5673l[i5];
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException();
        }
        C();
        int i9 = this.f5687a.f5678e[i5];
        return i9 >= 0 ? this.f5406d[i9].g((i6 * i8) + i7) : o4.f5670i[i5];
    }

    public final void G(int i5, t3 t3Var) {
        if (i5 < 0 || i5 >= this.f) {
            throw new r("index out of bounds");
        }
        C();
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
                t3Var.x(this.f5406d[i6].g((i8 * i5) + i9), i7, i9);
            }
            i6++;
        }
    }

    public final void I(int i5, s3 s3Var) {
        if (i5 < 0 || i5 >= this.f) {
            throw new IndexOutOfBoundsException();
        }
        C();
        ((b) this.f5406d[0]).l(i5 * 2, s3Var);
    }

    public final n L(int i5, int i6) {
        n nVar = new n();
        if (!J()) {
            A(true);
            return this.f5407e.y(1, 0);
        }
        nVar.f5644a = Double.NaN;
        nVar.f5645c = Double.NaN;
        return nVar;
    }

    public final void M(double d5, int i5, int i6, int i7) {
        if (i6 < 0 || i6 >= this.f) {
            throw new IndexOutOfBoundsException();
        }
        int i8 = o4.f5673l[i5];
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException();
        }
        d(i5);
        C();
        int i9 = this.f5687a.f5678e[i5];
        K(1993);
        this.f5406d[i9].k((i6 * i8) + i7, d5);
    }

    public final void N(int i5, a aVar) {
        if (aVar != null && o4.f5672k[i5] != aVar.d()) {
            throw new IllegalArgumentException();
        }
        d(i5);
        o4 o4Var = this.f5687a;
        int i6 = o4Var.f5678e[i5];
        if (this.f5406d == null) {
            this.f5406d = new a[o4Var.f5674a];
        }
        this.f5406d[i6] = aVar;
        K(16777215);
    }

    public final void P(int i5, t3 t3Var) {
        if (i5 < 0 || i5 >= this.f) {
            throw new r("index out of bounds");
        }
        if (t3Var.w()) {
            throw new IllegalArgumentException();
        }
        C();
        o4 o4Var = t3Var.f5687a;
        for (int i6 = 0; i6 < o4Var.f5674a; i6++) {
            int i7 = o4Var.f[i6];
            int i8 = o4.f5673l[i7];
            for (int i9 = 0; i9 < i8; i9++) {
                M(t3Var.u(i7, i9), i7, i5, i9);
            }
        }
    }

    public final void Q(int i5, double d5, double d6) {
        if (i5 < 0 || i5 >= this.f) {
            throw new IndexOutOfBoundsException();
        }
        C();
        int i6 = i5 * 2;
        double[] dArr = ((b) this.f5406d[0]).f5404a;
        dArr[i6] = d5;
        dArr[i6 + 1] = d6;
        K(1993);
    }

    @Override // w0.q
    public final void h(q qVar) {
        a[] aVarArr;
        b0 b0Var = (b0) qVar;
        if (b0Var.m() != m()) {
            throw new IllegalArgumentException();
        }
        C();
        b0Var.f5687a = this.f5687a;
        b0Var.f5406d = null;
        int i5 = this.f5687a.f5674a;
        if (this.f5406d != null) {
            aVarArr = new a[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                a aVar = this.f5406d[i6];
                if (aVar != null) {
                    aVarArr[i6] = aVar.i(this.f * o4.f5673l[this.f5687a.f[i6]]);
                }
            }
        } else {
            aVarArr = null;
        }
        p pVar = this.f5407e;
        if (pVar != null) {
            p pVar2 = (p) pVar.i();
            b0Var.f5407e = pVar2;
            this.f5407e.h(pVar2);
        } else {
            b0Var.f5407e = null;
        }
        b0Var.f = this.f;
        b0Var.f5409h = this.f5409h;
        b0Var.f5406d = aVarArr;
        try {
            v(b0Var);
        } catch (Exception e5) {
            b0Var.t();
            throw new RuntimeException(e5);
        }
    }

    public int hashCode() {
        int iA = this.f5687a.f5677d;
        if (!J()) {
            int i5 = this.f;
            int i6 = this.f5687a.f5674a;
            for (int i7 = 0; i7 < i6; i7++) {
                iA = this.f5406d[i7].a(iA, o4.f5673l[this.f5687a.f[i7]] * i5);
            }
        }
        return iA;
    }

    public final a F(int i5) {
        R();
        d(i5);
        C();
        return this.f5406d[this.f5687a.f5678e[i5]];
    }
}
