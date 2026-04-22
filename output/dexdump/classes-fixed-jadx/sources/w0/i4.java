package w0;

import java.util.ArrayList;
import w0.n4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class i4 extends n4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f5518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f5519e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f5524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f5525l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f5526m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double f5527n;
    public double o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f5528p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final double f5529q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final double f5530r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f5531s;
    public final ArrayList<a> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList<a> f5532u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList<a> f5533v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(m mVar, double d5, boolean z5) {
        super(0);
        this.f5516b = mVar;
        this.o = Double.NaN;
        this.f5528p = 0.0d;
        this.f5527n = 0.0d;
        this.f5526m = Double.NaN;
        this.f5529q = d5;
        this.f5530r = d5 * 10.0d;
        this.f5525l = Double.NaN;
        this.f5524k = Double.NaN;
        this.f5517c = false;
        this.f = -1;
        this.f5520g = -1;
        this.f5521h = -1;
        this.f5522i = -1;
        this.f5523j = -1;
        this.f5531s = z5;
        this.f5518d = new a();
        this.f5519e = new a();
        int iMin = Math.min(7, Math.min((mVar.f5608a * 3) / 2, 67));
        this.f5533v = new ArrayList<>();
        this.f5532u = new ArrayList<>();
        this.t = new ArrayList<>();
        for (int i5 = 0; i5 < iMin; i5++) {
            this.t.add(null);
        }
    }

    @Override // w0.n4.a
    public int a(n4 n4Var, int i5, int i6) {
        if (this.f5517c) {
            return -1;
        }
        int i7 = n4Var.i(i6);
        this.f5523j = i6;
        return h(i5, i5, i7, i7);
    }

    @Override // w0.n4.a
    public final void b(int i5) {
        m(i5);
    }

    @Override // w0.n4.a
    public final void c(int i5) {
        m(i5);
    }

    @Override // w0.n4.a
    public final void d(int i5) {
        m(i5);
    }

    public final void i() {
        this.f5517c = true;
        new c0(6, this.f5521h, this.f5522i);
    }

    public final void j() {
        this.f5517c = true;
        if (this.f5531s) {
            new c0(5, this.f5521h, this.f5522i);
            return;
        }
        this.f = -1;
        this.f5520g = -1;
        this.f5521h = -1;
        this.f5522i = -1;
    }

    public final a l(int i5) {
        a aVar;
        ArrayList<a> arrayList = this.t;
        int size = (Integer.MAX_VALUE & i5) % arrayList.size();
        if (arrayList.get(size) != null) {
            return null;
        }
        ArrayList<a> arrayList2 = this.f5532u;
        if (arrayList2.isEmpty()) {
            ArrayList<a> arrayList3 = this.f5533v;
            arrayList3.add(new a());
            aVar = arrayList3.get(arrayList3.size() - 1);
        } else {
            a aVar2 = arrayList2.get(arrayList2.size() - 1);
            arrayList2.remove(arrayList2.size() - 1);
            aVar = aVar2;
        }
        aVar.f5534a = i5;
        arrayList.set(size, aVar);
        return aVar;
    }

    public final void m(int i5) {
        ArrayList<a> arrayList = this.t;
        int size = (Integer.MAX_VALUE & i5) % arrayList.size();
        a aVar = arrayList.get(size);
        if (aVar == null || aVar.f5534a != i5) {
            return;
        }
        this.f5532u.add(aVar);
        arrayList.set(size, null);
    }

    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public z3 f5536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final n f5537d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5534a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f5535b = new v();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f5538e = 5.5555555E7d;
        public boolean f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f5539g = false;

        public a() {
            n nVar = new n();
            this.f5537d = nVar;
            nVar.f5644a = 0.0d;
            nVar.f5645c = 0.0d;
        }
    }

    public final int e(v vVar, v vVar2) {
        double d5 = vVar.f5803e;
        double d6 = vVar2.f5803e;
        double d7 = this.f5530r;
        double d8 = this.f5529q;
        if (d5 == d6) {
            double d9 = vVar.f5802d;
            double d10 = vVar2.f5802d;
            if (d9 == d10) {
                double d11 = vVar.f;
                double d12 = vVar2.f;
                if (d11 > d12) {
                    if (d12 > d10 && vVar2.f5804g - d6 < d8 * 2.0d && vVar.z(d8, vVar2.H(), true)) {
                        j();
                        return -1;
                    }
                    return 1;
                }
                if ((d11 - d9) * ((vVar2.f5804g - d6) / (d12 - d10)) < d7 && vVar2.z(d8, vVar.H(), true)) {
                    j();
                    return -1;
                }
                return 1;
            }
        }
        double d13 = vVar.f5804g;
        double d14 = vVar2.f5804g;
        if (d13 == d14) {
            double d15 = vVar.f;
            double d16 = vVar2.f;
            if (d15 == d16) {
                double d17 = vVar.f5802d;
                double d18 = vVar2.f5802d;
                if (d17 >= d18) {
                    if ((d17 - d15) * ((d14 - d6) / (d16 - d18)) >= d7 || !vVar2.z(d8, vVar.I(), true)) {
                        return -1;
                    }
                } else if (d16 <= d18 || d14 - d6 >= 2.0d * d8 || !vVar.z(d8, vVar2.H(), true)) {
                    return -1;
                }
                j();
                return -1;
            }
        }
        s3 s3Var = new s3();
        s3Var.j(vVar2.H(), vVar2.I());
        double d19 = s3Var.f5730a;
        s3Var.f5730a = s3Var.f5731c;
        s3Var.f5731c = -d19;
        double dG = s3Var.g();
        if (dG == 0.0d) {
            s3Var.f5730a = 1.0d;
            s3Var.f5731c = 0.0d;
        }
        s3Var.f5730a /= dG;
        s3Var.f5731c /= dG;
        s3 s3Var2 = new s3();
        s3Var2.j(vVar.I(), vVar2.I());
        s3 s3Var3 = new s3();
        s3Var3.j(vVar.H(), vVar2.I());
        double dE = s3Var2.e(s3Var);
        double dE2 = s3Var3.e(s3Var);
        double dAbs = Math.abs(dE);
        double dAbs2 = Math.abs(dE2);
        if (dAbs >= dAbs2 ? !(dAbs2 >= d7 || !vVar2.z(d8, vVar.H(), true)) : !(dAbs >= d7 || !vVar2.z(d8, vVar.I(), true))) {
            j();
        } else if (dE >= 0.0d || dE2 >= 0.0d) {
            if (dE > 0.0d && dE2 > 0.0d) {
                return 1;
            }
            j();
        }
        return -1;
    }

    public final int f(a aVar, a aVar2) {
        int i5;
        if (aVar.f5535b.f5803e < aVar2.f5535b.f5803e) {
            i5 = -1;
            aVar2 = aVar;
            aVar = aVar2;
        } else {
            i5 = 1;
        }
        v vVar = aVar.f5535b;
        double d5 = vVar.f5802d;
        v vVar2 = aVar2.f5535b;
        double d6 = d5 - vVar2.f5802d;
        double d7 = (vVar.f5803e - vVar2.f5803e) * aVar2.f5538e;
        double d8 = this.f5530r;
        if (d6 < d7 - d8) {
            return -i5;
        }
        if (d6 > d8 + d7) {
            return i5;
        }
        if (!vVar2.z(this.f5529q, vVar.I(), true)) {
            return d6 < d7 ? -i5 : i5;
        }
        j();
        return -1;
    }

    public final int g(a aVar, a aVar2) {
        int i5;
        if (aVar2.f5535b.f5804g < aVar.f5535b.f5804g) {
            i5 = -1;
            aVar2 = aVar;
            aVar = aVar2;
        } else {
            i5 = 1;
        }
        v vVar = aVar.f5535b;
        double d5 = vVar.f;
        v vVar2 = aVar2.f5535b;
        double d6 = d5 - vVar2.f5802d;
        double d7 = (vVar.f5804g - vVar2.f5803e) * aVar2.f5538e;
        double d8 = this.f5530r;
        if (d6 < d7 - d8) {
            return -i5;
        }
        if (d6 > d8 + d7) {
            return i5;
        }
        if (!vVar2.z(this.f5529q, vVar.H(), true)) {
            return d6 < d7 ? -i5 : i5;
        }
        j();
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(int i5, int i6, int i7, int i8) {
        double dK;
        double d5;
        ArrayList<a> arrayList = this.t;
        a aVarL = arrayList.get((i5 & Integer.MAX_VALUE) % arrayList.size());
        a aVar = null;
        if (aVarL == null || aVarL.f5534a != i5) {
            aVarL = null;
        }
        if (aVarL == null) {
            int i9 = this.f5521h;
            a aVar2 = this.f5518d;
            if (i9 == i6) {
                aVarL = aVar2;
            } else {
                this.f5521h = i6;
                aVarL = l(i5);
                if (aVarL == null) {
                    aVar2.f5534a = i5;
                    aVarL = aVar2;
                }
                k(aVarL, i6);
            }
        } else {
            this.f5521h = i6;
        }
        a aVar3 = arrayList.get((i7 & Integer.MAX_VALUE) % arrayList.size());
        if (aVar3 != null && aVar3.f5534a == i7) {
            aVar = aVar3;
        }
        if (aVar == null) {
            int i10 = this.f5522i;
            aVar = this.f5519e;
            if (i10 != i8) {
                this.f5522i = i8;
                a aVarL2 = l(i7);
                if (aVarL2 == null) {
                    aVar.f5534a = i7;
                } else {
                    aVar = aVarL2;
                }
                k(aVar, i8);
            }
        } else {
            this.f5522i = i8;
        }
        if (!aVarL.f5539g && !aVar.f5539g) {
            n nVar = aVarL.f5537d;
            double d6 = nVar.f5645c;
            n nVar2 = aVar.f5537d;
            if (d6 < nVar2.f5644a) {
                return -1;
            }
            if (nVar2.f5645c < nVar.f5644a) {
                return 1;
            }
            boolean z5 = (aVarL.f ? 1 : 0) | (aVar.f ? (char) 2 : (char) 0);
            boolean z6 = this.f5531s;
            v vVar = aVarL.f5535b;
            v vVar2 = aVar.f5535b;
            if (z5 != 0) {
                if (z5 == 1) {
                    return e(vVar, vVar2);
                }
                if (z5 == 2) {
                    return e(vVar2, vVar) * (-1);
                }
                if (vVar.f5804g != vVar2.f5804g || vVar.f != vVar2.f || vVar.f5803e != vVar2.f5803e || vVar.f5802d != vVar2.f5802d) {
                    j();
                    return -1;
                }
                if (!z6) {
                    return 0;
                }
                i();
                return -1;
            }
            if (vVar.f5803e == vVar2.f5803e && vVar.f5802d == vVar2.f5802d) {
                if (vVar.f5804g != vVar2.f5804g || vVar.f != vVar2.f) {
                    return g(aVarL, aVar);
                }
                if (!z6) {
                    return 0;
                }
                i();
                return -1;
            }
            if (vVar.f5804g == vVar2.f5804g && vVar.f == vVar2.f) {
                return f(aVarL, aVar);
            }
            int iF = f(aVarL, aVar);
            int iG = g(aVarL, aVar);
            if (iF < 0 && iG < 0) {
                return -1;
            }
            if (iF > 0 && iG > 0) {
                return 1;
            }
            j();
            return -1;
        }
        if (this.f5517c) {
            return -1;
        }
        boolean z7 = this.f5526m == this.o && this.f5527n == this.f5528p;
        double dK2 = Double.NaN;
        if (z7 && i6 == this.f) {
            dK = this.f5524k;
        } else {
            this.f = -1;
            dK = Double.NaN;
        }
        if (z7 && i8 == this.f5520g) {
            dK2 = this.f5525l;
        } else {
            this.f5520g = -1;
        }
        n nVarO = aVarL.f5536c.O(0, 0);
        n nVarO2 = aVar.f5536c.O(0, 0);
        if (nVarO.f5645c >= nVarO2.f5644a) {
            if (nVarO2.f5645c >= nVarO.f5644a) {
                this.f5526m = this.o;
                this.f5527n = this.f5528p;
                if (Double.isNaN(dK)) {
                    this.f = i6;
                    dK = aVarL.f5536c.K(this.o, this.f5528p);
                    this.f5524k = dK;
                }
                if (Double.isNaN(dK2)) {
                    this.f5520g = i8;
                    dK2 = aVar.f5536c.K(this.o, this.f5528p);
                    this.f5525l = dK2;
                }
                double dAbs = Math.abs(dK - dK2);
                double d7 = this.f5529q;
                if (dAbs <= d7) {
                    z3 z3Var = aVarL.f5536c;
                    z3 z3Var2 = aVar.f5536c;
                    int iY = z3Var.y(z3Var2, d7);
                    if (iY == 0) {
                        s3 s3VarI = z3Var.I();
                        s3 s3VarH = z3Var.H();
                        s3 s3VarI2 = z3Var2.I();
                        s3 s3VarH2 = z3Var2.H();
                        s3 s3Var = new s3();
                        double d8 = this.f5528p;
                        double d9 = this.o;
                        s3Var.f5730a = d8;
                        s3Var.f5731c = d9;
                        if (!s3VarI.f(s3VarI2) || this.o != s3VarI.f5731c) {
                            if (!s3VarI.f(s3VarH2) || this.o != s3VarI.f5731c) {
                                if (!s3VarI2.f(s3VarH) || this.o != s3VarI2.f5731c) {
                                    if (s3VarH.f(s3VarH2) && this.o == s3VarH.f5731c) {
                                        if (s3VarI.d(s3VarI2) < 0) {
                                        }
                                    }
                                    if (z3Var.K(s3Var.f5731c, s3Var.f5730a) >= z3Var2.K(s3Var.f5731c, s3Var.f5730a)) {
                                    }
                                } else if (s3VarI.d(s3VarH2) >= 0) {
                                    s3Var.f5730a = s3VarH2.f5730a;
                                    d5 = s3VarH2.f5731c;
                                }
                                s3Var.f5730a = s3VarI.f5730a;
                                d5 = s3VarI.f5731c;
                            } else if (s3VarH.d(s3VarI2) < 0) {
                                s3Var.f5730a = s3VarH.f5730a;
                                d5 = s3VarH.f5731c;
                            }
                            s3Var.f5730a = s3VarI2.f5730a;
                            d5 = s3VarI2.f5731c;
                        } else if (s3VarH.d(s3VarH2) < 0) {
                        }
                        s3Var.f5731c = d5;
                        if (z3Var.K(s3Var.f5731c, s3Var.f5730a) >= z3Var2.K(s3Var.f5731c, s3Var.f5730a)) {
                        }
                    } else if (iY == 2) {
                        i();
                    } else {
                        j();
                    }
                } else if (dK >= dK2) {
                    if (dK <= dK2) {
                        return 0;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public final void k(a aVar, int i5) {
        m mVar = this.f5516b;
        z3 z3VarC = mVar.C(i5);
        aVar.f5536c = z3VarC;
        boolean z5 = z3VarC != null;
        aVar.f5539g = z5;
        if (z5) {
            return;
        }
        v vVar = aVar.f5535b;
        mVar.N(i5, vVar);
        aVar.f5536c = vVar;
        double d5 = vVar.f5802d;
        double d6 = vVar.f;
        n nVar = aVar.f5537d;
        nVar.f5644a = d5;
        nVar.f5645c = d6;
        if (d5 > d6) {
            nVar.f5644a = d6;
            nVar.f5645c = d5;
        }
        nVar.f5645c += this.f5529q;
        vVar.Y();
        double d7 = vVar.f5804g;
        double d8 = vVar.f5803e;
        boolean z6 = d7 == d8;
        aVar.f = z6;
        if (z6) {
            return;
        }
        aVar.f5538e = (vVar.f - vVar.f5802d) / (d7 - d8);
    }
}
