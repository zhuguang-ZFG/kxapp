package w0;

import java.util.ArrayList;
import w0.e;
import w0.n4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f5565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h4 f5566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h4 f5567c;
    public h4 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h4 f5570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w0.b f5571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w0.b f5572i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<e> f5576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<e> f5577n;
    public int t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5582u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5583v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5584w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public double f5585x = Double.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c0 f5586y = new c0();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5573j = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5574k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5568d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5569e = -1;
    public int o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5578p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5579q = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5575l = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5580r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5581s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5587z = 0;

    public static final class b extends n4.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k4 f5592b;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f5596g = Double.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a4 f5593c = new a4();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a4 f5594d = new a4();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final n f5595e = new n();
        public final n f = new n();

        public b(k4 k4Var) {
            this.f5592b = k4Var;
        }

        @Override // w0.n4.a
        public final int a(n4 n4Var, int i5, int i6) {
            int i7 = n4Var.i(i6);
            k4 k4Var = this.f5592b;
            a4 a4Var = this.f5593c;
            k4Var.z(i5, a4Var);
            a4 a4Var2 = this.f5594d;
            k4Var.z(i7, a4Var2);
            v vVar = a4Var.f5403c;
            v vVar2 = a4Var2.f5403c;
            double d5 = vVar.f5802d;
            double d6 = vVar.f;
            n nVar = this.f5595e;
            nVar.b(d5, d6);
            double d7 = vVar2.f5802d;
            double d8 = vVar2.f;
            n nVar2 = this.f;
            nVar2.b(d7, d8);
            if (nVar.f5645c < nVar2.f5644a) {
                return -1;
            }
            double d9 = nVar.f5644a;
            if (d9 > nVar2.f5645c) {
                return 1;
            }
            double d10 = vVar.f5803e;
            double d11 = vVar.f5804g;
            boolean z5 = d10 == d11;
            double d12 = vVar2.f5803e;
            boolean z6 = z5;
            double d13 = vVar2.f5804g;
            boolean z7 = d12 == d13;
            if (z6 || z7) {
                if (z6 && z7) {
                    return 0;
                }
                if (d10 == d12 && vVar.f5802d == vVar2.f5802d) {
                    return z6 ? 1 : -1;
                }
                if (d11 == d13 && vVar.f == vVar2.f) {
                    return z6 ? -1 : 1;
                }
            }
            double dK = vVar.K(this.f5596g, d9);
            double dK2 = vVar2.K(this.f5596g, nVar2.f5644a);
            if (dK == dK2) {
                double dMin = Math.min(vVar.f5804g, vVar2.f5804g);
                double d14 = this.f5596g;
                double d15 = (dMin + d14) * 0.5d;
                if (d15 != d14) {
                    dMin = d15;
                }
                double dK3 = vVar.K(dMin, nVar.f5644a);
                double dK4 = vVar2.K(dMin, nVar2.f5644a);
                dK = dK3;
                dK2 = dK4;
            }
            if (dK < dK2) {
                return -1;
            }
            return dK > dK2 ? 1 : 0;
        }
    }

    public static final class c extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k4 f5597a;

        public c(k4 k4Var) {
            this.f5597a = k4Var;
        }

        @Override // w0.e.a
        public final int a(int i5, int i6) {
            k4 k4Var = this.f5597a;
            k4Var.getClass();
            if (i5 != i6) {
                s3 s3Var = new s3();
                k4Var.s(i5, s3Var);
                s3 s3Var2 = new s3();
                k4Var.s(i6, s3Var2);
                if (!s3Var.f(s3Var2)) {
                    s3 s3Var3 = new s3();
                    k4Var.y(k4Var.o(i5), s3Var3);
                    s3 s3Var4 = new s3();
                    s3Var4.j(s3Var, s3Var3);
                    s3 s3Var5 = new s3();
                    s3Var5.j(s3Var2, s3Var3);
                    return s3.a(s3Var4, s3Var5);
                }
            }
            return 0;
        }
    }

    public final void B(m mVar, int i5) {
        e eVar = new e(0);
        eVar.m(i5);
        G(mVar, 4, eVar, mVar.q(i5) == 1736);
    }

    public final void D(int i5, int i6) {
        this.f5570g.h(i5, 2, i6);
    }

    public final void E(int i5, int i6) {
        this.f5566b.h(i5, 2, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0753 A[LOOP:16: B:159:0x0465->B:322:0x0753, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x08e8  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0a75 A[PHI: r2
  0x0a75: PHI (r2v53 int) = (r2v45 int), (r2v62 int) binds: [B:435:0x0a73, B:423:0x0a2f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a77 A[PHI: r2
  0x0a77: PHI (r2v60 int) = (r2v45 int), (r2v62 int) binds: [B:435:0x0a73, B:423:0x0a2f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0a98  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0a9b  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0484 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(m mVar, int i5, e eVar, boolean z5) {
        int i6;
        b bVar;
        e eVar2;
        h4 h4Var;
        int i7;
        a aVar;
        s3 s3Var;
        int i8;
        int i9;
        boolean z6;
        b bVar2;
        int i10;
        e eVar3;
        int i11;
        int i12;
        h4 h4Var2;
        s3 s3Var2;
        a aVar2;
        boolean z7;
        int i13;
        boolean z8;
        s3 s3Var3;
        s3 s3Var4;
        s3 s3Var5;
        int i14;
        int i15;
        int i16;
        int i17;
        int iA;
        boolean z9;
        int i18;
        int i19;
        int i20;
        c0 c0Var;
        int i21;
        boolean z10;
        int i22;
        int iU;
        int i23;
        int iU2;
        int iV;
        int i24;
        int iV2;
        int i25;
        int i26;
        int i27;
        int iU3;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        m mVar2;
        int iS;
        int i33 = i5;
        A();
        this.f5583v = z5;
        this.f5565a = mVar;
        int i34 = 4;
        if (mVar.f5623r == null) {
            mVar.f5623r = new ArrayList<>(4);
        }
        boolean z11 = false;
        int size = 0;
        while (true) {
            i6 = -1;
            if (size >= mVar.f5623r.size()) {
                mVar.f5623r.add(new e(z11 ? 1 : 0));
                size = mVar.f5623r.size() - 1;
                break;
            } else {
                if (mVar.f5623r.get(size) == null) {
                    mVar.f5623r.set(size, new e(z11 ? 1 : 0));
                    break;
                }
                size++;
                i33 = i5;
                z11 = false;
                i34 = 4;
            }
        }
        this.o = size;
        e eVar4 = new e(z11 ? 1 : 0);
        m mVar3 = this.f5565a;
        eVar4.r(eVar != null ? mVar3.A(eVar.f5459a[z11 ? 1 : 0]) : mVar3.f5608a);
        int i35 = 1;
        int i36 = eVar != null ? eVar.f5459a[z11 ? 1 : 0] : this.f5565a.f5609b;
        int i37 = 1;
        int iV3 = 0;
        int i38 = 1;
        while (i36 != i6) {
            m mVar4 = this.f5565a;
            e eVar5 = mVar4.f5623r.get(this.o);
            int iD = mVar4.f5622q.d(i36, 7);
            if (iD >= eVar5.f5460c) {
                eVar5.h(Math.max((int) (((double) iD) * 1.25d), 16), -1.0d);
            }
            eVar5.f5459a[iD] = i37;
            int i39 = i37 << 1;
            int iM = this.f5565a.m(i36);
            while (true) {
                mVar2 = this.f5565a;
                if (iM == -1) {
                    break;
                }
                int iN = mVar2.n(iM);
                int iY = this.f5565a.y(iM);
                for (int i40 = 0; i40 < iY; i40++) {
                    eVar4.m(iN);
                    iN = this.f5565a.u(iN);
                }
                iM = this.f5565a.t(iM);
            }
            if (!((mVar2.q(i36) & 32) != 0)) {
                iV3 += this.f5565a.v(i36);
            }
            if (eVar != null) {
                iS = i38 < eVar.f5460c ? eVar.f5459a[i38] : -1;
                i38++;
            } else {
                iS = this.f5565a.s(i36);
            }
            i36 = iS;
            i37 = i39;
            z11 = false;
            i34 = 4;
            i6 = -1;
            i35 = 1;
            i33 = i5;
        }
        this.f5582u = i37;
        int i41 = eVar4.f5460c;
        this.f5587z = i41;
        this.f5565a.q0(i41, eVar4);
        int i42 = 2;
        if (this.f5567c == null) {
            this.f5567c = new h4(2);
            this.f5566b = new h4(8);
            this.f = new h4(8);
            this.f5570g = new h4(8);
        }
        this.f5567c.g(this.f5587z);
        int i43 = 10;
        this.f5566b.g(this.f5587z + 10);
        this.f.g((this.f5587z * 2) + 32);
        this.f5570g.g(Math.max(32, iV3));
        this.f5578p = this.f5565a.j();
        s3 s3Var6 = new s3();
        s3 s3Var7 = new s3();
        s3Var6.h();
        int i44 = 0;
        int i45 = 0;
        while (true) {
            int i46 = this.f5587z;
            if (i44 > i46) {
                break;
            }
            int i47 = i33;
            if (i44 < i46) {
                this.f5565a.G(eVar4.f5459a[i44], s3Var7);
            } else {
                s3Var7.h();
            }
            if (!s3Var6.f(s3Var7)) {
                if (i45 < i44) {
                    if (this.f5566b == null) {
                        this.f5566b = new h4(8);
                    }
                    int iF = this.f5566b.f();
                    this.f5566b.h(iF, 1, 0);
                    int i48 = -1;
                    int i49 = -1;
                    while (i45 < i44) {
                        i49 = eVar4.f5459a[i45];
                        this.f5565a.n0(i49, this.f5578p, iF);
                        int iF2 = this.f5567c.f();
                        this.f5567c.h(iF2, 0, i49);
                        this.f5567c.h(iF2, 1, i48);
                        this.f5566b.h(iF, 1, k(this.f5565a.p(this.f5565a.x(i49))) | this.f5566b.d(iF, 1));
                        i45++;
                        i48 = iF2;
                    }
                    this.f5566b.h(iF, 7, i48);
                    this.f5566b.h(iF, 5, this.f5565a.F(i49));
                    int i50 = this.f5569e;
                    if (i50 != -1) {
                        this.f5566b.h(i50, 4, iF);
                    }
                    this.f5566b.h(iF, 3, this.f5569e);
                    this.f5569e = iF;
                    if (this.f5568d == -1) {
                        this.f5568d = iF;
                    }
                }
                s3Var6.f5730a = s3Var7.f5730a;
                s3Var6.f5731c = s3Var7.f5731c;
                i45 = i44;
            }
            i44++;
            i33 = i47;
            z11 = false;
            i34 = 4;
            i6 = -1;
            i35 = 1;
            i43 = 10;
            i42 = 2;
        }
        this.f5580r = b();
        if (i33 == 5) {
            this.f5581s = b();
        }
        if (i33 == i34) {
            this.t = b();
        }
        this.f5579q = this.f5565a.j();
        int i51 = eVar4.f5460c;
        int i52 = 0;
        while (i52 < i51) {
            int i53 = i33;
            int i54 = eVar4.f5459a[i52];
            int iE = this.f5565a.E(i54, this.f5578p);
            int iP = this.f5565a.p(this.f5565a.x(i54));
            int iQ = this.f5565a.q(iP);
            if (!q.p(iQ) || (iU3 = this.f5565a.u(i54)) == -1) {
                i27 = i51;
            } else {
                int iE2 = this.f5565a.E(iU3, this.f5578p);
                if (iE == iE2) {
                    this.f5565a.C(i54);
                    i27 = i51;
                } else {
                    if (this.f == null) {
                        this.f = new h4(8);
                    }
                    int iF3 = this.f.f();
                    this.f.h(iF3, 2, 0);
                    this.f.h(iF3, 3, 0);
                    int iF4 = this.f.f();
                    this.f.h(iF4, 2, 0);
                    this.f.h(iF4, 3, 0);
                    this.f.h(iF3, 4, iF4);
                    this.f.h(iF4, 4, iF3);
                    int iT = t(iF3);
                    int iF5 = this.f5567c.f();
                    this.f5567c.h(iF5, 0, i54);
                    i27 = i51;
                    this.f5567c.h(iF5, 1, -1);
                    this.f.h(iF3, 7, iF5);
                    this.f.h(iF3, 1, iE);
                    int i55 = i(iE);
                    if (i55 == -1) {
                        E(iE, iF3);
                        I(iF3, iT);
                        H(iT, iF3);
                    } else {
                        int iQ2 = q(i55);
                        I(i55, iT);
                        H(iT, i55);
                        H(iQ2, iF3);
                        I(iF3, iQ2);
                    }
                    this.f.h(iT, 1, iE2);
                    int i56 = i(iE2);
                    if (i56 == -1) {
                        E(iE2, iT);
                        H(iF3, iT);
                        I(iT, iF3);
                    } else {
                        int iQ3 = q(i56);
                        I(i56, iF3);
                        H(iF3, i56);
                        H(iQ3, iT);
                        I(iT, iQ3);
                    }
                    int iK = k(iP);
                    if (i53 == 0) {
                        J(iT, this.f5580r, 0);
                        i30 = this.f5580r;
                        i32 = iQ == 1736 ? iK : 0;
                    } else {
                        if (i53 == 5) {
                            s3 s3Var8 = new s3();
                            this.f5565a.G(i54, s3Var8);
                            s3 s3Var9 = new s3();
                            this.f5565a.G(iU3, s3Var9);
                            if (s3Var8.d(s3Var9) < 0) {
                                i31 = 1;
                                i29 = 0;
                            } else {
                                i31 = 0;
                                i29 = -1;
                            }
                            J(iT, this.f5580r, 0);
                            J(iF3, this.f5580r, 0);
                            J(iF3, this.f5581s, i31);
                            i28 = this.f5581s;
                        } else if (i53 == 7) {
                            J(iT, this.f5580r, this.f5582u);
                            i30 = this.f5580r;
                            if (iQ == 1736) {
                            }
                        } else {
                            if (i53 == 4) {
                                J(iT, this.f5580r, 0);
                                J(iF3, this.f5580r, 0);
                                J(iF3, this.t, 1);
                                i28 = this.t;
                                i29 = 1;
                            }
                            int i57 = iK | (iQ == 1736 ? this.f5574k : 0);
                            this.f.h(iF3, 3, i57);
                            this.f.h(iT, 3, i57);
                        }
                        J(iT, i28, i29);
                        int i572 = iK | (iQ == 1736 ? this.f5574k : 0);
                        this.f.h(iF3, 3, i572);
                        this.f.h(iT, 3, i572);
                    }
                    J(iF3, i30, i32);
                    int i5722 = iK | (iQ == 1736 ? this.f5574k : 0);
                    this.f.h(iF3, 3, i5722);
                    this.f.h(iT, 3, i5722);
                }
            }
            i52++;
            i33 = i53;
            i51 = i27;
            z11 = false;
            i6 = -1;
            i35 = 1;
            i43 = 10;
            i42 = 2;
        }
        if (this.f5586y.f5422a != i35) {
            return;
        }
        e eVar6 = new e(z11 ? 1 : 0);
        eVar6.r(i43);
        c cVar = new c(this);
        int iW = this.f5568d;
        loop7: while (iW != i6) {
            eVar6.t();
            int i58 = i(iW);
            if (i58 != i6) {
                int iN2 = i58;
                do {
                    eVar6.m(iN2);
                    iN2 = n(t(iN2));
                } while (iN2 != i58);
                int i59 = eVar6.f5460c;
                if (i59 > i35) {
                    if (i59 > i42) {
                        eVar6.l(z11 ? 1 : 0, i59, cVar);
                        eVar6.m(eVar6.f5459a[z11 ? 1 : 0]);
                        i17 = i58;
                    } else {
                        int[] iArr = eVar6.f5459a;
                        int i60 = iArr[z11 ? 1 : 0];
                        int i61 = iArr[i35];
                        if (i60 != i61) {
                            s3 s3Var10 = new s3();
                            s(i60, s3Var10);
                            s3 s3Var11 = new s3();
                            s(i61, s3Var11);
                            if (!s3Var10.f(s3Var11)) {
                                s3 s3Var12 = new s3();
                                y(o(i60), s3Var12);
                                s3 s3Var13 = new s3();
                                s3Var13.j(s3Var10, s3Var12);
                                s3 s3Var14 = new s3();
                                s3Var14.j(s3Var11, s3Var12);
                                i17 = i58;
                                if (s3Var14.f5731c >= 0.0d && s3Var13.f5731c > 0.0d) {
                                    iA = s3.a(s3Var13, s3Var14);
                                }
                                if (iA <= 0) {
                                    z9 = false;
                                    int i62 = eVar6.f5459a[z11 ? 1 : 0];
                                    int iR = r(i62);
                                    int iT2 = t(i62);
                                    i18 = eVar6.f5460c;
                                    int iT3 = iT2;
                                    int i63 = -1;
                                    i19 = 1;
                                    int i64 = iR;
                                    int i65 = i62;
                                    while (true) {
                                        if (i19 < i18) {
                                            int i66 = eVar6.f5459a[i19];
                                            int iT4 = t(i66);
                                            int iO = o(iT4);
                                            if (iO != i64 || i66 == i62) {
                                                z10 = z9;
                                                i22 = i33;
                                                if (i63 != -1) {
                                                    K(i63, false);
                                                    K(t(i63), false);
                                                }
                                                i62 = i66;
                                                i64 = iO;
                                                iT3 = iT4;
                                                i63 = -1;
                                            } else {
                                                if (i33 == 0) {
                                                    z10 = z9;
                                                    int iD2 = this.f.d(i62, 3) | this.f.d(i66, 3);
                                                    this.f.h(i62, 3, iD2);
                                                    this.f.h(iT3, 3, iD2);
                                                    int i67 = this.f5580r;
                                                    J(i62, i67, u(i66, this.f5580r) | u(i62, i67));
                                                    i23 = this.f5580r;
                                                    iU2 = u(iT3, i23) | u(iT4, this.f5580r);
                                                } else {
                                                    z10 = z9;
                                                    int i68 = this.f5581s;
                                                    if (i68 != -1) {
                                                        int iU4 = u(i66, this.f5581s) + u(i62, i68);
                                                        int iU5 = u(iT3, this.f5581s) + u(iT4, this.f5581s);
                                                        J(i62, this.f5581s, iU4);
                                                        iU2 = iU5;
                                                        i23 = this.f5581s;
                                                    } else {
                                                        if (i33 == 7) {
                                                            c0Var = new c0(6, iW, -1);
                                                            break loop7;
                                                        }
                                                        i22 = i33;
                                                        int i69 = this.t;
                                                        if (i69 != -1) {
                                                            int iU6 = u(i66, this.t) + u(i62, i69);
                                                            iU = u(iT3, this.t) + u(iT4, this.t);
                                                            J(i62, this.t, iU6);
                                                            i23 = this.t;
                                                            J(iT3, i23, iU);
                                                        }
                                                        iV = v(i66);
                                                        i24 = -1;
                                                        if (iV != -1) {
                                                            this.f5567c.h(iV, 1, v(i62));
                                                            this.f.h(i62, 7, iV);
                                                            i24 = -1;
                                                            this.f.h(i66, 7, -1);
                                                        }
                                                        int iT5 = t(i62);
                                                        int iT6 = t(i66);
                                                        iV2 = v(iT6);
                                                        if (iV2 == i24) {
                                                            i25 = i62;
                                                            i26 = i64;
                                                            this.f5567c.h(iV2, 1, v(iT5));
                                                            this.f.h(iT5, 7, iV2);
                                                            i24 = -1;
                                                            this.f.h(iT6, 7, -1);
                                                        } else {
                                                            i25 = i62;
                                                            i26 = i64;
                                                        }
                                                        c(i66);
                                                        int[] iArr2 = eVar6.f5459a;
                                                        iArr2[i19] = i24;
                                                        if (i66 != i65) {
                                                            iArr2[0] = i24;
                                                            i63 = i25;
                                                            i62 = i63;
                                                            i64 = i26;
                                                            i65 = -1;
                                                        } else {
                                                            i63 = i25;
                                                            i62 = i63;
                                                            i64 = i26;
                                                        }
                                                    }
                                                }
                                                int i70 = iU2;
                                                i22 = i33;
                                                iU = i70;
                                                J(iT3, i23, iU);
                                                iV = v(i66);
                                                i24 = -1;
                                                if (iV != -1) {
                                                }
                                                int iT52 = t(i62);
                                                int iT62 = t(i66);
                                                iV2 = v(iT62);
                                                if (iV2 == i24) {
                                                }
                                                c(i66);
                                                int[] iArr22 = eVar6.f5459a;
                                                iArr22[i19] = i24;
                                                if (i66 != i65) {
                                                }
                                            }
                                            i19++;
                                            i33 = i22;
                                            z9 = z10;
                                            z11 = false;
                                            i6 = -1;
                                            i35 = 1;
                                        } else {
                                            if (i63 != i6) {
                                                K(i63, z11);
                                                K(t(i63), z11);
                                            }
                                            if (z9) {
                                                int i71 = eVar6.f5460c;
                                                int i72 = i62;
                                                i20 = -1;
                                                for (int i73 = 0; i73 < i71; i73++) {
                                                    int i74 = eVar6.f5459a[i73];
                                                    if (i74 != i6) {
                                                        if (i20 == i6) {
                                                            r(i74);
                                                            iT3 = t(i74);
                                                            i72 = i74;
                                                            i20 = i72;
                                                        } else if (i74 == i72) {
                                                            continue;
                                                        } else {
                                                            int iT7 = t(i74);
                                                            o(iT7);
                                                            H(iT3, i74);
                                                            I(i74, iT3);
                                                            if (i33 == 7 && (u(i74, this.f5580r) | u(q(i74), this.f5580r)) == (this.f5582u | i35)) {
                                                                c0Var = new c0(6, iW, i6);
                                                            } else {
                                                                iT3 = iT7;
                                                                i72 = i74;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i75 = eVar6.f5460c;
                                                int i76 = 0;
                                                while (true) {
                                                    if (i76 >= i75) {
                                                        i21 = i17;
                                                        i20 = -1;
                                                        break;
                                                    } else {
                                                        i20 = eVar6.f5459a[i76];
                                                        if (i20 != i6) {
                                                            i21 = i17;
                                                            break;
                                                        }
                                                        i76++;
                                                    }
                                                }
                                                if (i21 != i20) {
                                                }
                                            }
                                            E(iW, i20);
                                        }
                                    }
                                    this.f5586y = c0Var;
                                    break loop7;
                                }
                                int[] iArr3 = eVar6.f5459a;
                                int i77 = iArr3[z11 ? 1 : 0];
                                iArr3[z11 ? 1 : 0] = iArr3[i35];
                                iArr3[i35] = i77;
                            }
                            iA = 0;
                            if (iA <= 0) {
                            }
                        }
                        i17 = i58;
                        iA = 0;
                        if (iA <= 0) {
                        }
                    }
                    z9 = true;
                    int i622 = eVar6.f5459a[z11 ? 1 : 0];
                    int iR2 = r(i622);
                    int iT22 = t(i622);
                    i18 = eVar6.f5460c;
                    int iT32 = iT22;
                    int i632 = -1;
                    i19 = 1;
                    int i642 = iR2;
                    int i652 = i622;
                    while (true) {
                        if (i19 < i18) {
                        }
                        i19++;
                        i33 = i22;
                        z9 = z10;
                        z11 = false;
                        i6 = -1;
                        i35 = 1;
                    }
                    this.f5586y = c0Var;
                    break loop7;
                }
                continue;
            }
            iW = w(iW);
            i33 = i33;
            z11 = false;
            i6 = -1;
            i35 = 1;
            i42 = 2;
        }
        if (this.f5586y.f5422a != 1) {
            return;
        }
        if (!Double.isNaN(this.f5585x)) {
            double d5 = this.f5585x;
            double d6 = d5 * d5;
            s3 s3Var15 = new s3();
            s3 s3Var16 = new s3();
            s3 s3Var17 = new s3();
            s3 s3Var18 = new s3();
            s3 s3Var19 = new s3();
            int iW2 = this.f5568d;
            int i78 = -1;
            loop10: while (true) {
                if (iW2 == i78) {
                    z8 = true;
                    break;
                }
                int i79 = i(iW2);
                if (i79 != i78) {
                    y(o(i79), s3Var15);
                    s(i79, s3Var16);
                    s3Var19.j(s3Var16, s3Var15);
                    double d7 = s3Var19.f5730a;
                    double d8 = s3Var19.f5731c;
                    double d9 = (d8 * d8) + (d7 * d7);
                    int i80 = i79;
                    while (true) {
                        int iN3 = n(t(i80));
                        if (iN3 != i80) {
                            s(iN3, s3Var17);
                            s3Var18.j(s3Var17, s3Var15);
                            s3 s3Var20 = s3Var15;
                            double d10 = s3Var18.f5730a;
                            i14 = iW2;
                            s3Var3 = s3Var20;
                            double d11 = s3Var18.f5731c;
                            int i81 = i79;
                            double d12 = (d11 * d11) + (d10 * d10);
                            s3 s3Var21 = s3Var16;
                            s3 s3Var22 = s3Var17;
                            double d13 = (d10 * s3Var19.f5731c) - (d11 * s3Var19.f5730a);
                            if (Math.min(d12, d9) * ((d13 * d13) / (d12 * d9)) <= d6) {
                                z8 = false;
                                break loop10;
                            }
                            s3Var19.f5730a = s3Var18.f5730a;
                            s3Var19.f5731c = s3Var18.f5731c;
                            s3Var5 = s3Var22;
                            s3Var4 = s3Var21;
                            s3Var4.f5730a = s3Var5.f5730a;
                            s3Var4.f5731c = s3Var5.f5731c;
                            d9 = d12;
                            i15 = i81;
                            i16 = iN3;
                        } else {
                            s3Var3 = s3Var15;
                            s3Var4 = s3Var16;
                            s3Var5 = s3Var17;
                            i14 = iW2;
                            i15 = i79;
                            i16 = iN3;
                        }
                        if (i16 == i15) {
                            iW2 = i14;
                            break;
                        }
                        i79 = i15;
                        i80 = i16;
                        iW2 = i14;
                        s3Var17 = s3Var5;
                        s3Var16 = s3Var4;
                        s3Var15 = s3Var3;
                    }
                } else {
                    s3Var3 = s3Var15;
                    s3Var4 = s3Var16;
                    s3Var5 = s3Var17;
                }
                iW2 = w(iW2);
                s3Var17 = s3Var5;
                s3Var16 = s3Var4;
                s3Var15 = s3Var3;
                i78 = -1;
            }
            if (!z8) {
                this.f5584w = true;
                return;
            }
        }
        int iB = b();
        int iW3 = this.f5568d;
        int i82 = -1;
        while (iW3 != -1) {
            int i83 = i(iW3);
            if (i83 != -1) {
                int iN4 = i83;
                do {
                    if (u(iN4, iB) != 1) {
                        if (this.f5570g == null) {
                            this.f5570g = new h4(8);
                        }
                        int iF6 = this.f5570g.f();
                        this.f5570g.h(iF6, 2, 0);
                        this.f5570g.h(iF6, 1, iN4);
                        this.f5570g.h(iF6, 7, i82);
                        if (i82 != -1) {
                            this.f5570g.h(i82, 6, iF6);
                        }
                        int iN5 = iN4;
                        int iU7 = 0;
                        do {
                            iU7 |= u(iN5, this.f5580r);
                            this.f.h(iN5, 2, iF6);
                            J(iN5, iB, 1);
                            iN5 = n(iN5);
                        } while (iN5 != iN4);
                        D(iF6, iU7);
                        i82 = iF6;
                    }
                    iN4 = n(t(iN4));
                } while (iN4 != i83);
            }
            iW3 = w(iW3);
        }
        if (this.f5570g == null) {
            this.f5570g = new h4(8);
        }
        int iF7 = this.f5570g.f();
        this.f5570g.h(iF7, 2, 0);
        this.f5570g.h(iF7, 1, -1);
        this.f5570g.h(iF7, 7, i82);
        if (i82 != -1) {
            this.f5570g.h(i82, 6, iF7);
        }
        this.f5575l = iF7;
        this.f5571h = new w0.b(this.f5570g.f5506e, Double.NaN);
        this.f5572i = new w0.b(this.f5570g.f5506e, Double.NaN);
        this.f5571h.f5404a[this.f5570g.c(this.f5575l)] = Double.POSITIVE_INFINITY;
        this.f5572i.f5404a[this.f5570g.c(this.f5575l)] = Double.POSITIVE_INFINITY;
        d(iB);
        if (this.f5586y.f5422a != 1) {
            return;
        }
        d(this.f5580r);
        this.f5580r = -1;
        if (this.f5583v) {
            b bVar3 = new b(this);
            n4 n4Var = new n4();
            int i84 = this.f5587z / 2;
            h4 h4Var3 = n4Var.f5663d;
            h4Var3.g(i84);
            n4Var.f5662c = bVar3;
            e eVar7 = new e(0);
            int iB2 = b();
            s3 s3Var23 = new s3();
            int iW4 = this.f5568d;
            a aVar3 = null;
            int i85 = -1;
            while (iW4 != i85) {
                int i86 = i(iW4);
                if (i86 != i85) {
                    eVar7.t();
                    int iN6 = i86;
                    int i87 = 0;
                    int i88 = -1;
                    int i89 = -1;
                    while (true) {
                        if (i87 == 2) {
                            break;
                        }
                        int iU8 = u(iN6, iB2);
                        if (iU8 != i85) {
                            if (i89 != i85) {
                                break;
                            }
                            i89 = iU8;
                            i87++;
                            iN6 = n(t(iN6));
                            if (i86 != iN6) {
                                if (i88 == i85 || i89 == i85) {
                                    break;
                                }
                                J(n4Var.i(i89), iB2, -2);
                                n4Var.u(i89, i88);
                                eVar7.m(i89);
                                z6 = true;
                            }
                        } else {
                            if (i88 != i85) {
                                break;
                            }
                            i88 = iN6;
                            i87++;
                            iN6 = n(t(iN6));
                            if (i86 != iN6) {
                            }
                        }
                        iW4 = w(iW4);
                        eVar7 = eVar2;
                        s3Var23 = s3Var;
                        iB2 = i7;
                        h4Var3 = h4Var;
                        i85 = -1;
                        bVar3 = bVar;
                    }
                    z6 = false;
                    if (!z6) {
                        y(iW4, s3Var23);
                        bVar3.f5596g = s3Var23.f5731c;
                        int iN7 = i86;
                        do {
                            int iU9 = u(iN7, iB2);
                            i13 = -1;
                            if (iU9 != -1) {
                                n4Var.h(iU9);
                                J(iN7, iB2, -2);
                            }
                            iN7 = n(t(iN7));
                        } while (i86 != iN7);
                        int iN8 = i86;
                        while (true) {
                            if (u(iN8, iB2) == i13) {
                                eVar7.m(n4Var.b(iN8));
                            }
                            iN8 = n(t(iN8));
                            if (i86 == iN8) {
                                break;
                            } else {
                                i13 = -1;
                            }
                        }
                    }
                    int i90 = eVar7.f5460c - 1;
                    while (i90 >= 0) {
                        int iK2 = eVar7.f5459a[i90];
                        J(t(n4Var.i(iK2)), iB2, iK2);
                        int i91 = n4Var.i(iK2);
                        int iL = l(i91);
                        int i92 = -1;
                        if (f(iL) != -1) {
                            bVar2 = bVar3;
                            eVar3 = eVar7;
                            h4Var2 = h4Var3;
                            i11 = iB2;
                        } else {
                            int iM2 = iK2;
                            while (true) {
                                iM2 = n4Var.m(iM2);
                                if (iM2 == i92) {
                                    bVar2 = bVar3;
                                    i10 = -1;
                                    break;
                                }
                                i10 = n4Var.i(iM2);
                                bVar2 = bVar3;
                                if (l(i10) != l(t(i10))) {
                                    break;
                                }
                                bVar3 = bVar2;
                                i92 = -1;
                            }
                            int iT8 = t(i91);
                            int iL2 = l(iT8);
                            e(iL);
                            e(iL2);
                            int iF8 = f(iL);
                            eVar3 = eVar7;
                            int iF9 = f(iL2);
                            i11 = iB2;
                            if (i10 == -1 && iF8 == -1) {
                                if (iL2 == iL) {
                                    C(iL2, this.f5575l);
                                    iF8 = this.f5575l;
                                    iF9 = iF8;
                                } else {
                                    if (iF9 == -1) {
                                        C(iL2, this.f5575l);
                                        iF9 = this.f5575l;
                                    }
                                    C(iL, iL2);
                                    iF8 = iL2;
                                }
                            }
                            int i93 = iF8;
                            if (i10 != -1) {
                                int iL3 = l(i10);
                                if (iF9 != -1) {
                                    iL3 = i93;
                                    if (iL3 != -1) {
                                        double dE = e(iL);
                                        if (dE == 0.0d) {
                                            i12 = -1;
                                            f(iL);
                                        } else {
                                            double dE2 = e(iL2);
                                            if ((dE <= 0.0d || dE2 >= 0.0d) && (dE >= 0.0d || dE2 <= 0.0d)) {
                                                int iF10 = f(iL2);
                                                i12 = -1;
                                                if (iF10 != -1) {
                                                    C(iL, iF10);
                                                }
                                                f(iL);
                                            } else {
                                                C(iL, iL2);
                                                i12 = -1;
                                                f(iL);
                                            }
                                        }
                                    } else {
                                        i12 = -1;
                                    }
                                    if (i5 != 0) {
                                        int iG = g(iL);
                                        if (i10 != i12) {
                                            int iL4 = l(i10);
                                            int iG2 = g(iL2);
                                            int iG3 = g(iL4);
                                            int iP2 = (iG3 ^ (p(i91) & iG3)) | (iG & iG2 & iG3);
                                            if (iP2 != 0) {
                                                D(iL2, iG2 | iP2);
                                                iG |= iP2;
                                                D(iL, iG);
                                            }
                                        }
                                        while (true) {
                                            iK2 = n4Var.k(iK2);
                                            if (iK2 == -1) {
                                                break;
                                            }
                                            int i94 = n4Var.i(iK2);
                                            int iL5 = l(t(i94));
                                            int iG4 = g(iL5);
                                            int iP3 = p(i94);
                                            int iL6 = l(i94);
                                            int iG5 = g(iL6);
                                            iG = (iG ^ (iP3 & iG)) | (iG4 & iG5 & iG);
                                            if (iG == 0) {
                                                break;
                                            }
                                            D(iL5, iG4 | iG);
                                            D(iL6, iG5 | iG);
                                        }
                                    } else if (i5 != 5) {
                                        h4Var2 = h4Var3;
                                        s3Var2 = s3Var23;
                                        aVar2 = aVar3;
                                        if (i5 == 4) {
                                            int iK3 = k(this.f5565a.f5609b);
                                            if (i10 == -1) {
                                                D(iL2, this.f5582u);
                                                if ((u(i91, this.t) & 1) == 0) {
                                                    iK3 = this.f5582u;
                                                }
                                                D(iL, iK3);
                                            } else {
                                                int iG6 = g(iL2);
                                                if (iG6 == 0) {
                                                    iG6 = g(l(i10));
                                                    D(iL2, iG6);
                                                    if ((u(i91, this.t) & 1) != 0) {
                                                        if (iG6 == iK3) {
                                                        }
                                                        D(iL, iK3);
                                                    }
                                                    D(iL, iG6);
                                                } else {
                                                    if ((u(i91, this.t) & 1) != 0) {
                                                        if (iG6 == iK3) {
                                                        }
                                                        D(iL, iK3);
                                                    }
                                                    D(iL, iG6);
                                                }
                                            }
                                        }
                                    } else if (iL != iL2) {
                                        int iU10 = u(iT8, this.f5581s) + u(i91, this.f5581s);
                                        e eVar8 = new e(0);
                                        e eVar9 = new e(0);
                                        eVar9.m(0);
                                        int i95 = n4Var.f5660a;
                                        int iD3 = i95 == -1 ? -1 : h4Var3.d(i95, 1);
                                        int i96 = 0;
                                        while (iD3 != iK2) {
                                            int i97 = iU10;
                                            int i98 = n4Var.i(iD3);
                                            h4 h4Var4 = h4Var3;
                                            int iT9 = t(i98);
                                            int i99 = iK2;
                                            int iL7 = l(i98);
                                            s3 s3Var24 = s3Var23;
                                            int iL8 = l(iT9);
                                            a aVar4 = aVar3;
                                            if (iL7 != iL8) {
                                                int iU11 = u(iT9, this.f5581s) + u(i98, this.f5581s) + i96;
                                                if (eVar8.f5460c == 0 || eVar8.n() != iL8) {
                                                    z7 = false;
                                                } else {
                                                    eVar9.q();
                                                    eVar8.q();
                                                    z7 = true;
                                                }
                                                if (f(iL8) == -1) {
                                                    throw r.a();
                                                }
                                                if (!z7 || f(iL8) != iL7) {
                                                    eVar9.m(iU11);
                                                    eVar8.m(iL7);
                                                }
                                                i96 = iU11;
                                            }
                                            iD3 = n4Var.k(iD3);
                                            iU10 = i97;
                                            h4Var3 = h4Var4;
                                            iK2 = i99;
                                            s3Var23 = s3Var24;
                                            aVar3 = aVar4;
                                        }
                                        int i100 = i96 + iU10;
                                        if (eVar8.f5460c != 0 && eVar8.n() == iL2) {
                                            eVar9.q();
                                            eVar8.q();
                                        }
                                        int iN9 = eVar9.n();
                                        if (i100 == 0 ? iN9 != 0 : iN9 == 0) {
                                            D(iL, k(this.f5565a.f5609b));
                                        }
                                    }
                                    h4Var2 = h4Var3;
                                } else {
                                    if (e(iL3) <= 0.0d) {
                                        iL3 = f(iL3);
                                    }
                                    C(iL2, iL3);
                                    if (iL2 != iL) {
                                    }
                                    if (iL3 != -1) {
                                    }
                                    if (i5 != 0) {
                                    }
                                    h4Var2 = h4Var3;
                                }
                            }
                            i90--;
                            bVar3 = bVar2;
                            eVar7 = eVar3;
                            iB2 = i11;
                            h4Var3 = h4Var2;
                            s3Var23 = s3Var2;
                            aVar3 = aVar2;
                        }
                        s3Var2 = s3Var23;
                        aVar2 = aVar3;
                        i90--;
                        bVar3 = bVar2;
                        eVar7 = eVar3;
                        iB2 = i11;
                        h4Var3 = h4Var2;
                        s3Var23 = s3Var2;
                        aVar3 = aVar2;
                    }
                    bVar = bVar3;
                    eVar2 = eVar7;
                    h4Var = h4Var3;
                    i7 = iB2;
                    s3Var = s3Var23;
                    aVar = aVar3;
                } else {
                    bVar = bVar3;
                    eVar2 = eVar7;
                    h4Var = h4Var3;
                    i7 = iB2;
                    s3 s3Var25 = s3Var23;
                    aVar = aVar3;
                    if (this.f5566b.d(iW4, 6) == -1) {
                        if (aVar == null) {
                            aVar3 = new a(this);
                            s3Var = s3Var25;
                        } else {
                            s3Var = s3Var25;
                            aVar3 = aVar;
                        }
                        y(iW4, s3Var);
                        s3 s3Var26 = aVar3.f5590c;
                        s3Var26.getClass();
                        s3Var26.f5730a = s3Var.f5730a;
                        s3Var26.f5731c = s3Var.f5731c;
                        int iO2 = n4Var.o(n4Var.f5660a);
                        int i101 = -1;
                        while (true) {
                            i8 = -1;
                            if (iO2 == -1) {
                                iO2 = i101;
                                break;
                            }
                            int iA2 = aVar3.a(n4Var, iO2);
                            if (iA2 == 0) {
                                break;
                            }
                            if (iA2 < 0) {
                                iO2 = n4Var.j(iO2);
                            } else {
                                i101 = iO2;
                                iO2 = n4Var.n(iO2);
                            }
                        }
                        int iL9 = this.f5575l;
                        if (iO2 != -1) {
                            int i102 = n4Var.i(iO2);
                            if (l(i102) == l(t(i102))) {
                                while (true) {
                                    iO2 = n4Var.m(iO2);
                                    if (iO2 == i8) {
                                        i9 = -1;
                                        break;
                                    }
                                    i9 = n4Var.i(iO2);
                                    if (l(i9) != l(t(i9))) {
                                        break;
                                    } else {
                                        i8 = -1;
                                    }
                                }
                                i102 = i9;
                            }
                            if (i102 != -1) {
                                iL9 = l(i102);
                            }
                        }
                        this.f5566b.h(iW4, 6, iL9);
                        iW4 = w(iW4);
                        eVar7 = eVar2;
                        s3Var23 = s3Var;
                        iB2 = i7;
                        h4Var3 = h4Var;
                        i85 = -1;
                        bVar3 = bVar;
                    } else {
                        s3Var = s3Var25;
                    }
                }
                aVar3 = aVar;
                iW4 = w(iW4);
                eVar7 = eVar2;
                s3Var23 = s3Var;
                iB2 = i7;
                h4Var3 = h4Var;
                i85 = -1;
                bVar3 = bVar;
            }
            d(iB2);
        }
    }

    public final void H(int i5, int i6) {
        this.f.h(i5, 6, i6);
    }

    public final void I(int i5, int i6) {
        this.f.h(i5, 5, i6);
    }

    public final void c(int i5) {
        int iN = n(i5);
        int iQ = q(i5);
        int iT = t(i5);
        int iN2 = n(iT);
        int iQ2 = q(iT);
        if (iN != iT) {
            H(iQ2, iN);
            I(iN, iQ2);
        }
        if (iQ != iT) {
            H(iQ, iN2);
            I(iN2, iQ);
        }
        int iO = o(i5);
        if (i(iO) == i5) {
            if (iN2 != i5) {
                E(iO, iN2);
            } else {
                E(iO, -1);
            }
        }
        int iO2 = o(iT);
        if (i(iO2) == iT) {
            if (iN != iT) {
                E(iO2, iN);
            } else {
                E(iO2, -1);
            }
        }
        this.f.b(i5);
        this.f.b(iT);
    }

    public final void d(int i5) {
        this.f5576m.set(i5, null);
    }

    public final int f(int i5) {
        return this.f5570g.d(i5, 3);
    }

    public final int g(int i5) {
        return this.f5570g.d(i5, 2);
    }

    public final int h(int i5) {
        return this.f5565a.E(i5, this.f5578p);
    }

    public final int i(int i5) {
        return this.f5566b.d(i5, 2);
    }

    public final int j(int i5) {
        return this.f5566b.d(i5, 7);
    }

    public final int l(int i5) {
        return this.f.d(i5, 2);
    }

    public final int m(int i5) {
        return g(this.f.d(i5, 2));
    }

    public final int n(int i5) {
        return this.f.d(i5, 6);
    }

    public final int o(int i5) {
        return this.f.d(i5, 1);
    }

    public final int p(int i5) {
        return this.f.d(i5, 3) & this.f5573j;
    }

    public final int q(int i5) {
        return this.f.d(i5, 5);
    }

    public final int r(int i5) {
        return o(t(i5));
    }

    public final void s(int i5, s3 s3Var) {
        y(r(i5), s3Var);
    }

    public final int t(int i5) {
        return this.f.d(i5, 4);
    }

    public final int v(int i5) {
        return this.f.d(i5, 7);
    }

    public final int w(int i5) {
        return this.f5566b.d(i5, 4);
    }

    public final int x(int i5) {
        return this.f5567c.d(i5, 0);
    }

    public static final class a extends n4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k4 f5588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a4 f5589b = new a4();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s3 f5590c = new s3();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final n f5591d = new n();

        public a(k4 k4Var) {
            this.f5588a = k4Var;
        }

        @Override // w0.n4.b
        public final int a(n4 n4Var, int i5) {
            int i6 = n4Var.i(i5);
            k4 k4Var = this.f5588a;
            a4 a4Var = this.f5589b;
            k4Var.z(i6, a4Var);
            v vVar = a4Var.f5403c;
            double d5 = vVar.f5802d;
            double d6 = vVar.f;
            n nVar = this.f5591d;
            nVar.b(d5, d6);
            s3 s3Var = this.f5590c;
            double d7 = s3Var.f5730a;
            if (d7 < nVar.f5644a) {
                return -1;
            }
            if (d7 > nVar.f5645c) {
                return 1;
            }
            double dK = vVar.K(s3Var.f5731c, d7);
            double d8 = s3Var.f5730a;
            if (d8 < dK) {
                return -1;
            }
            if (d8 > dK) {
                return 1;
            }
            return 0;
        }
    }

    public final void A() {
        m mVar = this.f5565a;
        if (mVar == null) {
            return;
        }
        int i5 = this.o;
        if (i5 != -1) {
            mVar.f5623r.set(i5, null);
            this.o = -1;
        }
        int i6 = this.f5578p;
        if (i6 != -1) {
            this.f5565a.R(i6);
            this.f5578p = -1;
        }
        int i7 = this.f5579q;
        if (i7 != -1) {
            this.f5565a.R(i7);
            this.f5579q = -1;
        }
        int i8 = this.f5580r;
        if (i8 != -1) {
            d(i8);
            this.f5580r = -1;
        }
        int i9 = this.f5581s;
        if (i9 != -1) {
            d(i9);
            this.f5581s = -1;
        }
        int i10 = this.t;
        if (i10 != -1) {
            d(i10);
            this.t = -1;
        }
        this.f5565a = null;
        this.f5566b.a(true);
        this.f5567c.a(true);
        this.f5568d = -1;
        this.f5569e = -1;
        h4 h4Var = this.f;
        if (h4Var != null) {
            h4Var.a(true);
        }
        ArrayList<e> arrayList = this.f5576m;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<e> arrayList2 = this.f5577n;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        h4 h4Var2 = this.f5570g;
        if (h4Var2 != null) {
            h4Var2.a(true);
        }
        this.f5575l = -1;
        this.f5571h = null;
    }

    public final void C(int i5, int i6) {
        this.f5570g.h(i5, 3, i6);
        this.f5570g.h(i5, 5, this.f5570g.d(i6, 4));
        this.f5570g.h(i6, 4, i5);
    }

    public final void F(int i5, int i6) {
        int iC = this.f5566b.c(i5);
        e eVar = this.f5577n.get(i6);
        if (eVar.f5460c <= iC) {
            eVar.h(this.f5566b.f5506e, -1.0d);
        }
        eVar.f5459a[iC] = 1;
    }

    public final void J(int i5, int i6, int i7) {
        int iC = this.f.c(i5);
        e eVar = this.f5576m.get(i6);
        if (eVar.f5460c <= iC) {
            eVar.h(this.f.f5506e, -1.0d);
        }
        eVar.f5459a[iC] = i7;
    }

    public final int a() {
        if (this.f5577n == null) {
            this.f5577n = new ArrayList<>(3);
        }
        e eVar = new e(this.f5566b.f, -1);
        int size = this.f5577n.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f5577n.get(i5) == null) {
                this.f5577n.set(i5, eVar);
                return i5;
            }
        }
        this.f5577n.add(eVar);
        return this.f5577n.size() - 1;
    }

    public final int b() {
        if (this.f5576m == null) {
            this.f5576m = new ArrayList<>(3);
        }
        e eVar = new e(this.f.f, -1);
        int size = this.f5576m.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f5576m.get(i5) == null) {
                this.f5576m.set(i5, eVar);
                return i5;
            }
        }
        this.f5576m.add(eVar);
        return this.f5576m.size() - 1;
    }

    public final double e(int i5) {
        int i6;
        double d5;
        int i7 = i5;
        int iC = this.f5570g.c(i7);
        double d6 = this.f5571h.f5404a[iC];
        if (!Double.isNaN(d6)) {
            return d6;
        }
        int iD = this.f5570g.d(i7, 1);
        s3 s3Var = new s3();
        s3 s3Var2 = new s3();
        s3 s3Var3 = new s3();
        y(o(iD), s3Var);
        s3Var2.f5730a = s3Var.f5730a;
        s3Var2.f5731c = s3Var.f5731c;
        double d7 = 0.0d;
        int iN = iD;
        double d8 = 0.0d;
        while (true) {
            s(iN, s3Var3);
            double dSqrt = d7 + Math.sqrt(s3.i(s3Var2, s3Var3));
            if (l(t(iN)) != i7) {
                double d9 = s3Var3.f5730a;
                double d10 = s3Var.f5730a;
                d5 = dSqrt;
                double d11 = (d9 - d10) - (s3Var2.f5730a - d10);
                double d12 = s3Var3.f5731c;
                double d13 = s3Var.f5731c;
                i6 = iC;
                d8 = (((s3Var2.f5731c - d13) + (d12 - d13)) * d11 * 0.5d) + d8;
            } else {
                i6 = iC;
                d5 = dSqrt;
            }
            s3Var2.f5730a = s3Var3.f5730a;
            s3Var2.f5731c = s3Var3.f5731c;
            iN = n(iN);
            if (iN == iD) {
                int iC2 = this.f5570g.c(i5);
                double[] dArr = this.f5571h.f5404a;
                dArr[iC2] = d8;
                this.f5572i.f5404a[iC2] = d5;
                return dArr[i6];
            }
            i7 = i5;
            d7 = d5;
            iC = i6;
        }
    }

    public final int k(int i5) {
        m mVar = this.f5565a;
        int i6 = this.o;
        int iD = mVar.f5622q.d(i5, 7);
        e eVar = mVar.f5623r.get(i6);
        if (iD < eVar.f5460c) {
            return eVar.f5459a[iD];
        }
        return -1;
    }

    public final int u(int i5, int i6) {
        int iC = this.f.c(i5);
        e eVar = this.f5576m.get(i6);
        if (eVar.f5460c <= iC) {
            return -1;
        }
        return eVar.f5459a[iC];
    }

    public final void y(int i5, s3 s3Var) {
        this.f5565a.f5613g.l(this.f5566b.d(i5, 5) * 2, s3Var);
    }

    public final void z(int i5, a4 a4Var) {
        if (a4Var.f5402a == null) {
            a4Var.f5402a = new v();
        }
        v vVar = a4Var.f5402a;
        a4Var.f5403c = vVar;
        s3 s3Var = new s3();
        y(o(i5), s3Var);
        vVar.D(0, s3Var);
        s(i5, s3Var);
        vVar.D(1, s3Var);
    }

    public final void K(int i5, boolean z5) {
        int i6;
        if (v(i5) != -1) {
            if (z5) {
                i6 = -1;
            } else {
                i6 = i5;
            }
            int iV = v(i5);
            while (iV != -1) {
                this.f5565a.n0(x(iV), this.f5579q, i6);
                iV = this.f5567c.d(iV, 1);
            }
        }
    }
}
