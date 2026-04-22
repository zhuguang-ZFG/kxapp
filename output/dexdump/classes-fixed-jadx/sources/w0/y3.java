package w0;

import w0.n4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f5780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n4 f5781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f5782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5784e;
    public t f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f5785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5788j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f5790l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f5791m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f5792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f5793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e f5794c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final s3 f5795d = new s3();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final s3 f5796e = new s3();
        public int f = -1;

        public a(m mVar) {
            this.f5792a = mVar;
        }

        public final int a(int i5) {
            int i6 = this.f5793b.f5459a[i5];
            int i7 = this.f5794c.f5459a[i5];
            return this.f5792a.u(i6) == i7 ? i6 : i7;
        }

        public final boolean b(int i5) {
            int i6 = this.f5793b.f5459a[i5];
            int i7 = this.f5794c.f5459a[i5];
            m mVar = this.f5792a;
            if (mVar.B(i6) == i7) {
                i6 = i7;
                i7 = i6;
            }
            s3 s3Var = this.f5795d;
            mVar.G(i6, s3Var);
            s3 s3Var2 = this.f5796e;
            mVar.G(i7, s3Var2);
            return s3Var.f5731c < s3Var2.f5731c;
        }

        public final int c(int i5) {
            int i6 = this.f;
            m mVar = this.f5792a;
            if (i6 != -1) {
                int[] iArr = this.f5793b.f5459a;
                this.f = iArr[i6];
                iArr[i6] = i5;
                e eVar = this.f5794c;
                eVar.f5459a[i6] = mVar.u(i5);
                return i6;
            }
            if (this.f5793b == null) {
                this.f5793b = new e(0);
                this.f5794c = new e(0);
            }
            e eVar2 = this.f5793b;
            int i7 = eVar2.f5460c;
            eVar2.m(i5);
            this.f5794c.m(mVar.u(i5));
            return i7;
        }
    }

    public final boolean a(int i5, int i6) {
        boolean z5;
        m mVar;
        int i7;
        int iB;
        m mVar2;
        int i8;
        s3 s3Var = new s3();
        s3 s3Var2 = new s3();
        this.f5780a.G(i5, s3Var);
        int iU = this.f5780a.u(i5);
        this.f5780a.G(iU, s3Var2);
        double d5 = s3Var.f5731c;
        double d6 = s3Var2.f5731c;
        n4 n4Var = this.f5781b;
        if (d5 < d6) {
            int iC = this.f5790l.c(i5);
            if (i6 == -1) {
                iB = n4Var.b(iC);
            } else {
                n4Var.u(i6, iC);
                iB = i6;
            }
            if (this.f5780a.E(iU, this.f5786h) == -1) {
                mVar2 = this.f5780a;
                i8 = this.f5786h;
            } else {
                mVar2 = this.f5780a;
                i8 = this.f5787i;
            }
            mVar2.n0(iU, i8, iB);
            if (this.f5780a.z(this.f5780a.x(i5), this.f5788j) == 0) {
                this.f5785g.m(iB);
            }
            z5 = true;
        } else {
            z5 = false;
        }
        int iB2 = this.f5780a.B(i5);
        this.f5780a.G(iB2, s3Var2);
        if (s3Var.f5731c >= s3Var2.f5731c) {
            return z5;
        }
        int iC2 = this.f5790l.c(iB2);
        if (i6 == -1) {
            i6 = n4Var.b(iC2);
        } else {
            n4Var.u(i6, iC2);
        }
        if (this.f5780a.E(iB2, this.f5786h) == -1) {
            mVar = this.f5780a;
            i7 = this.f5786h;
        } else {
            mVar = this.f5780a;
            i7 = this.f5787i;
        }
        mVar.n0(iB2, i7, i6);
        if (this.f5780a.z(this.f5780a.x(i5), this.f5788j) != 0) {
            return true;
        }
        this.f5785g.m(i6);
        return true;
    }

    public class b extends n4.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y3 f5797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v f5798c = new v();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final v f5799d = new v();
        public double f = 0.0d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public z3 f5801g = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5800e = -1;

        public b(y3 y3Var) {
            this.f5797b = y3Var;
        }

        @Override // w0.n4.a
        public final int a(n4 n4Var, int i5, int i6) {
            double dK;
            double dK2;
            double d5;
            double d6;
            int i7 = n4Var.i(i6);
            y3 y3Var = this.f5797b;
            a aVar = y3Var.f5790l;
            if (this.f5800e == i5) {
                dK = this.f;
            } else {
                z3 z3VarC = aVar.f5792a.C(aVar.a(i5));
                this.f5801g = z3VarC;
                if (z3VarC == null) {
                    int iA = aVar.a(i5);
                    m mVar = aVar.f5792a;
                    v vVar = this.f5798c;
                    mVar.N(iA, vVar);
                    this.f5801g = vVar;
                    dK = vVar.K(y3Var.f5782c, 0.0d);
                } else {
                    dK = z3VarC.K(y3Var.f5782c, 0.0d);
                }
                this.f = dK;
                this.f5800e = i5;
            }
            z3 z3VarC2 = aVar.f5792a.C(aVar.a(i7));
            if (z3VarC2 == null) {
                int iA2 = aVar.a(i7);
                m mVar2 = aVar.f5792a;
                v vVar2 = this.f5799d;
                mVar2.N(iA2, vVar2);
                dK2 = vVar2.K(y3Var.f5782c, 0.0d);
                z3VarC2 = vVar2;
            } else {
                dK2 = z3VarC2.K(y3Var.f5782c, 0.0d);
            }
            if (dK == dK2) {
                boolean zB = aVar.b(i5);
                boolean zB2 = aVar.b(i7);
                if (!zB) {
                    d5 = this.f5801g.f5803e;
                } else {
                    d5 = this.f5801g.f5804g;
                }
                if (!zB2) {
                    d6 = z3VarC2.f5803e;
                } else {
                    d6 = z3VarC2.f5804g;
                }
                double dMin = Math.min(d5, d6);
                double d7 = y3Var.f5782c;
                double d8 = (dMin + d7) * 0.5d;
                if (d8 != d7) {
                    dMin = d8;
                }
                dK = this.f5801g.K(dMin, 0.0d);
                dK2 = z3VarC2.K(dMin, 0.0d);
            }
            if (dK < dK2) {
                return -1;
            }
            if (dK > dK2) {
                return 1;
            }
            return 0;
        }
    }

    public final boolean b(e eVar) {
        n4 n4Var;
        int iX;
        boolean z5;
        if (this.f5790l == null) {
            this.f5790l = new a(this.f5780a);
        }
        e eVar2 = this.f5785g;
        int i5 = 0;
        if (eVar2 == null) {
            e eVar3 = new e(0);
            this.f5785g = eVar3;
            eVar3.r(16);
        } else {
            eVar2.t();
        }
        int i6 = eVar.f5460c;
        int i7 = 0;
        while (true) {
            n4Var = this.f5781b;
            if (i7 >= i6) {
                break;
            }
            int i8 = eVar.f5459a[i7];
            int iE = this.f5780a.E(i8, this.f5786h);
            int iE2 = this.f5780a.E(i8, this.f5787i);
            if (iE != -1) {
                int i9 = n4Var.i(iE);
                a aVar = this.f5790l;
                aVar.f5793b.f5459a[i9] = aVar.f;
                aVar.f = i9;
                this.f5780a.n0(i8, this.f5786h, -1);
            }
            if (iE2 != -1) {
                int i10 = n4Var.i(iE2);
                a aVar2 = this.f5790l;
                aVar2.f5793b.f5459a[i10] = aVar2.f;
                aVar2.f = i10;
                this.f5780a.n0(i8, this.f5787i, -1);
            }
            if (iE != -1 && iE2 != -1) {
                n4Var.h(iE);
                n4Var.h(iE2);
                eVar.f5459a[i7] = -1;
                iE = -1;
            } else if (iE == -1) {
                iE = iE2;
            }
            if (iE != -1) {
                if (!a(i8, iE)) {
                    n4Var.h(iE);
                }
                eVar.f5459a[i7] = -1;
            }
            i7++;
        }
        int i11 = eVar.f5460c;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = eVar.f5459a[i12];
            if (i13 != -1) {
                a(i13, -1);
            }
        }
        boolean z6 = false;
        loop2: while (true) {
            e eVar4 = this.f5785g;
            if (i5 >= eVar4.f5460c || this.f5784e <= 0) {
                break;
            }
            int i14 = eVar4.f5459a[i5];
            int i15 = n4Var.i(i14);
            a aVar3 = this.f5790l;
            if (this.f5780a.z(aVar3.f5792a.x(aVar3.f5793b.f5459a[i15]), this.f5788j) == 0) {
                int iM = n4Var.m(i14);
                int iK = i14;
                while (true) {
                    if (iM == -1) {
                        iX = -1;
                        break;
                    }
                    int i16 = n4Var.i(iM);
                    a aVar4 = this.f5790l;
                    iX = aVar4.f5792a.x(aVar4.f5793b.f5459a[i16]);
                    if (this.f5780a.z(iX, this.f5788j) != 0) {
                        break;
                    }
                    iK = iM;
                    iM = n4Var.m(iM);
                }
                if (iM == -1) {
                    z5 = true;
                } else {
                    boolean z7 = !this.f5790l.b(n4Var.i(iM));
                    iK = n4Var.k(iM);
                    z5 = z7;
                }
                while (true) {
                    int i17 = n4Var.i(iK);
                    a aVar5 = this.f5790l;
                    int iX2 = aVar5.f5792a.x(aVar5.f5793b.f5459a[i17]);
                    if (this.f5780a.z(iX2, this.f5788j) == 0) {
                        if (z5 != this.f5790l.b(i17)) {
                            int iN = this.f5780a.n(iX2);
                            m mVar = this.f5780a;
                            int i18 = iN;
                            while (true) {
                                int iB = mVar.B(i18);
                                int iU = mVar.u(i18);
                                mVar.e0(i18, iB);
                                mVar.k0(i18, iU);
                                if (iU == iN) {
                                    break;
                                }
                                i18 = iU;
                            }
                            m mVar2 = this.f5780a;
                            mVar2.c0(iX2, mVar2.B(iN));
                            z6 = true;
                        }
                        this.f5780a.h0(iX2, this.f5788j, z5 ? 3 : 2);
                        if (!z5) {
                            int iZ = this.f5780a.z(iX, this.f5789k);
                            this.f5780a.h0(iX, this.f5789k, iX2);
                            this.f5780a.h0(iX2, this.f5789k, iZ);
                        }
                        int i19 = this.f5784e - 1;
                        this.f5784e = i19;
                        if (i19 == 0) {
                            break loop2;
                        }
                    }
                    int iK2 = n4Var.k(iK);
                    z5 = !z5;
                    if (iK == i14) {
                        break;
                    }
                    iK = iK2;
                    iX = iX2;
                }
            }
            i5++;
        }
        return z6;
    }

    public y3() {
        n4 n4Var = new n4();
        this.f5781b = n4Var;
        n4Var.f = false;
        b bVar = new b(this);
        this.f5791m = bVar;
        n4Var.f5662c = bVar;
    }
}
