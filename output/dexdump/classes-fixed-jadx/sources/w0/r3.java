package w0;

import w0.m;
import w0.n4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f5695a;
    public final t3 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n4 f5700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n4 f5701h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f5703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f5704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f5705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f5706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5707n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5708p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b4 f5709q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public v f5710r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public v f5711s;
    public final s3 t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public double f5712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public double f5713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5714w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5715x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5716y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5717z;
    public final s3 A = new s3();
    public final s3 B = new s3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h4 f5696b = new h4(8);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h4 f5697c = new h4(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f5698d = new u();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f5699e = new u();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5702i = false;

    public static final class a extends n4.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f5718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s3 f5719c = new s3();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final s3 f5720d = new s3();

        public a(m mVar) {
            this.f5718b = mVar;
        }

        @Override // w0.n4.a
        public final int a(n4 n4Var, int i5, int i6) {
            m mVar = this.f5718b;
            s3 s3Var = this.f5719c;
            mVar.G(i5, s3Var);
            int i7 = n4Var.i(i6);
            s3 s3Var2 = this.f5720d;
            mVar.G(i7, s3Var2);
            return s3Var.d(s3Var2);
        }
    }

    public static final class b extends n4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f5721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s3 f5722b = new s3();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s3 f5723c = new s3();

        public b(m mVar) {
            this.f5721a = mVar;
        }

        @Override // w0.n4.b
        public final int a(n4 n4Var, int i5) {
            int i6 = n4Var.i(i5);
            m mVar = this.f5721a;
            s3 s3Var = this.f5723c;
            mVar.G(i6, s3Var);
            return this.f5722b.d(s3Var);
        }
    }

    public static final class c extends i4 {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final r3 f5724w;

        public c(r3 r3Var) {
            super(r3Var.f5695a, r3Var.f5712u, false);
            this.f5724w = r3Var;
        }

        @Override // w0.i4, w0.n4.a
        public final int a(n4 n4Var, int i5, int i6) {
            if (this.f5517c) {
                return -1;
            }
            r3 r3Var = this.f5724w;
            int iO = r3Var.o(i5);
            u uVar = r3Var.f5699e;
            int iH = uVar.h(iO);
            int i7 = n4Var.i(i6);
            int iH2 = uVar.h(r3Var.o(i7));
            this.f5523j = i6;
            return h(i5, iH, i7, iH2);
        }
    }

    public static final class d extends j4 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final r3 f5725i;

        public d(r3 r3Var) {
            super(r3Var.f5695a, r3Var.f5712u);
            this.f5725i = r3Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
        
            if (r4 < (r10 * 0.25d)) goto L37;
         */
        @Override // w0.n4.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int a(n4 n4Var, int i5) {
            if (this.f5557b) {
                return -1;
            }
            int i6 = n4Var.i(i5);
            r3 r3Var = this.f5725i;
            int iH = r3Var.f5699e.h(r3Var.o(i6));
            this.f = i5;
            m mVar = this.f5556a;
            boolean z5 = mVar.C(iH) != null;
            n nVar = this.f5560e;
            v vVar = this.f5559d;
            if (!z5) {
                mVar.N(iH, vVar);
                double d5 = vVar.f5802d;
                double d6 = vVar.f;
                nVar.f5644a = d5;
                nVar.f5645c = d6;
                if (d5 > d6) {
                    nVar.f5644a = d6;
                    nVar.f5645c = d5;
                }
            }
            if (z5) {
                throw new r("not implemented");
            }
            s3 s3Var = this.f5558c;
            double d7 = s3Var.f5730a;
            double d8 = this.f5562h;
            if (d7 + d8 < nVar.f5644a) {
                return -1;
            }
            if (d7 - d8 <= nVar.f5645c) {
                if (vVar.f5803e == vVar.f5804g) {
                    this.f = i5;
                    this.f5557b = true;
                } else {
                    vVar.Y();
                    s3 s3VarI = vVar.I();
                    s3 s3Var2 = new s3();
                    s3Var2.j(vVar.H(), s3VarI);
                    double d9 = s3Var2.f5730a;
                    s3Var2.f5730a = s3Var2.f5731c;
                    s3Var2.f5731c = -d9;
                    s3 s3Var3 = new s3();
                    s3Var3.j(s3Var, s3VarI);
                    double dE = s3Var2.e(s3Var3) / s3Var2.g();
                    if (dE < (-d8) * 10.0d) {
                        return -1;
                    }
                    if (dE <= 10.0d * d8) {
                        if (vVar.z(d8, s3Var, false)) {
                            double dAbs = Math.abs(dE);
                            if (dAbs < this.f5561g) {
                                this.f = i5;
                                this.f5561g = dAbs;
                            }
                            this.f5557b = true;
                        }
                        if (dE < 0.0d) {
                            return -1;
                        }
                    }
                }
                return 0;
            }
            return 1;
        }
    }

    public final void A(int i5, int i6, int i7) {
        this.f5696b.h(i5, n(i5, i6) + 5, i7);
    }

    public final void a(int i5, int i6) {
        int i7 = 0;
        if (m(i5, 0) != -1) {
            i7 = 1;
            if (m(i5, 1) != -1) {
                throw r.a();
            }
        }
        w(i5, i7, i6);
        b(i5, i6);
    }

    public final void b(int i5, int i6) {
        int iJ = j(i6);
        if (iJ == -1) {
            A(i5, i6, i5);
            z(i5, i6, i5);
            v(i6, i5);
        } else {
            int iQ = q(iJ, i6);
            A(iQ, i6, i5);
            z(i5, i6, iQ);
            z(iJ, i6, i5);
            A(i5, i6, iJ);
        }
    }

    public final void c(int i5, int i6, b4 b4Var) {
        u uVar = this.f5699e;
        int iG = uVar.g(i5);
        int iF = uVar.f(iG);
        int iK = k(iF);
        int iK2 = k(this.f5695a.u(iF));
        this.f5695a.s0(iF, b4Var, i6, true);
        while (true) {
            iG = uVar.i(iG);
            boolean z5 = false;
            if (iG == -1) {
                s3 s3VarI = b4Var.b(i6, 0).I();
                s3 s3VarH = b4Var.b(i6, b4Var.c(i6) - 1).H();
                D(iK, s3VarI);
                D(iK2, s3VarH);
                return;
            }
            int iF2 = uVar.f(iG);
            if (k(iF2) == iK) {
                z5 = true;
            }
            this.f5695a.s0(iF2, b4Var, i6, z5);
        }
    }

    public final void g(int i5) {
        int iM = m(i5, 0);
        int iM2 = m(i5, 1);
        f(i5, iM);
        f(i5, iM2);
    }

    public final void h(int i5, int i6) {
        this.f5716y = true;
        n4 n4Var = this.f5701h;
        int i7 = n4Var.i(i5);
        int i8 = n4Var.i(i6);
        int iO = o(i7);
        u uVar = this.f5699e;
        int iH = uVar.h(iO);
        int iH2 = uVar.h(o(i8));
        z3 z3VarC = this.f5695a.C(iH);
        if (z3VarC == null) {
            if (this.f5710r == null) {
                this.f5710r = new v();
            }
            this.f5695a.N(iH, this.f5710r);
            z3VarC = this.f5710r;
        }
        z3 z3VarC2 = this.f5695a.C(iH2);
        if (z3VarC2 == null) {
            if (this.f5711s == null) {
                this.f5711s = new v();
            }
            this.f5695a.N(iH2, this.f5711s);
            z3VarC2 = this.f5711s;
        }
        b4 b4Var = this.f5709q;
        b4Var.h(z3VarC);
        b4Var.h(z3VarC2);
        if (b4Var.e(this.f5712u, true)) {
            this.f5702i = true;
        }
        B(i7, i8, -1, b4Var);
        b4Var.a();
    }

    public final void i(int i5, e eVar) {
        int iJ = j(i5);
        if (iJ == -1) {
            return;
        }
        int iQ = iJ;
        do {
            if (p(iQ) >= 0) {
                eVar.m(iQ);
            }
            iQ = q(iQ, i5);
        } while (iQ != iJ);
    }

    public final int j(int i5) {
        return this.f5697c.d(i5, 1);
    }

    public final int k(int i5) {
        return this.f5695a.E(i5, this.f5715x);
    }

    public final int m(int i5, int i6) {
        return this.f5696b.d(i5, i6 + 0);
    }

    public final int n(int i5, int i6) {
        return m(i5, 0) == i6 ? 0 : 1;
    }

    public final int o(int i5) {
        return this.f5696b.d(i5, 2);
    }

    public final int p(int i5) {
        return this.f5696b.d(i5, 7);
    }

    public final int q(int i5, int i6) {
        return this.f5696b.d(i5, n(i5, i6) + 3);
    }

    public final void v(int i5, int i6) {
        this.f5697c.h(i5, 1, i6);
    }

    public final void w(int i5, int i6, int i7) {
        this.f5696b.h(i5, i6 + 0, i7);
    }

    public final void x(int i5, int i6) {
        this.f5696b.h(i5, 7, i6);
    }

    public final void z(int i5, int i6, int i7) {
        this.f5696b.h(i5, n(i5, i6) + 3, i7);
    }

    public final void B(int i5, int i6, int i7, b4 b4Var) {
        h4 h4Var;
        n4 n4Var;
        g(i5);
        if (i6 != -1) {
            g(i6);
        }
        u(0, i5, b4Var);
        if (i6 != -1) {
            u(1, i6, b4Var);
        }
        e eVar = this.f5705l;
        t3 t3Var = b4Var.f5417h;
        if (i7 != -1) {
            double d5 = t3Var.f5735d;
            double d6 = t3Var.f5736e;
            s3 s3Var = this.A;
            s3Var.f5730a = d5;
            s3Var.f5731c = d6;
            s3 s3Var2 = this.B;
            l(i7, s3Var2);
            if (!s3Var2.f(s3Var)) {
                eVar.m(i7);
            }
        }
        int i8 = eVar.f5460c;
        int i9 = 0;
        while (true) {
            h4Var = this.f5697c;
            n4Var = this.f5700g;
            if (i9 >= i8) {
                break;
            }
            int i10 = eVar.f5459a[i9];
            int iD = h4Var.d(i10, 3);
            if (iD != -1) {
                n4Var.h(iD);
                h4Var.h(i10, 3, -1);
            }
            i9++;
        }
        int iO = o(i5);
        int iO2 = i6 != -1 ? o(i6) : -1;
        c(iO, 0, b4Var);
        if (iO2 != -1) {
            c(iO2, 1, b4Var);
        } else {
            D(i7, t3Var.v());
        }
        d(i5, 0, b4Var);
        if (i6 != -1) {
            d(i6, 1, b4Var);
        }
        u uVar = this.f5699e;
        uVar.e(iO);
        e(i5);
        if (i6 != -1) {
            uVar.e(iO2);
            e(i6);
        }
        int i11 = eVar.f5460c;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = eVar.f5459a[i12];
            if (i13 == this.f5714w) {
                this.f5717z = true;
            }
            if (h4Var.d(i13, 3) == -1) {
                int iH = this.f5698d.h(h4Var.d(i13, 0));
                if (n4Var.f5660a == -1) {
                    n4Var.f5660a = n4Var.g();
                }
                int iD2 = n4Var.d(iH, 1, n4Var.f5660a);
                if (iD2 == -1) {
                    int i14 = n4Var.f5660a;
                    r(k(n4Var.i(i14 == -1 ? -1 : n4Var.f5663d.d(i14, 3))), i13);
                } else {
                    h4Var.h(i13, 3, iD2);
                }
            }
        }
        eVar.t();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e8 A[LOOP:5: B:103:0x01e8->B:159:0x0302, LOOP_START, PHI: r4 r8 r10
  0x01e8: PHI (r4v4 w0.n4) = (r4v1 w0.n4), (r4v5 w0.n4) binds: [B:101:0x01e4, B:159:0x0302] A[DONT_GENERATE, DONT_INLINE]
  0x01e8: PHI (r8v12 w0.r3$d) = (r8v9 w0.r3$d), (r8v13 w0.r3$d) binds: [B:101:0x01e4, B:159:0x0302] A[DONT_GENERATE, DONT_INLINE]
  0x01e8: PHI (r10v3 w0.e) = (r10v2 w0.e), (r10v4 w0.e) binds: [B:101:0x01e4, B:159:0x0302] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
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
    public final boolean C() {
        e eVar;
        d dVar;
        d dVar2;
        int iK;
        int iD;
        n4 n4Var;
        d dVar3;
        e eVar2;
        boolean z5;
        int i5;
        int iD2;
        int i6;
        int i7;
        int i8;
        int i9;
        int iM;
        boolean z6 = false;
        this.f5717z = false;
        int i10 = -1;
        this.f5714w = -1;
        c cVar = this.f5703j;
        n4 n4Var2 = this.f5701h;
        if (cVar == null) {
            n4Var2.f = false;
            c cVar2 = new c(this);
            this.f5703j = cVar2;
            n4Var2.f5662c = cVar2;
        }
        e eVar3 = new e(0);
        this.f5707n = -1;
        this.o = -1;
        this.f5708p = false;
        n4 n4Var3 = this.f5700g;
        int i11 = n4Var3.f5660a;
        int iD3 = i11 == -1 ? -1 : n4Var3.f5663d.d(i11, 1);
        d dVar4 = null;
        b bVar = null;
        while (iD3 != i10) {
            this.f5708p = z6;
            int i12 = n4Var3.i(iD3);
            this.f5714w = k(i12);
            m mVar = this.f5695a;
            s3 s3Var = this.t;
            mVar.G(i12, s3Var);
            c cVar3 = this.f5703j;
            double d5 = s3Var.f5731c;
            d dVar5 = dVar4;
            double d6 = s3Var.f5730a;
            cVar3.o = d5;
            cVar3.f5528p = d6;
            cVar3.f = i10;
            cVar3.f5520g = i10;
            cVar3.f5521h = i10;
            cVar3.f5522i = i10;
            int iJ = j(this.f5714w);
            boolean z7 = iJ == i10;
            e eVar4 = this.f5706m;
            if (!z7) {
                int iQ = iJ;
                do {
                    int iP = p(iQ);
                    if (iP == i10) {
                        eVar4.m(iQ);
                        x(iQ, -3);
                    } else if (iP != -3) {
                        eVar3.m(iP);
                    }
                    iQ = q(iQ, this.f5714w);
                } while (iQ != iJ);
            }
            int i13 = eVar3.f5460c;
            u uVar = this.f5699e;
            if (i13 > 0) {
                this.f5708p = i13 == 1 && eVar4.f5460c == 1;
                int i14 = 0;
                while (true) {
                    i6 = -2;
                    if (i14 >= i13) {
                        break;
                    }
                    x(n4Var2.i(eVar3.f5459a[i14]), -2);
                    i14++;
                }
                int i15 = eVar3.f5460c;
                int i16 = -2;
                int i17 = 0;
                int i18 = -2;
                while (true) {
                    if (i17 >= i15) {
                        break;
                    }
                    int i19 = eVar3.f5459a[i17];
                    if (i18 == i6) {
                        iM = n4Var2.m(i19);
                        i7 = i15;
                        if (iM != -1) {
                            i8 = i18;
                            i9 = -2;
                            if (p(n4Var2.i(iM)) == -2) {
                            }
                        } else {
                            i9 = -2;
                            iM = -1;
                        }
                        if (i16 == i9) {
                            int iK2 = n4Var2.k(i19);
                            if (iK2 == -1) {
                                i16 = -1;
                            } else if (p(n4Var2.i(iK2)) != i9) {
                                i16 = iK2;
                            }
                        }
                        if (iM == i9 && i16 != i9) {
                            i18 = iM;
                            break;
                        }
                        i17++;
                        i18 = iM;
                        i15 = i7;
                        i6 = -2;
                    } else {
                        i7 = i15;
                        i8 = i18;
                        i9 = -2;
                    }
                    iM = i8;
                    if (i16 == i9) {
                    }
                    if (iM == i9) {
                    }
                    i17++;
                    i18 = iM;
                    i15 = i7;
                    i6 = -2;
                }
                int i20 = eVar3.f5460c;
                for (int i21 = 0; i21 < i20; i21++) {
                    int i22 = eVar3.f5459a[i21];
                    int i23 = n4Var2.i(i22);
                    n4Var2.h(i22);
                    x(i23, -1);
                }
                eVar3.t();
                this.f5707n = i18 != -1 ? i18 : -1;
                this.o = i16 != -1 ? i16 : -1;
                if (i18 == -1 || i16 == -1) {
                    if (i18 == -1 && i16 == -1) {
                        this.f5708p = false;
                    }
                } else if (!this.f5708p) {
                    this.f5703j.a(n4Var2, n4Var2.i(i18), i16);
                    c cVar4 = this.f5703j;
                    if (cVar4.f5517c) {
                        cVar4.f5517c = false;
                        h(i18, i16);
                    }
                }
            } else {
                if (z7) {
                    d dVar6 = dVar5 == null ? new d(this) : dVar5;
                    s3 s3Var2 = dVar6.f5558c;
                    s3Var2.getClass();
                    s3Var2.f5730a = s3Var.f5730a;
                    s3Var2.f5731c = s3Var.f5731c;
                    n4Var2.t(dVar6);
                    if (dVar6.f5557b) {
                        dVar6.f5557b = false;
                        dVar6.f5561g = Double.MAX_VALUE;
                        int i24 = this.f5714w;
                        int i25 = dVar6.f;
                        this.f5716y = true;
                        int i26 = n4Var2.i(i25);
                        int iH = uVar.h(o(i26));
                        z3 z3VarC = this.f5695a.C(iH);
                        if (z3VarC == null) {
                            if (this.f5710r == null) {
                                this.f5710r = new v();
                            }
                            this.f5695a.N(iH, this.f5710r);
                            z3VarC = this.f5710r;
                        }
                        int iH2 = this.f5698d.h(this.f5697c.d(i24, 0));
                        b4 b4Var = this.f5709q;
                        b4Var.h(z3VarC);
                        m mVar2 = this.f5695a;
                        int iF = mVar2.F(iH2);
                        z zVar = mVar2.f;
                        t3 t3Var = this.f;
                        zVar.G(iF, t3Var);
                        dVar = dVar6;
                        eVar = eVar3;
                        b4Var.d(this.f5712u, t3Var, true);
                        B(i26, -1, i24, b4Var);
                        b4Var.a();
                    } else {
                        eVar = eVar3;
                        dVar = dVar6;
                    }
                    dVar2 = dVar;
                }
                if (eVar4.f5460c != 0) {
                    while (true) {
                        int i27 = eVar4.f5460c;
                        if (i27 == 0) {
                            break;
                        }
                        if (i27 > Math.max(100, this.f5695a.f5608a)) {
                            eVar4.t();
                            this.f5702i = true;
                            break;
                        }
                        int iN = eVar4.n();
                        eVar4.q();
                        x(iN, -1);
                        int iM2 = m(iN, 0);
                        int iM3 = m(iN, 1);
                        s3 s3Var3 = this.A;
                        l(iM2, s3Var3);
                        s3 s3Var4 = this.B;
                        l(iM3, s3Var4);
                        if (s3.i(s3Var3, s3Var4) <= this.f5713v) {
                            this.f5702i = true;
                        } else {
                            int iD4 = s3Var3.d(s3Var);
                            int iD5 = s3Var4.d(s3Var);
                            if (iD4 > 0 || iD5 <= 0) {
                                if (iD5 > 0 || iD4 <= 0) {
                                }
                                if (iM2 != iD) {
                                    if (this.f5708p) {
                                        i5 = iN;
                                        iD2 = n4Var2.c(this.f5707n, this.o, i5);
                                        this.f5708p = false;
                                    } else {
                                        i5 = iN;
                                        if (n4Var2.f5660a == iD) {
                                            n4Var2.f5660a = n4Var2.g();
                                        }
                                        iD2 = n4Var2.d(i5, 1, n4Var2.f5660a);
                                    }
                                    if (iD2 == iD) {
                                        int i28 = n4Var2.f5660a;
                                        if (i28 != iD) {
                                            iD = n4Var2.f5663d.d(i28, 3);
                                        }
                                        int i29 = n4Var2.i(iD);
                                        int iM4 = m(i29, 0);
                                        n4Var = n4Var2;
                                        int iM5 = m(i29, 1);
                                        dVar3 = dVar2;
                                        int iM6 = m(i5, 0);
                                        int iM7 = m(i5, 1);
                                        eVar2 = eVar4;
                                        uVar.b(o(i29), o(i5));
                                        if (i5 == j(iM4)) {
                                            v(iM4, i29);
                                        }
                                        if (i5 == j(iM5)) {
                                            v(iM5, i29);
                                        }
                                        g(i5);
                                        e(i5);
                                        if ((iM4 != iM6 || iM5 != iM7) && (iM5 != iM6 || iM4 != iM7)) {
                                            l(iM4, s3Var3);
                                            l(iM6, s3Var4);
                                            if (s3Var3.f(s3Var4)) {
                                                if (iM4 != iM6) {
                                                    r(iM4, iM6);
                                                }
                                                if (iM5 != iM7) {
                                                    r(iM5, iM7);
                                                }
                                            } else {
                                                if (iM5 != iM6) {
                                                    r(iM5, iM6);
                                                }
                                                if (iM4 != iM7) {
                                                    r(iM4, iM7);
                                                }
                                            }
                                        }
                                    } else {
                                        n4Var = n4Var2;
                                        dVar3 = dVar2;
                                        eVar2 = eVar4;
                                        x(i5, iD2);
                                        c cVar5 = this.f5703j;
                                        if (cVar5.f5517c) {
                                            z5 = false;
                                            cVar5.f5517c = false;
                                            h(cVar5.f5523j, iD2);
                                        }
                                        this.f5708p = z5;
                                        n4Var2 = n4Var;
                                        dVar2 = dVar3;
                                        eVar4 = eVar2;
                                    }
                                } else {
                                    n4Var = n4Var2;
                                    dVar3 = dVar2;
                                    eVar2 = eVar4;
                                }
                                z5 = false;
                                this.f5708p = z5;
                                n4Var2 = n4Var;
                                dVar2 = dVar3;
                                eVar4 = eVar2;
                            } else {
                                iM2 = iM3;
                            }
                            iD = -1;
                            if (iM2 != iD) {
                            }
                            z5 = false;
                            this.f5708p = z5;
                            n4Var2 = n4Var;
                            dVar2 = dVar3;
                            eVar4 = eVar2;
                        }
                        iD = -1;
                        iM2 = -1;
                        if (iM2 != iD) {
                        }
                        z5 = false;
                        this.f5708p = z5;
                        n4Var2 = n4Var;
                        dVar2 = dVar3;
                        eVar4 = eVar2;
                    }
                }
                n4 n4Var4 = n4Var2;
                d dVar7 = dVar2;
                if (this.f5717z) {
                    iK = n4Var3.k(iD3);
                } else {
                    this.f5717z = false;
                    if (bVar == null) {
                        bVar = new b(this.f5695a);
                    }
                    s3 s3Var5 = bVar.f5722b;
                    s3Var5.getClass();
                    s3Var5.f5730a = s3Var.f5730a;
                    s3Var5.f5731c = s3Var.f5731c;
                    iK = n4Var3.t(bVar);
                }
                iD3 = iK;
                n4Var2 = n4Var4;
                eVar3 = eVar;
                dVar4 = dVar7;
                z6 = false;
                i10 = -1;
            }
            eVar = eVar3;
            dVar2 = dVar5;
            if (eVar4.f5460c != 0) {
            }
            n4 n4Var42 = n4Var2;
            d dVar72 = dVar2;
            if (this.f5717z) {
            }
            iD3 = iK;
            n4Var2 = n4Var42;
            eVar3 = eVar;
            dVar4 = dVar72;
            z6 = false;
            i10 = -1;
        }
        return this.f5716y;
    }

    public final void D(int i5, s3 s3Var) {
        int iD = this.f5697c.d(i5, 0);
        u uVar = this.f5698d;
        for (int iG = uVar.g(iD); iG != -1; iG = uVar.i(iG)) {
            this.f5695a.p0(uVar.f(iG), s3Var);
        }
    }

    public final void e(int i5) {
        this.f5696b.b(i5);
        e eVar = this.f5706m;
        int i6 = eVar.f5460c;
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                i7 = -1;
                break;
            } else if (eVar.f5459a[i7] == i5) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 >= 0) {
            int i8 = eVar.f5460c - 1;
            if (i7 < i8) {
                int[] iArr = eVar.f5459a;
                iArr[i7] = iArr[i8];
            }
            eVar.s(i8);
        }
    }

    public final void l(int i5, s3 s3Var) {
        this.f5695a.f5613g.l(this.f5697c.d(i5, 4) * 2, s3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(int i5, int i6) {
        h4 h4Var;
        h4 h4Var2 = this.f5697c;
        int iD = h4Var2.d(i6, 3);
        if (iD != -1) {
            this.f5700g.h(iD);
            h4Var2.h(i6, 3, -1);
        }
        j(i5);
        int iJ = j(i6);
        if (iJ != -1) {
            int iJ2 = iJ;
            int i7 = iJ2;
            while (true) {
                int iN = n(iJ, i6);
                h4Var = this.f5696b;
                int iD2 = h4Var.d(iJ, iN + 3);
                boolean z5 = true;
                if (m(iJ, (iN + 1) & 1) == i5) {
                    g(iJ);
                    this.f5699e.e(o(iJ));
                    e(iJ);
                    if (iJ == iD2) {
                        iJ2 = -1;
                        break;
                    }
                    if (iJ2 == iJ) {
                        iJ2 = j(i6);
                        i7 = iD2;
                    } else {
                        z5 = false;
                    }
                    if (iD2 == i7 && !z5) {
                        iJ = iD2;
                        break;
                    }
                    iJ = iD2;
                }
            }
            if (iJ2 != -1) {
                while (true) {
                    int iN2 = n(iJ, i6);
                    int iD3 = h4Var.d(iJ, iN2 + 3);
                    w(iJ, iN2, i5);
                    if (iD3 == i7) {
                        break;
                    } else {
                        iJ = iD3;
                    }
                }
                int iJ3 = j(i5);
                if (iJ3 != -1) {
                    int iQ = q(iJ3, i5);
                    int iQ2 = q(iJ2, i5);
                    if (iQ == iJ3) {
                        v(i5, iJ2);
                        b(iJ3, i5);
                        v(i5, iJ3);
                    } else if (iQ2 == iJ2) {
                        b(iJ2, i5);
                    }
                    z(iJ2, i5, iQ);
                    A(iQ, i5, iJ2);
                    z(iJ3, i5, iQ2);
                    A(iQ2, i5, iJ3);
                } else {
                    v(i5, iJ2);
                }
            }
        }
        int iD4 = h4Var2.d(i5, 0);
        int iD5 = h4Var2.d(i6, 0);
        u uVar = this.f5698d;
        for (int iG = uVar.g(iD5); iG != -1; iG = uVar.i(iG)) {
            this.f5695a.n0(uVar.f(iG), this.f5715x, i5);
        }
        uVar.b(iD4, iD5);
        h4Var2.b(i6);
    }

    public final int s(int i5) {
        h4 h4Var = this.f5697c;
        int iF = h4Var.f();
        u uVar = this.f5698d;
        int iC = uVar.c();
        h4Var.h(iF, 0, iC);
        if (i5 != -1) {
            uVar.a(iC, i5);
            this.f5695a.n0(i5, this.f5715x, iF);
            h4Var.h(iF, 4, this.f5695a.F(i5));
        } else {
            h4Var.h(iF, 4, -1);
        }
        return iF;
    }

    public final int t(int i5) {
        h4 h4Var = this.f5696b;
        int iF = h4Var.f();
        u uVar = this.f5699e;
        int iC = uVar.c();
        h4Var.h(iF, 2, iC);
        if (i5 != -1) {
            uVar.a(iC, i5);
        }
        return iF;
    }

    public final void u(int i5, int i6, b4 b4Var) {
        int iM = m(i6, 0);
        s3 s3Var = new s3();
        l(iM, s3Var);
        s3 s3Var2 = new s3();
        int iM2 = m(i6, 1);
        l(iM2, s3Var2);
        int iC = b4Var.c(i5);
        z3 z3VarB = b4Var.b(i5, 0);
        s3 s3Var3 = new s3();
        s3Var3.f5730a = z3VarB.f5802d;
        s3Var3.f5731c = z3VarB.f5803e;
        boolean zF = s3Var.f(s3Var3);
        e eVar = this.f5705l;
        s3 s3Var4 = this.t;
        e eVar2 = this.f5704k;
        if (!zF) {
            if (!this.f5702i) {
                if (s3Var3.d(s3Var4) * s3Var.d(s3Var4) < 0) {
                    this.f5702i = true;
                }
            }
            i(iM, eVar2);
            eVar.m(iM);
        }
        if (!this.f5702i && iC > 1) {
            int iD = s3Var.d(s3Var2);
            s3 s3VarH = z3VarB.H();
            if (s3Var.d(s3VarH) != iD || s3VarH.d(s3Var2) != iD || s3VarH.d(s3Var4) < 0) {
                this.f5702i = true;
            }
        }
        s3 s3VarH2 = b4Var.b(i5, iC - 1).H();
        if (!s3Var2.f(s3VarH2)) {
            if (!this.f5702i) {
                if (s3VarH2.d(s3Var4) * s3Var2.d(s3Var4) < 0) {
                    this.f5702i = true;
                }
            }
            i(iM2, eVar2);
            eVar.m(iM2);
        }
        eVar2.m(i6);
        int i7 = eVar2.f5460c;
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = eVar2.f5459a[i8];
            int iP = p(i9);
            if (iP >= 0) {
                this.f5701h.h(iP);
                x(i9, -1);
            }
            if (i9 != i6 && p(i9) != -3) {
                this.f5706m.m(i9);
                x(i9, -3);
            }
        }
        eVar2.t();
    }

    public final void y(m mVar) {
        int iK;
        int i5;
        this.f5695a = mVar;
        this.f5715x = mVar.j();
        this.f5696b.g(mVar.f5608a + 32);
        int i6 = mVar.f5608a;
        h4 h4Var = this.f5697c;
        h4Var.g(i6);
        int i7 = mVar.f5608a;
        u uVar = this.f5698d;
        uVar.f5738b.g(i7);
        uVar.f5737a.g(mVar.f5608a);
        int i8 = mVar.f5608a + 32;
        u uVar2 = this.f5699e;
        uVar2.f5738b.g(i8);
        uVar2.f5737a.g(mVar.f5608a + 32);
        int iS = this.f5695a.f5609b;
        while (true) {
            iK = -1;
            if (iS == -1) {
                break;
            }
            if (q.p(this.f5695a.q(iS))) {
                int iM = this.f5695a.m(iS);
                while (iM != -1) {
                    int iY = this.f5695a.y(iM);
                    int iN = this.f5695a.n(iM);
                    int iS2 = s(iN);
                    int iT = t(iN);
                    a(iT, iS2);
                    int iU = this.f5695a.u(iN);
                    int i9 = iY - 2;
                    int i10 = 0;
                    while (i10 < i9) {
                        int iU2 = this.f5695a.u(iU);
                        int iS3 = s(iU);
                        a(iT, iS3);
                        iT = t(iU);
                        a(iT, iS3);
                        i10++;
                        iU = iU2;
                    }
                    if (this.f5695a.K(iM)) {
                        int iS4 = s(iU);
                        a(iT, iS4);
                        int iT2 = t(iU);
                        a(iT2, iS4);
                        a(iT2, iS2);
                    } else {
                        a(iT, s(iU));
                    }
                    iM = this.f5695a.t(iM);
                }
            } else {
                int iM2 = this.f5695a.m(iS);
                while (iM2 != -1) {
                    int iN2 = this.f5695a.n(iM2);
                    int iY2 = this.f5695a.y(iM2);
                    for (int i11 = 0; i11 < iY2; i11++) {
                        s(iN2);
                        iN2 = this.f5695a.u(iN2);
                    }
                    iM2 = this.f5695a.t(iM2);
                }
            }
            iS = this.f5695a.s(iS);
        }
        e eVar = new e(0);
        eVar.r(this.f5695a.f5608a);
        m.b bVarO = this.f5695a.O();
        while (true) {
            int iA = bVarO.a();
            if (iA == -1) {
                break;
            } else if (this.f5695a.E(iA, this.f5715x) != -1) {
                eVar.m(iA);
            }
        }
        this.f5695a.q0(eVar.f5460c, eVar);
        n4 n4Var = this.f5700g;
        n4Var.f5663d.a(false);
        n4Var.f5660a = -1;
        n4Var.f5663d.g(eVar.f5460c);
        n4Var.f5662c = new a(this.f5695a);
        s3 s3Var = new s3();
        s3Var.h();
        s3 s3Var2 = new s3();
        int i12 = eVar.f5460c;
        for (i5 = 0; i5 < i12; i5++) {
            int i13 = eVar.f5459a[i5];
            this.f5695a.G(i13, s3Var2);
            if (s3Var2.f(s3Var)) {
                r(iK, this.f5695a.E(i13, this.f5715x));
            } else {
                iK = k(i13);
                this.f5695a.G(i13, s3Var);
                h4Var.h(iK, 3, n4Var.a(i13));
            }
        }
    }

    public r3() {
        s3 s3Var = new s3();
        this.t = s3Var;
        s3Var.f5730a = 0.0d;
        s3Var.f5731c = 0.0d;
        this.f5712u = 0.0d;
        this.f5715x = -1;
        this.f5716y = false;
        this.f5695a = null;
        this.f5700g = new n4();
        this.f5701h = new n4();
        this.f5706m = new e(0);
        this.f5709q = new b4();
        this.f5704k = new e(0);
        this.f5705l = new e(0);
        this.f = new t3();
    }

    public final void d(int i5, int i6, b4 b4Var) {
        int iO = o(i5);
        int iM = m(i5, 0);
        int iM2 = m(i5, 1);
        int iT = t(-1);
        e eVar = this.f5706m;
        eVar.m(iT);
        x(iT, -3);
        e eVar2 = this.f5704k;
        eVar2.m(iT);
        a(iT, iM);
        int iC = b4Var.c(i6);
        for (int i7 = 1; i7 < iC; i7++) {
            int iS = s(-1);
            this.f5705l.m(iS);
            eVar2.m(iS);
            a(iT, iS);
            iT = t(-1);
            eVar.m(iT);
            x(iT, -3);
            eVar2.m(iT);
            a(iT, iS);
        }
        a(iT, iM2);
        u uVar = this.f5699e;
        for (int iG = uVar.g(iO); iG != -1; iG = uVar.i(iG)) {
            int iF = uVar.f(iG);
            int iK = k(iF);
            u uVar2 = this.f5698d;
            h4 h4Var = this.f5697c;
            if (iK == iM) {
                int i8 = 0;
                do {
                    if (i8 > 0) {
                        int i9 = eVar2.f5459a[i8 - 1];
                        uVar2.a(h4Var.d(i9, 0), iF);
                        this.f5695a.n0(iF, this.f5715x, i9);
                        if (h4Var.d(i9, 4) == -1) {
                            h4Var.h(i9, 4, this.f5695a.F(iF));
                        }
                    }
                    int i10 = eVar2.f5459a[i8];
                    i8 += 2;
                    uVar.a(o(i10), iF);
                    iF = this.f5695a.u(iF);
                } while (i8 < eVar2.f5460c);
            } else {
                int i11 = eVar2.f5460c - 1;
                do {
                    if (i11 < eVar2.f5460c - 2) {
                        int i12 = eVar2.f5459a[i11 + 1];
                        uVar2.a(h4Var.d(i12, 0), iF);
                        this.f5695a.n0(iF, this.f5715x, i12);
                        if (h4Var.d(i12, 4) < 0) {
                            h4Var.h(i12, 4, this.f5695a.F(iF));
                        }
                    }
                    int i13 = eVar2.f5459a[i11];
                    i11 -= 2;
                    uVar.a(o(i13), iF);
                    iF = this.f5695a.u(iF);
                } while (i11 >= 0);
            }
        }
        eVar2.t();
    }

    public final void f(int i5, int i6) {
        int iQ = q(i5, i6);
        int iD = this.f5696b.d(i5, n(i5, i6) + 5);
        int iJ = j(i6);
        if (iQ != i5) {
            z(iD, i6, iQ);
            A(iQ, i6, iD);
            if (iJ == i5) {
                v(i6, iQ);
                return;
            }
            return;
        }
        v(i6, -1);
    }
}
