package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k4 f5603a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s3 f5604b = new s3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s3 f5605c = new s3();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean[] f5607e = null;
    public boolean f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5606d = -1;

    public final int c(int i5) {
        int iP = this.f5603a.p(i5) | this.f5603a.m(i5);
        k4 k4Var = this.f5603a;
        return k4Var.m(k4Var.t(i5)) | iP;
    }

    public final int d(int i5, int i6) {
        if (i6 == -1) {
            return i5;
        }
        k4 k4Var = this.f5603a;
        m mVar = k4Var.f5565a;
        int iJ = k4Var.j(k4Var.h(i5));
        do {
            int iX = this.f5603a.x(iJ);
            if (mVar.p(mVar.x(iX)) == i6) {
                return iX;
            }
            iJ = this.f5603a.f5567c.d(iJ, 1);
        } while (iJ != -1);
        return i5;
    }

    public final void e(int i5) {
        this.f5607e = new boolean[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            this.f5607e[i6] = false;
        }
    }

    public final boolean h(int i5) {
        boolean[] zArr = this.f5607e;
        if (i5 < zArr.length) {
            return zArr[i5];
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[Catch: all -> 0x0114, TryCatch #0 {all -> 0x0114, blocks: (B:4:0x0015, B:6:0x001b, B:8:0x0034, B:12:0x003d, B:13:0x003f, B:15:0x0043, B:16:0x004a, B:19:0x0051, B:22:0x005e, B:25:0x0065, B:27:0x007c, B:29:0x0082, B:30:0x0096, B:33:0x00b2, B:36:0x00b9, B:38:0x00c1, B:40:0x00cd, B:46:0x00e4, B:41:0x00d0, B:43:0x00d6, B:45:0x00e2, B:47:0x00e8, B:48:0x00ec, B:49:0x00ed, B:51:0x0100, B:52:0x0109, B:26:0x0077, B:20:0x0058), top: B:58:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a0 k(m mVar, int i5, double d5, boolean z5, boolean z6) {
        boolean z7;
        b0 b0Var;
        a0 a0Var;
        a0 a0VarK;
        this.f5603a = new k4();
        if (z6) {
            try {
                if (mVar.q(i5) != 550) {
                    r3 r3Var = new r3();
                    r3Var.y(mVar);
                    r3Var.f5716y = false;
                    r3Var.f5712u = d5;
                    r3Var.f5713v = d5 * d5;
                    r3Var.f5702i = false;
                    r3Var.C();
                    if (!r3Var.f5702i) {
                        r3Var.f5702i = mVar.k(d5) == 1;
                    }
                    int i6 = r3Var.f5715x;
                    if (i6 != -1) {
                        r3Var.f5695a.R(i6);
                        r3Var.f5715x = -1;
                    }
                    r3Var.f5695a = null;
                    if (r3Var.f5702i) {
                        k.a(mVar, d5);
                        z7 = false;
                    } else {
                        this.f5603a.f5585x = d5;
                        z7 = z6;
                    }
                } else {
                    k.a(mVar, d5);
                    z7 = false;
                }
            } finally {
                this.f5603a.A();
            }
        }
        if (!z5 || mVar.q(i5) == 550) {
            this.f5603a.B(mVar, i5);
        } else {
            k4 k4Var = this.f5603a;
            k4Var.getClass();
            e eVar = new e(0);
            eVar.m(i5);
            k4Var.G(mVar, 5, eVar, true);
        }
        k4 k4Var2 = this.f5603a;
        if (k4Var2.f5584w) {
            k4Var2.A();
            this.f5603a = null;
            a0VarK = k(mVar, i5, d5, z5, false);
        } else {
            k4Var2.f5585x = Double.NaN;
            int iK = k4Var2.k(i5);
            e(iK + 1);
            this.f5607e[iK] = true;
            if (mVar.q(i5) == 1736 || (z5 && mVar.q(i5) != 550)) {
                mVar.W(i5, 0);
                v3 v3Var = (v3) mVar.o(r(i5, -1, -1));
                x xVar = v3Var.f5750d;
                xVar.f5760u = 0;
                if (z7) {
                    xVar.O(0.0d, 1);
                    a0VarK = v3Var;
                } else {
                    xVar.O(d5, 2);
                    v3Var.f5750d.U();
                    a0VarK = v3Var;
                }
            } else if (mVar.q(i5) == 1607) {
                w3 w3Var = (w3) mVar.o(s(-1));
                a0VarK = w3Var;
                if (!z7) {
                    b0Var = w3Var.f5750d;
                    a0Var = w3Var;
                    b0Var.O(d5, 2);
                    a0VarK = a0Var;
                }
            } else {
                if (mVar.q(i5) != 550) {
                    throw r.a();
                }
                y yVar = (y) mVar.o(p());
                a0VarK = yVar;
                if (!z7) {
                    b0Var = yVar.f5779d;
                    a0Var = yVar;
                    b0Var.O(d5, 2);
                    a0VarK = a0Var;
                }
            }
        }
        return a0VarK;
    }

    public final void q(int i5, int i6, int i7, int i8, int i9, int i10) {
        int iU;
        a(i5, i7, i9, i10, i8);
        if (i6 != -1) {
            a(i6, i7, i9, i10, i8);
        }
        k4 k4Var = this.f5603a;
        m mVar = k4Var.f5565a;
        int iW = k4Var.f5568d;
        while (iW != -1) {
            int i11 = this.f5603a.i(iW);
            if (i11 != -1) {
                int iN = i11;
                do {
                    int iU2 = this.f5603a.u(iN, i9);
                    if (iU2 != 1 && iU2 != 2) {
                        if (h(this.f5603a.m(iN))) {
                            int I = mVar.I(i7);
                            int iN2 = iN;
                            do {
                                int iV = this.f5603a.v(iN2);
                                if (iV != -1) {
                                    iU = this.f5603a.x(iV);
                                } else {
                                    k4 k4Var2 = this.f5603a;
                                    iU = this.f5603a.f5565a.u(this.f5603a.x(k4Var2.v(k4Var2.t(iN2))));
                                }
                                int iD = d(iU, i8);
                                mVar.b(I, iD);
                                this.f5603a.J(iN2, i9, 1);
                                if (i10 != -1) {
                                    this.f5603a.F(this.f5603a.h(iD), i10);
                                }
                                iN2 = this.f5603a.n(iN2);
                            } while (iN2 != iN);
                            mVar.U(I, true);
                        } else {
                            this.f5603a.J(iN, i9, 2);
                        }
                    }
                    k4 k4Var3 = this.f5603a;
                    iN = k4Var3.n(k4Var3.t(iN));
                } while (iN != i11);
            }
            iW = this.f5603a.w(iW);
        }
    }

    public final int t(int i5) {
        k4 k4Var = this.f5603a;
        int iT = k4Var.t(k4Var.q(i5));
        int i6 = -1;
        while (iT != i5) {
            if (h(c(iT))) {
                if (i6 != -1) {
                    return -1;
                }
                i6 = iT;
            }
            k4 k4Var2 = this.f5603a;
            iT = k4Var2.t(k4Var2.q(iT));
        }
        if (i6 != -1) {
            return this.f5603a.t(i6);
        }
        return -1;
    }

    public final int u(int i5) {
        k4 k4Var = this.f5603a;
        int iT = k4Var.t(k4Var.n(i5));
        int i6 = -1;
        while (iT != i5) {
            if (h(c(iT))) {
                if (i6 != -1) {
                    return -1;
                }
                i6 = iT;
            }
            k4 k4Var2 = this.f5603a;
            iT = k4Var2.t(k4Var2.n(iT));
        }
        if (i6 != -1) {
            return this.f5603a.t(i6);
        }
        return -1;
    }

    public static y f(y yVar, q qVar, double d5) {
        int i5;
        y yVar2 = (y) yVar.i();
        s3[] s3VarArr = new s3[1000];
        int[] iArr = new int[1000];
        z zVar = yVar.f5779d;
        int i6 = zVar.f;
        int i7 = 0;
        boolean z5 = qVar.k() == 2;
        if (qVar.k() != 1 && qVar.k() != 2) {
            throw r.a();
        }
        int i8 = 0;
        boolean z6 = true;
        while (i8 < i6) {
            int iMin = Math.min(zVar.f, i8 + 1000);
            if (i8 < 0 || i8 >= zVar.f || iMin < i8) {
                throw new IllegalArgumentException();
            }
            b bVar = (b) zVar.F(i7);
            int i9 = iMin - i8;
            int i10 = i9 * 2;
            double[] dArr = new double[i10];
            int i11 = i8 * 2;
            bVar.getClass();
            if (i11 < 0 || i10 < 0 || bVar.f5405c < i10 + i11) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(bVar.f5404a, i11, dArr, i7, i10);
            int i12 = 0;
            while (i12 < i9) {
                int i13 = i12 * 2;
                s3VarArr[i12] = new s3(dArr[i13], dArr[i13 + 1]);
                i12++;
                i9 = i9;
                i7 = 0;
            }
            if (z5) {
                i5 = i9;
                v.a.o(qVar, s3VarArr, i9, d5, iArr);
            } else {
                i5 = i9;
                v.a.p(qVar, s3VarArr, i5, d5, iArr);
            }
            int i14 = 0;
            for (int i15 = 0; i15 < i5; i15++) {
                if (iArr[i15] == 1) {
                    if (z6) {
                        yVar2.v(yVar, i7, i8);
                        z6 = false;
                    }
                    if (i14 != i15) {
                        yVar2.v(yVar, i14 + i8, i8 + i15);
                    }
                    i14 = i15 + 1;
                }
            }
            if (!z6 && i14 != i5) {
                yVar2.v(yVar, i14 + i8, i8 + i5);
            }
            i8 += i5;
        }
        return z6 ? yVar : yVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i5, int i6, int i7, int i8, int i9) {
        int iU;
        int iH;
        int iB;
        int iH2;
        m mVar = this.f5603a.f5565a;
        if (mVar.q(i5) != 1736) {
            return;
        }
        int iM = mVar.m(i5);
        while (true) {
            int i10 = -1;
            if (iM == -1) {
                return;
            }
            int iN = mVar.n(iM);
            this.f5603a.h(iN);
            this.f5603a.h(mVar.u(iN));
            k4 k4Var = this.f5603a;
            int iE = k4Var.f5565a.E(iN, k4Var.f5579q);
            if (iE != -1) {
                int iU2 = this.f5603a.u(iE, i7);
                int i11 = 1;
                if (iU2 != 1 && iU2 != 2) {
                    if (h(this.f5603a.m(iE))) {
                        this.f5603a.J(iE, i7, 1);
                        int I = mVar.I(i6);
                        int iH3 = this.f5603a.h(iN);
                        int iN2 = iE;
                        int i12 = 1;
                        while (true) {
                            mVar.b(I, d(iN, i9));
                            if (i8 != i10) {
                                this.f5603a.F(iH3, i8);
                            }
                            this.f5603a.J(iN2, i7, i11);
                            iN2 = this.f5603a.n(iN2);
                            while (true) {
                                iU = i12 == i11 ? mVar.u(iN) : mVar.B(iN);
                                iH = iU != i10 ? this.f5603a.h(iU) : -1;
                                if (iH != iH3) {
                                    break;
                                } else {
                                    i10 = -1;
                                }
                            }
                            int iO = this.f5603a.o(iN2);
                            if (iO != iH) {
                                do {
                                    iB = i12 == 1 ? mVar.B(iN) : mVar.u(iN);
                                    iH2 = iB != -1 ? this.f5603a.h(iB) : -1;
                                } while (iH2 == iH3);
                                if (iO != iH2) {
                                    iB = this.f5603a.x(this.f5603a.j(iO));
                                } else {
                                    i12 = -i12;
                                    iO = iH2;
                                }
                                iN = iB;
                                iH3 = iO;
                            } else {
                                iH3 = iH;
                                iN = iU;
                            }
                            if (iN2 == iE) {
                                break;
                            }
                            i10 = -1;
                            i11 = 1;
                        }
                        mVar.U(I, true);
                    } else {
                        this.f5603a.J(iE, i7, 2);
                    }
                }
            }
            iM = mVar.t(iM);
        }
    }

    public final void b() {
        int iB = this.f5603a.b();
        e eVar = new e(0);
        int iW = this.f5603a.f5568d;
        while (iW != -1) {
            int i5 = this.f5603a.i(iW);
            if (i5 != -1) {
                int iN = i5;
                do {
                    if (this.f5603a.u(iN, iB) != 1) {
                        int iT = this.f5603a.t(iN);
                        this.f5603a.J(iT, iB, 1);
                        this.f5603a.J(iN, iB, 1);
                        if (h(this.f5603a.m(iN)) && h(this.f5603a.m(iT))) {
                            eVar.m(iN);
                        }
                    }
                    k4 k4Var = this.f5603a;
                    iN = k4Var.n(k4Var.t(iN));
                } while (iN != i5);
            }
            iW = this.f5603a.w(iW);
        }
        this.f5603a.d(iB);
        k4 k4Var2 = this.f5603a;
        k4Var2.getClass();
        int i6 = eVar.f5460c;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = eVar.f5459a[i7];
            int iL = k4Var2.l(i8);
            int iL2 = k4Var2.l(k4Var2.t(i8));
            k4Var2.f5570g.h(iL, 1, -1);
            k4Var2.f5570g.h(iL2, 1, -1);
            if (i8 != -1) {
                k4Var2.K(i8, true);
                k4Var2.K(k4Var2.t(i8), true);
            }
            k4Var2.c(i8);
        }
    }

    public final double l(int i5, m mVar) {
        int iO = this.f5603a.o(i5);
        int iR = this.f5603a.r(i5);
        int iJ = this.f5603a.j(iO);
        int i6 = 0;
        int i7 = 0;
        while (iJ != -1) {
            int iX = this.f5603a.x(iJ);
            int iX2 = mVar.x(iX);
            int iK = this.f5603a.k(mVar.p(iX2));
            int iU = mVar.u(iX);
            int iB = mVar.B(iX);
            int iN = mVar.n(iX2);
            if (iN == iX) {
                this.f5606d = i5;
            }
            if (iU != -1 && this.f5603a.h(iU) == iR) {
                i7++;
                if (h(iK)) {
                    if (iN == iU) {
                        this.f5606d = this.f5603a.n(i5);
                    }
                    i6++;
                }
            } else if (iB != -1 && this.f5603a.h(iB) == iR) {
                i7--;
                if (h(iK)) {
                    if (iN == iB) {
                        this.f5606d = this.f5603a.n(i5);
                    }
                    i6--;
                }
            }
            iJ = this.f5603a.f5567c.d(iJ, 1);
        }
        k4 k4Var = this.f5603a;
        s3 s3Var = this.f5604b;
        k4Var.y(iO, s3Var);
        k4 k4Var2 = this.f5603a;
        s3 s3Var2 = this.f5605c;
        k4Var2.y(iR, s3Var2);
        double dSqrt = Math.sqrt(s3.i(s3Var, s3Var2));
        if (i6 == 0) {
            i6 = i7;
        }
        return ((double) i6) * dSqrt;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0050 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(int i5, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int iT;
        int iU;
        int i12 = i5;
        k4 k4Var = this.f5603a;
        m mVar = k4Var.f5565a;
        int iT2 = k4Var.t(i12);
        this.f5603a.J(i12, i7, 1);
        this.f5603a.J(iT2, i7, 1);
        double dL = l(i12, mVar);
        this.f5606d = -1;
        int iT3 = i12;
        int i13 = 1;
        boolean z5 = false;
        while (true) {
            int iQ = this.f5603a.q(iT3);
            if (iQ == iT2) {
                break;
            }
            iT2 = this.f5603a.n(iT2);
            if (this.f5603a.t(iQ) != iT2) {
                iQ = t(iT3);
                if (iQ == -1) {
                    break;
                }
                iT2 = this.f5603a.t(iQ);
                z5 = true;
                if (iQ != i12) {
                }
            } else if (iQ != i12) {
                i10 = i12;
                break;
            } else {
                if (!h(c(iQ))) {
                    break;
                }
                this.f5603a.J(iQ, i7, 1);
                this.f5603a.J(iT2, i7, 1);
                dL = l(iQ, mVar) + dL;
                i13++;
                iT3 = iQ;
            }
        }
        i10 = -1;
        if (i10 == -1) {
            int iT4 = this.f5603a.t(i12);
            while (true) {
                int iN = this.f5603a.n(i12);
                if (iN == iT4) {
                    break;
                }
                int iQ2 = this.f5603a.q(iT4);
                if (this.f5603a.t(iN) != iQ2) {
                    iU = u(i12);
                    if (iU == -1) {
                        i10 = i12;
                        z5 = true;
                        break;
                    }
                    iT = this.f5603a.t(iU);
                } else {
                    iT = iQ2;
                    iU = iN;
                }
                if (!h(c(iU))) {
                    break;
                }
                this.f5603a.J(iU, i7, 1);
                this.f5603a.J(iT, i7, 1);
                dL = l(iU, mVar) + dL;
                i13++;
                i12 = iU;
                iT4 = iT;
            }
            i10 = i12;
        } else {
            int i14 = this.f5606d;
            if (i14 != -1) {
                int iQ3 = this.f5603a.q(i14);
                if (this.f5603a.t(iQ3) != this.f5603a.n(this.f5603a.t(i14)) && (iQ3 = t(i14)) == -1) {
                    throw r.a();
                }
                i10 = iQ3;
                iT3 = i14;
            }
        }
        if (dL >= 0.0d) {
            i11 = i10;
        } else {
            int iT5 = this.f5603a.t(iT3);
            iT3 = this.f5603a.t(i10);
            i11 = iT5;
        }
        int I = mVar.I(i6);
        int iO = this.f5603a.o(iT3);
        boolean z6 = (this.f5603a.r(i11) == iO) && z5;
        mVar.b(I, d(n(iO, mVar), i9));
        if (i8 != -1) {
            this.f5603a.F(iO, i8);
        }
        int i15 = 1;
        int i16 = z6 ? (i13 + 1) / 2 : -1;
        int i17 = 0;
        while (true) {
            int iR = this.f5603a.r(iT3);
            int iD = d(n(iR, mVar), i9);
            mVar.b(I, iD);
            i17 += i15;
            if (i8 != -1) {
                this.f5603a.F(iR, i8);
            }
            if (z6 && i17 == i16) {
                I = mVar.I(i6);
                mVar.b(I, iD);
            }
            if (iT3 == i11) {
                return;
            }
            int iN2 = this.f5603a.n(iT3);
            k4 k4Var2 = this.f5603a;
            if (k4Var2.q(k4Var2.t(iT3)) != this.f5603a.t(iN2) && (iN2 = u(iT3)) == -1) {
                throw r.a();
            }
            iT3 = iN2;
            i15 = 1;
        }
    }

    public final int n(int i5, m mVar) {
        int iJ = this.f5603a.j(i5);
        int i6 = -1;
        while (iJ != -1) {
            int iX = this.f5603a.x(iJ);
            if (i6 == -1) {
                i6 = iX;
            }
            if (h(this.f5603a.k(mVar.p(mVar.x(iX))))) {
                return iX;
            }
            iJ = this.f5603a.f5567c.d(iJ, 1);
        }
        return i6;
    }

    public final int p() {
        m mVar = this.f5603a.f5565a;
        int iG = mVar.g(5);
        int I = mVar.I(iG);
        int iW = this.f5603a.f5568d;
        while (iW != -1) {
            if (h(this.f5603a.f5566b.d(iW, 1))) {
                int iJ = this.f5603a.j(iW);
                int i5 = -1;
                while (true) {
                    if (iJ == -1) {
                        break;
                    }
                    int iX = this.f5603a.x(iJ);
                    if (i5 == -1) {
                        i5 = iX;
                    }
                    if (h(this.f5603a.k(mVar.p(mVar.x(iX))))) {
                        i5 = iX;
                        break;
                    }
                    iJ = this.f5603a.f5567c.d(iJ, 1);
                }
                mVar.b(I, i5);
            }
            iW = this.f5603a.w(iW);
        }
        return iG;
    }

    public final int s(int i5) {
        int iG = this.f5603a.f5565a.g(6);
        int iB = this.f5603a.b();
        int iW = this.f5603a.f5568d;
        while (iW != -1) {
            int i6 = this.f5603a.i(iW);
            int iN = i6;
            do {
                if (this.f5603a.u(iN, iB) != 1 && h(c(iN))) {
                    m(iN, iG, iB, -1, i5);
                }
                k4 k4Var = this.f5603a;
                iN = k4Var.n(k4Var.t(iN));
            } while (iN != i6);
            iW = this.f5603a.w(iW);
        }
        this.f5603a.d(iB);
        return iG;
    }

    public static t3 g(t3 t3Var, q qVar, double d5) {
        boolean z5;
        if (!t3Var.w() && !qVar.o()) {
            boolean z6 = true;
            s3[] s3VarArr = new s3[1];
            int[] iArr = new int[1];
            if (qVar.k() == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (qVar.k() != 1 && qVar.k() != 2) {
                throw r.a();
            }
            s3VarArr[0] = t3Var.v();
            if (z5) {
                v.a.o(qVar, s3VarArr, 1, d5, iArr);
            } else {
                v.a.p(qVar, s3VarArr, 1, d5, iArr);
            }
            if (iArr[0] != 1) {
                z6 = false;
            }
            if (!z6) {
                return t3Var;
            }
        }
        return (t3) t3Var.i();
    }

    public static q i(q qVar) {
        int iM = qVar.m();
        if (iM == 4) {
            v3 v3Var = new v3(qVar.j());
            if (!qVar.o()) {
                v3Var.v((p) qVar);
            }
            return v3Var;
        }
        if (iM == 2) {
            y yVar = new y(qVar.j());
            if (!qVar.o()) {
                yVar.w((t3) qVar);
            }
            return yVar;
        }
        if (iM == 3) {
            w3 w3Var = new w3(qVar.j());
            if (!qVar.o()) {
                w3Var.f5750d.V((z3) qVar, true);
            }
            return w3Var;
        }
        return qVar;
    }

    public static q j(q qVar, q qVar2) {
        int iM = qVar.m();
        if (iM == 4) {
            v3 v3Var = new v3(qVar.j());
            if (!qVar.o()) {
                v3Var.v((p) qVar);
            }
            return v3Var;
        }
        if (iM == 3) {
            w3 w3Var = new w3(qVar.j());
            if (!qVar.o()) {
                w3Var.f5750d.V((z3) qVar, true);
            }
            return w3Var;
        }
        if (iM == 5 && qVar2.m() == 2) {
            t3 t3Var = new t3(qVar.j());
            if (!qVar.o()) {
                ((y) qVar).f5779d.G(0, t3Var);
            }
            return t3Var;
        }
        return qVar;
    }

    public final void o(m mVar, double d5) {
        k.a(mVar, d5);
        int iS = mVar.f5609b;
        while (iS != -1) {
            if (mVar.q(iS) == 1736) {
                e4.i(mVar, iS, this.f);
            }
            iS = mVar.s(iS);
        }
        if (this.f5603a == null) {
            this.f5603a = new k4();
        }
        this.f5603a.G(mVar, 0, null, true);
    }

    public final int r(int i5, int i6, int i7) {
        b();
        m mVar = this.f5603a.f5565a;
        int iG = mVar.g(7);
        int iB = this.f5603a.b();
        q(i5, i6, iG, i7, iB, -1);
        this.f5603a.d(iB);
        e4.i(mVar, iG, this.f);
        return iG;
    }
}
