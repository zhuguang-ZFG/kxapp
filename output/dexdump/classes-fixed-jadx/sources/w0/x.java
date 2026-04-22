package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class x extends b0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t3 f5752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f5753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e f5755n;
    public g o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g f5756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f5757q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f5758r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5759s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5760u;

    public x(boolean z5) {
        this.f5760u = 0;
        this.f5751j = z5;
        this.f5754m = false;
        this.f5759s = 0;
        this.f = 0;
        this.f5687a = c.a.F();
        this.f5753l = null;
        this.t = 0;
    }

    public x(boolean z5, o4 o4Var) {
        this.f5760u = 0;
        if (o4Var == null) {
            throw new IllegalArgumentException();
        }
        this.f5751j = z5;
        this.f5754m = false;
        this.f5759s = 0;
        this.f = 0;
        this.f5687a = o4Var;
        this.f5753l = null;
        this.t = 0;
    }

    public final void T() {
        c();
        t3 t3Var = this.f5752k;
        if (t3Var == null) {
            this.f5752k = new t3(this.f5687a);
        } else {
            t3Var.f(this.f5687a);
        }
    }

    public final int a0(int i5) {
        int i6;
        int i7 = this.t;
        int iY = Y();
        if (i7 >= 0 && i7 < iY) {
            if (i5 >= Z(i7)) {
                i6 = i7 + 1;
            } else {
                if (i5 >= c0(i7)) {
                    return i7;
                }
                i6 = i7 - 1;
            }
            if (i6 >= 0 && i6 < iY && i5 >= c0(i6) && i5 < Z(i6)) {
                this.t = i6;
                return i6;
            }
        }
        int i8 = 0;
        if (iY < 5) {
            while (i8 < iY) {
                if (i5 < Z(i8)) {
                    this.t = i8;
                    return i8;
                }
                i8++;
            }
            throw new r("corrupted geometry");
        }
        int i9 = iY - 1;
        while (i9 > i8) {
            int i10 = ((i9 - i8) >> 1) + i8;
            if (i5 < c0(i10)) {
                i9 = i10 - 1;
            } else {
                if (i5 < Z(i10)) {
                    this.t = i10;
                    return i10;
                }
                i8 = i10 + 1;
            }
        }
        this.t = i8;
        return i8;
    }

    @Override // w0.q
    public final Object b() {
        return this;
    }

    @Override // w0.b0
    public final boolean equals(Object obj) {
        g gVar;
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x) || !super.equals(obj)) {
            return false;
        }
        x xVar = (x) obj;
        int iY = Y();
        if (iY != xVar.Y()) {
            return false;
        }
        if ((iY > 0 && (eVar = this.f5755n) != null && !eVar.c(xVar.f5755n, iY + 1)) || this.f5760u != xVar.f5760u) {
            return false;
        }
        if (this.f5751j || (gVar = this.o) == null || gVar.c(xVar.o, iY)) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // w0.b0
    public final int hashCode() {
        int iHashCode = super.hashCode();
        if (!J()) {
            int iY = Y();
            e eVar = this.f5755n;
            if (eVar != null) {
                eVar.a(iHashCode, iY + 1);
            }
            g gVar = this.o;
            if (gVar != null) {
                gVar.a(iHashCode, iY);
            }
        }
        return iHashCode;
    }

    @Override // w0.q
    public final int k() {
        return this.f5751j ? 2 : 1;
    }

    @Override // w0.q
    public final int m() {
        return this.f5751j ? 7 : 6;
    }

    @Override // w0.q
    public final void t() {
        this.f5759s = 0;
        this.f5754m = false;
        this.f5755n = null;
        this.o = null;
        this.f5757q = null;
        this.f5756p = null;
        this.f5758r = null;
        this.f = 0;
        this.f5408g = -1;
        this.f5406d = null;
        K(16777215);
    }

    @Override // w0.b0
    public final void v(b0 b0Var) {
        x xVar = (x) b0Var;
        xVar.f5754m = false;
        xVar.f5759s = this.f5759s;
        xVar.f5760u = this.f5760u;
        e eVar = this.f5755n;
        if (eVar != null) {
            xVar.f5755n = new e(eVar);
        } else {
            xVar.f5755n = null;
        }
        g gVar = this.o;
        if (gVar != null) {
            xVar.o = new g(gVar);
        } else {
            xVar.o = null;
        }
        e eVar2 = this.f5757q;
        if (eVar2 != null) {
            xVar.f5757q = new e(eVar2);
        } else {
            xVar.f5757q = null;
        }
        g gVar2 = this.f5756p;
        if (gVar2 != null) {
            xVar.f5756p = new g(gVar2);
        } else {
            xVar.f5756p = null;
        }
        b bVar = this.f5758r;
        if (bVar != null) {
            xVar.f5758r = new b(bVar);
        } else {
            xVar.f5758r = null;
        }
        if (w(1024)) {
            xVar.f5753l = null;
        } else {
            xVar.f5753l = this.f5753l;
        }
    }

    @Override // w0.b0
    public final void D() {
        if (this.f5755n == null) {
            this.f5755n = new e(1, 0);
            this.o = new g(1, (byte) 0);
        }
        g gVar = this.f5756p;
        if (gVar != null) {
            gVar.h(this.f5408g, 1.0d);
            this.f5757q.h(this.f5408g, -1.0d);
        }
    }

    public final void S() {
        int i5;
        if (this.f5754m) {
            T();
            e eVar = this.f5755n;
            i5 = 2;
            if (eVar == null) {
                e eVar2 = new e(2);
                this.f5755n = eVar2;
                eVar2.f5459a[0] = 0;
                this.o = new g(2, (byte) 0);
            } else {
                eVar.h(eVar.f5460c + 1, 0.0d);
                g gVar = this.o;
                gVar.h(gVar.f5494c + 1, 0.0d);
            }
            if (this.f5751j) {
                g gVar2 = this.o;
                gVar2.f5493a[gVar2.f5494c - 2] = 1;
            }
        } else {
            i5 = 1;
        }
        int i6 = this.f;
        e eVar3 = this.f5755n;
        int i7 = i5 + i6;
        eVar3.f5459a[eVar3.f5460c - 1] = i7;
        y(i7);
        g gVar3 = this.o;
        gVar3.f5493a[this.f5755n.f5460c - 1] = 0;
        if (this.f5754m) {
            P(i6, this.f5752k);
            this.f5754m = false;
        }
    }

    public final void U() {
        g gVar;
        if (w(8)) {
            double d5 = 0.0d;
            if (w(1024)) {
                int iY = Y();
                b bVar = this.f5753l;
                if (bVar == null) {
                    this.f5753l = new b(iY);
                } else if (bVar.f5405c != iY) {
                    bVar.m(iY);
                }
                s3 s3Var = new s3();
                c4 c4Var = new c4(this);
                int i5 = 0;
                while (c4Var.f()) {
                    I(c0(c4Var.f5426d), s3Var);
                    double d6 = d5;
                    double d7 = d6;
                    while (c4Var.e()) {
                        double dU = c4Var.g().u(s3Var.f5730a, s3Var.f5731c) - d7;
                        double d8 = d6 + dU;
                        double d9 = (d8 - d6) - dU;
                        d6 = d8;
                        d7 = d9;
                        d5 = 0.0d;
                    }
                    this.f5753l.f5404a[i5] = d6 + d5;
                    i5++;
                }
                z(1024, false);
            }
            int iY2 = Y();
            if (iY2 > 0 && ((gVar = this.o) == null || gVar.f5494c < iY2)) {
                this.o = new g(iY2 + 1);
            }
            int i6 = 1;
            for (int i7 = 0; i7 < iY2; i7++) {
                double d10 = this.f5753l.f5404a[i7];
                if (i7 == 0) {
                    i6 = d10 > 0.0d ? 1 : -1;
                }
                if (d10 * ((double) i6) > 0.0d) {
                    byte[] bArr = this.o.f5493a;
                    bArr[i7] = (byte) (bArr[i7] | 4);
                } else {
                    byte[] bArr2 = this.o.f5493a;
                    bArr2[i7] = (byte) (bArr2[i7] & (-5));
                }
            }
            z(8, false);
        }
    }

    public final void V(z3 z3Var, boolean z5) {
        q(z3Var.f5687a);
        if (z3Var.m() != 3) {
            throw r.a();
        }
        t3 t3Var = new t3();
        if (z5 || J()) {
            z3Var.w(0, t3Var);
            e0(t3Var);
        }
        z3Var.w(1, t3Var);
        S();
        P(this.f - 1, t3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(x xVar, int i5, int i6, int i7, boolean z5) {
        boolean z6;
        a aVar;
        int i8 = i7;
        boolean z7 = (z5 || Y() != 0) ? z5 : true;
        int iY = i5 < 0 ? xVar.Y() - 1 : i5;
        if (iY < xVar.Y() && i6 >= 0 && i8 >= 0) {
            int iB0 = xVar.b0(iY);
            if (!xVar.d0(iY)) {
                iB0--;
            }
            if (i8 <= iB0) {
                if (i8 == 0) {
                    return;
                }
                if (xVar.d0(iY)) {
                    int i9 = i6 + i8;
                    int iB02 = xVar.b0(iY);
                    if (!xVar.d0(iY)) {
                        iB02--;
                    }
                    z6 = i9 == iB02;
                }
                if (z6 && i8 == 1) {
                    return;
                }
                this.f5754m = false;
                q(xVar.f5687a);
                int iC0 = xVar.c0(iY) + i6 + 1;
                if (z7) {
                    i8++;
                    iC0--;
                }
                if (z6) {
                    i8--;
                }
                int i10 = this.f;
                y(i10 + i8);
                C();
                if (!z7) {
                    this.f5755n.f5459a[this.o.f5494c - 1] = this.f;
                } else {
                    if (i8 == 0) {
                        return;
                    }
                    this.f5755n.m(this.f);
                    byte b6 = (byte) (xVar.o.f5493a[iY] & (-5));
                    if (this.f5751j) {
                        b6 = (byte) (b6 | 1);
                    }
                    g gVar = this.o;
                    int i11 = gVar.f5494c;
                    gVar.f5493a[i11 - 1] = b6;
                    gVar.l(i11 + 1);
                    gVar.f5493a[gVar.f5494c - 1] = 0;
                }
                int i12 = this.f5687a.f5674a;
                for (int i13 = 0; i13 < i12; i13++) {
                    int i14 = this.f5687a.f[i13];
                    int i15 = o4.f5673l[i14];
                    int i16 = xVar.f5687a.f5678e[i14];
                    if (i16 < 0 || (aVar = xVar.f5406d[i16]) == null) {
                        int i17 = i15 * i10;
                        this.f5406d[i13].e(o4.f5670i[i14], i17, i8 * i15, i17);
                    } else {
                        int i18 = i15 * i10;
                        this.f5406d[i13].f(i18, aVar, i15 * iC0, i8 * i15, i15, i18);
                    }
                }
                if (this.f5759s > 0) {
                    throw r.a();
                }
                if ((xVar.o.f5493a[iY] & 2) != 0) {
                    throw r.a();
                }
                K(1993);
                return;
            }
        }
        throw new r("index out of bounds");
    }

    public final int Y() {
        if (this.f5755n != null) {
            return r0.f5460c - 1;
        }
        return 0;
    }

    public final int Z(int i5) {
        return this.f5755n.f5459a[i5 + 1];
    }

    public final int b0(int i5) {
        int[] iArr = this.f5755n.f5459a;
        return iArr[i5 + 1] - iArr[i5];
    }

    public final int c0(int i5) {
        return this.f5755n.f5459a[i5];
    }

    public final boolean d0(int i5) {
        return ((byte) (this.o.f5493a[i5] & 1)) != 0;
    }

    @Override // w0.q
    public final q i() {
        return new x(this.f5751j, this.f5687a);
    }

    @Override // w0.b0
    public final void x() {
        int i5;
        e eVar = this.f5755n;
        this.f = (eVar == null || (i5 = eVar.f5460c) == 0) ? 0 : eVar.f5459a[i5 - 1];
    }

    @Override // w0.b0
    public final void B(boolean z5) {
        boolean z6;
        super.B(z5);
        if (this.f5759s > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            while (new c4(this).f()) {
            }
        }
    }

    public final void X() {
        R();
        this.f5754m = false;
        int iY = Y() - 1;
        R();
        byte[] bArr = this.o.f5493a;
        bArr[iY] = (byte) (bArr[iY] | 1);
        if (this.f5756p != null) {
            int iZ = Z(iY) - 1;
            this.f5756p.f5493a[iZ] = 1;
            this.f5757q.f5459a[iZ] = -1;
        }
    }

    public final void e0(t3 t3Var) {
        if (!t3Var.w()) {
            q(t3Var.f5687a);
            T();
            t3Var.h(this.f5752k);
            this.f5754m = true;
            return;
        }
        throw new IllegalArgumentException();
    }
}
