package w0;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class x3 implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5767i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h4 f5763d = new h4(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h4 f5764e = new h4(4);
    public final transient ArrayList<a> f = new ArrayList<>(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f5765g = new e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f5761a = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f5762c = new o();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f5769b;

        public a(int i5, o oVar) {
            this.f5768a = i5;
            o oVar2 = new o();
            this.f5769b = oVar2;
            oVar2.m(oVar);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public s3 f5771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s3 f5772c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f5774e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5775g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final x3 f5776h;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final o f5773d = new o();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final e f5777i = new e(0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final ArrayList<o> f5778j = new ArrayList<>(0);

        public b(x3 x3Var, v vVar, double d5) {
            this.f5776h = x3Var;
            b(vVar, d5);
        }

        public final int a() {
            s3 s3Var;
            s3 s3Var2;
            o oVar;
            o oVar2;
            x3 x3Var;
            int i5;
            o oVar3;
            o oVar4;
            boolean z5;
            x3 x3Var2;
            e eVar = this.f5777i;
            int i6 = -1;
            if (eVar.f5460c == 0) {
                return -1;
            }
            this.f = this.f5775g;
            o[] oVarArr = null;
            if (this.f5770a) {
                s3Var = new s3();
                s3Var2 = new s3();
                oVar = new o();
            } else {
                s3Var = null;
                s3Var2 = null;
                oVar = null;
            }
            int i7 = 0;
            boolean z6 = false;
            while (true) {
                x3 x3Var3 = this.f5776h;
                if (z6) {
                    this.f5775g = x3Var3.f5764e.d(this.f, 2);
                    return this.f;
                }
                while (true) {
                    int i8 = this.f;
                    oVar2 = this.f5773d;
                    if (i8 == i6) {
                        x3Var = x3Var3;
                        break;
                    }
                    o oVar5 = x3Var3.f.get(x3Var3.f5764e.d(i8, i7)).f5769b;
                    if (!oVar5.h(oVar2)) {
                        z5 = z6;
                        x3Var2 = x3Var3;
                    } else {
                        if (!this.f5770a) {
                            x3Var = x3Var3;
                            break;
                        }
                        s3 s3Var3 = this.f5771b;
                        s3Var.getClass();
                        x3Var = x3Var3;
                        s3Var.f5730a = s3Var3.f5730a;
                        s3Var.f5731c = s3Var3.f5731c;
                        s3 s3Var4 = this.f5772c;
                        s3Var2.getClass();
                        z5 = z6;
                        s3Var2.f5730a = s3Var4.f5730a;
                        s3Var2.f5731c = s3Var4.f5731c;
                        oVar.m(oVar5);
                        double d5 = this.f5774e;
                        oVar.e(d5, d5);
                        if (oVar.b(s3Var, s3Var2) > 0) {
                            break;
                        }
                        x3Var2 = x3Var;
                    }
                    this.f = x3Var2.f5764e.d(this.f, 2);
                    x3Var3 = x3Var2;
                    z6 = z5;
                    i6 = -1;
                    i7 = 0;
                }
                z6 = true;
                if (this.f == i6) {
                    int iN = eVar.n();
                    ArrayList<o> arrayList = this.f5778j;
                    o oVar6 = arrayList.get(arrayList.size() - 1);
                    if (oVarArr == null) {
                        oVarArr = new o[]{new o(), new o(), new o(), new o()};
                    }
                    x3.i(oVar6, oVarArr);
                    eVar.q();
                    arrayList.remove(arrayList.size() - 1);
                    int i9 = 0;
                    for (int i10 = 4; i9 < i10; i10 = 4) {
                        x3 x3Var4 = x3Var;
                        int iB = x3Var4.b(iN, i9);
                        if (iB != i6 && x3Var4.d(iB) > 0 && oVarArr[i9].h(oVar2)) {
                            if (this.f5770a) {
                                s3 s3Var5 = this.f5771b;
                                s3Var.getClass();
                                i5 = iB;
                                s3Var.f5730a = s3Var5.f5730a;
                                s3Var.f5731c = s3Var5.f5731c;
                                s3 s3Var6 = this.f5772c;
                                s3Var2.getClass();
                                s3Var2.f5730a = s3Var6.f5730a;
                                s3Var2.f5731c = s3Var6.f5731c;
                                oVar.m(oVarArr[i9]);
                                double d6 = this.f5774e;
                                oVar.e(d6, d6);
                                if (oVar.b(s3Var, s3Var2) > 0) {
                                    oVar3 = new o();
                                    oVar4 = oVarArr[i9];
                                }
                            } else {
                                i5 = iB;
                                oVar3 = new o();
                                oVar4 = oVarArr[i9];
                            }
                            oVar3.m(oVar4);
                            eVar.m(i5);
                            arrayList.add(oVar3);
                        }
                        i9++;
                        x3Var = x3Var4;
                        i6 = -1;
                    }
                    int i11 = eVar.f5460c;
                    if (i11 == 0) {
                        return i6;
                    }
                    this.f = x3Var.c(eVar.f5459a[i11 - 1]);
                }
                i7 = 0;
            }
        }

        public final void b(v vVar, double d5) {
            e eVar = this.f5777i;
            eVar.s(0);
            ArrayList<o> arrayList = this.f5778j;
            arrayList.clear();
            this.f = -1;
            o oVar = this.f5773d;
            vVar.r(oVar);
            oVar.e(d5, d5);
            x3 x3Var = this.f5776h;
            if (x3Var.f5766h != -1) {
                o oVar2 = x3Var.f5761a;
                if (oVar.h(oVar2)) {
                    boolean z5 = (androidx.activity.b.e(3) & 256) != 0;
                    this.f5770a = z5;
                    if (z5) {
                        this.f5771b = vVar.I();
                        this.f5772c = vVar.H();
                        this.f5774e = d5;
                    } else {
                        this.f5774e = Double.NaN;
                    }
                    eVar.m(x3Var.f5766h);
                    arrayList.add(oVar2);
                    this.f5775g = x3Var.c(x3Var.f5766h);
                    return;
                }
            }
            this.f5775g = -1;
        }
    }

    public x3(o oVar) {
        h(oVar);
    }

    public static void i(o oVar, o[] oVarArr) {
        double d5 = oVar.f5666a;
        double d6 = oVar.f5668d;
        double d7 = (d5 + d6) * 0.5d;
        double d8 = oVar.f5667c;
        double d9 = oVar.f5669e;
        double d10 = (d8 + d9) * 0.5d;
        oVarArr[0].l(d7, d10, d6, d9);
        oVarArr[1].l(oVar.f5666a, d10, d7, oVar.f5669e);
        oVarArr[2].l(oVar.f5666a, oVar.f5667c, d7, d10);
        oVarArr[3].l(d7, oVar.f5667c, oVar.f5668d, d10);
    }

    public final int b(int i5, int i6) {
        return this.f5763d.d(i5, i6);
    }

    public final int c(int i5) {
        return this.f5763d.d(i5, 4);
    }

    public final int d(int i5) {
        return this.f5763d.d(i5, 8);
    }

    public final boolean e(int i5) {
        return (b(i5, 0) == -1 && b(i5, 1) == -1 && b(i5, 2) == -1 && b(i5, 3) == -1) ? false : true;
    }

    public final int f(int i5, o oVar, int i6, o oVar2, int i7, boolean z5, int i8) {
        boolean z6;
        if (!oVar2.c(oVar)) {
            if (i6 == 0) {
                return -1;
            }
            return f(i5, oVar, 0, this.f5761a, this.f5766h, z5, i8);
        }
        h4 h4Var = this.f5763d;
        if (!z5) {
            for (int iD = i7; iD != -1; iD = h4Var.d(iD, 9)) {
                j(iD, d(iD) + 1);
            }
        }
        o oVar3 = new o();
        oVar3.m(oVar2);
        o[] oVarArr = {new o(), new o(), new o(), new o()};
        int i9 = i6;
        int iA = i7;
        while (i9 < this.f5767i) {
            if (!(h4Var.d(iA, 7) >= 5 || e(iA))) {
                break;
            }
            i(oVar3, oVarArr);
            int i10 = 0;
            while (true) {
                if (i10 >= 4) {
                    z6 = false;
                    break;
                }
                if (oVarArr[i10].c(oVar)) {
                    int iB = b(iA, i10);
                    iA = iB == -1 ? a(iA, i10) : iB;
                    j(iA, d(iA) + 1);
                    oVar3.m(oVarArr[i10]);
                    z6 = true;
                } else {
                    i10++;
                }
            }
            if (!z6) {
                break;
            }
            i9++;
        }
        return g(i5, oVar, i9, oVar3, iA, z5, i7, i8, -1);
    }

    public final int g(int i5, o oVar, int i6, o oVar2, int i7, boolean z5, int i8, int i9, int i10) {
        int size;
        int iF = i9;
        c(i7);
        h4 h4Var = this.f5763d;
        int iD = h4Var.d(i7, 5);
        ArrayList<a> arrayList = this.f;
        int i11 = 2;
        h4 h4Var2 = this.f5764e;
        if (z5) {
            if (i7 == i8) {
                return iF;
            }
            int iD2 = h4Var2.d(iF, 3);
            int iC = c(iD2);
            int iD3 = h4Var.d(iD2, 5);
            int iD4 = h4Var2.d(iF, 1);
            int iD5 = h4Var2.d(iF, 2);
            if (iC == iF) {
                if (iD5 != -1) {
                    h4Var2.h(iD5, 1, -1);
                } else {
                    h4Var.h(iD2, 5, -1);
                }
                h4Var.h(iD2, 4, iD5);
            } else if (iD3 == iF) {
                h4Var2.h(iD4, 2, -1);
                h4Var.h(iD2, 5, iD4);
            } else {
                h4Var2.h(iD5, 1, iD4);
                h4Var2.h(iD4, 2, iD5);
            }
            h4Var2.h(iF, 1, -1);
            h4Var2.h(iF, 2, -1);
            h4Var.h(iD2, 7, h4Var.d(iD2, 7) - 1);
        } else if (i10 == -1) {
            iF = h4Var2.f();
            e eVar = this.f5765g;
            int i12 = eVar.f5460c;
            if (i12 > 0) {
                size = eVar.f5459a[i12 - 1];
                eVar.q();
            } else {
                size = arrayList.size();
                arrayList.add(null);
            }
            h4Var2.h(iF, 0, size);
            arrayList.set(h4Var2.d(iF, 0), new a(i5, oVar));
        } else {
            iF = h4Var2.f();
            h4Var2.h(iF, 0, h4Var2.d(i10, 0));
        }
        int i13 = iF;
        h4Var2.h(i13, 3, i7);
        if (iD != -1) {
            h4Var2.h(i13, 1, iD);
            h4Var2.h(iD, 2, i13);
        } else {
            h4Var.h(i7, 4, i13);
        }
        h4Var.h(i7, 5, i13);
        h4Var.h(i7, 7, h4Var.d(i7, 7) + 1);
        if (h4Var.d(i7, 7) == 5 && !e(i7)) {
            o oVar3 = new o();
            int iC2 = c(i7);
            while (true) {
                int iD6 = h4Var2.d(iC2, 0);
                int i14 = arrayList.get(iD6).f5768a;
                oVar3.m(arrayList.get(iD6).f5769b);
                int iD7 = h4Var2.d(iC2, i11);
                f(i14, oVar3, i6, oVar2, i7, true, iC2);
                if (iD7 == -1) {
                    break;
                }
                iC2 = iD7;
                i11 = 2;
            }
        }
        return i13;
    }

    public final void h(o oVar) {
        this.f5767i = 8;
        this.f5761a.m(oVar);
        this.f5766h = this.f5763d.f();
        this.f5762c.n();
        this.f5766h = -1;
    }

    public final void j(int i5, int i6) {
        this.f5763d.h(i5, 8, i6);
    }

    public final int a(int i5, int i6) {
        h4 h4Var = this.f5763d;
        int iF = h4Var.f();
        h4Var.h(i5, i6, iF);
        j(iF, 0);
        h4Var.h(iF, 7, 0);
        h4Var.h(iF, 9, i5);
        h4Var.h(iF, 6, (((h4Var.d(i5, 6) >> 2) + 1) << 2) | i6);
        return iF;
    }
}
