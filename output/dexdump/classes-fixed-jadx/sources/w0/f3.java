package w0;

import java.util.ArrayList;
import w0.e;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o4 f5486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f5487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g4 f5488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f5489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5490e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f5491g;

    public static final class a extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f3 f5492a;

        public a(f3 f3Var) {
            this.f5492a = f3Var;
        }

        @Override // w0.e.a
        public final int a(int i5, int i6) {
            int iA = this.f5492a.a(i5, i6);
            return iA == 0 ? i5 < i6 ? -1 : 1 : iA;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q b(q qVar, f4 f4Var, boolean z5) {
        int i5;
        a0 a0VarK;
        double d5;
        double dAbs;
        double dMax;
        double dG;
        double dG2;
        e eVar;
        int iD;
        if (qVar.o()) {
            return qVar;
        }
        int iM = qVar.m();
        int i6 = 2;
        if (iM == 2) {
            return qVar;
        }
        int i7 = 0;
        double d6 = v.a.d(f4Var, qVar, false);
        int i8 = 1;
        if (iM == 4) {
            p pVar = (p) qVar;
            o oVar = new o();
            pVar.r(oVar);
            if (!oVar.g() && (oVar.f5668d - oVar.f5666a <= d6 || oVar.f5669e - oVar.f5667c <= d6)) {
                i7 = 1;
            }
            return i7 != 0 ? pVar.i() : qVar;
        }
        if ((androidx.activity.b.e(iM) & 256) != 0) {
            z3 z3Var = (z3) qVar;
            w3 w3Var = new w3(z3Var.f5687a);
            w3Var.f5750d.V(z3Var, true);
            return b(w3Var, f4Var, z5);
        }
        b0 b0Var = (b0) qVar.b();
        if (b0Var.w(1)) {
            i5 = -1;
        } else if (!b0Var.w(2)) {
            i5 = 0;
        } else if (b0Var.f5410i >= d6) {
            i5 = !b0Var.w(8) ? 2 : 1;
        }
        if (z5) {
            i5 = -1;
        }
        if (i5 == 2) {
            if (iM != 7 || ((v3) qVar).f5750d.f5760u == 0) {
                return qVar;
            }
            q qVarI = qVar.i();
            qVar.h(qVarI);
            ((v3) qVarI).f5750d.f5760u = 0;
            return qVarI;
        }
        f3 f3Var = new f3(qVar, f4Var, i5);
        double d7 = f3Var.f5489d;
        if (iM == 5) {
            int i9 = ((b0) f3Var.f5487b.b()).f;
            e eVar2 = new e(0);
            for (int i10 = 0; i10 < i9; i10++) {
                eVar2.m(i10);
            }
            eVar2.l(0, i9, new a(f3Var));
            boolean[] zArr = new boolean[i9];
            zArr[eVar2.f5459a[0]] = true;
            for (int i11 = 1; i11 < i9; i11++) {
                int[] iArr = eVar2.f5459a;
                int i12 = iArr[i11 - 1];
                int i13 = iArr[i11];
                if (f3Var.a(i12, i13) == 0) {
                    zArr[i13] = false;
                } else {
                    zArr[i13] = true;
                }
            }
            y yVar = (y) f3Var.f5487b.i();
            y yVar2 = (y) f3Var.f5487b;
            int i14 = 0;
            while (i7 < i9) {
                if (zArr[i7]) {
                    i8 = i7 + 1;
                } else {
                    if (i14 < i8) {
                        yVar.v(yVar2, i14, i8);
                    }
                    i14 = i7 + 1;
                }
                i7++;
            }
            if (i14 < i8) {
                yVar.v(yVar2, i14, i8);
            }
            yVar.f5779d.O(d7, 2);
            return yVar;
        }
        if (iM != 6) {
            if (iM != 7) {
                throw r.a();
            }
            if (f3Var.f5487b.m() == 7) {
                q qVar2 = f3Var.f5487b;
                if (((v3) qVar2).f5750d.f5760u == 1) {
                    a0VarK = (a0) qVar2;
                    double d8 = f3Var.f5489d;
                    l4 l4Var = new l4();
                    if (!a0VarK.o()) {
                        m mVar = new m();
                        a0VarK = l4Var.k(mVar, mVar.a(a0VarK), d8, true, false);
                    }
                } else {
                    m mVar2 = new m();
                    f3Var.f5491g = mVar2;
                    mVar2.a(f3Var.f5487b);
                    m mVar3 = f3Var.f5491g;
                    if (mVar3.f5608a != 0) {
                        if (f3Var.f5490e != 1) {
                            k.a(mVar3, d7);
                        }
                        if (p.f.b(f3Var.f5487b.m(), 7)) {
                            m mVar4 = f3Var.f5491g;
                            e4.i(mVar4, mVar4.f5609b, false);
                        }
                    }
                    m mVar5 = f3Var.f5491g;
                    q qVarO = mVar5.o(mVar5.f5609b);
                    f3Var.f5487b = qVarO;
                    if (p.f.b(qVarO.m(), 7)) {
                        ((x) f3Var.f5487b.b()).U();
                        ((v3) f3Var.f5487b).f5750d.f5760u = 0;
                    }
                    ((b0) f3Var.f5487b.b()).O(d7, 2);
                    a0VarK = (a0) f3Var.f5487b;
                }
            }
            return (v3) a0VarK;
        }
        x xVar = (x) f3Var.f5487b.b();
        xVar.getClass();
        c4 c4Var = new c4(xVar);
        c4 c4Var2 = new c4(xVar);
        w3 w3Var2 = (w3) f3Var.f5487b.i();
        w3 w3Var3 = (w3) f3Var.f5487b;
        boolean zN = xVar.n(1);
        if (zN) {
            n nVarL = xVar.L(1, 0);
            if (nVarL.a()) {
                dAbs = 2.220446049250313E-14d;
                d5 = d7;
            } else {
                d5 = d7;
                dAbs = (Math.abs(nVarL.f5645c) + Math.abs(nVarL.f5644a) + 1.0d) * 2.220446049250313E-16d * 100.0d;
            }
            g4 g4Var = f3Var.f5488c;
            dMax = Math.max((g4Var != null ? g4Var.a() : 0.0d) * 1.1d, dAbs * 4.0d);
        } else {
            d5 = d7;
            dMax = 0.0d;
        }
        e eVar3 = new e(0);
        e eVar4 = new e(0);
        eVar3.r((xVar.f / 2) + 1);
        eVar4.r((xVar.f / 2) + 1);
        while (c4Var.f()) {
            double d9 = d5;
            c4Var2.f();
            if (xVar.b0(c4Var.f5426d) < i6) {
                d5 = d9;
            } else {
                c4Var2.f5428g = c4Var2.f5429h;
                c4Var2.f = -1;
                boolean z6 = true;
                while (c4Var.e()) {
                    v vVarG = c4Var.g();
                    int i15 = c4Var2.f5428g;
                    if (i15 == 0) {
                        throw new IndexOutOfBoundsException();
                    }
                    int i16 = i15 - 1;
                    c4Var2.f5428g = i16;
                    if (i16 != c4Var2.f) {
                        c4Var2.b();
                    }
                    v vVar = c4Var2.f5424b;
                    if (c4Var.d() > c4Var2.d()) {
                        break;
                    }
                    if (z6) {
                        eVar3.m(c4Var.d());
                        eVar4.m(c4Var2.c());
                        z6 = false;
                    }
                    int iN = eVar3.n();
                    int iC = c4Var.c();
                    w3 w3Var4 = w3Var3;
                    w3 w3Var5 = w3Var2;
                    if (iC - iN > 1) {
                        s3 s3Var = new s3();
                        s3Var.j(xVar.H(iN), xVar.H(iC));
                        dG = s3Var.g();
                    } else {
                        dG = vVarG.g();
                    }
                    int iN2 = eVar4.n();
                    int iD2 = c4Var2.d();
                    e eVar5 = eVar4;
                    c4 c4Var3 = c4Var2;
                    if (iD2 - iN2 > 1) {
                        s3 s3Var2 = new s3();
                        s3Var2.j(xVar.H(iN2), xVar.H(iD2));
                        dG2 = s3Var2.g();
                    } else {
                        dG2 = vVar.g();
                    }
                    if (dG <= d9) {
                        if (zN) {
                            if (Math.abs(vVarG.x(1, 1, 0) - xVar.E(1, eVar3.n(), 0)) > dMax) {
                                eVar3.m(c4Var.c());
                            }
                        }
                    }
                    if (dG2 > d9) {
                        iD = c4Var3.d();
                        eVar = eVar5;
                    } else {
                        eVar = eVar5;
                        if (zN) {
                            if (Math.abs(vVar.x(1, 1, 0) - xVar.E(1, eVar.n(), 0)) > dMax) {
                                iD = c4Var3.d();
                            }
                        }
                        w3Var2 = w3Var5;
                        eVar4 = eVar;
                        c4Var2 = c4Var3;
                        w3Var3 = w3Var4;
                    }
                    eVar.m(iD);
                    w3Var2 = w3Var5;
                    eVar4 = eVar;
                    c4Var2 = c4Var3;
                    w3Var3 = w3Var4;
                }
                if (eVar3.n() < eVar4.n()) {
                    if (eVar3.f5460c > eVar4.f5460c) {
                        eVar3.q();
                    }
                    if (eVar4.f5460c + eVar3.f5460c >= 2) {
                        t3 t3Var = new t3();
                        int i17 = eVar3.f5460c;
                        int i18 = 0;
                        while (i18 < i17) {
                            int i19 = i17;
                            w3Var3.f5750d.G(eVar3.f5459a[i18], t3Var);
                            if (i18 == 0) {
                                w3Var2.f5750d.e0(t3Var);
                            } else {
                                x xVar2 = w3Var2.f5750d;
                                xVar2.S();
                                xVar2.P(xVar2.f - 1, t3Var);
                            }
                            i18++;
                            i17 = i19;
                        }
                        for (int i20 = eVar4.f5460c - 1; i20 > 0; i20--) {
                            w3Var3.f5750d.G(eVar4.f5459a[i20], t3Var);
                            x xVar3 = w3Var2.f5750d;
                            xVar3.S();
                            xVar3.P(xVar3.f - 1, t3Var);
                        }
                        if (w3Var3.f5750d.d0(c4Var.f5426d)) {
                            w3Var2.f5750d.X();
                        } else if (eVar4.f5460c > 0) {
                            w3Var3.f5750d.G(eVar4.f5459a[0], t3Var);
                            x xVar4 = w3Var2.f5750d;
                            xVar4.S();
                            xVar4.P(xVar4.f - 1, t3Var);
                        }
                    }
                    eVar3.t();
                    eVar4.t();
                    d5 = d9;
                    i6 = 2;
                } else if (eVar3.n() != eVar4.n()) {
                    eVar4.q();
                }
                eVar4.q();
                if (eVar4.f5460c + eVar3.f5460c >= 2) {
                }
                eVar3.t();
                eVar4.t();
                d5 = d9;
                i6 = 2;
            }
        }
        w3Var2.f5750d.O(d5, i6);
        return w3Var2;
    }

    public final int a(int i5, int i6) {
        if (i5 == i6) {
            return 0;
        }
        b0 b0Var = (b0) this.f5487b.b();
        s3 s3VarH = b0Var.H(i5);
        s3 s3VarH2 = b0Var.H(i6);
        double d5 = s3VarH.f5730a;
        double d6 = s3VarH2.f5730a;
        if (d5 < d6) {
            return -1;
        }
        if (d5 > d6) {
            return 1;
        }
        double d7 = s3VarH.f5731c;
        double d8 = s3VarH2.f5731c;
        if (d7 < d8) {
            return -1;
        }
        if (d7 > d8) {
            return 1;
        }
        for (int i7 = 1; i7 < this.f; i7++) {
            int i8 = this.f5486a.f[i7];
            int i9 = o4.f5673l[i8];
            for (int i10 = 0; i10 < i9; i10++) {
                double dE = b0Var.E(i8, i5, i10);
                double dE2 = b0Var.E(i8, i6, i10);
                if (dE < dE2) {
                    return -1;
                }
                if (dE > dE2) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public f3(q qVar, f4 f4Var, int i5) {
        o4 o4VarJ = qVar.j();
        this.f5486a = o4VarJ;
        this.f5487b = qVar;
        g4 g4Var = (g4) f4Var;
        this.f5488c = g4Var;
        v.a.d(g4Var, qVar, false);
        this.f5489d = v.a.d(g4Var, qVar, true);
        this.f5490e = i5;
        this.f = o4VarJ.f5674a;
        new ArrayList();
        new ArrayList();
        new t();
        new n4();
    }
}
