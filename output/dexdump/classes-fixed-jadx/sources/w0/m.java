package w0;

import java.util.ArrayList;
import w0.e;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h4 f5611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y f5612e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<z3> f5616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w0.b f5617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<e> f5618l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h4 f5619m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w0.b f5620n;
    public w0.b o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<e> f5621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h4 f5622q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<e> f5623r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f5624s;
    public t3 t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5609b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5610c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5608a = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5615i = false;
    public z f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w0.b f5613g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o4 f5614h = null;

    public static class a extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f5625a;

        public a(m mVar) {
            this.f5625a = mVar;
        }

        @Override // w0.e.a
        public final int a(int i5, int i6) {
            return this.f5625a.f(i5, i6);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f5626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5630e;
        public boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f5631g;

        public b(b bVar) {
            this.f5626a = bVar.f5626a;
            this.f5627b = bVar.f5627b;
            this.f5628c = bVar.f5628c;
            this.f5629d = bVar.f5629d;
            this.f5631g = bVar.f5631g;
            this.f5630e = bVar.f5630e;
            this.f = true;
        }

        public b(m mVar, int i5, int i6, int i7, int i8) {
            this.f5626a = mVar;
            this.f5627b = i5;
            this.f5628c = i6;
            this.f5629d = i7;
            this.f5631g = false;
            this.f5630e = i8;
            this.f = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
        
            r0 = r2.s(r4.f5627b);
            r4.f5627b = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        
            if (r0 != (-1)) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
        
            if (r4.f5631g == false) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
        
            if (w0.q.p(r2.q(r0)) != false) goto L38;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int a() {
            if (this.f) {
                this.f = false;
                return this.f5629d;
            }
            int i5 = this.f5629d;
            if (i5 != -1) {
                m mVar = this.f5626a;
                int iU = mVar.u(i5);
                this.f5629d = iU;
                if (iU != -1 && iU != this.f5630e) {
                    return iU;
                }
                int iT = mVar.t(this.f5628c);
                loop0: while (true) {
                    this.f5628c = iT;
                    while (this.f5627b != -1) {
                        while (true) {
                            int i6 = this.f5628c;
                            if (i6 == -1) {
                                break;
                            }
                            int iN = mVar.n(i6);
                            this.f5629d = iN;
                            this.f5630e = iN;
                            if (iN != -1) {
                                return iN;
                            }
                            this.f5628c = mVar.t(this.f5628c);
                        }
                    }
                    iT = mVar.m(this.f5627b);
                }
            }
            return -1;
        }
    }

    public final int A(int i5) {
        return this.f5622q.d(i5, 5);
    }

    public final int B(int i5) {
        return this.f5611d.d(i5, 1);
    }

    public final z3 C(int i5) {
        if (this.f5616j == null) {
            return null;
        }
        return this.f5616j.get(F(i5));
    }

    public final z3 D(int i5) {
        ArrayList<z3> arrayList = this.f5616j;
        if (arrayList != null) {
            return arrayList.get(i5);
        }
        return null;
    }

    public final int F(int i5) {
        return this.f5611d.d(i5, 0);
    }

    public final int H(int i5, int i6, int i7, boolean[] zArr) {
        int I = I(i5);
        int iU = i6;
        int i8 = 0;
        boolean z5 = false;
        do {
            if (iU == i7) {
                z5 = true;
            }
            g0(iU, I);
            i8++;
            iU = u(iU);
        } while (iU != i6);
        U(I, true);
        f0(I, i8);
        if (z5) {
            i6 = i7;
        }
        Y(I, i6);
        c0(I, B(i6));
        l0(I, false);
        if (zArr != null) {
            zArr[0] = z5;
        }
        return I;
    }

    public final boolean K(int i5) {
        return (w(i5) & 1) != 0;
    }

    public final boolean L(int i5, int i6) {
        return this.f.H(F(i5)).f(this.f.H(F(i6)));
    }

    public final boolean M(int i5, s3 s3Var) {
        return this.f.H(F(i5)).f(s3Var);
    }

    public final void R(int i5) {
        this.f5618l.set(i5, null);
    }

    public final void W(int i5, int i6) {
        this.f5622q.h(i5, 2, (i6 == 1 ? 134217728 : 0) | (this.f5622q.d(i5, 2) & (-134217729)));
    }

    public final void X(int i5, int i6) {
        this.f5622q.h(i5, 3, i6);
    }

    public final void Y(int i5, int i6) {
        this.f5619m.h(i5, 4, i6);
    }

    public final void Z(int i5, int i6) {
        this.f5622q.h(i5, 6, i6);
    }

    public final void a0(int i5, int i6) {
        this.f5622q.h(i5, 5, i6);
    }

    public final void b(int i5, int i6) {
        this.f.G(F(i6), r());
        J(i5, -1, r());
    }

    public final void b0(int i5, int i6) {
        this.f5622q.h(i5, 4, i6);
    }

    public final void c0(int i5, int i6) {
        this.f5619m.h(i5, 5, i6);
    }

    public final void d0(int i5, int i6) {
        this.f5619m.h(i5, 2, i6);
    }

    public final void e(m4 m4Var) {
        this.f5612e.e(m4Var);
        ArrayList<z3> arrayList = this.f5616j;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (this.f5616j.get(i5) != null) {
                    this.f5616j.get(i5).e(m4Var);
                }
            }
        }
    }

    public final void e0(int i5, int i6) {
        this.f5611d.h(i5, 2, i6);
    }

    public final int f(int i5, int i6) {
        s3 s3Var = new s3();
        G(i5, s3Var);
        s3 s3Var2 = new s3();
        G(i6, s3Var2);
        return s3Var.d(s3Var2);
    }

    public final void f0(int i5, int i6) {
        this.f5619m.h(i5, 3, i6);
    }

    public final int g(int i5) {
        return h(i5, c.a.F());
    }

    public final void g0(int i5, int i6) {
        this.f5611d.h(i5, 3, i6);
    }

    public final void j0(int i5, int i6) {
        this.f5619m.h(i5, 1, i6);
    }

    public final void k0(int i5, int i6) {
        this.f5611d.h(i5, 1, i6);
    }

    public final int m(int i5) {
        return this.f5622q.d(i5, 3);
    }

    public final int n(int i5) {
        return this.f5619m.d(i5, 4);
    }

    public final int p(int i5) {
        return this.f5619m.d(i5, 7);
    }

    public final void p0(int i5, s3 s3Var) {
        o0(i5, s3Var.f5730a, s3Var.f5731c);
    }

    public final int q(int i5) {
        return this.f5622q.d(i5, 2) & Integer.MAX_VALUE;
    }

    public final int s(int i5) {
        return this.f5622q.d(i5, 1);
    }

    public final int t(int i5) {
        return this.f5619m.d(i5, 2);
    }

    public final int u(int i5) {
        return this.f5611d.d(i5, 2);
    }

    public final int v(int i5) {
        return this.f5622q.d(i5, 6);
    }

    public final int w(int i5) {
        return this.f5619m.d(i5, 6);
    }

    public final int x(int i5) {
        return this.f5611d.d(i5, 3);
    }

    public final int y(int i5) {
        return this.f5619m.d(i5, 3);
    }

    public final int I(int i5) {
        int iD = this.f5622q.d(i5, 4);
        if (this.f5619m == null) {
            this.f5619m = new h4(8);
            this.f5611d = new h4(5);
            this.f5620n = new w0.b(0);
            this.o = new w0.b(0);
        }
        int iF = this.f5619m.f();
        int iC = this.f5619m.c(iF);
        this.f5619m.h(iF, 0, iC);
        this.f5619m.h(iF, 3, 0);
        this.f5619m.h(iF, 6, 0);
        this.f5619m.h(iF, 7, i5);
        w0.b bVar = this.f5620n;
        if (iC >= bVar.f5405c) {
            int i6 = iC >= 16 ? (iC * 3) / 2 : 16;
            bVar.m(i6);
            this.o.m(i6);
        }
        this.f5620n.f5404a[iC] = 0.0d;
        this.o.f5404a[iC] = 0.0d;
        d0(iF, -1);
        j0(iF, iD);
        if (iD != -1) {
            d0(iD, iF);
        } else {
            X(i5, iF);
        }
        b0(i5, iF);
        Z(i5, v(i5) + 1);
        return iF;
    }

    public final int J(int i5, int i6, t3 t3Var) {
        int iB = i6 != -1 ? B(i6) : this.f5619m.d(i5, 5);
        int iU = iB != -1 ? u(iB) : -1;
        int i7 = t3Var == null ? this.f5608a : -1;
        if (this.f5619m == null) {
            this.f5619m = new h4(8);
            this.f5611d = new h4(5);
            this.f5620n = new w0.b(0);
            this.o = new w0.b(0);
        }
        int iF = this.f5611d.f();
        int iC = i7 >= 0 ? i7 : this.f5611d.c(iF);
        this.f5611d.h(iF, 0, iC);
        if (i7 < 0) {
            z zVar = this.f;
            if (iC >= zVar.f) {
                int i8 = iC >= 16 ? (iC * 3) / 2 : 16;
                zVar.y(i8);
                if (this.f5616j != null) {
                    for (int i9 = 0; i9 < i8; i9++) {
                        this.f5616j.add(null);
                    }
                }
                w0.b bVar = this.f5617k;
                if (bVar != null) {
                    bVar.m(i8);
                }
                this.f5613g = (w0.b) this.f.F(0);
            }
            this.f.Q(iC, -1.0E38d, -1.0E38d);
            ArrayList<z3> arrayList = this.f5616j;
            if (arrayList != null) {
                arrayList.set(iC, null);
            }
            w0.b bVar2 = this.f5617k;
            if (bVar2 != null) {
                bVar2.f5404a[iC] = 1.0d;
            }
        }
        this.f5611d.h(iF, 4, iC * 2);
        this.f5608a++;
        int iF2 = F(iF);
        if (t3Var != null) {
            this.f.P(iF2, t3Var);
        }
        g0(iF, i5);
        e0(iF, iU);
        k0(iF, iB);
        if (iU != -1) {
            k0(iU, iF);
        }
        if (iB != -1) {
            e0(iB, iF);
        }
        boolean zK = K(i5);
        int iN = n(i5);
        if (i6 == -1) {
            c0(i5, iF);
        }
        if (i6 == iN) {
            Y(i5, iF);
        }
        if (zK && iU == -1) {
            e0(iF, iF);
            k0(iF, iF);
        }
        f0(i5, y(i5) + 1);
        int iP = p(i5);
        a0(iP, A(iP) + 1);
        return iF;
    }

    public final b O() {
        boolean z5 = false;
        int iS = this.f5609b;
        int iM = -1;
        int i5 = -1;
        int iN = -1;
        while (iS != -1) {
            iM = m(iS);
            while (true) {
                if (iM == -1) {
                    break;
                }
                iN = n(iM);
                if (iN != -1) {
                    z5 = true;
                    i5 = iN;
                    break;
                }
                iM = t(iM);
                i5 = iN;
            }
            if (z5) {
                break;
            }
            iS = s(iS);
        }
        return new b(this, iS, iM, i5, iN);
    }

    public final int P(int i5) {
        int iD = this.f5619m.d(i5, 1);
        int iT = t(i5);
        int iP = p(i5);
        if (iD != -1) {
            d0(iD, iT);
        } else {
            X(iP, iT);
        }
        if (iT != -1) {
            j0(iT, iD);
        } else {
            b0(iP, iD);
        }
        int iN = n(i5);
        if (iN != -1) {
            int iY = y(i5);
            int i6 = 0;
            while (i6 < iY) {
                int iU = u(iN);
                this.f5611d.b(iN);
                this.f5608a--;
                i6++;
                iN = iU;
            }
            int iP2 = p(i5);
            a0(iP2, A(iP2) - y(i5));
        }
        f0(i5, 0);
        Z(iP, v(iP) - 1);
        this.f5619m.b(i5);
        return iT;
    }

    public final void Q(int i5) {
        int iD = this.f5619m.d(i5, 1);
        int iT = t(i5);
        int iP = p(i5);
        if (iD != -1) {
            d0(iD, iT);
        } else {
            X(iP, iT);
        }
        if (iT != -1) {
            j0(iT, iD);
        } else {
            b0(iP, iD);
        }
        Y(i5, -1);
        c0(i5, -1);
        this.f5619m.b(i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i5, w wVar) {
        boolean z5;
        x xVar = wVar.f5750d;
        this.f5612e.v(wVar, 0, xVar.f);
        this.f5613g = (w0.b) this.f.F(0);
        if (this.f5616j != null) {
            xVar.R();
            z5 = xVar.f5756p != null;
        }
        int iY = xVar.Y();
        for (int i6 = 0; i6 < iY; i6++) {
            if (xVar.b0(i6) >= 2) {
                int I = I(i5);
                U(I, xVar.d0(i6));
                int iC0 = xVar.c0(i6);
                int iZ = xVar.Z(i6);
                while (iC0 < iZ) {
                    int iJ = J(I, -1, null);
                    if (z5) {
                        int iF = F(iJ);
                        g gVar = xVar.f5756p;
                        if (((gVar != null ? gVar.f5493a[iC0] : (byte) 1) & 1) != 0) {
                            m0(iF, null);
                        } else {
                            a4 a4Var = new a4();
                            int iA0 = xVar.a0(iC0);
                            if (iC0 == xVar.Z(iA0) - 1 && !xVar.d0(iA0)) {
                                throw new r("index out of bounds");
                            }
                            xVar.C();
                            xVar.R();
                            g gVar2 = xVar.f5756p;
                            int i7 = gVar2 != null ? gVar2.f5493a[iC0] & 7 : 1;
                            if (i7 != 1) {
                                if (i7 == 2) {
                                    throw r.a();
                                }
                                if (i7 == 4) {
                                    throw r.a();
                                }
                                throw r.a();
                            }
                            if (a4Var.f5402a == null) {
                                a4Var.f5402a = new v();
                            }
                            v vVar = a4Var.f5402a;
                            a4Var.f5403c = vVar;
                            vVar.f(c.a.F());
                            int iC02 = (iC0 == xVar.Z(iA0) - 1 && xVar.d0(iA0)) ? xVar.c0(iA0) : iC0 + 1;
                            s3 s3Var = new s3();
                            xVar.I(iC0, s3Var);
                            vVar.D(0, s3Var);
                            xVar.I(iC02, s3Var);
                            vVar.D(1, s3Var);
                            m0(iF, a4Var.f5403c);
                        }
                    }
                    iC0++;
                }
            }
        }
    }

    public final void d(int i5, y yVar) {
        this.f5612e.v(yVar, 0, yVar.f5779d.f);
        this.f5613g = (w0.b) this.f.F(0);
        int I = I(i5);
        int i6 = yVar.f5779d.f;
        for (int i7 = 0; i7 < i6; i7++) {
            J(I, -1, null);
        }
    }

    public final void h0(int i5, int i6, int i7) {
        e eVar = this.f5621p.get(i6);
        int iD = this.f5619m.d(i5, 0);
        int i8 = eVar.f5460c;
        int i9 = this.f5620n.f5405c;
        if (i8 < i9) {
            eVar.h(i9, -1.0d);
        }
        eVar.f5459a[iD] = i7;
    }

    public final int i() {
        if (this.f5621p == null) {
            this.f5621p = new ArrayList<>(0);
        }
        for (int i5 = 0; i5 < this.f5621p.size(); i5++) {
            if (this.f5621p.get(i5) == null) {
                this.f5621p.set(i5, new e(0));
                return i5;
            }
        }
        this.f5621p.add(new e(0));
        return this.f5621p.size() - 1;
    }

    public final int j() {
        if (this.f5618l == null) {
            this.f5618l = new ArrayList<>(0);
        }
        for (int i5 = 0; i5 < this.f5618l.size(); i5++) {
            if (this.f5618l.get(i5) == null) {
                this.f5618l.set(i5, new e(0, -1));
                return i5;
            }
        }
        this.f5618l.add(new e(0, -1));
        return this.f5618l.size() - 1;
    }

    public final int k(double d5) {
        int iN;
        int i5;
        double dG;
        int iU;
        int i6;
        double dG2;
        int iS = this.f5609b;
        boolean z5 = false;
        int i7 = 0;
        while (true) {
            int i8 = -1;
            if (iS == -1) {
                return i7;
            }
            if (q.p(q(iS))) {
                boolean z6 = q(iS) == 1736;
                int iM = m(iS);
                while (iM != i8) {
                    int iN2 = n(iM);
                    int i9 = 0;
                    while (i9 < y(iM) / 2 && (iU = u(iN2)) != i8) {
                        int iF = F(iN2);
                        z3 z3VarD = D(iF);
                        if (z3VarD != null) {
                            i6 = i7;
                            dG2 = z3VarD.g();
                        } else {
                            int iF2 = F(iU);
                            z zVar = this.f;
                            s3 s3VarH = zVar.H(iF);
                            s3 s3VarH2 = zVar.H(iF2);
                            i6 = i7;
                            s3VarH.f5730a -= s3VarH2.f5730a;
                            s3VarH.f5731c -= s3VarH2.f5731c;
                            dG2 = s3VarH.g();
                        }
                        if (dG2 <= d5) {
                            i7 = dG2 == 0.0d ? i6 == 0 ? -1 : i6 : 1;
                            if (iU != this.f5619m.d(iM, 5)) {
                                t0(iU, iN2);
                                S(iU, true);
                            }
                        } else {
                            iN2 = u(iN2);
                            i7 = i6;
                        }
                        i9++;
                        z5 = false;
                        i8 = -1;
                    }
                    int iN3 = n(iM);
                    if (K(iM)) {
                        iN = iN3;
                    } else {
                        iN = iN3;
                        iN3 = this.f5619m.d(iM, 5);
                    }
                    while (true) {
                        if (y(iM) <= 0) {
                            break;
                        }
                        int iB = B(iN3);
                        if (iB != i8) {
                            int iF3 = F(iB);
                            z3 z3VarD2 = D(iF3);
                            if (z3VarD2 != null) {
                                i5 = iM;
                                dG = z3VarD2.g();
                            } else {
                                int iF4 = F(iN3);
                                z zVar2 = this.f;
                                s3 s3VarH3 = zVar2.H(iF4);
                                s3 s3VarH4 = zVar2.H(iF3);
                                i5 = iM;
                                s3VarH3.f5730a -= s3VarH4.f5730a;
                                s3VarH3.f5731c -= s3VarH4.f5731c;
                                dG = s3VarH3.g();
                            }
                            if (dG <= d5) {
                                if (dG != 0.0d) {
                                    i7 = 1;
                                } else if (i7 == 0) {
                                    i7 = -1;
                                }
                                t0(iB, iN3);
                                S(iB, z5);
                                iM = i5;
                                if (iN == iB) {
                                    iN = n(iM);
                                }
                            } else {
                                iM = i5;
                                int iB2 = B(iN3);
                                if (iB2 == iN) {
                                    break;
                                }
                                iN3 = iB2;
                            }
                            i8 = -1;
                        } else {
                            S(iN3, true);
                            if (i7 == 0) {
                                i7 = -1;
                            }
                        }
                    }
                    int iY = y(iM);
                    if (!z6 ? iY < 2 : iY < 3) {
                        iM = t(iM);
                    } else {
                        iM = P(iM);
                        if (iY > 0) {
                            i7 = 1;
                        } else if (i7 == 0) {
                            i7 = -1;
                        }
                    }
                    i8 = -1;
                }
            }
            iS = s(iS);
        }
    }

    public final o l() {
        o oVar = new o();
        oVar.n();
        b bVarO = O();
        s3 s3Var = new s3();
        int iA = bVarO.a();
        boolean z5 = true;
        while (iA != -1) {
            G(iA, s3Var);
            if (z5) {
                oVar.i(s3Var.f5730a, s3Var.f5731c);
            } else {
                double d5 = s3Var.f5730a;
                double d6 = s3Var.f5731c;
                if (oVar.f5666a > d5) {
                    oVar.f5666a = d5;
                } else if (oVar.f5668d < d5) {
                    oVar.f5668d = d5;
                }
                if (oVar.f5667c > d6) {
                    oVar.f5667c = d6;
                } else if (oVar.f5669e < d6) {
                    oVar.f5669e = d6;
                }
            }
            iA = bVarO.a();
            z5 = false;
        }
        return oVar;
    }

    public final void m0(int i5, z3 z3Var) {
        if (this.f5616j == null) {
            if (z3Var == null) {
                return;
            }
            this.f5616j = new ArrayList<>();
            int i6 = this.f.f;
            for (int i7 = 0; i7 < i6; i7++) {
                this.f5616j.add(null);
            }
        }
        this.f5616j.set(i5, z3Var);
    }

    public final void n0(int i5, int i6, int i7) {
        e eVar = this.f5618l.get(i6);
        int iF = F(i5);
        int i8 = eVar.f5460c;
        int i9 = this.f.f;
        if (i8 < i9) {
            eVar.h(i9, -1.0d);
        }
        eVar.f5459a[iF] = i7;
    }

    public final q o(int i5) {
        q t3Var;
        int i6;
        q qVar;
        e eVar;
        g gVar;
        int i7;
        int i8;
        int i9;
        int iQ = q(i5);
        o4 o4VarF = this.f5612e.f5779d.f5687a;
        if (o4VarF == null) {
            o4VarF = c.a.F();
        }
        if (iQ == 33) {
            t3Var = new t3(o4VarF);
        } else if (iQ == 197) {
            t3Var = new p(o4VarF);
        } else if (iQ == 322) {
            t3Var = new v(o4VarF);
        } else if (iQ == 550) {
            t3Var = new y(o4VarF);
        } else if (iQ == 1607) {
            t3Var = new w3(o4VarF);
        } else {
            if (iQ != 1736) {
                throw new r("invalid argument.");
            }
            t3Var = new v3(o4VarF);
        }
        int iA = A(i5);
        if (iA == 0) {
            return t3Var;
        }
        boolean zP = q.p(iQ);
        int[] iArr = o4.f5673l;
        int i10 = 16777215;
        if (!zP) {
            q qVar2 = t3Var;
            if (iQ != 550) {
                return qVar2;
            }
            z zVar = (z) qVar2.b();
            o4 o4VarJ = qVar2.j();
            zVar.y(iA);
            int i11 = o4VarJ.f5674a;
            m mVar = this;
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = o4VarJ.f[i12];
                int i14 = iArr[i13];
                w0.a aVarF = zVar.F(i13);
                w0.a aVarF2 = mVar.f.F(i13);
                int iM = m(i5);
                int iY = mVar.y(iM);
                int iN = mVar.n(iM);
                for (int i15 = 0; i15 < iY; i15++) {
                    int iF = mVar.F(iN);
                    int i16 = 0;
                    while (i16 < i14) {
                        aVarF.k((i15 * i14) + i16, aVarF2.g((iF * i14) + i16));
                        i16++;
                        mVar = this;
                        zVar = zVar;
                    }
                    iN = mVar.u(iN);
                }
                zVar.N(i13, aVarF);
            }
            zVar.K(16777215);
            return qVar2;
        }
        x xVar = (x) t3Var.b();
        int iV = v(i5);
        int i17 = iV + 1;
        e eVar2 = new e(i17);
        g gVar2 = new g(i17, (byte) 0);
        o4 o4VarJ2 = t3Var.j();
        int i18 = o4VarJ2.f5674a;
        int i19 = 0;
        while (i19 < i18) {
            int i20 = o4VarJ2.f[i19];
            int i21 = iArr[i20];
            w0.a aVarB = w0.a.b(i20, iA);
            w0.a aVarF3 = this.f.F(i20);
            o4 o4Var = o4VarJ2;
            int iM2 = m(i5);
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            while (iM2 != -1) {
                x xVar2 = xVar;
                byte b6 = K(iM2) ? (byte) 1 : (byte) 0;
                if ((w(iM2) & 2) != 0) {
                    b6 = (byte) (b6 | 4);
                }
                if (b6 != 0) {
                    byte[] bArr = gVar2.f5493a;
                    bArr[i22] = (byte) (b6 | bArr[i22]);
                }
                int iY2 = y(iM2);
                int i25 = i22 + 1;
                int i26 = iV;
                eVar2.f5459a[i22] = i23;
                int i27 = i23 + iY2;
                if (i20 == 0) {
                    w0.b bVar = (w0.b) aVarF3;
                    eVar = eVar2;
                    w0.b bVar2 = (w0.b) aVarB;
                    gVar = gVar2;
                    s3 s3Var = new s3();
                    i7 = i25;
                    int i28 = i24;
                    i8 = i18;
                    int iN2 = n(iM2);
                    while (i28 < i27) {
                        int i29 = i19;
                        bVar.l(F(iN2) * 2, s3Var);
                        int i30 = i28 * 2;
                        w0.b bVar3 = bVar;
                        double[] dArr = bVar2.f5404a;
                        dArr[i30] = s3Var.f5730a;
                        dArr[i30 + 1] = s3Var.f5731c;
                        iN2 = u(iN2);
                        i28++;
                        i19 = i29;
                        bVar = bVar3;
                        t3Var = t3Var;
                        iA = iA;
                    }
                    i6 = iA;
                    qVar = t3Var;
                    i24 = i28;
                    i9 = i19;
                } else {
                    i6 = iA;
                    qVar = t3Var;
                    eVar = eVar2;
                    gVar = gVar2;
                    i7 = i25;
                    i8 = i18;
                    i9 = i19;
                    int iN3 = n(iM2);
                    int i31 = i24;
                    while (i31 < i27) {
                        int iF2 = F(iN3);
                        for (int i32 = 0; i32 < i21; i32++) {
                            aVarB.k((i31 * i21) + i32, aVarF3.g((iF2 * i21) + i32));
                        }
                        iN3 = u(iN3);
                        i31++;
                    }
                    i24 = i31;
                }
                iM2 = t(iM2);
                eVar2 = eVar;
                gVar2 = gVar;
                iV = i26;
                i18 = i8;
                i22 = i7;
                i19 = i9;
                t3Var = qVar;
                iA = i6;
                i23 = i27;
                xVar = xVar2;
            }
            xVar.N(i20, aVarB);
            eVar2.f5459a[iV] = iA;
            i19++;
            o4VarJ2 = o4Var;
            i10 = 16777215;
        }
        xVar.o = gVar2;
        xVar.K(i10);
        xVar.f5755n = eVar2;
        xVar.K(i10);
        xVar.K(i10);
        return t3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0(int i5, e eVar) {
        e eVar2;
        boolean z5;
        e eVar3;
        if (this.f5624s == null) {
            this.f5624s = new h();
        }
        h hVar = this.f5624s;
        int i6 = i5 + 0;
        if (i6 < 32) {
            hVar.getClass();
        } else {
            double d5 = Double.NEGATIVE_INFINITY;
            double d6 = Double.POSITIVE_INFINITY;
            int i7 = 0;
            while (true) {
                eVar2 = hVar.f5499b;
                z5 = true;
                eVar3 = hVar.f5498a;
                if (i7 >= i5) {
                    break;
                }
                try {
                    int i8 = eVar.f5459a[i7];
                    s3 s3Var = new s3();
                    G(i8, s3Var);
                    double d7 = s3Var.f5731c;
                    if (d7 < d6) {
                        d6 = d7;
                    }
                    if (d7 > d5) {
                        d5 = d7;
                    }
                    i7++;
                } catch (Exception unused) {
                    eVar3.s(0);
                    eVar2.s(0);
                }
                eVar3.s(0);
                eVar2.s(0);
                if (!z5) {
                    int i9 = eVar3.f5460c;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < i9) {
                        int i12 = eVar3.f5459a[i10];
                        if (i12 > i11) {
                            eVar.l(i11 + 0, 0 + i12, new a(this));
                        }
                        i10++;
                        i11 = i12;
                    }
                    if (eVar3.f5460c > 100) {
                        eVar3.s(0);
                        eVar2.s(0);
                        return;
                    }
                    return;
                }
            }
            if (hVar.a(i6, d6, d5, i6)) {
                for (int i13 = 0; i13 < i5; i13++) {
                    int i14 = eVar.f5459a[i13];
                    s3 s3Var2 = new s3();
                    G(i14, s3Var2);
                    int i15 = (int) ((s3Var2.f5731c - hVar.f5500c) / hVar.f5501d);
                    int[] iArr = eVar3.f5459a;
                    iArr[i15] = iArr[i15] + 1;
                    eVar2.f5459a[i13 + 0] = i14;
                }
                int[] iArr2 = eVar3.f5459a;
                int i16 = iArr2[0];
                iArr2[0] = 0;
                int i17 = eVar3.f5460c;
                for (int i18 = 1; i18 < i17; i18++) {
                    int[] iArr3 = eVar3.f5459a;
                    int i19 = iArr3[i18];
                    iArr3[i18] = i16;
                    i16 += i19;
                }
                for (int i20 = 0; i20 < i5; i20++) {
                    int i21 = eVar2.f5459a[i20 + 0];
                    s3 s3Var3 = new s3();
                    G(i21, s3Var3);
                    int i22 = (int) ((s3Var3.f5731c - hVar.f5500c) / hVar.f5501d);
                    int[] iArr4 = eVar3.f5459a;
                    int i23 = iArr4[i22];
                    eVar.f5459a[i23 + 0] = i21;
                    iArr4[i22] = i23 + 1;
                }
                z5 = false;
            }
            if (!z5) {
            }
        }
        eVar.l(0, i5, new a(this));
    }

    public final t3 r() {
        if (this.t == null) {
            this.t = new t3(this.f.f5687a);
        }
        return this.t;
    }

    public final int r0(int i5, double[] dArr, int i6) {
        double dG;
        int i7;
        int i8;
        int i9;
        int i10;
        double d5;
        m mVar = this;
        int i11 = i6;
        int iU = u(i5);
        if (iU == -1) {
            throw r.a();
        }
        int iF = F(i5);
        int iF2 = mVar.F(iU);
        z3 z3VarD = mVar.D(iF);
        if (z3VarD == null) {
            z zVar = mVar.f;
            s3 s3VarH = zVar.H(iF);
            s3 s3VarH2 = zVar.H(iF2);
            s3VarH.f5730a -= s3VarH2.f5730a;
            s3VarH.f5731c -= s3VarH2.f5731c;
            dG = s3VarH.g();
        } else {
            dG = z3VarD.g();
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            double d6 = dArr[i12];
            if (0.0d < d6) {
                i9 = i12;
                if (d6 < 1.0d) {
                    double dP = z3VarD != null ? dG > 0.0d ? z3VarD.P(d6) / dG : 0.0d : d6;
                    z zVar2 = mVar.f;
                    t3 t3VarR = r();
                    if (iF >= 0) {
                        int i14 = zVar2.f;
                        if (iF < i14) {
                            if (iF2 < 0 || iF2 >= i14) {
                                throw new r("index out of bounds.");
                            }
                            zVar2.C();
                            t3VarR.f(zVar2.f5687a);
                            m mVar2 = mVar;
                            int i15 = 0;
                            while (true) {
                                o4 o4Var = zVar2.f5687a;
                                if (i15 >= o4Var.f5674a) {
                                    break;
                                }
                                int i16 = o4Var.f[i15];
                                int i17 = o4.f5673l[i16];
                                int i18 = 0;
                                while (i18 < i17) {
                                    t3VarR.x(v.a.k(zVar2.f5406d[i15].g((i17 * iF) + i18), zVar2.f5406d[i15].g((i17 * iF2) + i18), dP), i16, i18);
                                    i18++;
                                    mVar2 = this;
                                    iU = iU;
                                    iF = iF;
                                }
                                i15++;
                                i11 = i6;
                            }
                            int iJ = mVar2.J(x(i5), iU, r());
                            i13++;
                            if (z3VarD != null) {
                                v vVarE = z3VarD.E(0.0d, d6);
                                int iF3 = mVar2.F(mVar2.B(iJ));
                                mVar2.m0(iF3, vVarE);
                                mVar2.p0(iJ, vVarE.H());
                                i10 = i9;
                                if (i10 != i11 - 1) {
                                    d5 = 1.0d;
                                    if (dArr[i10 + 1] == 1.0d) {
                                    }
                                } else {
                                    d5 = 1.0d;
                                }
                                mVar2.m0(iF3, z3VarD.E(d6, d5));
                            } else {
                                i10 = i9;
                            }
                            i7 = iU;
                            i8 = iF;
                            i9 = i10;
                        }
                    } else {
                        zVar2.getClass();
                    }
                    throw new r("index out of bounds.");
                }
                i7 = iU;
                i8 = iF;
            } else {
                i7 = iU;
                i8 = iF;
                i9 = i12;
            }
            i12 = i9 + 1;
            mVar = this;
            i11 = i6;
            iU = i7;
            iF = i8;
        }
        return i13;
    }

    public final void s0(int i5, b4 b4Var, int i6, boolean z5) {
        z3 z3Var;
        z3 z3Var2;
        if (z5) {
            int iU = u(i5);
            if (iU == -1) {
                throw r.a();
            }
            t3 t3VarR = r();
            int iX = x(i5);
            int iC = b4Var.c(i6);
            int iJ = i5;
            for (int i7 = 0; i7 < iC; i7++) {
                int iF = F(iJ);
                int iU2 = u(iJ);
                z3 z3VarB = b4Var.b(i6, i7);
                if (i7 == 0) {
                    z3VarB.w(0, t3VarR);
                    i0(iJ, t3VarR);
                }
                if (androidx.activity.b.e(z3VarB.m()) == 322) {
                    z3Var2 = null;
                } else {
                    q qVarI = z3VarB.i();
                    z3VarB.h(qVarI);
                    z3Var2 = (z3) qVarI;
                }
                m0(iF, z3Var2);
                z3VarB.w(1, t3VarR);
                if (i7 < iC - 1) {
                    iJ = J(iX, iU2, t3VarR);
                } else {
                    i0(iU, t3VarR);
                }
            }
            return;
        }
        int iU3 = u(i5);
        if (iU3 == -1) {
            throw r.a();
        }
        t3 t3VarR2 = r();
        int iX2 = x(i5);
        int iC2 = b4Var.c(i6);
        int iJ2 = i5;
        for (int i8 = 0; i8 < iC2; i8++) {
            int iF2 = F(iJ2);
            int iU4 = u(iJ2);
            z3 z3VarB2 = b4Var.b(i6, (iC2 - i8) - 1);
            if (i8 == 0) {
                z3VarB2.w(1, t3VarR2);
                i0(iJ2, t3VarR2);
            }
            if (androidx.activity.b.e(z3VarB2.m()) == 322) {
                z3Var = null;
            } else {
                q qVarI2 = z3VarB2.i();
                z3VarB2.h(qVarI2);
                z3Var = (z3) qVarI2;
            }
            m0(iF2, z3Var);
            z3VarB2.w(0, t3VarR2);
            if (i8 < iC2 - 1) {
                iJ2 = J(iX2, iU4, t3VarR2);
            } else {
                i0(iU3, t3VarR2);
            }
        }
    }

    public final int z(int i5, int i6) {
        int iD = this.f5619m.d(i5, 0);
        e eVar = this.f5621p.get(i6);
        if (iD < eVar.f5460c) {
            return eVar.f5459a[iD];
        }
        return -1;
    }

    public final int E(int i5, int i6) {
        int iF = F(i5);
        e eVar = this.f5618l.get(i6);
        if (iF < eVar.f5460c) {
            return eVar.f5459a[iF];
        }
        return -1;
    }

    public final void G(int i5, s3 s3Var) {
        s3 s3VarH = this.f.H(F(i5));
        s3Var.getClass();
        s3Var.f5730a = s3VarH.f5730a;
        s3Var.f5731c = s3VarH.f5731c;
    }

    public final boolean N(int i5, v vVar) {
        int iU = u(i5);
        if (iU == -1) {
            return false;
        }
        if (!this.f5615i) {
            s3 s3Var = new s3();
            G(i5, s3Var);
            vVar.D(0, s3Var);
            G(iU, s3Var);
            vVar.D(1, s3Var);
        } else {
            t3 t3Var = new t3();
            this.f.G(F(i5), t3Var);
            vVar.B(0, t3Var);
            this.f.G(F(iU), t3Var);
            vVar.B(1, t3Var);
        }
        return true;
    }

    public final int S(int i5, boolean z5) {
        int i6;
        int i7;
        int iX = x(i5);
        int iB = B(i5);
        int iU = u(i5);
        if (iB != -1) {
            e0(iB, iU);
        }
        int iY = y(iX);
        if (i5 == n(iX)) {
            if (iY > 1) {
                i7 = iU;
            } else {
                i7 = -1;
            }
            Y(iX, i7);
        }
        if (iU != -1) {
            k0(iU, iB);
        }
        if (i5 == this.f5619m.d(iX, 5)) {
            if (iY > 1) {
                i6 = iB;
            } else {
                i6 = -1;
            }
            c0(iX, i6);
        }
        if (iB != -1 && iU != -1) {
            int iF = F(iB);
            int iF2 = F(iU);
            if (z5) {
                z3 z3VarD = D(iF);
                if (z3VarD != null) {
                    s3 s3Var = new s3();
                    this.f.I(iF2, s3Var);
                    z3VarD.D(1, s3Var);
                }
            } else {
                z3 z3VarD2 = D(F(i5));
                m0(iF, z3VarD2);
                if (z3VarD2 != null) {
                    z3VarD2.D(0, this.f.H(iF));
                }
            }
        }
        f0(iX, iY - 1);
        int iP = p(iX);
        a0(iP, A(iP) - 1);
        this.f5611d.b(i5);
        this.f5608a--;
        return iU;
    }

    public final void T(int i5, boolean z5) {
        int iB = B(i5);
        int iU = u(i5);
        if (iB != -1) {
            e0(iB, iU);
        }
        if (iU != -1) {
            k0(iU, iB);
        }
        if (iB != -1 && iU != -1) {
            int iF = F(iB);
            int iF2 = F(iU);
            if (z5) {
                z3 z3VarD = D(iF);
                if (z3VarD != null) {
                    s3 s3Var = new s3();
                    this.f.I(iF2, s3Var);
                    z3VarD.D(1, s3Var);
                }
            } else {
                z3 z3VarD2 = D(F(i5));
                m0(iF, z3VarD2);
                if (z3VarD2 != null) {
                    s3 s3Var2 = new s3();
                    this.f.I(iF, s3Var2);
                    z3VarD2.D(0, s3Var2);
                }
            }
        }
        this.f5611d.b(i5);
        this.f5608a--;
    }

    public final void U(int i5, boolean z5) {
        if (K(i5) == z5) {
            return;
        }
        if (y(i5) > 0) {
            int iN = n(i5);
            int iD = this.f5619m.d(i5, 5);
            if (z5) {
                e0(iD, iN);
                k0(iN, iD);
            } else {
                e0(iD, -1);
                k0(iN, -1);
            }
            m0(F(iD), null);
        }
        this.f5619m.h(i5, 6, (z5 ? 1 : 0) | ((w(i5) | 1) - 1));
    }

    public final void V(int i5, boolean z5) {
        int i6 = 2;
        int iW = (w(i5) | 2) - 2;
        if (!z5) {
            i6 = 0;
        }
        this.f5619m.h(i5, 6, iW | i6);
    }

    public final int a(q qVar) {
        int iM = qVar.m();
        if (q.p(androidx.activity.b.e(iM))) {
            w wVar = (w) qVar;
            int iH = h(wVar.m(), wVar.f5750d.f5687a);
            if (wVar.m() == 7) {
                W(iH, ((v3) wVar).f5750d.f5760u);
            }
            c(iH, wVar);
            return iH;
        }
        if (iM == 5) {
            y yVar = (y) qVar;
            int iH2 = h(5, yVar.f5779d.f5687a);
            d(iH2, yVar);
            return iH2;
        }
        throw r.a();
    }

    public final int h(int i5, o4 o4Var) {
        boolean z5;
        int iE = androidx.activity.b.e(i5);
        if (this.f5622q == null) {
            this.f5622q = new h4(8);
        }
        int iF = this.f5622q.f();
        this.f5622q.h(iF, 2, iE);
        this.f5622q.h(iF, 5, 0);
        this.f5622q.h(iF, 6, 0);
        h4 h4Var = this.f5622q;
        h4Var.h(iF, 7, h4Var.c(iF));
        if (this.f == null) {
            y yVar = new y(o4Var);
            this.f5612e = yVar;
            this.f = yVar.f5779d;
        } else {
            this.f5612e.q(o4Var);
        }
        o4 o4Var2 = this.f5612e.f5779d.f5687a;
        this.f5614h = o4Var2;
        if (o4Var2.f5674a > 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f5615i = z5;
        if (this.f5609b == -1) {
            this.f5609b = iF;
        } else {
            this.f5622q.h(iF, 0, this.f5610c);
            this.f5622q.h(this.f5610c, 1, iF);
        }
        this.f5610c = iF;
        return iF;
    }

    public final void i0(int i5, t3 t3Var) {
        int iF = F(i5);
        this.f.P(iF, t3Var);
        z3 z3VarD = D(iF);
        if (z3VarD != null) {
            z3VarD.B(0, t3Var);
        }
        int iB = B(i5);
        if (iB != -1 && D(F(iB)) != null) {
            z3VarD.B(1, t3Var);
        }
    }

    public final void l0(int i5, boolean z5) {
        int i6 = 4;
        int iW = (w(i5) | 4) - 4;
        if (!z5) {
            i6 = 0;
        }
        this.f5619m.h(i5, 6, iW | i6);
    }

    public final void o0(int i5, double d5, double d6) {
        int iF = F(i5);
        this.f.Q(iF, d5, d6);
        z3 z3VarD = D(iF);
        if (z3VarD != null) {
            z3VarD.f5802d = d5;
            z3VarD.f5803e = d6;
        }
        int iB = B(i5);
        if (iB != -1 && D(F(iB)) != null) {
            z3VarD.f = d5;
            z3VarD.f5804g = d6;
        }
    }

    public final void t0(int i5, int i6) {
        int iE;
        int iF = F(i5);
        int iF2 = F(i6);
        w0.b bVar = this.f5617k;
        if (bVar != null) {
            double[] dArr = bVar.f5404a;
            dArr[iF2] = dArr[iF];
        }
        ArrayList<e> arrayList = this.f5618l;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (this.f5618l.get(i7) != null && (iE = E(i5, i7)) != -1) {
                    n0(i6, i7, iE);
                }
            }
        }
    }
}
