package w0;

import java.util.Arrays;
import w0.x3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m2 extends d2.w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d2.w f5632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d4 f5633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f4 f5634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f5635e;
    public q f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5636g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5639j = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5637h = -1;

    public static d4 l(o4 o4Var, int i5, q[] qVarArr) {
        int i6;
        if ((i5 & 1) != 0) {
            if (qVarArr[0] == null) {
                qVarArr[0] = new y(o4Var);
            }
            i6 = 1;
        } else {
            int i7 = 0;
            while (i7 < qVarArr.length - 1) {
                int i8 = i7 + 1;
                qVarArr[i7] = qVarArr[i8];
                i7 = i8;
            }
            i6 = 0;
        }
        if ((i5 & 2) != 0) {
            if (qVarArr[i6] == null) {
                qVarArr[i6] = new w3(o4Var);
            }
            i6++;
        } else {
            int i9 = i6;
            while (i9 < qVarArr.length - 1) {
                int i10 = i9 + 1;
                qVarArr[i9] = qVarArr[i10];
                i9 = i10;
            }
        }
        int i11 = i6;
        if ((i5 & 4) != 0) {
            if (qVarArr[i11] == null) {
                qVarArr[i11] = new v3(o4Var);
            }
            i11++;
        } else {
            int i12 = i11;
            while (i12 < qVarArr.length - 1) {
                int i13 = i12 + 1;
                qVarArr[i12] = qVarArr[i13];
                i12 = i13;
            }
        }
        if (i11 == 3) {
            return new d4(qVarArr);
        }
        q[] qVarArr2 = new q[i11];
        for (int i14 = 0; i14 < i11; i14++) {
            qVarArr2[i14] = qVarArr[i14];
        }
        return new d4(qVarArr2);
    }

    @Override // d2.w
    public final int d() {
        return this.f5637h;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0243  */
    @Override // d2.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q h() {
        int i5;
        boolean z5;
        m mVar;
        q qVar;
        double d5;
        int[] iArr;
        int i6;
        int i7;
        double d6;
        int i8;
        int i9;
        int i10;
        int i11;
        k4 k4Var;
        int iT;
        d4 d4VarL;
        int iP;
        q qVarI;
        m2 m2Var = this;
        if (m2Var.f5639j) {
            return null;
        }
        d4 d4Var = m2Var.f5633c;
        if (d4Var != null) {
            q qVarH = d4Var.h();
            if (qVarH != null) {
                return qVarH;
            }
            m2Var.f5633c = null;
        }
        d2.w wVar = m2Var.f5632b;
        q qVarH2 = wVar.h();
        if (qVarH2 == null) {
            return null;
        }
        m2Var.f5637h = wVar.d();
        q qVar2 = m2Var.f5635e;
        f4 f4Var = m2Var.f5634d;
        int i12 = m2Var.f5638i;
        if (i12 == -1) {
            q qVarN = m2Var.n(qVarH2);
            if (qVarN != null) {
                return qVarN;
            }
            double dC = v.a.c(f4Var, v.a.i(qVar2, qVarH2), true);
            o oVar = new o();
            qVar2.r(oVar);
            o oVar2 = new o();
            qVarH2.r(oVar2);
            double d7 = dC * 2.0d;
            oVar.e(d7, d7);
            oVar.f(oVar2);
            double d8 = dC * 100.0d;
            oVar.e(d8, d8);
            q qVarC = i.c(qVar2, oVar);
            q qVarC2 = i.c(qVarH2, oVar);
            o oVar3 = new o();
            qVarC2.r(oVar3);
            o oVar4 = new o();
            qVarC.r(oVar4);
            o oVar5 = new o();
            oVar5.m(oVar3);
            oVar5.j(oVar4);
            double dC2 = v.a.c(f4Var, oVar5, true);
            o oVar6 = new o();
            oVar6.m(oVar4);
            double dSqrt = Math.sqrt(2.0d) * 2.0d * dC2;
            oVar6.e(dSqrt, dSqrt);
            if (!oVar3.h(oVar6)) {
                if (qVarC2.k() <= qVarC.k()) {
                    qVarI = qVarC2.i();
                } else if (qVarC2.k() > qVarC.k()) {
                    qVarI = qVarC.i();
                }
                return l4.j(l4.i(qVarI), qVarC2);
            }
            l4 l4Var = new l4();
            m mVar2 = new m();
            int iA = mVar2.a(l4.i(qVarC2));
            int iA2 = mVar2.a(l4.i(qVarC));
            l4Var.o(mVar2, dC2);
            int iQ = l4Var.f5603a.f5565a.q(iA);
            int iQ2 = l4Var.f5603a.f5565a.q(iA2);
            int iL = q.l(iQ);
            int iL2 = q.l(iQ2);
            l4Var.e((l4Var.f5603a.k(iA) | l4Var.f5603a.k(iA2)) + 1);
            l4Var.f5607e[l4Var.f5603a.k(iA) | l4Var.f5603a.k(iA2)] = true;
            int i13 = l4Var.f5603a.f5565a.f5614h.f5674a > 1 ? iA : -1;
            if (iL == 2 && iL2 == 2) {
                iP = l4Var.r(iA, iA2, i13);
            } else if ((iL == 1 && iL2 > 0) || (iL2 == 1 && iL > 0)) {
                iP = l4Var.s(i13);
            } else {
                if (iL != 0 && iL2 != 0) {
                    throw r.a();
                }
                iP = l4Var.p();
            }
            q qVarJ = l4.j(mVar2.o(iP), qVarC2);
            if (!q.p(androidx.activity.b.e(qVarJ.m()))) {
                return qVarJ;
            }
            ((b0) qVarJ.b()).O(dC2, 2);
            if (qVarJ.m() != 7) {
                return qVarJ;
            }
            ((x) qVarJ.b()).U();
            return qVarJ;
        }
        q qVarN2 = m2Var.n(qVarH2);
        if (qVarN2 != null) {
            q[] qVarArr = new q[3];
            qVarArr[qVarN2.k()] = qVarN2;
            d4VarL = l(qVarH2.j(), i12, qVarArr);
        } else {
            double dC3 = v.a.c(f4Var, v.a.i(qVar2, qVarH2), true);
            o oVar7 = new o();
            qVar2.r(oVar7);
            double d9 = dC3 * 2.0d;
            oVar7.e(d9, d9);
            o oVar8 = new o();
            qVarH2.r(oVar8);
            oVar7.f(oVar8);
            double d10 = dC3 * 100.0d;
            oVar7.e(d10, d10);
            q qVarC3 = i.c(qVar2, oVar7);
            q qVarC4 = i.c(qVarH2, oVar7);
            q[] qVarArr2 = new q[3];
            o oVar9 = new o();
            qVarC4.r(oVar9);
            o oVar10 = new o();
            qVarC3.r(oVar10);
            o oVar11 = new o();
            oVar11.m(oVar9);
            oVar11.j(oVar10);
            double dC4 = v.a.c(f4Var, oVar11, true);
            o oVar12 = new o();
            oVar12.m(oVar10);
            double dSqrt2 = Math.sqrt(2.0d) * 2.0d * dC4;
            oVar12.e(dSqrt2, dSqrt2);
            if (oVar9.h(oVar12)) {
                l4 l4Var2 = new l4();
                m mVar3 = new m();
                int iA3 = mVar3.a(l4.i(qVarC4));
                int iA4 = mVar3.a(l4.i(qVarC3));
                l4Var2.o(mVar3, dC4);
                int iQ3 = l4Var2.f5603a.f5565a.q(iA3);
                int iQ4 = l4Var2.f5603a.f5565a.q(iA4);
                int iL3 = q.l(iQ3);
                int iL4 = q.l(iQ4);
                l4Var2.e((l4Var2.f5603a.k(iA4) | l4Var2.f5603a.k(iA3)) + 1);
                l4Var2.f5607e[l4Var2.f5603a.k(iA3) | l4Var2.f5603a.k(iA4)] = true;
                m mVar4 = l4Var2.f5603a.f5565a;
                if (mVar4.f5614h.f5674a > 1) {
                    i5 = iL3;
                    z5 = true;
                } else {
                    i5 = iL3;
                    z5 = false;
                }
                int i14 = z5 ? iA3 : -1;
                if (i5 == 2 && iL4 == 2) {
                    int iG = mVar4.g(7);
                    int iG2 = mVar4.g(6);
                    int iG3 = mVar4.g(5);
                    l4Var2.b();
                    d5 = dC4;
                    int iB = l4Var2.f5603a.b();
                    int iA5 = l4Var2.f5603a.a();
                    l4Var2.q(iA3, iA4, iG, i14, iB, iA5);
                    int iW = l4Var2.f5603a.f5568d;
                    while (true) {
                        if (iW == -1) {
                            break;
                        }
                        m mVar5 = mVar3;
                        q qVar3 = qVarC4;
                        int i15 = iG;
                        int i16 = l4Var2.f5603a.i(iW);
                        if (i16 == -1) {
                            i9 = iG3;
                            i10 = iG2;
                        } else {
                            int iN = i16;
                            while (true) {
                                int iU = l4Var2.f5603a.u(iN, iB);
                                k4 k4Var2 = l4Var2.f5603a;
                                i9 = iG3;
                                if ((k4Var2.u(k4Var2.t(iN), iB) | iU) == 2) {
                                    if (l4Var2.h(l4Var2.f5603a.p(iN))) {
                                        int I = mVar4.I(iG2);
                                        mVar4.b(I, l4Var2.d(l4Var2.n(iW, mVar4), i14));
                                        l4Var2.f5603a.F(iW, iA5);
                                        int iN2 = iN;
                                        while (true) {
                                            int iR = l4Var2.f5603a.r(iN2);
                                            i10 = iG2;
                                            mVar4.b(I, l4Var2.d(l4Var2.n(iR, mVar4), i14));
                                            int i17 = I;
                                            l4Var2.f5603a.J(iN2, iB, 1);
                                            k4 k4Var3 = l4Var2.f5603a;
                                            k4Var3.J(k4Var3.t(iN2), iB, 1);
                                            l4Var2.f5603a.F(iR, iA5);
                                            iN2 = l4Var2.f5603a.n(iN2);
                                            int iU2 = l4Var2.f5603a.u(iN2, iB);
                                            k4 k4Var4 = l4Var2.f5603a;
                                            if ((iU2 | k4Var4.u(k4Var4.t(iN2), iB)) != 2) {
                                                break;
                                            }
                                            if (!l4Var2.h(l4Var2.f5603a.p(iN2))) {
                                                i11 = 1;
                                                l4Var2.f5603a.J(iN2, iB, 1);
                                                k4Var = l4Var2.f5603a;
                                                iT = k4Var.t(iN2);
                                                break;
                                            }
                                            if (iN2 == iN) {
                                                break;
                                            }
                                            iG2 = i10;
                                            I = i17;
                                        }
                                    } else {
                                        i10 = iG2;
                                        i11 = 1;
                                        l4Var2.f5603a.J(iN, iB, 1);
                                        k4Var = l4Var2.f5603a;
                                        iT = k4Var.t(iN);
                                    }
                                    k4Var.J(iT, iB, i11);
                                } else {
                                    i10 = iG2;
                                }
                                k4 k4Var5 = l4Var2.f5603a;
                                iN = k4Var5.n(k4Var5.t(iN));
                                if (iN == i16) {
                                    break;
                                }
                                iG2 = i10;
                                iG3 = i9;
                            }
                        }
                        iW = l4Var2.f5603a.w(iW);
                        iG = i15;
                        iG2 = i10;
                        iG3 = i9;
                        qVarC4 = qVar3;
                        mVar3 = mVar5;
                    }
                    int iW2 = l4Var2.f5603a.f5568d;
                    qVar = qVarC4;
                    int I2 = -1;
                    for (i8 = -1; iW2 != i8; i8 = -1) {
                        k4 k4Var6 = l4Var2.f5603a;
                        int i18 = iG;
                        int iC = k4Var6.f5566b.c(iW2);
                        e eVar = k4Var6.f5577n.get(iA5);
                        m mVar6 = mVar3;
                        if ((eVar.f5460c <= iC ? -1 : eVar.f5459a[iC]) != 1 && l4Var2.h(l4Var2.f5603a.f5566b.d(iW2, 1))) {
                            if (I2 == -1) {
                                I2 = mVar4.I(iG3);
                            }
                            int iJ = l4Var2.f5603a.j(iW2);
                            if (iJ != -1) {
                                mVar4.b(I2, l4Var2.d(l4Var2.f5603a.x(iJ), i14));
                            }
                        }
                        iW2 = l4Var2.f5603a.w(iW2);
                        iG = i18;
                        mVar3 = mVar6;
                    }
                    l4Var2.f5603a.f5577n.set(iA5, null);
                    l4Var2.f5603a.d(iB);
                    e4.i(mVar4, iG, l4Var2.f);
                    iArr = new int[]{iG3, iG2, iG};
                    mVar = mVar3;
                } else {
                    mVar = mVar3;
                    qVar = qVarC4;
                    d5 = dC4;
                    if ((i5 == 1 && iL4 > 0) || (iL4 == 1 && i5 > 0)) {
                        int iG4 = mVar4.g(6);
                        int iG5 = mVar4.g(5);
                        int iB2 = l4Var2.f5603a.b();
                        int iA6 = l4Var2.f5603a.a();
                        int iW3 = l4Var2.f5603a.f5568d;
                        while (true) {
                            if (iW3 == -1) {
                                break;
                            }
                            int i19 = l4Var2.f5603a.i(iW3);
                            int iN3 = i19;
                            do {
                                if (l4Var2.f5603a.u(iN3, iB2) != 1 && l4Var2.h(l4Var2.c(iN3))) {
                                    l4Var2.m(iN3, iG4, iB2, iA6, i14);
                                }
                                k4 k4Var7 = l4Var2.f5603a;
                                iN3 = k4Var7.n(k4Var7.t(iN3));
                            } while (iN3 != i19);
                            iW3 = l4Var2.f5603a.w(iW3);
                        }
                        int iW4 = l4Var2.f5603a.f5568d;
                        int I3 = -1;
                        for (i6 = -1; iW4 != i6; i6 = -1) {
                            k4 k4Var8 = l4Var2.f5603a;
                            int iC2 = k4Var8.f5566b.c(iW4);
                            e eVar2 = k4Var8.f5577n.get(iA6);
                            if ((eVar2.f5460c <= iC2 ? -1 : eVar2.f5459a[iC2]) != 1 && l4Var2.h(l4Var2.f5603a.f5566b.d(iW4, 1))) {
                                if (I3 == -1) {
                                    I3 = mVar4.I(iG5);
                                }
                                int iJ2 = l4Var2.f5603a.j(iW4);
                                if (iJ2 != -1) {
                                    mVar4.b(I3, l4Var2.d(l4Var2.f5603a.x(iJ2), i14));
                                }
                            }
                            iW4 = l4Var2.f5603a.w(iW4);
                        }
                        l4Var2.f5603a.d(iB2);
                        l4Var2.f5603a.f5577n.set(iA6, null);
                        iArr = new int[]{iG5, iG4};
                    } else {
                        if (i5 != 0 && iL4 != 0) {
                            throw r.a();
                        }
                        iArr = new int[]{l4Var2.p()};
                        i7 = 0;
                        while (i7 < iArr.length) {
                            m mVar7 = mVar;
                            q qVar4 = qVar;
                            q qVarJ2 = l4.j(mVar7.o(iArr[i7]), qVar4);
                            if (q.p(androidx.activity.b.e(qVarJ2.m()))) {
                                d6 = d5;
                                ((b0) qVarJ2.b()).O(d6, 2);
                                if (androidx.activity.b.e(qVarJ2.m()) == 1736) {
                                    ((x) qVarJ2.b()).U();
                                }
                            } else {
                                d6 = d5;
                            }
                            qVarArr2[qVarJ2.k()] = qVarJ2;
                            i7++;
                            mVar = mVar7;
                            qVar = qVar4;
                            d5 = d6;
                        }
                        d4VarL = l(qVarH2.j(), i12, qVarArr2);
                        m2Var = this;
                    }
                }
                i7 = 0;
                while (i7 < iArr.length) {
                }
                d4VarL = l(qVarH2.j(), i12, qVarArr2);
                m2Var = this;
            } else {
                if (qVarC4.k() <= qVarC3.k()) {
                    q qVarJ3 = l4.j(l4.i(qVarC4.i()), qVarC4);
                    qVarArr2[qVarJ3.k()] = qVarJ3;
                } else if (qVarC4.k() > qVarC3.k()) {
                    q qVarJ4 = l4.j(l4.i(qVarC3.i()), qVarC4);
                    qVarArr2[qVarJ4.k()] = qVarJ4;
                }
                d4VarL = l(qVarH2.j(), i12, qVarArr2);
                m2Var = this;
            }
        }
        m2Var.f5633c = d4VarL;
        return d4VarL.h();
    }

    public final w3 m(w3 w3Var, v3 v3Var) {
        v3 v3Var2;
        double d5;
        c4 c4Var;
        x3 x3Var;
        w3 w3Var2;
        x xVar;
        x xVar2;
        x3.b bVar;
        c4 c4Var2;
        a4 a4Var;
        int i5;
        char c6;
        x3 x3Var2;
        int iD;
        double d6;
        int i6;
        x3.b bVar2;
        double d7;
        x xVar3;
        x xVar4;
        v3 v3Var3;
        int iD2;
        char c7;
        char c8;
        c4 c4Var3;
        int i7;
        double d8;
        v vVar;
        v vVar2;
        char c9;
        boolean z5;
        a4 a4Var2;
        int i8;
        x xVar5;
        v3 v3Var4;
        x xVar6;
        int i9;
        char c10;
        int i10;
        int iC0;
        c4 c4Var4;
        v3 v3Var5;
        double d9;
        int i11;
        h4 h4Var;
        v3 v3Var6 = v3Var;
        x xVar7 = w3Var.f5750d;
        x xVar8 = v3Var6.f5750d;
        double d10 = v.a.d(this.f5634d, v3Var6, false);
        o oVar = new o();
        xVar8.r(oVar);
        o oVar2 = new o();
        xVar7.r(oVar2);
        double d11 = 2.0d * d10;
        oVar2.e(d11, d11);
        oVar.f(oVar2);
        double d12 = 10.0d * d10;
        oVar.e(d12, d12);
        w3 w3Var3 = (w3) i.c(w3Var, oVar);
        x xVar9 = w3Var3.f5750d;
        e eVar = new e(0);
        if (v3Var6.f5750d.f > 5) {
            v3Var6 = (v3) i.c(v3Var6, oVar);
            xVar8 = v3Var6.f5750d;
            xVar8.getClass();
        }
        int iY = xVar9.f;
        if (!xVar9.f5751j) {
            iY -= xVar9.Y();
            int iY2 = xVar9.Y();
            for (int i12 = 0; i12 < iY2; i12++) {
                if (xVar9.d0(i12)) {
                    iY++;
                }
            }
        }
        int i13 = xVar9.f;
        int i14 = xVar8.f;
        double d13 = i13 + i14;
        if (((double) iY) * ((double) i14) > Math.log(d13) * d13 * 4.0d) {
            return null;
        }
        c4 c4Var5 = new c4(xVar8);
        int i15 = -1;
        if (xVar8.f > 20) {
            o oVar3 = new o();
            xVar8.s(oVar3);
            x3 x3Var3 = new x3(oVar3);
            c4 c4Var6 = new c4(xVar8);
            o oVar4 = new o();
            int i16 = -1;
            boolean z6 = false;
            while (c4Var6.f()) {
                int iF = i16;
                while (true) {
                    if (!c4Var6.e()) {
                        i16 = iF;
                        break;
                    }
                    v vVarG = c4Var6.g();
                    int iD3 = c4Var6.d();
                    vVarG.r(oVar4);
                    int i17 = x3Var3.f5766h;
                    h4 h4Var2 = x3Var3.f5763d;
                    if (i17 == i15) {
                        int iF2 = h4Var2.f();
                        x3Var3.f5766h = iF2;
                        x3Var3.j(iF2, 0);
                        c4Var4 = c4Var5;
                        h4Var2.h(x3Var3.f5766h, 7, 0);
                        h4Var2.h(x3Var3.f5766h, 6, 0);
                    } else {
                        c4Var4 = c4Var5;
                    }
                    h4 h4Var3 = x3Var3.f5764e;
                    int iD4 = iF == -1 ? x3Var3.f5766h : h4Var3.d(iF, 3);
                    int iD5 = h4Var2.d(iD4, 6) >> 2;
                    o oVar5 = new o();
                    oVar5.m(x3Var3.f5761a);
                    if (iD4 == x3Var3.f5766h) {
                        v3Var5 = v3Var6;
                        d9 = d10;
                    } else {
                        v3Var5 = v3Var6;
                        e eVar2 = new e(0);
                        d9 = d10;
                        int iD6 = iD4;
                        do {
                            eVar2.m(h4Var2.d(iD6, 6) & 3);
                            iD6 = h4Var2.d(iD6, 9);
                        } while (iD6 != x3Var3.f5766h);
                        int i18 = eVar2.f5460c;
                        int i19 = 0;
                        while (i19 < i18) {
                            x xVar10 = xVar8;
                            h4 h4Var4 = h4Var2;
                            x3 x3Var4 = x3Var3;
                            c4 c4Var7 = c4Var6;
                            int iN = eVar2.n();
                            eVar2.q();
                            if (iN == 0) {
                                i11 = i18;
                                oVar5.f5666a = (oVar5.f5666a + oVar5.f5668d) * 0.5d;
                                h4Var = h4Var3;
                            } else {
                                i11 = i18;
                                if (iN == 1) {
                                    h4Var = h4Var3;
                                    oVar5.f5668d = (oVar5.f5666a + oVar5.f5668d) * 0.5d;
                                } else {
                                    h4Var = h4Var3;
                                    if (iN == 2) {
                                        oVar5.f5668d = (oVar5.f5666a + oVar5.f5668d) * 0.5d;
                                    } else {
                                        oVar5.f5666a = (oVar5.f5666a + oVar5.f5668d) * 0.5d;
                                    }
                                    oVar5.f5669e = (oVar5.f5667c + oVar5.f5669e) * 0.5d;
                                    i19++;
                                    xVar8 = xVar10;
                                    h4Var2 = h4Var4;
                                    x3Var3 = x3Var4;
                                    c4Var6 = c4Var7;
                                    i18 = i11;
                                    h4Var3 = h4Var;
                                }
                            }
                            oVar5.f5667c = (oVar5.f5667c + oVar5.f5669e) * 0.5d;
                            i19++;
                            xVar8 = xVar10;
                            h4Var2 = h4Var4;
                            x3Var3 = x3Var4;
                            c4Var6 = c4Var7;
                            i18 = i11;
                            h4Var3 = h4Var;
                        }
                    }
                    iF = x3Var3.f(iD3, oVar4, iD5, oVar5, iD4, false, -1);
                    if (iF != -1) {
                        o oVar6 = x3Var3.f5762c;
                        if (oVar6.g()) {
                            oVar6.m(oVar4);
                        } else {
                            oVar6.j(oVar4);
                        }
                    }
                    if (iF != -1) {
                        c4Var5 = c4Var4;
                        v3Var6 = v3Var5;
                        d10 = d9;
                        i15 = -1;
                    } else {
                        if (z6) {
                            throw r.a();
                        }
                        oVar3.n();
                        b bVar3 = (b) xVar8.f5406d[0];
                        s3 s3Var = new s3();
                        int i20 = 0;
                        while (i20 < xVar8.f) {
                            bVar3.l(i20 * 2, s3Var);
                            oVar3.i(s3Var.f5730a, s3Var.f5731c);
                            i20++;
                            xVar8 = xVar8;
                            h4Var2 = h4Var2;
                            x3Var3 = x3Var3;
                            c4Var6 = c4Var6;
                        }
                        if (xVar8.f5759s > 0) {
                            while (new c4(xVar8).f()) {
                            }
                        }
                        h4Var2.a(false);
                        h4Var3.a(false);
                        x3Var3.f.clear();
                        x3Var3.f5765g.t();
                        x3Var3.h(oVar3);
                        c4Var6.f = -1;
                        c4Var6.f5428g = -1;
                        c4Var6.f5429h = -1;
                        c4Var6.f5427e = 0;
                        c4Var6.f5426d = -1;
                        i16 = iF;
                        c4Var5 = c4Var4;
                        v3Var6 = v3Var5;
                        d10 = d9;
                        i15 = -1;
                        z6 = true;
                    }
                }
            }
            v3Var2 = v3Var6;
            d5 = d10;
            x3Var = x3Var3;
            c4Var = c4Var5;
        } else {
            v3Var2 = v3Var6;
            d5 = d10;
            c4Var = c4Var5;
            x3Var = null;
        }
        w3 w3Var4 = (w3) w3Var3.i();
        x xVar11 = w3Var4.f5750d;
        c4 c4Var8 = new c4(xVar9);
        double[] dArr = new double[9];
        b bVar4 = new b(0);
        a4 a4Var3 = new a4();
        boolean z7 = eVar.f5460c > 0;
        x3.b bVar5 = null;
        int i21 = 0;
        while (c4Var8.f()) {
            int i22 = c4Var8.f5426d;
            x3.b bVar6 = bVar5;
            int i23 = i21;
            char c11 = 0;
            int iD7 = -1;
            int i24 = 0;
            while (c4Var8.e()) {
                w3 w3Var5 = w3Var4;
                x xVar12 = xVar9;
                x xVar13 = xVar11;
                x3.b bVar7 = bVar6;
                c4 c4Var9 = c4Var;
                int i25 = z7 ? eVar.f5459a[i23] : -1;
                i23++;
                v vVarG2 = c4Var8.g();
                if (i25 < 0) {
                    if (x3Var != null) {
                        if (bVar7 == null) {
                            d6 = d5;
                            bVar7 = new x3.b(x3Var, vVarG2, d6);
                        } else {
                            d6 = d5;
                            bVar7.b(vVarG2, d6);
                        }
                        x3.b bVar8 = bVar7;
                        int iA = bVar8.a();
                        while (iA != -1) {
                            int i26 = iD7;
                            int i27 = x3Var.f.get(x3Var.f5764e.d(iA, 0)).f5768a;
                            int i28 = c4Var9.f5426d;
                            x xVar14 = c4Var9.f5430i;
                            x3 x3Var5 = x3Var;
                            if (i28 < 0 || i28 >= xVar14.Y() || i27 < (iC0 = xVar14.c0(c4Var9.f5426d)) || i27 >= xVar14.Z(c4Var9.f5426d)) {
                                int iA0 = xVar14.a0(i27);
                                c4Var9.f5427e = iA0 + 1;
                                c4Var9.f5426d = iA0;
                                c4Var9.f = -1;
                                c4Var9.f5428g = i27 - xVar14.c0(iA0);
                                c4Var9.f5429h = c4Var9.a(iA0);
                                xVar14.c0(c4Var9.f5426d);
                            } else {
                                c4Var9.f = -1;
                                c4Var9.f5428g = i27 - iC0;
                            }
                            int i29 = 0;
                            for (int iJ = vVarG2.J(c4Var9.g(), dArr, d6); i29 < iJ; iJ = iJ) {
                                double d14 = dArr[i29];
                                bVar4.m(bVar4.f5405c + 1);
                                bVar4.f5404a[bVar4.f5405c - 1] = d14;
                                i29++;
                            }
                            iA = bVar8.a();
                            iD7 = i26;
                            x3Var = x3Var5;
                        }
                        x3Var2 = x3Var;
                        bVar7 = bVar8;
                        iD = iD7;
                        i6 = 0;
                    } else {
                        x3Var2 = x3Var;
                        iD = iD7;
                        d6 = d5;
                        c4Var9.f = -1;
                        c4Var9.f5428g = -1;
                        c4Var9.f5429h = -1;
                        i6 = 0;
                        c4Var9.f5427e = 0;
                        c4Var9.f5426d = -1;
                        while (c4Var9.f()) {
                            c4 c4Var10 = c4Var9;
                            a4 a4Var4 = a4Var3;
                            double d15 = d6;
                            v vVar3 = vVarG2;
                            int i30 = i22;
                            x xVar15 = xVar12;
                            x xVar16 = xVar13;
                            v3 v3Var7 = v3Var2;
                            while (c4Var10.e()) {
                                v vVar4 = vVar3;
                                int iJ2 = vVar4.J(c4Var10.g(), dArr, d15);
                                int i31 = 0;
                                while (i31 < iJ2) {
                                    double d16 = dArr[i31];
                                    bVar4.m(bVar4.f5405c + 1);
                                    bVar4.f5404a[bVar4.f5405c - 1] = d16;
                                    i31++;
                                    bVar7 = bVar7;
                                }
                                vVar3 = vVar4;
                            }
                            v3Var2 = v3Var7;
                            xVar12 = xVar15;
                            xVar13 = xVar16;
                            vVarG2 = vVar3;
                            d6 = d15;
                            i22 = i30;
                            c4Var9 = c4Var10;
                            a4Var3 = a4Var4;
                            i6 = 0;
                        }
                    }
                    int i32 = bVar4.f5405c;
                    if (i32 > 0) {
                        Arrays.sort(bVar4.f5404a, i6, i32);
                        bVar4.m(bVar4.f5405c + 1);
                        double[] dArr2 = bVar4.f5404a;
                        int i33 = bVar4.f5405c;
                        dArr2[i33 - 1] = 1.0d;
                        double d17 = 0.0d;
                        int i34 = 0;
                        while (i34 < i33) {
                            x3.b bVar9 = bVar7;
                            double d18 = bVar4.f5404a[i34];
                            if (d18 == d17) {
                                c4Var3 = c4Var9;
                                i7 = i33;
                                a4Var2 = a4Var3;
                                d8 = d6;
                                d18 = d17;
                                vVar = vVarG2;
                                i8 = i22;
                                xVar6 = xVar12;
                                xVar5 = xVar13;
                                v3Var4 = v3Var2;
                            } else {
                                if (d17 == 0.0d && d18 == 1.0d) {
                                    c4Var3 = c4Var9;
                                    i7 = i33;
                                    c8 = c11;
                                    d8 = d6;
                                    vVar2 = vVarG2;
                                    vVar = vVar2;
                                    c9 = 2;
                                    z5 = true;
                                } else {
                                    c8 = c11;
                                    c4Var3 = c4Var9;
                                    i7 = i33;
                                    d8 = d6;
                                    vVar = vVarG2;
                                    vVarG2.V(d17, d18, a4Var3);
                                    vVar2 = a4Var3.f5403c;
                                    c9 = 2;
                                    z5 = false;
                                }
                                if (c8 >= c9) {
                                    a4Var2 = a4Var3;
                                    i8 = i22;
                                    xVar13.W(xVar12, i22, iD, i24, c8 == 3);
                                    v3Var4 = v3Var2;
                                    if (u3.b(v3Var4, vVar2.I(), d8) != 1 && k(v3Var4, vVar2, d8) != 1) {
                                        return null;
                                    }
                                    xVar5 = xVar13;
                                    xVar5.V(vVar2, false);
                                    i10 = 0;
                                } else {
                                    a4Var2 = a4Var3;
                                    i8 = i22;
                                    xVar5 = xVar13;
                                    v3Var4 = v3Var2;
                                    int iK = k(v3Var4, vVar2, d8);
                                    if (iK == 0) {
                                        xVar6 = xVar12;
                                        i9 = 0;
                                        c10 = 0;
                                        iD = -1;
                                    } else {
                                        if (iK != 1) {
                                            return null;
                                        }
                                        if (!z5) {
                                            xVar5.V(vVar2, c8 == 0);
                                            i10 = i24;
                                        } else if (c8 < 2) {
                                            xVar6 = xVar12;
                                            iD = c4Var8.d() - xVar6.c0(i8);
                                            i9 = 1;
                                            c10 = c8 == 0 ? (char) 3 : (char) 2;
                                        } else {
                                            xVar6 = xVar12;
                                            i9 = i24 + 1;
                                            c10 = c8;
                                        }
                                    }
                                    i24 = i9;
                                    c11 = c10;
                                }
                                i9 = i10;
                                xVar6 = xVar12;
                                c10 = 1;
                                i24 = i9;
                                c11 = c10;
                            }
                            i34++;
                            v3Var2 = v3Var4;
                            xVar12 = xVar6;
                            xVar13 = xVar5;
                            bVar7 = bVar9;
                            d17 = d18;
                            vVarG2 = vVar;
                            d6 = d8;
                            i22 = i8;
                            i33 = i7;
                            c4Var9 = c4Var3;
                            a4Var3 = a4Var2;
                        }
                        bVar2 = bVar7;
                        c4Var = c4Var9;
                        a4Var = a4Var3;
                        d7 = d6;
                        i5 = i22;
                        xVar3 = xVar12;
                        xVar4 = xVar13;
                        iD2 = iD;
                        v3Var3 = v3Var2;
                    } else {
                        bVar2 = bVar7;
                        c4Var = c4Var9;
                        a4Var = a4Var3;
                        d7 = d6;
                        i5 = i22;
                        xVar3 = xVar12;
                        xVar4 = xVar13;
                        v3Var3 = v3Var2;
                        int iB = u3.b(v3Var3, vVarG2.I(), d7);
                        if (iB < 0) {
                            return null;
                        }
                        if (iB == 1) {
                            if (c11 < 2) {
                                iD2 = c4Var8.d() - xVar3.c0(i5);
                                c7 = c11 == 0 ? (char) 3 : (char) 2;
                            } else {
                                c7 = c11;
                                iD2 = iD;
                            }
                            i24++;
                            c11 = c7;
                        } else {
                            iD2 = -1;
                            i24 = 0;
                        }
                    }
                    bVar4.n();
                    iD7 = iD2;
                    d5 = d7;
                    v3Var2 = v3Var3;
                    xVar9 = xVar3;
                    xVar11 = xVar4;
                    x3Var = x3Var2;
                    bVar6 = bVar2;
                    w3Var4 = w3Var5;
                } else {
                    x3 x3Var6 = x3Var;
                    c4Var = c4Var9;
                    a4Var = a4Var3;
                    int i35 = iD7;
                    i5 = i22;
                    v3 v3Var8 = v3Var2;
                    double d19 = d5;
                    if (i25 != 0 && i25 == 1) {
                        if (c11 == 0) {
                            iD7 = c4Var8.d() - xVar12.c0(i5);
                            c6 = 3;
                        } else if (c11 == 1) {
                            iD7 = c4Var8.d() - xVar12.c0(i5);
                            c6 = 2;
                        } else {
                            c6 = c11;
                            iD7 = i35;
                        }
                        i24++;
                        c11 = c6;
                    } else {
                        iD7 = i35;
                    }
                    w3Var4 = w3Var5;
                    d5 = d19;
                    v3Var2 = v3Var8;
                    xVar9 = xVar12;
                    xVar11 = xVar13;
                    x3Var = x3Var6;
                    bVar6 = bVar7;
                }
                i22 = i5;
                a4Var3 = a4Var;
            }
            if (c11 >= 2) {
                w3Var2 = w3Var4;
                xVar = xVar9;
                bVar = bVar6;
                xVar2 = xVar11;
                c4Var2 = c4Var;
                xVar11.W(xVar9, i22, iD7, i24, c11 == 3);
            } else {
                w3Var2 = w3Var4;
                xVar = xVar9;
                xVar2 = xVar11;
                bVar = bVar6;
                c4Var2 = c4Var;
            }
            bVar5 = bVar;
            c4Var = c4Var2;
            i21 = i23;
            xVar9 = xVar;
            xVar11 = xVar2;
            w3Var4 = w3Var2;
        }
        return w3Var4;
    }

    public final q n(q qVar) {
        q qVar2 = this.f5635e;
        o oVarI = v.a.i(qVar, qVar2);
        f4 f4Var = this.f5634d;
        double dC = v.a.c(f4Var, oVarI, false);
        int iE = androidx.activity.b.e(qVar.m());
        boolean zO = qVar.o();
        boolean z5 = zO || qVar2.o();
        if (!z5) {
            o oVar = new o();
            qVar.r(oVar);
            o oVar2 = new o();
            qVar2.r(oVar2);
            double d5 = dC * 2.0d;
            oVar2.e(d5, d5);
            z5 = !oVar.h(oVar2);
        }
        if (!z5) {
            int iE2 = androidx.activity.b.e(qVar2.m());
            int iE3 = androidx.activity.b.e(qVar.m());
            if ((iE2 & 512) != 0) {
                ((b0) qVar2.b()).getClass();
            }
            if ((iE3 & 512) != 0) {
                ((b0) qVar.b()).getClass();
            }
        }
        int i5 = this.f5636g;
        if (z5) {
            int iL = q.l(iE);
            int iL2 = q.l(i5);
            if (iL < iL2) {
                return zO ? qVar : qVar.i();
            }
            if (iL > iL2) {
                if (this.f == null) {
                    this.f = qVar2.i();
                }
                return this.f;
            }
            if (iL != 0) {
                return zO ? qVar : qVar.i();
            }
            if (iE != 550 || i5 != 33) {
                return zO ? qVar : qVar.i();
            }
            if (this.f == null) {
                this.f = qVar2.i();
            }
            return this.f;
        }
        int i6 = this.f5638i;
        if ((i6 == -1 || i6 == 4) && iE == 197 && i5 == 197) {
            p pVar = (p) qVar;
            o oVar3 = new o();
            pVar.r(oVar3);
            o oVar4 = new o();
            ((p) qVar2).r(oVar4);
            oVar3.f(oVar4);
            p pVar2 = new p();
            pVar.h(pVar2);
            pVar2.z(oVar3);
            return pVar2;
        }
        if ((iE == 197 && q.l(i5) == 0) || (i5 == 197 && q.l(iE) == 0)) {
            p pVar3 = iE == 197 ? (p) qVar : (p) qVar2;
            if (iE == 197) {
                qVar = qVar2;
            }
            o oVar5 = new o();
            pVar3.r(oVar5);
            return i.c(qVar, oVar5);
        }
        if ((q.l(iE) == 0 && q.l(i5) > 0) || (q.l(iE) > 0 && q.l(i5) == 0)) {
            double d6 = v.a.d(f4Var, qVar, false);
            if (iE == 550) {
                return l4.f((y) qVar, qVar2, d6);
            }
            if (iE == 33) {
                return l4.g((t3) qVar, qVar2, d6);
            }
            if (i5 == 550) {
                return l4.f((y) qVar2, qVar, d6);
            }
            if (i5 == 33) {
                return l4.g((t3) qVar2, qVar, d6);
            }
            throw r.a();
        }
        if ((i6 == -1 || i6 == 2) && iE == 1607 && i5 == 1736) {
            return m((w3) qVar, (v3) qVar2);
        }
        if ((i6 == -1 || i6 == 2) && iE == 1736 && i5 == 1607) {
            return m((w3) qVar2, (v3) qVar);
        }
        return null;
    }

    public m2(d4 d4Var, d4 d4Var2, g4 g4Var) {
        this.f5632b = d4Var;
        this.f5634d = g4Var;
        q qVarH = d4Var2.h();
        this.f5635e = qVarH;
        this.f5636g = androidx.activity.b.e(qVarH.m());
        this.f5638i = 6;
    }

    public static int k(v3 v3Var, v vVar, double d5) {
        s3 s3VarI = vVar.I();
        s3 s3VarH = vVar.H();
        int iB = u3.b(v3Var, s3VarI, d5);
        int iB2 = u3.b(v3Var, s3VarH, d5);
        if ((iB == 1 && iB2 == 0) || (iB == 0 && iB2 == 1)) {
            return -1;
        }
        if (iB == 0 || iB2 == 0) {
            return 0;
        }
        if (iB == 1 || iB2 == 1) {
            return 1;
        }
        s3 s3Var = new s3();
        double d6 = s3VarI.f5730a + s3VarH.f5730a;
        double d7 = s3VarI.f5731c + s3VarH.f5731c;
        s3Var.f5730a = d6 * 0.5d;
        s3Var.f5731c = d7 * 0.5d;
        int iB3 = u3.b(v3Var, s3Var, d5);
        if (iB3 == 0) {
            return 0;
        }
        if (iB3 != 1) {
            return -1;
        }
        return 1;
    }
}
