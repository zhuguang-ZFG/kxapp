package w0;

import w0.e;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f5462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f5464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f5465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f5466e;
    public e f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5472l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f5473m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f5474n = null;

    public static class a extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e4 f5475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s3 f5476b = new s3();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s3 f5477c = new s3();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final s3 f5478d = new s3();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final s3 f5479e = new s3();
        public final s3 f = new s3();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final s3 f5480g = new s3();

        public a(e4 e4Var) {
            this.f5475a = e4Var;
        }

        @Override // w0.e.a
        public final int a(int i5, int i6) {
            e4 e4Var = this.f5475a;
            int i7 = e4Var.f5465d.f5459a[i5];
            m mVar = e4Var.f5462a;
            s3 s3Var = this.f5476b;
            mVar.G(i7, s3Var);
            int i8 = e4Var.f5465d.f5459a[i6];
            m mVar2 = e4Var.f5462a;
            s3 s3Var2 = this.f5477c;
            mVar2.G(i8, s3Var2);
            if (s3Var.f(s3Var2)) {
                return 0;
            }
            int i9 = e4Var.f5466e.f5459a[i5];
            m mVar3 = e4Var.f5462a;
            s3 s3Var3 = this.f5478d;
            mVar3.G(i9, s3Var3);
            int i10 = e4Var.f5466e.f5459a[i6];
            m mVar4 = e4Var.f5462a;
            s3 s3Var4 = this.f5479e;
            mVar4.G(i10, s3Var4);
            s3 s3Var5 = this.f;
            s3Var5.j(s3Var, s3Var3);
            s3 s3Var6 = this.f5480g;
            s3Var6.j(s3Var2, s3Var4);
            return s3.a(s3Var5, s3Var6);
        }
    }

    public static class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e4 f5481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s3 f5482b = new s3();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s3 f5483c = new s3();

        public b(e4 e4Var) {
            this.f5481a = e4Var;
        }

        @Override // w0.e.a
        public final int a(int i5, int i6) {
            e4 e4Var = this.f5481a;
            m mVar = e4Var.f5462a;
            s3 s3Var = this.f5482b;
            mVar.G(i5, s3Var);
            m mVar2 = e4Var.f5462a;
            s3 s3Var2 = this.f5483c;
            mVar2.G(i6, s3Var2);
            int iD = s3Var.d(s3Var2);
            if (iD != 0) {
                return iD;
            }
            int iX = e4Var.f5462a.x(i5);
            int iX2 = e4Var.f5462a.x(i6);
            if (iX < iX2) {
                return -1;
            }
            return iX == iX2 ? 0 : 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x077c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v17, types: [int] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(m mVar, int i5, boolean z5) {
        boolean z6;
        double d5;
        int i6;
        int i7;
        int iR;
        e4 e4Var = new e4();
        e4Var.f5462a = mVar;
        e4Var.f5463b = i5;
        e4Var.f5472l = z5;
        int i8 = 4;
        int i9 = -1;
        boolean z7 = false;
        if (mVar.q(i5) == 1736) {
            if ((e4Var.f5462a.f5622q.d(e4Var.f5463b, 2) & 134217728) != 0) {
                l4 l4Var = new l4();
                boolean z8 = e4Var.f5472l;
                m mVar2 = e4Var.f5462a;
                int i10 = e4Var.f5463b;
                l4Var.f = z8;
                l4Var.f5603a = new k4();
                boolean z9 = (134217728 & mVar2.f5622q.d(i10, 2)) != 0;
                int iQ = mVar2.q(i10);
                if (!z9 || iQ == 550) {
                    l4Var.f5603a.B(mVar2, i10);
                } else {
                    k4 k4Var = l4Var.f5603a;
                    k4Var.getClass();
                    e eVar = new e(0);
                    eVar.m(i10);
                    k4Var.G(mVar2, 5, eVar, true);
                }
                k4 k4Var2 = l4Var.f5603a;
                if (!k4Var2.f5584w) {
                    k4Var2.f5585x = Double.NaN;
                    int iK = k4Var2.k(i10);
                    l4Var.e(iK + 1);
                    l4Var.f5607e[iK] = true;
                    if (mVar2.q(i10) == 1736 || (z9 && mVar2.q(i10) != 550)) {
                        mVar2.W(i10, 0);
                        iR = l4Var.r(i10, -1, -1);
                    } else if (mVar2.q(i10) == 1607) {
                        iR = l4Var.s(-1);
                    } else {
                        if (mVar2.q(i10) != 550) {
                            throw new r("internal error");
                        }
                        iR = l4Var.p();
                    }
                    int iM = mVar2.m(iR);
                    int iM2 = mVar2.m(i10);
                    int iD = mVar2.f5622q.d(iR, 4);
                    int iD2 = mVar2.f5622q.d(i10, 4);
                    for (int iM3 = mVar2.m(iR); iM3 != -1; iM3 = mVar2.t(iM3)) {
                        mVar2.f5619m.h(iM3, 7, i10);
                    }
                    for (int iM4 = mVar2.m(i10); iM4 != -1; iM4 = mVar2.t(iM4)) {
                        mVar2.f5619m.h(iM4, 7, iR);
                    }
                    mVar2.X(iR, iM2);
                    mVar2.X(i10, iM);
                    mVar2.b0(iR, iD2);
                    mVar2.b0(i10, iD);
                    int iA = mVar2.A(iR);
                    int iV = mVar2.v(iR);
                    int iA2 = mVar2.A(i10);
                    int iV2 = mVar2.v(i10);
                    mVar2.a0(iR, iA2);
                    mVar2.a0(i10, iA);
                    mVar2.Z(iR, iV2);
                    mVar2.Z(i10, iV);
                    int iD3 = mVar2.f5622q.d(iR, 2);
                    mVar2.f5622q.h(iR, 2, mVar2.f5622q.d(i10, 2));
                    mVar2.f5622q.h(i10, 2, iD3);
                    for (int iM5 = mVar2.m(iR); iM5 != -1; iM5 = mVar2.P(iM5)) {
                    }
                    int iD4 = mVar2.f5622q.d(iR, 0);
                    int iS = mVar2.s(iR);
                    if (iD4 != -1) {
                        mVar2.f5622q.h(iD4, 1, iS);
                    } else {
                        mVar2.f5609b = iS;
                    }
                    if (iS != -1) {
                        mVar2.f5622q.h(iS, 0, iD4);
                    } else {
                        mVar2.f5610c = iD4;
                    }
                    mVar2.f5622q.b(iR);
                }
            }
        }
        e4Var.f5468h = -1;
        e4Var.f5469i = -1;
        int iA3 = e4Var.f5462a.A(e4Var.f5463b);
        e eVar2 = new e(0);
        eVar2.r(iA3);
        int iM6 = e4Var.f5462a.m(e4Var.f5463b);
        while (iM6 != i9) {
            int iN = e4Var.f5462a.n(iM6);
            int iY = e4Var.f5462a.y(iM6);
            int iU = iN;
            for (int i11 = 0; i11 < iY; i11++) {
                eVar2.m(iU);
                iU = e4Var.f5462a.u(iU);
            }
            iM6 = e4Var.f5462a.t(iM6);
            i8 = 4;
            i9 = -1;
        }
        eVar2.l(0, iA3, new b(e4Var));
        e4Var.f5468h = e4Var.f5462a.j();
        t tVar = new t();
        e4Var.f5464c = tVar;
        h4 h4Var = tVar.f5733b;
        int iF = h4Var.f();
        h4Var.h(iF, 3, tVar.f5734c);
        h4Var.h(iF, i8, 0);
        h4Var.h(iF, 5, 0);
        int i12 = tVar.f5734c;
        if (i12 != i9) {
            h4Var.h(i12, 2, iF);
        }
        tVar.f5734c = iF;
        e4Var.f5467g = iF;
        int i13 = 0;
        while (i13 < iA3) {
            int i14 = eVar2.f5459a[i13];
            t tVar2 = e4Var.f5464c;
            int i15 = e4Var.f5467g;
            h4 h4Var2 = tVar2.f5732a;
            int iF2 = h4Var2.f();
            h4 h4Var3 = tVar2.f5732a;
            h4Var3.h(iF2, 2, -1);
            h4 h4Var4 = tVar2.f5733b;
            if (-1 == h4Var4.d(i15, 0)) {
                h4Var4.h(i15, 0, iF2);
            }
            int iD5 = h4Var4.d(i15, 1);
            h4Var3.h(iF2, 1, iD5);
            if (iD5 != -1) {
                h4Var3.h(iD5, 2, iF2);
            }
            h4Var4.h(i15, 1, iF2);
            z7 = false;
            h4Var2.h(iF2, 0, i14);
            h4Var4.h(i15, 4, h4Var4.d(i15, 4) + 1);
            e4Var.f5462a.n0(i14, e4Var.f5468h, iF2);
            i13++;
            i9 = -1;
        }
        e4Var.f5469i = e4Var.f5462a.j();
        e4Var.f5470j = i9;
        e4Var.b();
        int i16 = 0;
        boolean z10 = z7;
        while (true) {
            e4Var.f5471k = i9;
            s3 s3Var = new s3();
            s3 s3Var2 = new s3();
            int iD6 = e4Var.f5464c.f5733b.d(e4Var.f5467g, z10 ? 1 : 0);
            int i17 = 0;
            boolean z11 = false;
            boolean z12 = z10;
            while (iD6 != i9) {
                int iA4 = e4Var.f5464c.a(iD6);
                if (e4Var.f5471k != -1) {
                    e4Var.f5462a.G(iA4, s3Var2);
                    if (s3Var.f(s3Var2)) {
                        i17++;
                        if (iD6 == -1) {
                            iD6 = e4Var.f5464c.b(iD6);
                        }
                        i9 = -1;
                        z12 = false;
                    } else {
                        s3Var.f5730a = s3Var2.f5730a;
                        s3Var.f5731c = s3Var2.f5731c;
                        e4Var.f5470j = iD6;
                        if (i17 > 0 && e4Var.d()) {
                            int i18 = e4Var.f5470j;
                            if (i18 != -1) {
                                e4Var.f5462a.G(e4Var.f5464c.a(i18), s3Var);
                            }
                            z11 = true;
                        }
                        iD6 = e4Var.f5470j;
                        e4Var.f5471k = iD6;
                    }
                } else {
                    e4Var.f5471k = iD6;
                    e4Var.f5462a.G(e4Var.f5464c.a(iD6), s3Var);
                }
                i17 = 0;
                if (iD6 == -1) {
                }
                i9 = -1;
                z12 = false;
            }
            e4Var.f5470j = i9;
            if (i17 > 0 && e4Var.d()) {
                z11 = true;
            }
            int i19 = i16 + 1;
            if (i16 > 10) {
                throw r.a();
            }
            e eVar3 = null;
            if (z11) {
                t tVar3 = e4Var.f5464c;
                for (int iD7 = tVar3.f5733b.d(tVar3.f5734c, z12 ? 1 : 0); iD7 != i9; iD7 = e4Var.f5464c.b(iD7)) {
                    e4Var.f5462a.g0(e4Var.f5464c.a(iD7), i9);
                }
                int iM7 = e4Var.f5462a.m(e4Var.f5463b);
                int iY2 = 0;
                int i20 = 0;
                while (iM7 != i9) {
                    int iN2 = e4Var.f5462a.n(iM7);
                    if (iN2 == i9 || e4Var.f5462a.x(iN2) != i9) {
                        int iT = e4Var.f5462a.t(iM7);
                        e4Var.f5462a.Q(iM7);
                        iM7 = iT;
                    } else {
                        e4Var.f5462a.g0(iN2, iM7);
                        int i21 = 1;
                        for (int iU2 = e4Var.f5462a.u(iN2); iU2 != iN2; iU2 = e4Var.f5462a.u(iU2)) {
                            e4Var.f5462a.g0(iU2, iM7);
                            i21++;
                        }
                        e4Var.f5462a.l0(iM7, z12);
                        e4Var.f5462a.f0(iM7, i21);
                        m mVar3 = e4Var.f5462a;
                        mVar3.c0(iM7, mVar3.B(iN2));
                        iY2 += i21;
                        i20++;
                        iM7 = e4Var.f5462a.t(iM7);
                    }
                }
                t tVar4 = e4Var.f5464c;
                for (int iD8 = tVar4.f5733b.d(tVar4.f5734c, z12 ? 1 : 0); iD8 != i9; iD8 = e4Var.f5464c.b(iD8)) {
                    int iA5 = e4Var.f5464c.a(iD8);
                    if (e4Var.f5462a.x(iA5) == i9) {
                        i20++;
                        iY2 = e4Var.f5462a.y(e4Var.f5462a.H(e4Var.f5463b, iA5, iA5, null)) + iY2;
                    }
                }
                e4Var.f5462a.Z(e4Var.f5463b, i20);
                e4Var.f5462a.a0(e4Var.f5463b, iY2);
                int iA6 = 0;
                for (int iS2 = e4Var.f5462a.f5609b; iS2 != i9; iS2 = e4Var.f5462a.s(iS2)) {
                    iA6 += e4Var.f5462a.A(iS2);
                }
                e4Var.f5462a.f5608a = iA6;
            }
            if (e4Var.b()) {
                z11 = true;
            }
            if (z11) {
                i16 = i19;
                i9 = -1;
                z10 = false;
            } else {
                e4Var.f5462a.R(e4Var.f5468h);
                e4Var.f5462a.R(e4Var.f5469i);
                m mVar4 = e4Var.f5462a;
                int i22 = e4Var.f5463b;
                t tVar5 = e4Var.f5464c;
                boolean z13 = e4Var.f5472l;
                y3 y3Var = new y3();
                y3Var.f5780a = mVar4;
                y3Var.f5783d = i22;
                y3Var.f = tVar5;
                if (z13) {
                    e eVar4 = new e(z12 ? 1 : 0);
                    e eVar5 = new e(z12 ? 1 : 0);
                    s3 s3Var3 = new s3();
                    s3Var3.h();
                    s3 s3Var4 = new s3();
                    t tVar6 = y3Var.f;
                    int iD9 = tVar6.f5733b.d(tVar6.f5734c, z12 ? 1 : 0);
                    int i23 = -1;
                    int i24 = -1;
                    int i25 = -1;
                    int iJ = -1;
                    int i26 = -1;
                    ?? r9 = z12;
                    while (iD9 != i9) {
                        int i27 = i23;
                        int iA7 = y3Var.f.a(iD9);
                        y3Var.f5780a.G(iA7, s3Var4);
                        int iX = y3Var.f5780a.x(iA7);
                        if (s3Var3.f(s3Var4) && i25 == iX) {
                            if (iJ == -1) {
                                i23 = y3Var.f5780a.i();
                                iJ = y3Var.f5780a.j();
                            } else {
                                i23 = i27;
                            }
                            if (i26 == -1) {
                                i26 = eVar5.f5460c;
                                y3Var.f5780a.n0(i24, iJ, i26);
                                eVar5.m(1);
                                if (y3Var.f5780a.z(iX, i23) == -1) {
                                    y3Var.f5780a.h0(iX, i23, i24);
                                    eVar4.m(iX);
                                }
                            }
                            y3Var.f5780a.n0(iA7, iJ, i26);
                            eVar5.f5459a[eVar5.f5460c - 1] = eVar5.n() + 1;
                        } else {
                            s3Var3.f5730a = s3Var4.f5730a;
                            s3Var3.f5731c = s3Var4.f5731c;
                            i23 = i27;
                            i26 = -1;
                        }
                        iD9 = y3Var.f.b(iD9);
                        i24 = iA7;
                        i25 = iX;
                        eVar3 = null;
                        i9 = -1;
                        r9 = 0;
                    }
                    if (eVar4.f5460c != 0) {
                        e eVar6 = new e((int) r9);
                        e eVar7 = new e((int) r9);
                        int i28 = eVar4.f5460c;
                        int i29 = 0;
                        while (i29 < i28) {
                            int i30 = eVar4.f5459a[i29];
                            int iZ = y3Var.f5780a.z(i30, i23);
                            int iE = y3Var.f5780a.E(iZ, iJ);
                            eVar6.t();
                            eVar7.t();
                            eVar6.m(iZ);
                            eVar7.m(iE);
                            int iU3 = y3Var.f5780a.u(iZ);
                            while (iU3 != iZ) {
                                int iE2 = y3Var.f5780a.E(iU3, iJ);
                                if (iE2 == i9) {
                                    i6 = i28;
                                    i7 = i23;
                                } else if (eVar7.f5460c == 0) {
                                    eVar7.m(iE2);
                                    eVar6.m(iU3);
                                    i6 = i28;
                                    i7 = i23;
                                } else if (eVar7.n() == iE2) {
                                    int iN3 = eVar6.n();
                                    int iU4 = y3Var.f5780a.u(iN3);
                                    y3Var.f5780a.B(iN3);
                                    int iU5 = y3Var.f5780a.u(iU3);
                                    y3Var.f5780a.B(iU3);
                                    y3Var.f5780a.e0(iN3, iU5);
                                    y3Var.f5780a.k0(iU5, iN3);
                                    y3Var.f5780a.e0(iU3, iU4);
                                    y3Var.f5780a.k0(iU4, iU3);
                                    i6 = i28;
                                    boolean[] zArr = new boolean[1];
                                    m mVar5 = y3Var.f5780a;
                                    i7 = i23;
                                    int iH = mVar5.H(y3Var.f5783d, iU4, mVar5.n(i30), zArr);
                                    y3Var.f5780a.n0(iU3, iJ, -1);
                                    if (zArr[0]) {
                                        y3Var.f5780a.Y(i30, iU5);
                                    }
                                    y3Var.f5780a.f0(i30, y3Var.f5780a.y(i30) - y3Var.f5780a.y(iH));
                                    int[] iArr = eVar5.f5459a;
                                    int i31 = iArr[iE2] - 1;
                                    iArr[iE2] = i31;
                                    if (i31 == 1) {
                                        iArr[iE2] = 0;
                                        eVar7.q();
                                        eVar6.q();
                                    }
                                    iU3 = iN3;
                                    iZ = iU3;
                                } else {
                                    i6 = i28;
                                    i7 = i23;
                                    eVar6.m(iU3);
                                    eVar7.m(iE2);
                                }
                                iU3 = y3Var.f5780a.u(iU3);
                                i28 = i6;
                                i23 = i7;
                                i9 = -1;
                            }
                            i29++;
                            eVar3 = null;
                        }
                        y3Var.f5780a.f5621p.set(i23, eVar3);
                        y3Var.f5780a.R(iJ);
                    }
                }
                if (y3Var.f5780a.v(y3Var.f5783d) != 1) {
                    y3Var.f5788j = y3Var.f5780a.i();
                    y3Var.f5789k = y3Var.f5780a.i();
                    for (int iM8 = y3Var.f5780a.m(y3Var.f5783d); iM8 != -1; iM8 = y3Var.f5780a.t(iM8)) {
                        y3Var.f5780a.h0(iM8, y3Var.f5788j, 0);
                        y3Var.f5780a.h0(iM8, y3Var.f5789k, -1);
                    }
                    e eVar8 = new e(0);
                    y3Var.f5782c = Double.NaN;
                    s3 s3Var5 = new s3();
                    y3Var.f5784e = y3Var.f5780a.v(y3Var.f5783d);
                    y3Var.f5786h = y3Var.f5780a.j();
                    y3Var.f5787i = y3Var.f5780a.j();
                    t tVar7 = y3Var.f;
                    for (int iD10 = tVar7.f5733b.d(tVar7.f5734c, 0); iD10 != -1; iD10 = y3Var.f.b(iD10)) {
                        int iA8 = y3Var.f.a(iD10);
                        y3Var.f5780a.G(iA8, s3Var5);
                        if (s3Var5.f5731c != y3Var.f5782c && eVar8.f5460c != 0) {
                            y3Var.b(eVar8);
                            y3Var.f5791m.f5800e = -1;
                            eVar8.t();
                        }
                        eVar8.m(iA8);
                        y3Var.f5782c = s3Var5.f5731c;
                        if (y3Var.f5784e == 0) {
                            break;
                        }
                    }
                    if (y3Var.f5784e > 0) {
                        y3Var.b(eVar8);
                        eVar8.t();
                    }
                    y3Var.f5780a.R(y3Var.f5786h);
                    y3Var.f5780a.R(y3Var.f5787i);
                    int iM9 = y3Var.f5780a.m(y3Var.f5783d);
                    while (iM9 != -1) {
                        if (y3Var.f5780a.z(iM9, y3Var.f5788j) == 3) {
                            y3Var.f5780a.V(iM9, true);
                            int i32 = -1;
                            int i33 = iM9;
                            int iZ2 = y3Var.f5780a.z(iM9, y3Var.f5789k);
                            while (iZ2 != i32) {
                                int iZ3 = y3Var.f5780a.z(iZ2, y3Var.f5789k);
                                m mVar6 = y3Var.f5780a;
                                int i34 = y3Var.f5783d;
                                int iT2 = mVar6.t(i33);
                                if (iZ2 == i32) {
                                    throw new IllegalArgumentException();
                                }
                                if (iT2 != iZ2) {
                                    int iT3 = mVar6.t(iZ2);
                                    int iD11 = mVar6.f5619m.d(iZ2, 1);
                                    int iP = mVar6.p(iZ2);
                                    if (iD11 == i32) {
                                        mVar6.X(iP, iT3);
                                    } else {
                                        mVar6.d0(iD11, iT3);
                                    }
                                    if (iT3 == i32) {
                                        mVar6.b0(iP, iD11);
                                    } else {
                                        mVar6.j0(iT3, iD11);
                                    }
                                    mVar6.a0(iP, mVar6.A(iP) - mVar6.y(iZ2));
                                    mVar6.Z(iP, mVar6.v(iP) + i32);
                                    int iD12 = iT2 == i32 ? mVar6.f5622q.d(i34, 4) : mVar6.f5619m.d(iT2, 1);
                                    mVar6.j0(iZ2, iD12);
                                    mVar6.d0(iZ2, iT2);
                                    if (iT2 == -1) {
                                        mVar6.b0(i34, iZ2);
                                    } else {
                                        mVar6.j0(iT2, iZ2);
                                    }
                                    if (iD12 == -1) {
                                        mVar6.X(i34, iZ2);
                                    } else {
                                        mVar6.d0(iD12, iZ2);
                                    }
                                    mVar6.a0(i34, mVar6.y(iZ2) + mVar6.A(i34));
                                    mVar6.Z(i34, mVar6.v(i34) + 1);
                                    mVar6.f5619m.h(iZ2, 7, i34);
                                }
                                i33 = iZ2;
                                iZ2 = iZ3;
                                i32 = -1;
                            }
                            iM9 = y3Var.f5780a.t(i33);
                        } else {
                            y3Var.f5780a.V(iM9, false);
                            iM9 = y3Var.f5780a.t(iM9);
                        }
                    }
                    y3Var.f5780a.f5621p.set(y3Var.f5788j, null);
                    y3Var.f5780a.f5621p.set(y3Var.f5789k, null);
                    return;
                }
                int iM10 = y3Var.f5780a.m(y3Var.f5783d);
                m mVar7 = y3Var.f5780a;
                double d6 = 0.0d;
                if ((mVar7.w(iM10) & 4) != 0) {
                    d5 = mVar7.f5620n.f5404a[mVar7.f5619m.d(iM10, 0)];
                } else {
                    v vVar = new v();
                    int iN4 = mVar7.n(iM10);
                    if (iN4 == -1) {
                        d5 = 0.0d;
                    } else {
                        s3 s3Var6 = new s3();
                        mVar7.G(iN4, s3Var6);
                        int iY3 = mVar7.y(iM10);
                        double dU = 0.0d;
                        int i35 = 0;
                        while (i35 < iY3) {
                            z3 z3VarC = mVar7.C(iN4);
                            if (z3VarC != null) {
                                dU += z3VarC.u(s3Var6.f5730a, s3Var6.f5731c);
                            } else if (mVar7.N(iN4, vVar)) {
                                z3VarC = vVar;
                                dU += z3VarC.u(s3Var6.f5730a, s3Var6.f5731c);
                            }
                            i35++;
                            iN4 = mVar7.u(iN4);
                            d6 = 0.0d;
                        }
                        z6 = true;
                        mVar7.l0(iM10, true);
                        mVar7.f5620n.f5404a[mVar7.f5619m.d(iM10, 0)] = dU;
                        d5 = dU;
                        y3Var.f5780a.V(iM10, z6);
                        if (d5 < d6) {
                            return;
                        }
                        int iN5 = y3Var.f5780a.n(iM10);
                        m mVar8 = y3Var.f5780a;
                        int i36 = iN5;
                        while (true) {
                            int iB = mVar8.B(i36);
                            int iU6 = mVar8.u(i36);
                            mVar8.e0(i36, iB);
                            mVar8.k0(i36, iU6);
                            if (iU6 == iN5) {
                                m mVar9 = y3Var.f5780a;
                                mVar9.c0(iM10, mVar9.B(iN5));
                                return;
                            }
                            i36 = iU6;
                        }
                    }
                }
                z6 = true;
                y3Var.f5780a.V(iM10, z6);
                if (d5 < d6) {
                }
            }
        }
    }

    public final boolean b() {
        int iB;
        int iU;
        int iM = this.f5462a.m(this.f5463b);
        boolean z5 = false;
        while (iM != -1) {
            int iN = this.f5462a.n(iM);
            int iY = this.f5462a.y(iM);
            while (true) {
                int i5 = 0;
                while (i5 < iY && iY > 1) {
                    iB = this.f5462a.B(iN);
                    iU = this.f5462a.u(iN);
                    if (this.f5462a.L(iB, iU)) {
                        break;
                    }
                    i5++;
                    iN = iU;
                }
                a(iN, false);
                this.f5462a.S(iN, true);
                a(iU, false);
                this.f5462a.S(iU, true);
                iY = this.f5462a.y(iM);
                iN = iB;
                z5 = true;
            }
            if (this.f5462a.y(iM) < 2) {
                int iN2 = this.f5462a.n(iM);
                int iY2 = this.f5462a.y(iM);
                for (int i6 = 0; i6 < iY2; i6++) {
                    a(iN2, false);
                    iN2 = this.f5462a.u(iN2);
                }
                iM = this.f5462a.P(iM);
                z5 = true;
            } else {
                iM = this.f5462a.t(iM);
            }
        }
        return z5;
    }

    public final boolean f(int i5) {
        boolean z5 = false;
        while (true) {
            int iU = this.f5462a.u(i5);
            int iB = this.f5462a.B(i5);
            if (iU == i5) {
                a(i5, true);
                this.f5462a.T(i5, false);
                return true;
            }
            if (!this.f5462a.L(iU, iB)) {
                return z5;
            }
            e(iB);
            e(iU);
            a(i5, true);
            this.f5462a.T(i5, false);
            h(iU, iB);
            a(iU, true);
            this.f5462a.T(iU, true);
            if (iU == iB) {
                return true;
            }
            i5 = iB;
            z5 = true;
        }
    }

    public final void g(int i5, int i6, int i7, int i8, boolean z5, boolean z6) {
        if (z5 != z6) {
            if (z5) {
                this.f5462a.e0(i5, i7);
                this.f5462a.k0(i7, i5);
                this.f5462a.e0(i8, i6);
                this.f5462a.k0(i6, i8);
                h(i7, i5);
                a(i7, true);
                this.f5462a.T(i7, true);
                e(i5);
                h(i8, i6);
                a(i8, true);
                this.f5462a.T(i8, false);
            } else {
                this.f5462a.e0(i7, i5);
                this.f5462a.k0(i5, i7);
                this.f5462a.e0(i6, i8);
                this.f5462a.k0(i8, i6);
                h(i7, i5);
                a(i7, true);
                this.f5462a.T(i7, false);
                e(i5);
                h(i8, i6);
                a(i8, true);
                this.f5462a.T(i8, true);
            }
            e(i6);
            return;
        }
        int i9 = z5 ? i5 : i6;
        int i10 = z6 ? i7 : i8;
        if (z5) {
            i5 = i6;
        }
        if (z6) {
            i7 = i8;
        }
        this.f5462a.e0(i9, i10);
        this.f5462a.e0(i10, i9);
        this.f5462a.k0(i5, i7);
        this.f5462a.k0(i7, i5);
        int i11 = i7;
        boolean z7 = false;
        while (i11 != i10) {
            int iB = this.f5462a.B(i11);
            int iU = this.f5462a.u(i11);
            this.f5462a.k0(i11, iU);
            this.f5462a.e0(i11, iB);
            z7 |= i11 == i9;
            i11 = iU;
        }
        if (!z7) {
            int iB2 = this.f5462a.B(i10);
            this.f5462a.k0(i10, this.f5462a.u(i10));
            this.f5462a.e0(i10, iB2);
        }
        h(i10, i9);
        a(i10, true);
        this.f5462a.T(i10, false);
        e(i9);
        h(i7, i5);
        a(i7, true);
        this.f5462a.T(i7, false);
        e(i5);
    }

    public final void h(int i5, int i6) {
        int iE = this.f5462a.E(i6, this.f5468h);
        int iE2 = this.f5462a.E(i6, this.f5469i);
        this.f5462a.t0(i5, i6);
        this.f5462a.n0(i6, this.f5468h, iE);
        this.f5462a.n0(i6, this.f5469i, iE2);
    }

    public final void a(int i5, boolean z5) {
        int iX;
        int iE = this.f5462a.E(i5, this.f5468h);
        int i6 = this.f5470j;
        if (i6 == iE) {
            this.f5470j = this.f5464c.b(i6);
        }
        int i7 = this.f5471k;
        if (i7 == iE) {
            this.f5471k = this.f5464c.b(i7);
        }
        t tVar = this.f5464c;
        int i8 = this.f5467g;
        int iD = tVar.f5732a.d(iE, 1);
        int iB = tVar.b(iE);
        h4 h4Var = tVar.f5732a;
        h4 h4Var2 = tVar.f5733b;
        if (iD != -1) {
            h4Var.h(iD, 2, iB);
        } else {
            h4Var2.h(i8, 0, iB);
        }
        if (iB != -1) {
            h4Var.h(iB, 1, iD);
        } else {
            h4Var2.h(i8, 1, iD);
        }
        h4Var.b(iE);
        h4Var2.h(i8, 4, h4Var2.d(i8, 4) - 1);
        e(i5);
        if (z5 && (iX = this.f5462a.x(i5)) != -1 && this.f5462a.n(iX) == i5) {
            int iU = this.f5462a.u(i5);
            if (iU != i5 && (this.f5462a.x(iU) == iX || ((iU = this.f5462a.B(i5)) != i5 && this.f5462a.x(iU) == iX))) {
                this.f5462a.Y(iX, iU);
            } else {
                this.f5462a.Y(iX, -1);
                this.f5462a.c0(iX, -1);
            }
        }
    }

    public final int c(int i5) {
        int i6 = this.f.f5460c - 1;
        for (int i7 = 0; i7 < i6; i7++) {
            e eVar = this.f;
            i5 = (i5 + 1) % eVar.f5460c;
            if (eVar.f5459a[i5] != -1) {
                return i5;
            }
        }
        return -1;
    }

    public final boolean d() {
        int i5;
        s3 s3Var;
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        s3 s3Var2;
        boolean z8;
        int i7;
        int i8;
        int i9;
        int i10;
        s3 s3Var3;
        s3 s3Var4 = new s3();
        int i11 = 0;
        boolean z9 = false;
        while (true) {
            e eVar = this.f5465d;
            if (eVar == null) {
                this.f5465d = new e(i11);
                this.f5466e = new e(i11);
                this.f = new e(i11);
            } else {
                eVar.t();
                this.f5466e.t();
                this.f.t();
            }
            int iB = this.f5471k;
            boolean z10 = true;
            int i12 = 0;
            while (iB != this.f5470j) {
                boolean z11 = z9;
                s3 s3Var5 = s3Var4;
                int iA = this.f5464c.a(iB);
                if (z10) {
                    this.f5462a.G(iA, s3Var5);
                    z10 = false;
                }
                int iB2 = this.f5462a.B(iA);
                int iU = this.f5462a.u(iA);
                if (this.f5462a.E(iB2, this.f5469i) != -559038737) {
                    this.f5465d.m(iB2);
                    this.f5462a.n0(iB2, this.f5469i, -559038737);
                    this.f5466e.m(iA);
                    this.f.m(i12);
                    i12++;
                }
                if (this.f5462a.E(iU, this.f5469i) != -559038737) {
                    this.f5465d.m(iU);
                    this.f5462a.n0(iU, this.f5469i, -559038737);
                    this.f5466e.m(iA);
                    this.f.m(i12);
                    i12++;
                }
                iB = this.f5464c.b(iB);
                s3Var4 = s3Var5;
                z9 = z11;
                i11 = 0;
            }
            if (this.f5465d.f5460c < 2) {
                return z9;
            }
            e eVar2 = this.f;
            eVar2.l(i11, eVar2.f5460c, new a(this));
            int i13 = this.f.f5460c;
            int i14 = 0;
            while (i14 < i13) {
                this.f5462a.n0(this.f5465d.f5459a[this.f.f5459a[i14]], this.f5469i, i14);
                i14++;
                z9 = z9;
                i11 = 0;
            }
            boolean z12 = true;
            boolean z13 = false;
            while (true) {
                if (!z12) {
                    break;
                }
                s3 s3Var6 = s3Var4;
                boolean z14 = z9;
                int iC = this.f.f5459a[0] == -1 ? c(0) : 0;
                int iC2 = c(iC);
                int i15 = this.f.f5460c;
                int iC3 = iC;
                boolean z15 = z13;
                boolean z16 = false;
                int i16 = 0;
                for (int i17 = -1; i16 < i15 && iC3 != i17 && iC2 != i17 && iC3 != iC2; i17 = -1) {
                    int[] iArr = this.f.f5459a;
                    int i18 = iArr[iC3];
                    int i19 = iArr[iC2];
                    int[] iArr2 = this.f5465d.f5459a;
                    int i20 = iArr2[i18];
                    int i21 = iArr2[i19];
                    int iU2 = this.f5462a.u(i20);
                    s3 s3Var7 = s3Var6;
                    if (!this.f5462a.M(iU2, s3Var7)) {
                        iU2 = this.f5462a.B(i20);
                    }
                    int i22 = iU2;
                    int iU3 = this.f5462a.u(i21);
                    if (!this.f5462a.M(iU3, s3Var7)) {
                        iU3 = this.f5462a.B(i21);
                    }
                    int i23 = iU3;
                    boolean z17 = this.f5462a.u(i20) != i22;
                    boolean z18 = this.f5462a.u(i21) != i23;
                    m mVar = this.f5462a;
                    int iB3 = z17 ? mVar.B(i22) : mVar.u(i22);
                    m mVar2 = this.f5462a;
                    int iB4 = z18 ? mVar2.B(i23) : mVar2.u(i23);
                    boolean z19 = f(i22) || f(i23) || f(i20) || f(i21) || f(iB3) || f(iB4);
                    if (z19 || !this.f5462a.L(i20, i21)) {
                        i7 = iB4;
                        i8 = iB3;
                        i9 = i23;
                        i10 = i22;
                        s3Var3 = s3Var7;
                    } else {
                        i7 = iB4;
                        i8 = iB3;
                        i9 = i23;
                        i10 = i22;
                        s3Var3 = s3Var7;
                        g(i22, i20, i9, i21, z17, z18);
                        z19 = true;
                    }
                    if (!z19 && this.f5462a.L(i8, i7)) {
                        g(i10, i8, i9, i7, !z17, !z18);
                        z19 = true;
                    }
                    if (z19) {
                        z15 = true;
                    }
                    z16 |= z19;
                    iC3 = c(iC3);
                    iC2 = c(iC3);
                    i16++;
                    s3Var6 = s3Var3;
                }
                s3Var4 = s3Var6;
                z12 = z16;
                z13 = z15;
                z9 = z14;
                i11 = 0;
            }
            if (z13) {
                s3Var = s3Var4;
                z5 = z9;
                z6 = z13;
            } else {
                int iC4 = this.f.f5459a[i11] == -1 ? c(i11) : 0;
                int iC5 = c(iC4);
                int i24 = this.f.f5460c;
                int i25 = 0;
                for (i5 = -1; i25 < i24 && iC4 != i5 && iC5 != i5 && iC4 != iC5; i5 = -1) {
                    int[] iArr3 = this.f.f5459a;
                    int i26 = iArr3[iC4];
                    int i27 = iArr3[iC5];
                    int[] iArr4 = this.f5465d.f5459a;
                    int i28 = iArr4[i26];
                    int i29 = iArr4[i27];
                    int iU4 = this.f5462a.u(i28);
                    if (!this.f5462a.M(iU4, s3Var4)) {
                        iU4 = this.f5462a.B(i28);
                    }
                    int iU5 = this.f5462a.u(i29);
                    if (!this.f5462a.M(iU5, s3Var4)) {
                        iU5 = this.f5462a.B(i29);
                    }
                    boolean z20 = this.f5462a.u(i28) != iU4;
                    boolean z21 = this.f5462a.u(i29) != iU5;
                    m mVar3 = this.f5462a;
                    int iB5 = z20 ? mVar3.B(iU4) : mVar3.u(iU4);
                    m mVar4 = this.f5462a;
                    int iB6 = z21 ? mVar4.B(iU5) : mVar4.u(iU5);
                    if (iU4 == iU5) {
                        e(i28);
                        e(i29);
                        z7 = z13;
                        i6 = i24;
                        s3Var2 = s3Var4;
                        z8 = z9;
                    } else {
                        z7 = z13;
                        int iE = this.f5462a.E(i28, this.f5469i);
                        int iE2 = this.f5462a.E(iB5, this.f5469i);
                        i6 = i24;
                        int iE3 = this.f5462a.E(i29, this.f5469i);
                        s3Var2 = s3Var4;
                        int iE4 = this.f5462a.E(iB6, this.f5469i);
                        z8 = z9;
                        if (this.f5473m == null) {
                            this.f5473m = new int[8];
                            this.f5474n = new int[4];
                        }
                        int[] iArr5 = this.f5473m;
                        char c6 = 0;
                        iArr5[0] = 0;
                        int[] iArr6 = this.f5474n;
                        iArr6[0] = iE;
                        iArr5[1] = 0;
                        iArr6[1] = iE2;
                        iArr5[2] = 1;
                        iArr6[2] = iE3;
                        char c7 = 3;
                        iArr5[3] = 1;
                        iArr6[3] = iE4;
                        int i30 = 1;
                        int i31 = 4;
                        while (i30 < i31) {
                            int i32 = this.f5474n[i30];
                            int i33 = this.f5473m[i30];
                            int i34 = i30 - 1;
                            while (i34 >= 0) {
                                int[] iArr7 = this.f5474n;
                                int i35 = iArr7[i34];
                                if (i35 <= i32) {
                                    break;
                                }
                                int i36 = i34 + 1;
                                iArr7[i36] = i35;
                                int[] iArr8 = this.f5473m;
                                iArr8[i36] = iArr8[i34];
                                i34--;
                            }
                            int i37 = i34 + 1;
                            this.f5474n[i37] = i32;
                            this.f5473m[i37] = i33;
                            i30++;
                            c7 = 3;
                            i31 = 4;
                            c6 = 0;
                        }
                        int[] iArr9 = this.f5473m;
                        int i38 = iArr9[c6] != 0 ? 1 : 0;
                        if (iArr9[1] != 0) {
                            i38 |= 2;
                        }
                        if (iArr9[2] != 0) {
                            i38 |= 4;
                        }
                        if (iArr9[c7] != 0) {
                            i38 |= 8;
                        }
                        if (i38 == 5 || i38 == 10) {
                            m mVar5 = this.f5462a;
                            if (z20 == z21) {
                                if (z20) {
                                    mVar5.e0(iB6, iU4);
                                    this.f5462a.k0(iU4, iB6);
                                    this.f5462a.e0(iB5, iU5);
                                    this.f5462a.k0(iU5, iB5);
                                } else {
                                    mVar5.k0(iB6, iU4);
                                    this.f5462a.e0(iU4, iB6);
                                    this.f5462a.k0(iB5, iU5);
                                    this.f5462a.e0(iU5, iB5);
                                }
                            } else if (z20) {
                                mVar5.k0(iU4, i29);
                                this.f5462a.e0(i29, iU4);
                                this.f5462a.k0(iU5, iB5);
                                this.f5462a.e0(iB5, iU5);
                            } else {
                                mVar5.e0(iU4, i29);
                                this.f5462a.k0(i29, iU4);
                                this.f5462a.e0(iU5, iB5);
                                this.f5462a.k0(iB5, iU5);
                            }
                            i11 = 1;
                        } else {
                            i11 = 0;
                        }
                    }
                    z13 = i11 != 0 ? true : z7;
                    iC4 = c(iC4);
                    iC5 = c(iC4);
                    i25++;
                    i24 = i6;
                    s3Var4 = s3Var2;
                    z9 = z8;
                    i11 = 0;
                }
                z6 = z13;
                s3Var = s3Var4;
                z5 = z9;
            }
            int i39 = this.f.f5460c;
            for (int i40 = 0; i40 < i39; i40++) {
                int i41 = this.f.f5459a[i40];
                if (i41 != -1) {
                    this.f5462a.n0(this.f5465d.f5459a[i41], this.f5469i, -1);
                }
            }
            if (!z6) {
                return z5;
            }
            s3Var4 = s3Var;
            i11 = 0;
            z9 = true;
        }
    }

    public final void e(int i5) {
        int iE = this.f5462a.E(i5, this.f5469i);
        if (iE != -1) {
            this.f.f5459a[iE] = -1;
            this.f5462a.n0(i5, this.f5469i, -1);
        }
    }
}
