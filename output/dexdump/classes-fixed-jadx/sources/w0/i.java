package w0;

import w0.e;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5513c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f5511a = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f5514d = new e(0);

    public static final class a extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f5515a;

        public a(i iVar) {
            this.f5515a = iVar;
        }

        @Override // w0.e.a
        public final int a(int i5, int i6) {
            return this.f5515a.d(i5, i6);
        }
    }

    public i(o oVar) {
    }

    public static int b(o oVar, int i5, double d5) {
        if (i5 == 0) {
            double d6 = oVar.f5666a;
            if (d6 >= d5 || oVar.f5668d > d5) {
                return d6 >= d5 ? 1 : -1;
            }
            return 0;
        }
        if (i5 == 1) {
            double d7 = oVar.f5667c;
            if (d7 >= d5 || oVar.f5669e > d5) {
                return d7 >= d5 ? 1 : -1;
            }
            return 0;
        }
        if (i5 == 2) {
            if (oVar.f5666a < d5 || oVar.f5668d <= d5) {
                return oVar.f5668d <= d5 ? 1 : -1;
            }
            return 0;
        }
        if (i5 != 3) {
            return 0;
        }
        if (oVar.f5667c < d5 || oVar.f5669e <= d5) {
            return oVar.f5669e <= d5 ? 1 : -1;
        }
        return 0;
    }

    public final int d(int i5, int i6) {
        s3 s3Var = new s3();
        m mVar = this.f5511a;
        mVar.G(i5, s3Var);
        s3 s3Var2 = new s3();
        mVar.G(i6, s3Var2);
        return s3Var.d(s3Var2);
    }

    public final void e(e eVar, int i5, int i6, int i7, int i8, int i9) {
        m mVar = this.f5511a;
        mVar.e0(i5, i7);
        mVar.k0(i7, i5);
        mVar.k0(i6, i8);
        mVar.e0(i8, i6);
        a(i7, i9, eVar);
        mVar.T(i7, false);
        a(i8, i9, eVar);
        mVar.T(i8, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:246:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05b5 A[PHI: r9 r17
  0x05b5: PHI (r9v2 double) = (r9v1 double), (r9v31 double), (r9v32 double), (r9v34 double) binds: [B:285:0x05b3, B:280:0x05a2, B:275:0x0591, B:270:0x0580] A[DONT_GENERATE, DONT_INLINE]
  0x05b5: PHI (r17v1 w0.o) = (r17v0 w0.o), (r17v9 w0.o), (r17v10 w0.o), (r17v11 w0.o) binds: [B:285:0x05b3, B:280:0x05a2, B:275:0x0591, B:270:0x0580] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05b8 A[PHI: r9 r17
  0x05b8: PHI (r9v28 double) = 
  (r9v1 double)
  (r9v1 double)
  (r9v31 double)
  (r9v31 double)
  (r9v32 double)
  (r9v32 double)
  (r9v34 double)
  (r9v34 double)
  (r9v35 double)
 binds: [B:283:0x05ad, B:285:0x05b3, B:278:0x059c, B:280:0x05a2, B:273:0x058b, B:275:0x0591, B:268:0x057a, B:270:0x0580, B:266:0x056d] A[DONT_GENERATE, DONT_INLINE]
  0x05b8: PHI (r17v8 w0.o) = 
  (r17v0 w0.o)
  (r17v0 w0.o)
  (r17v9 w0.o)
  (r17v9 w0.o)
  (r17v10 w0.o)
  (r17v10 w0.o)
  (r17v11 w0.o)
  (r17v11 w0.o)
  (r17v12 w0.o)
 binds: [B:283:0x05ad, B:285:0x05b3, B:278:0x059c, B:280:0x05a2, B:273:0x058b, B:275:0x0591, B:268:0x057a, B:270:0x0580, B:266:0x056d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017d A[PHI: r4 r28 r29 r37
  0x017d: PHI (r4v33 double) = (r4v32 double), (r4v40 double), (r4v41 double), (r4v42 double) binds: [B:85:0x017b, B:80:0x0166, B:75:0x0151, B:70:0x013c] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r28v2 w0.o) = (r28v1 w0.o), (r28v17 w0.o), (r28v18 w0.o), (r28v19 w0.o) binds: [B:85:0x017b, B:80:0x0166, B:75:0x0151, B:70:0x013c] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r29v3 double[]) = (r29v2 double[]), (r29v11 double[]), (r29v12 double[]), (r29v13 double[]) binds: [B:85:0x017b, B:80:0x0166, B:75:0x0151, B:70:0x013c] A[DONT_GENERATE, DONT_INLINE]
  0x017d: PHI (r37v6 boolean) = (r37v5 boolean), (r37v15 boolean), (r37v16 boolean), (r37v17 boolean) binds: [B:85:0x017b, B:80:0x0166, B:75:0x0151, B:70:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017f A[PHI: r4 r28 r29 r37
  0x017f: PHI (r4v39 double) = 
  (r4v32 double)
  (r4v32 double)
  (r4v40 double)
  (r4v40 double)
  (r4v41 double)
  (r4v41 double)
  (r4v42 double)
  (r4v42 double)
  (r4v43 double)
 binds: [B:83:0x0175, B:85:0x017b, B:78:0x0160, B:80:0x0166, B:73:0x014b, B:75:0x0151, B:68:0x0136, B:70:0x013c, B:66:0x0125] A[DONT_GENERATE, DONT_INLINE]
  0x017f: PHI (r28v16 w0.o) = 
  (r28v1 w0.o)
  (r28v1 w0.o)
  (r28v17 w0.o)
  (r28v17 w0.o)
  (r28v18 w0.o)
  (r28v18 w0.o)
  (r28v19 w0.o)
  (r28v19 w0.o)
  (r28v20 w0.o)
 binds: [B:83:0x0175, B:85:0x017b, B:78:0x0160, B:80:0x0166, B:73:0x014b, B:75:0x0151, B:68:0x0136, B:70:0x013c, B:66:0x0125] A[DONT_GENERATE, DONT_INLINE]
  0x017f: PHI (r29v10 double[]) = 
  (r29v2 double[])
  (r29v2 double[])
  (r29v11 double[])
  (r29v11 double[])
  (r29v12 double[])
  (r29v12 double[])
  (r29v13 double[])
  (r29v13 double[])
  (r29v14 double[])
 binds: [B:83:0x0175, B:85:0x017b, B:78:0x0160, B:80:0x0166, B:73:0x014b, B:75:0x0151, B:68:0x0136, B:70:0x013c, B:66:0x0125] A[DONT_GENERATE, DONT_INLINE]
  0x017f: PHI (r37v14 boolean) = 
  (r37v5 boolean)
  (r37v5 boolean)
  (r37v15 boolean)
  (r37v15 boolean)
  (r37v16 boolean)
  (r37v16 boolean)
  (r37v17 boolean)
  (r37v17 boolean)
  (r37v17 boolean)
 binds: [B:83:0x0175, B:85:0x017b, B:78:0x0160, B:80:0x0166, B:73:0x014b, B:75:0x0151, B:68:0x0136, B:70:0x013c, B:66:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q c(q qVar, o oVar) {
        o oVar2;
        double d5;
        double d6;
        boolean z5;
        c4 c4Var;
        w wVar;
        double[] dArr;
        o oVar3;
        int i5;
        s3 s3Var;
        double[] dArr2;
        int i6;
        v vVar;
        int i7;
        s3 s3Var2;
        int i8;
        w wVar2;
        boolean z6;
        v3 v3Var;
        q qVarI;
        boolean z7;
        double[] dArr3;
        o oVar4;
        double d7;
        boolean z8;
        boolean z9;
        i iVar;
        o oVar5;
        o oVar6;
        z3 z3Var;
        o oVar7;
        int i9;
        int i10;
        int i11;
        double[] dArr4;
        int i12;
        i iVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iR0;
        int i19;
        z3 z3Var2;
        int i20;
        int i21;
        int i22;
        int i23;
        if (qVar.o()) {
            return qVar;
        }
        if (oVar.g()) {
            return qVar.i();
        }
        int iE = androidx.activity.b.e(qVar.m());
        if (iE == 33) {
            return oVar.d(((t3) qVar).v()) ? qVar : qVar.i();
        }
        if (iE == 197) {
            o oVar8 = new o();
            qVar.r(oVar8);
            if (!oVar8.f(oVar)) {
                return qVar.i();
            }
            p pVar = new p();
            qVar.h(pVar);
            pVar.z(oVar8);
            return pVar;
        }
        o oVar9 = new o();
        qVar.s(oVar9);
        if (oVar.c(oVar9)) {
            return qVar;
        }
        if (!oVar.h(oVar9)) {
            return qVar.i();
        }
        ((b0) qVar.b()).getClass();
        if (iE == 550) {
            y yVar = (y) qVar;
            z zVar = yVar.f5779d;
            int i24 = zVar.f;
            int i25 = 0;
            b bVar = (b) zVar.F(0);
            y yVar2 = null;
            for (int i26 = 0; i26 < i24; i26++) {
                s3 s3Var3 = new s3();
                bVar.l(i26 * 2, s3Var3);
                if (!oVar.d(s3Var3)) {
                    if (i25 == 0) {
                        yVar2 = (y) yVar.i();
                    }
                    if (i25 < i26) {
                        yVar2.v(yVar, i25, i26);
                    }
                    i25 = i26 + 1;
                }
            }
            if (i25 > 0) {
                yVar2.v(yVar, i25, i24);
            }
            return i25 == 0 ? yVar : yVar2;
        }
        if (iE != 1607 && iE != 1736) {
            throw r.a();
        }
        w wVar3 = (w) qVar;
        i iVar3 = new i(oVar);
        if (!(wVar3.m() == 7)) {
            w3 w3Var = (w3) wVar3;
            o oVar10 = new o();
            o oVar11 = new o();
            double[] dArr5 = new double[9];
            double[] dArr6 = new double[9];
            a4 a4Var = new a4();
            o oVar12 = new o();
            w3Var.f5750d.s(oVar12);
            o oVar13 = oVar;
            o oVar14 = oVar13;
            w wVar4 = w3Var;
            int i27 = 0;
            for (int i28 = 4; i27 < i28; i28 = 4) {
                boolean z10 = (i27 & 1) != 0;
                if (i27 == 0) {
                    oVar2 = oVar10;
                    d5 = oVar13.f5666a;
                    if (oVar12.f5666a > d5 || oVar12.f5668d < d5) {
                    }
                } else if (i27 == 1) {
                    oVar2 = oVar10;
                    d5 = oVar13.f5667c;
                    if (oVar12.f5667c > d5 || oVar12.f5669e < d5) {
                    }
                } else if (i27 != 2) {
                    if (i27 != 3) {
                        oVar2 = oVar10;
                        d5 = 0.0d;
                    } else {
                        d5 = oVar13.f5669e;
                        oVar2 = oVar10;
                        if (oVar12.f5667c <= d5 && oVar12.f5669e >= d5) {
                            d6 = d5;
                            z5 = true;
                        }
                    }
                    d6 = d5;
                    z5 = false;
                } else {
                    oVar2 = oVar10;
                    d5 = oVar13.f5668d;
                    if (oVar12.f5666a > d5 || oVar12.f5668d < d5) {
                        d6 = d5;
                        z5 = false;
                    }
                }
                if (z5) {
                    w wVar5 = (w) w3Var.i();
                    x xVar = wVar4.f5750d;
                    xVar.getClass();
                    c4 c4Var2 = new c4(xVar);
                    c4Var2.f = -1;
                    c4Var2.f5428g = -1;
                    c4Var2.f5429h = -1;
                    c4Var2.f5427e = 0;
                    c4Var2.f5426d = -1;
                    s3 s3Var4 = new s3();
                    while (c4Var2.f()) {
                        oVar13 = oVar14;
                        boolean z11 = true;
                        while (c4Var2.e()) {
                            v vVarG = c4Var2.g();
                            o oVar15 = oVar2;
                            vVarG.r(oVar15);
                            o oVar16 = oVar12;
                            int iB = b(oVar15, i27, d6);
                            w3 w3Var2 = w3Var;
                            if (iB == -1) {
                                s3 s3Var5 = s3Var4;
                                v vVar2 = vVarG;
                                c4Var = c4Var2;
                                oVar3 = oVar15;
                                boolean z12 = z11;
                                w wVar6 = wVar5;
                                i5 = i27;
                                int iL = vVarG.L(z10, d6, dArr5, dArr6);
                                if (iL > 0) {
                                    s3 s3VarI = vVar2.I();
                                    boolean z13 = z12;
                                    int i29 = 0;
                                    double d8 = 0.0d;
                                    while (i29 <= iL) {
                                        double d9 = i29 < iL ? dArr6[i29] : 1.0d;
                                        if (d8 == d9) {
                                            vVar = vVar2;
                                            d9 = d8;
                                            z6 = z13;
                                            i7 = iL;
                                            dArr2 = dArr6;
                                            wVar2 = wVar6;
                                            s3Var2 = s3Var5;
                                            i6 = i29;
                                        } else {
                                            dArr2 = dArr6;
                                            i6 = i29;
                                            vVar = vVar2;
                                            boolean z14 = z13;
                                            w wVar7 = wVar6;
                                            int i30 = iL;
                                            vVar2.V(d8, d9, a4Var);
                                            v vVar3 = a4Var.f5403c;
                                            vVar3.D(0, s3VarI);
                                            if (i6 < i30) {
                                                if (z10) {
                                                    s3Var5.f5730a = dArr5[i6];
                                                    s3Var5.f5731c = d6;
                                                } else {
                                                    s3Var5.f5730a = d6;
                                                    s3Var5.f5731c = dArr5[i6];
                                                }
                                                vVar3.D(1, s3Var5);
                                            }
                                            vVar3.r(oVar11);
                                            int iB2 = b(oVar11, i5, d6);
                                            if (iB2 == -1) {
                                                s3 s3VarI2 = vVar3.I();
                                                s3 s3VarH = vVar3.H();
                                                if (z10) {
                                                    i7 = i30;
                                                    s3Var2 = s3Var5;
                                                    if (Math.abs(s3VarI2.f5731c - d6) < Math.abs(s3VarH.f5731c - d6)) {
                                                        s3VarI2.f5731c = d6;
                                                    } else {
                                                        s3VarH.f5731c = d6;
                                                        i8 = 1;
                                                        vVar3.D(1, s3VarH);
                                                        vVar3.r(oVar11);
                                                        iB2 = b(oVar11, i5, d6);
                                                    }
                                                } else {
                                                    i7 = i30;
                                                    s3Var2 = s3Var5;
                                                    if (Math.abs(s3VarI2.f5730a - d6) < Math.abs(s3VarH.f5730a - d6)) {
                                                        s3VarI2.f5730a = d6;
                                                    } else {
                                                        s3VarH.f5730a = d6;
                                                        vVar3.D(1, s3VarH);
                                                        i8 = 1;
                                                        vVar3.r(oVar11);
                                                        iB2 = b(oVar11, i5, d6);
                                                    }
                                                }
                                                vVar3.D(0, s3VarI2);
                                                i8 = 1;
                                                vVar3.r(oVar11);
                                                iB2 = b(oVar11, i5, d6);
                                            } else {
                                                i7 = i30;
                                                s3Var2 = s3Var5;
                                                i8 = 1;
                                            }
                                            s3 s3VarH2 = vVar3.H();
                                            if (iB2 == i8) {
                                                wVar2 = wVar7;
                                                wVar2.w(vVar3, z14);
                                                s3VarI = s3VarH2;
                                                z6 = false;
                                            } else {
                                                wVar2 = wVar7;
                                                s3VarI = s3VarH2;
                                                z6 = true;
                                            }
                                        }
                                        i29 = i6 + 1;
                                        wVar6 = wVar2;
                                        s3Var5 = s3Var2;
                                        iL = i7;
                                        d8 = d9;
                                        dArr6 = dArr2;
                                        z13 = z6;
                                        vVar2 = vVar;
                                    }
                                    s3Var = s3Var5;
                                    z11 = z13;
                                    dArr = dArr6;
                                    wVar = wVar6;
                                } else {
                                    wVar = wVar6;
                                    s3Var = s3Var5;
                                    dArr = dArr6;
                                    z11 = z12;
                                }
                            } else {
                                boolean z15 = z11;
                                c4Var = c4Var2;
                                wVar = wVar5;
                                dArr = dArr6;
                                oVar3 = oVar15;
                                i5 = i27;
                                s3Var = s3Var4;
                                if (iB == 1) {
                                    wVar.w(vVarG, z15);
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                            }
                            oVar13 = oVar;
                            wVar5 = wVar;
                            s3Var4 = s3Var;
                            i27 = i5;
                            oVar12 = oVar16;
                            w3Var = w3Var2;
                            oVar2 = oVar3;
                            c4Var2 = c4Var;
                            dArr6 = dArr;
                        }
                        oVar14 = oVar13;
                    }
                    wVar4 = wVar5;
                }
                i27++;
                oVar10 = oVar2;
            }
            return wVar4;
        }
        v3 v3Var2 = (v3) wVar3;
        if (oVar.f5668d - oVar.f5666a != 0.0d && oVar.f5669e - oVar.f5667c != 0.0d) {
            o oVar17 = new o();
            v3Var2.f5750d.s(oVar17);
            m mVar = iVar3.f5511a;
            iVar3.f5512b = mVar.a(v3Var2);
            o oVar18 = new o();
            o oVar19 = new o();
            s3 s3Var6 = new s3();
            s3 s3Var7 = new s3();
            double[] dArr7 = new double[9];
            double[] dArr8 = new double[9];
            new a4();
            v vVar4 = new v();
            e eVar = new e(0);
            eVar.r(Math.min(100, v3Var2.f5750d.f));
            v3Var = v3Var2;
            o oVar20 = oVar;
            boolean z16 = false;
            int i31 = 0;
            for (int i32 = 4; !z16 && i31 < i32; i32 = 4) {
                boolean z17 = (i31 & 1) != 0;
                if (i31 == 0) {
                    z7 = z16;
                    dArr3 = dArr8;
                    oVar4 = oVar18;
                    d7 = oVar20.f5666a;
                    if (oVar17.f5666a > d7 || oVar17.f5668d < d7) {
                    }
                } else if (i31 == 1) {
                    z7 = z16;
                    dArr3 = dArr8;
                    oVar4 = oVar18;
                    d7 = oVar20.f5667c;
                    if (oVar17.f5667c > d7 || oVar17.f5669e < d7) {
                    }
                } else if (i31 != 2) {
                    z7 = z16;
                    if (i31 != 3) {
                        dArr3 = dArr8;
                        oVar4 = oVar18;
                        d7 = 0.0d;
                    } else {
                        d7 = oVar20.f5669e;
                        dArr3 = dArr8;
                        oVar4 = oVar18;
                        if (oVar17.f5667c <= d7 && oVar17.f5669e >= d7) {
                            z8 = true;
                        }
                    }
                    z8 = false;
                } else {
                    z7 = z16;
                    dArr3 = dArr8;
                    oVar4 = oVar18;
                    d7 = oVar20.f5668d;
                    if (oVar17.f5666a > d7 || oVar17.f5668d < d7) {
                        z8 = false;
                    }
                }
                if (z8) {
                    int iM = mVar.m(iVar3.f5512b);
                    o oVar21 = oVar20;
                    z9 = true;
                    for (int i33 = -1; iM != i33; i33 = -1) {
                        int iN = mVar.n(iM);
                        i iVar4 = iVar3;
                        int i34 = -1;
                        int i35 = -1;
                        int iU = iN;
                        while (true) {
                            z3 z3VarC = mVar.C(iU);
                            if (z3VarC == null) {
                                mVar.G(iU, s3Var6);
                                oVar6 = oVar17;
                                vVar4.D(0, s3Var6);
                                mVar.G(mVar.u(iU), s3Var7);
                                vVar4.D(1, s3Var7);
                                z3Var = vVar4;
                            } else {
                                oVar6 = oVar17;
                                z3Var = z3VarC;
                            }
                            oVar7 = oVar4;
                            boolean z18 = z9;
                            z3Var.r(oVar7);
                            int iB3 = b(oVar7, i31, d7);
                            if (iB3 == -1) {
                                int iL2 = z3Var.L(z17, d7, dArr7, dArr3);
                                double[] dArr9 = dArr3;
                                if (iL2 > 0) {
                                    iR0 = mVar.r0(iU, dArr9, iL2);
                                    dArr4 = dArr7;
                                    i18 = 1;
                                } else {
                                    dArr4 = dArr7;
                                    i18 = 1;
                                    iR0 = 0;
                                }
                                i16 = iR0 + i18;
                                i9 = iN;
                                i11 = iU;
                                i12 = iM;
                                dArr3 = dArr9;
                                int iU2 = mVar.u(iU);
                                i13 = i34;
                                int i36 = i35;
                                int i37 = 0;
                                int i38 = -1;
                                iVar2 = iVar4;
                                while (i37 < i16) {
                                    mVar.G(iU, s3Var6);
                                    mVar.G(iU2, s3Var7);
                                    z3 z3VarC2 = mVar.C(iU);
                                    if (z3VarC2 == null) {
                                        i19 = i16;
                                        vVar4.D(0, s3Var6);
                                        vVar4.D(1, s3Var7);
                                        z3Var2 = vVar4;
                                    } else {
                                        i19 = i16;
                                        z3Var2 = z3VarC2;
                                    }
                                    z3Var2.r(oVar19);
                                    int iB4 = b(oVar19, i31, d7);
                                    int i39 = iB3;
                                    int i40 = -1;
                                    if (iB4 == -1) {
                                        int i41 = iU;
                                        if (z17) {
                                            i20 = i13;
                                            i21 = i37;
                                            if (Math.abs(s3Var6.f5731c - d7) < Math.abs(s3Var7.f5731c - d7)) {
                                                s3Var6.f5731c = d7;
                                                iU = i41;
                                                mVar.p0(iU, s3Var6);
                                            } else {
                                                iU = i41;
                                                s3Var7.f5731c = d7;
                                                mVar.p0(iU2, s3Var7);
                                            }
                                        } else {
                                            i20 = i13;
                                            i21 = i37;
                                            if (Math.abs(s3Var6.f5730a - d7) < Math.abs(s3Var7.f5730a - d7)) {
                                                s3Var6.f5730a = d7;
                                                iU = i41;
                                                mVar.p0(iU, s3Var6);
                                            } else {
                                                s3Var7.f5730a = d7;
                                                iU = i41;
                                                mVar.p0(iU2, s3Var7);
                                            }
                                        }
                                        z3 z3VarC3 = mVar.C(iU);
                                        if (z3VarC3 == null) {
                                            vVar4.D(0, s3Var6);
                                            i22 = 1;
                                            vVar4.D(1, s3Var7);
                                            z3VarC3 = vVar4;
                                        } else {
                                            i22 = 1;
                                        }
                                        z3VarC3.r(oVar19);
                                        iB4 = b(oVar19, i31, d7);
                                        iVar2 = iVar3;
                                        i40 = -1;
                                    } else {
                                        i20 = i13;
                                        i21 = i37;
                                        i22 = 1;
                                    }
                                    if (i36 == i40) {
                                        i36 = iB4;
                                    }
                                    if ((i20 != 0 || iB4 != i22) && (((i23 = i20) != i22 || iB4 != 0) && i23 == 0 && iB4 == 0)) {
                                        eVar.m(iU);
                                    }
                                    if (iB4 == 1) {
                                        z18 = false;
                                    }
                                    i37 = i21 + 1;
                                    i13 = iB4;
                                    iB3 = i39;
                                    i16 = i19;
                                    i38 = iU2;
                                    iU2 = mVar.u(iU2);
                                    iU = i38;
                                }
                                i14 = i36;
                                i15 = i38;
                                i10 = iB3;
                            } else {
                                i9 = iN;
                                i10 = iB3;
                                i11 = iU;
                                dArr4 = dArr7;
                                i12 = iM;
                                iVar2 = iVar4;
                                i13 = i34;
                                i14 = i35;
                                i15 = -1;
                                i16 = 0;
                            }
                            if (i16 == 0) {
                                if (i14 == -1) {
                                    i14 = i10;
                                }
                                int i42 = i10;
                                if (!(i13 == 0 && i42 == 1) && (!(i13 == 1 && i42 == 0) && i13 == 0 && i42 == 0)) {
                                    i17 = i11;
                                    eVar.m(i17);
                                } else {
                                    i17 = i11;
                                }
                                if (i42 == 1) {
                                    z18 = false;
                                }
                                i34 = i42;
                                i35 = i14;
                                iU = mVar.u(i17);
                                iN = i9;
                                z9 = z18;
                            } else {
                                i35 = i14;
                                i34 = i13;
                                z9 = z18;
                                iU = i15;
                                iN = i9;
                            }
                            if (iU == iN) {
                                break;
                            }
                            dArr7 = dArr4;
                            iVar4 = iVar2;
                            iM = i12;
                            oVar17 = oVar6;
                            oVar4 = oVar7;
                        }
                        if (i35 == 0 && i34 == 0) {
                            eVar.m(iN);
                        }
                        int i43 = eVar.f5460c;
                        for (int i44 = 0; i44 < i43; i44++) {
                            mVar.S(eVar.f5459a[i44], false);
                        }
                        eVar.t();
                        int i45 = i12;
                        iM = mVar.y(i45) < 3 ? mVar.P(i45) : mVar.t(i45);
                        oVar21 = oVar;
                        dArr7 = dArr4;
                        iVar3 = iVar2;
                        oVar17 = oVar6;
                        oVar4 = oVar7;
                    }
                    iVar = iVar3;
                    oVar5 = oVar21;
                } else {
                    z9 = z7;
                    iVar = iVar3;
                    oVar5 = oVar20;
                }
                i31++;
                oVar20 = oVar5;
                iVar3 = iVar;
                z16 = z9;
                oVar18 = oVar4;
                dArr8 = dArr3;
            }
            boolean z19 = false;
            if (!z16) {
                iVar3.f5513c = -1;
                iVar3.g(oVar.f5666a, false);
                iVar3.g(oVar.f5668d, false);
                iVar3.g(oVar.f5667c, true);
                iVar3.g(oVar.f5669e, true);
                e eVar2 = iVar3.f5514d;
                eVar2.s(0);
                eVar2.r(100);
                iVar3.f5513c = mVar.j();
                s3 s3Var8 = new s3();
                int iM2 = mVar.m(iVar3.f5512b);
                int i46 = -1;
                while (iM2 != i46) {
                    int iN2 = mVar.n(iM2);
                    int iY = mVar.y(iM2);
                    int i47 = 0;
                    while (i47 < iY) {
                        mVar.G(iN2, s3Var8);
                        double d10 = oVar.f5666a;
                        double d11 = s3Var8.f5730a;
                        if (d10 == d11 || oVar.f5668d == d11) {
                            mVar.n0(iN2, iVar3.f5513c, eVar2.f5460c);
                            eVar2.m(iN2);
                        } else {
                            double d12 = oVar.f5667c;
                            double d13 = s3Var8.f5731c;
                            if (d12 == d13 || oVar.f5669e == d13) {
                            }
                        }
                        i47++;
                        iN2 = mVar.u(iN2);
                    }
                    iM2 = mVar.t(iM2);
                    i46 = -1;
                    z19 = false;
                }
                iVar3.f(oVar.f5666a, z19);
                iVar3.f(oVar.f5668d, z19);
                iVar3.f(oVar.f5667c, true);
                iVar3.f(oVar.f5669e, true);
                int i48 = eVar2.f5460c;
                for (int i49 = 0; i49 < i48; i49++) {
                    int i50 = eVar2.f5459a[i49];
                    if (i50 != -1) {
                        mVar.g0(i50, -1);
                    }
                }
                int iM3 = mVar.m(iVar3.f5512b);
                int i51 = -1;
                int i52 = 0;
                int i53 = 0;
                while (iM3 != i51) {
                    int iN3 = mVar.n(iM3);
                    if (iN3 == -1 || iM3 != mVar.x(iN3)) {
                        int iT = mVar.t(iM3);
                        mVar.Y(iM3, -1);
                        mVar.Q(iM3);
                        iM3 = iT;
                    } else {
                        int iU3 = iN3;
                        int i54 = 0;
                        do {
                            mVar.g0(iU3, iM3);
                            i54++;
                            iU3 = mVar.u(iU3);
                        } while (iU3 != iN3);
                        if (i54 <= 2) {
                            eVar2.f5459a[mVar.E(iN3, iVar3.f5513c)] = -1;
                            int iS = mVar.S(iN3, false);
                            if (i54 == 2) {
                                eVar2.f5459a[mVar.E(iS, iVar3.f5513c)] = -1;
                                mVar.S(iS, false);
                            }
                            int iT2 = mVar.t(iM3);
                            mVar.Y(iM3, -1);
                            mVar.Q(iM3);
                            iM3 = iT2;
                        } else {
                            mVar.l0(iM3, false);
                            mVar.c0(iM3, mVar.B(iN3));
                            mVar.f0(iM3, i54);
                            i52 += i54;
                            i53++;
                            iM3 = mVar.t(iM3);
                        }
                    }
                    i51 = -1;
                }
                int i55 = eVar2.f5460c;
                int i56 = i52;
                int i57 = i53;
                int i58 = 0;
                while (i58 < i55) {
                    int i59 = eVar2.f5459a[i58];
                    if (i59 != -1 && mVar.x(i59) == -1) {
                        int I = mVar.I(iVar3.f5512b);
                        int i60 = i59;
                        int i61 = 0;
                        while (true) {
                            mVar.g0(i60, I);
                            i61++;
                            int iU4 = mVar.u(i60);
                            if (iU4 == i59) {
                                break;
                            }
                            i60 = iU4;
                        }
                        if (i61 <= 2) {
                            eVar2.f5459a[mVar.E(i59, iVar3.f5513c)] = -1;
                            int iS2 = mVar.S(i59, false);
                            if (i61 == 2) {
                                int iE2 = mVar.E(iS2, iVar3.f5513c);
                                if (iE2 >= 0) {
                                    eVar2.f5459a[iE2] = -1;
                                }
                                mVar.S(iS2, false);
                            }
                            mVar.t(I);
                            mVar.Y(I, -1);
                            mVar.Q(I);
                        } else {
                            mVar.U(I, true);
                            mVar.f0(I, i61);
                            mVar.Y(I, i59);
                            mVar.c0(I, mVar.B(i59));
                            mVar.l0(I, false);
                            i56 += i61;
                            i57++;
                        }
                    }
                    i58++;
                    i51 = -1;
                }
                mVar.Z(iVar3.f5512b, i57);
                mVar.a0(iVar3.f5512b, i56);
                int iS3 = mVar.f5609b;
                int iA = 0;
                while (iS3 != i51) {
                    iA += mVar.A(iS3);
                    iS3 = mVar.s(iS3);
                    i51 = -1;
                }
                mVar.f5608a = iA;
                qVarI = mVar.o(iVar3.f5512b);
            }
            return (w) qVarI;
        }
        v3Var = v3Var2;
        qVarI = v3Var.i();
        return (w) qVarI;
    }

    public final void a(int i5, int i6, e eVar) {
        m mVar = this.f5511a;
        eVar.f5459a[mVar.E(i5, i6)] = -1;
        this.f5514d.f5459a[mVar.E(i5, this.f5513c)] = -1;
        int iX = mVar.x(i5);
        if (iX == -1 || mVar.n(iX) != i5) {
            return;
        }
        mVar.Y(iX, -1);
        mVar.c0(iX, -1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x019b, code lost:
    
        r0.e(r1, r2, r3, r4, r5, r12);
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01be A[EDGE_INSN: B:155:0x01be->B:107:0x01be BREAK  A[LOOP:4: B:26:0x006b->B:110:0x01ca], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0173 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018a A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(double d5, boolean z5) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iB;
        int i10;
        int i11;
        boolean z6;
        int i12;
        int i13;
        int i14;
        int iB2;
        int i15;
        int i16;
        int i17;
        i iVar;
        e eVar;
        int i18;
        int i19;
        int i20;
        s3 s3Var = new s3();
        int i21 = 0;
        e eVar2 = new e(0);
        eVar2.r(100);
        m mVar = this.f5511a;
        int iJ = mVar.j();
        e eVar3 = this.f5514d;
        int i22 = eVar3.f5460c;
        int i23 = 0;
        while (true) {
            i5 = -1;
            if (i23 >= i22) {
                break;
            }
            int i24 = eVar3.f5459a[i23];
            if (i24 != -1) {
                int iU = mVar.u(i24);
                mVar.G(i24, s3Var);
                if (z5) {
                    if (s3Var.f5731c == d5) {
                        mVar.G(iU, s3Var);
                        if (z5) {
                            if (s3Var.f5731c == d5) {
                                if (mVar.E(i24, iJ) != -2) {
                                    eVar2.m(i24);
                                    mVar.n0(i24, iJ, -2);
                                }
                                if (mVar.E(iU, iJ) != -2) {
                                    eVar2.m(iU);
                                    mVar.n0(iU, iJ, -2);
                                }
                            }
                        } else if (s3Var.f5730a == d5) {
                        }
                    }
                } else if (s3Var.f5730a == d5) {
                }
            }
            i23++;
            i21 = 0;
        }
        int i25 = eVar2.f5460c;
        if (i25 == 0) {
            mVar.R(iJ);
            return;
        }
        eVar2.l(i21, i25, new a(this));
        int i26 = eVar2.f5460c;
        int i27 = 0;
        while (i27 < i26) {
            mVar.n0(eVar2.f5459a[i27], iJ, i27);
            i27++;
            i5 = -1;
        }
        s3 s3Var2 = new s3();
        s3 s3Var3 = new s3();
        s3Var3.h();
        int i28 = eVar2.f5460c;
        int i29 = -1;
        int i30 = 0;
        while (i30 < i28) {
            int i31 = eVar2.f5459a[i30];
            if (i31 == i5) {
                i6 = i30;
                i7 = i28;
                i29 = i29;
            } else {
                mVar.G(i31, s3Var);
                if (!s3Var.f(s3Var3)) {
                    if (i29 != i5) {
                        while (true) {
                            int i32 = i30 - i29 > 1 ? i30 - 1 : i30;
                            int i33 = i29;
                            boolean z7 = false;
                            while (true) {
                                if (i33 >= i32) {
                                    i8 = i29;
                                    i6 = i30;
                                    i7 = i28;
                                    break;
                                }
                                int i34 = eVar2.f5459a[i33];
                                if (i34 == i5) {
                                    i8 = i29;
                                    i9 = i30;
                                } else {
                                    int iU2 = mVar.u(i34);
                                    if (d(i34, iU2) < 0) {
                                        mVar.G(iU2, s3Var2);
                                        i8 = i29;
                                        i9 = i30;
                                        if (!z5 ? s3Var2.f5730a != d5 : s3Var2.f5731c != d5) {
                                        }
                                        iB = mVar.B(i34);
                                        if (d(i34, iB) < 0) {
                                            mVar.G(iB, s3Var2);
                                            if (!z5 ? s3Var2.f5730a == d5 : s3Var2.f5731c == d5) {
                                                i10 = iB;
                                            }
                                            if (iU2 == i5 && i10 != i5) {
                                                a(i34, iJ, eVar2);
                                                mVar.S(i34, false);
                                                a(iU2, iJ, eVar2);
                                                mVar.S(iU2, false);
                                                i12 = i33;
                                                i13 = i32;
                                                i7 = i28;
                                                i6 = i9;
                                                z7 = true;
                                                i33 = i12 + 1;
                                                i30 = i6;
                                                i29 = i8;
                                                i32 = i13;
                                                i28 = i7;
                                                i5 = -1;
                                            } else if (iU2 == i5 || i10 != i5) {
                                                i11 = i33 + 1;
                                                i6 = i9;
                                                while (true) {
                                                    if (i11 >= i6) {
                                                        z6 = z7;
                                                        i12 = i33;
                                                        i13 = i32;
                                                        i7 = i28;
                                                        break;
                                                    }
                                                    boolean z8 = z7;
                                                    int i35 = eVar2.f5459a[i11];
                                                    i12 = i33;
                                                    if (i35 == -1) {
                                                        i13 = i32;
                                                        i15 = i11;
                                                        i7 = i28;
                                                    } else {
                                                        int iU3 = mVar.u(i35);
                                                        if (d(i35, iU3) < 0) {
                                                            mVar.G(iU3, s3Var2);
                                                            i13 = i32;
                                                            if (!z5 ? s3Var2.f5730a == d5 : s3Var2.f5731c == d5) {
                                                                i14 = iU3;
                                                            }
                                                            iB2 = mVar.B(i35);
                                                            if (d(i35, iB2) >= 0) {
                                                                mVar.G(iB2, s3Var2);
                                                                i15 = i11;
                                                                i16 = i10;
                                                                if (!z5 ? s3Var2.f5730a == d5 : s3Var2.f5731c == d5) {
                                                                    i10 = iB2;
                                                                    i17 = -1;
                                                                }
                                                                if (i14 == i17 && i10 != i17) {
                                                                    a(i35, iJ, eVar2);
                                                                    mVar.S(i35, false);
                                                                    a(i14, iJ, eVar2);
                                                                    mVar.S(i14, false);
                                                                    i7 = i28;
                                                                    z6 = true;
                                                                    break;
                                                                }
                                                                if (iU2 != i17 && i10 != i17) {
                                                                    iVar = this;
                                                                    eVar = eVar2;
                                                                    i18 = i34;
                                                                    i20 = iU2;
                                                                    i19 = i35;
                                                                    i7 = i28;
                                                                    break;
                                                                }
                                                                i7 = i28;
                                                                i10 = i16;
                                                                if (i10 != -1 && i14 != -1) {
                                                                    iVar = this;
                                                                    eVar = eVar2;
                                                                    int i36 = i14;
                                                                    i18 = i35;
                                                                    i19 = i34;
                                                                    i20 = i36;
                                                                    break;
                                                                }
                                                            } else {
                                                                i15 = i11;
                                                                i16 = i10;
                                                            }
                                                            i17 = -1;
                                                            i10 = -1;
                                                            if (i14 == i17) {
                                                            }
                                                            if (iU2 != i17) {
                                                                i7 = i28;
                                                                i10 = i16;
                                                                if (i10 != -1) {
                                                                    iVar = this;
                                                                    eVar = eVar2;
                                                                    int i362 = i14;
                                                                    i18 = i35;
                                                                    i19 = i34;
                                                                    i20 = i362;
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            i13 = i32;
                                                        }
                                                        i14 = -1;
                                                        iB2 = mVar.B(i35);
                                                        if (d(i35, iB2) >= 0) {
                                                        }
                                                        i17 = -1;
                                                        i10 = -1;
                                                        if (i14 == i17) {
                                                        }
                                                        if (iU2 != i17) {
                                                        }
                                                    }
                                                    i34 = i34;
                                                    i33 = i12;
                                                    i32 = i13;
                                                    i28 = i7;
                                                    i11 = i15 + 1;
                                                    z7 = z8;
                                                }
                                                z7 = z6;
                                                if (z6) {
                                                    break;
                                                }
                                                i33 = i12 + 1;
                                                i30 = i6;
                                                i29 = i8;
                                                i32 = i13;
                                                i28 = i7;
                                                i5 = -1;
                                            }
                                        }
                                        i10 = -1;
                                        if (iU2 == i5) {
                                        }
                                        if (iU2 == i5) {
                                        }
                                        i11 = i33 + 1;
                                        i6 = i9;
                                        while (true) {
                                            if (i11 >= i6) {
                                            }
                                            i34 = i34;
                                            i33 = i12;
                                            i32 = i13;
                                            i28 = i7;
                                            i11 = i15 + 1;
                                            z7 = z8;
                                        }
                                        z7 = z6;
                                        if (z6) {
                                        }
                                    } else {
                                        i8 = i29;
                                        i9 = i30;
                                    }
                                    iU2 = -1;
                                    iB = mVar.B(i34);
                                    if (d(i34, iB) < 0) {
                                    }
                                    i10 = -1;
                                    if (iU2 == i5) {
                                    }
                                    if (iU2 == i5) {
                                    }
                                    i11 = i33 + 1;
                                    i6 = i9;
                                    while (true) {
                                        if (i11 >= i6) {
                                        }
                                        i34 = i34;
                                        i33 = i12;
                                        i32 = i13;
                                        i28 = i7;
                                        i11 = i15 + 1;
                                        z7 = z8;
                                    }
                                    z7 = z6;
                                    if (z6) {
                                    }
                                }
                                i12 = i33;
                                i13 = i32;
                                i7 = i28;
                                i6 = i9;
                                i33 = i12 + 1;
                                i30 = i6;
                                i29 = i8;
                                i32 = i13;
                                i28 = i7;
                                i5 = -1;
                            }
                            if (!z7) {
                                break;
                            }
                            i30 = i6;
                            i29 = i8;
                            i28 = i7;
                            i5 = -1;
                        }
                    } else {
                        i6 = i30;
                        i7 = i28;
                    }
                    s3Var3.f5730a = s3Var.f5730a;
                    s3Var3.f5731c = s3Var.f5731c;
                    i29 = i6;
                }
            }
            i30 = i6 + 1;
            i28 = i7;
            i5 = -1;
        }
        mVar.R(iJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(double d5, boolean z5) {
        int i5;
        s3 s3Var;
        int i6;
        int i7;
        s3 s3Var2;
        e eVar;
        e eVar2;
        boolean z6;
        e eVar3;
        s3 s3Var3;
        s3 s3Var4;
        m mVar = this.f5511a;
        int iJ = mVar.j();
        s3 s3Var5 = new s3();
        int i8 = 0;
        e eVar4 = new e(0);
        eVar4.r(100);
        int iM = mVar.m(this.f5512b);
        while (true) {
            i5 = -1;
            if (iM == -1) {
                break;
            }
            int iN = mVar.n(iM);
            int iY = mVar.y(iM);
            int i9 = 0;
            while (i9 < iY) {
                int iU = mVar.u(iN);
                mVar.G(iN, s3Var5);
                if (!z5 ? s3Var5.f5730a == d5 : s3Var5.f5731c == d5) {
                    mVar.G(iU, s3Var5);
                    if (!z5 ? s3Var5.f5730a == d5 : s3Var5.f5731c == d5) {
                        if (mVar.E(iN, iJ) != 1) {
                            eVar4.m(iN);
                            mVar.n0(iN, iJ, 1);
                        }
                        if (mVar.E(iU, iJ) != 1) {
                            eVar4.m(iU);
                            mVar.n0(iU, iJ, 1);
                        }
                    }
                }
                i9++;
                iN = iU;
            }
            iM = mVar.t(iM);
            i8 = 0;
        }
        mVar.R(iJ);
        int i10 = eVar4.f5460c;
        if (i10 < 3) {
            return;
        }
        eVar4.l(i8, i10, new a(this));
        s3 s3Var6 = new s3();
        s3 s3Var7 = new s3();
        s3 s3Var8 = new s3();
        s3Var7.h();
        e eVar5 = new e(i8);
        e eVar6 = new e(i8);
        int iJ2 = mVar.j();
        int iJ3 = mVar.j();
        int i11 = eVar4.f5460c;
        int i12 = -1;
        int i13 = 0;
        while (i13 < i11) {
            mVar.G(eVar4.f5459a[i13], s3Var5);
            if (s3Var5.f(s3Var7)) {
                s3Var = s3Var8;
                i6 = i11;
                i7 = i13;
                s3Var2 = s3Var7;
                eVar6 = eVar6;
            } else if (i12 == i5) {
                s3Var7.f5730a = s3Var5.f5730a;
                s3Var7.f5731c = s3Var5.f5731c;
                s3Var = s3Var8;
                i6 = i11;
                i12 = i13;
                i7 = i12;
                s3Var2 = s3Var7;
            } else {
                while (i12 < i13) {
                    e eVar7 = eVar5;
                    int i14 = i11;
                    int i15 = i13;
                    int i16 = eVar4.f5459a[i12];
                    int iU2 = mVar.u(i16);
                    int iB = mVar.B(i16);
                    if (d(i16, iU2) < 0) {
                        mVar.G(iU2, s3Var6);
                        eVar2 = eVar6;
                        if (!z5 ? s3Var6.f5730a == d5 : s3Var6.f5731c == d5) {
                            eVar3 = eVar7;
                            eVar3.m(i16);
                            mVar.n0(i16, iJ3, 1);
                            z6 = true;
                        }
                        if (d(i16, iB) >= 0) {
                            mVar.G(iB, s3Var6);
                            s3Var3 = s3Var7;
                            s3Var4 = s3Var8;
                            if (z5) {
                                if (s3Var6.f5731c == d5) {
                                    if (!z6) {
                                        eVar3.m(i16);
                                    }
                                    mVar.n0(i16, iJ2, 1);
                                }
                            } else if (s3Var6.f5730a == d5) {
                            }
                        } else {
                            s3Var3 = s3Var7;
                            s3Var4 = s3Var8;
                        }
                        i12++;
                        eVar5 = eVar3;
                        s3Var7 = s3Var3;
                        eVar6 = eVar2;
                        s3Var8 = s3Var4;
                        i11 = i14;
                        i13 = i15;
                    } else {
                        eVar2 = eVar6;
                    }
                    eVar3 = eVar7;
                    z6 = false;
                    if (d(i16, iB) >= 0) {
                    }
                    i12++;
                    eVar5 = eVar3;
                    s3Var7 = s3Var3;
                    eVar6 = eVar2;
                    s3Var8 = s3Var4;
                    i11 = i14;
                    i13 = i15;
                }
                int i17 = eVar5.f5460c;
                int i18 = 0;
                while (i18 < i17) {
                    int i19 = eVar5.f5459a[i18];
                    int i20 = i17;
                    int iE = mVar.E(i19, iJ2);
                    int i21 = i11;
                    int iE2 = mVar.E(i19, iJ3);
                    int i22 = i13;
                    int i23 = 1;
                    if (iE == 1) {
                        int iB2 = mVar.B(i19);
                        mVar.G(iB2, s3Var8);
                        eVar = eVar5;
                        double[] dArr = {0.0d};
                        if (s3Var8.f(s3Var5)) {
                            i23 = 1;
                        } else {
                            double dSqrt = Math.sqrt(s3.i(s3Var8, s3Var5)) / Math.sqrt(s3.i(s3Var7, s3Var8));
                            dArr[0] = dSqrt;
                            if (dSqrt == 0.0d) {
                                dArr[0] = 2.220446049250313E-16d;
                            } else if (dSqrt == 1.0d) {
                                dArr[0] = 0.9999999999999998d;
                            }
                            i23 = 1;
                            mVar.r0(iB2, dArr, 1);
                            int iB3 = mVar.B(i19);
                            mVar.p0(iB3, s3Var5);
                            eVar6.m(iB3);
                            mVar.n0(iB3, iJ2, 1);
                            mVar.n0(iB3, iJ3, -1);
                        }
                    } else {
                        eVar = eVar5;
                    }
                    if (iE2 == i23) {
                        mVar.G(mVar.u(i19), s3Var8);
                        double[] dArr2 = new double[i23];
                        dArr2[0] = 0.0d;
                        if (!s3Var8.f(s3Var5)) {
                            double dSqrt2 = Math.sqrt(s3.i(s3Var7, s3Var5)) / Math.sqrt(s3.i(s3Var7, s3Var8));
                            dArr2[0] = dSqrt2;
                            if (dSqrt2 == 0.0d) {
                                dArr2[0] = 2.220446049250313E-16d;
                            } else if (dSqrt2 == 1.0d) {
                                dArr2[0] = 0.9999999999999998d;
                            }
                            mVar.r0(i19, dArr2, 1);
                            int iU3 = mVar.u(i19);
                            mVar.p0(iU3, s3Var5);
                            eVar6.m(iU3);
                            mVar.n0(iU3, iJ2, -1);
                            mVar.n0(iU3, iJ3, 1);
                        }
                    }
                    i18++;
                    i17 = i20;
                    i11 = i21;
                    i13 = i22;
                    eVar5 = eVar;
                }
                eVar5.t();
                s3Var7.f5730a = s3Var5.f5730a;
                s3Var7.f5731c = s3Var5.f5731c;
                s3Var = s3Var8;
                i6 = i11;
                i12 = i13;
                i7 = i12;
                s3Var2 = s3Var7;
                e eVar8 = eVar6;
                eVar6 = eVar5;
                eVar5 = eVar8;
            }
            i13 = i7 + 1;
            s3Var7 = s3Var2;
            s3Var8 = s3Var;
            i11 = i6;
            i5 = -1;
        }
        mVar.R(iJ2);
        mVar.R(iJ3);
    }
}
