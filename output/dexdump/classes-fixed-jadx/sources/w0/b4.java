package w0;

import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b4 {
    public final double[] f = new double[15];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double[] f5416g = new double[15];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t3 f5417h = new t3();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5418i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f5411a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<a> f5412b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<a> f5413c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<a> f5414d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<a4> f5415e = new ArrayList<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public z3 f5419a;

        public a(z3 z3Var) {
            this.f5419a = z3Var;
        }
    }

    public final void a() {
        i(this.f5411a);
        i(this.f5412b);
        i(this.f5413c);
        this.f5418i = 0;
    }

    public final int c(int i5) {
        return (i5 == 0 ? this.f5412b : this.f5413c).size();
    }

    public final a f(z3 z3Var) {
        ArrayList<a> arrayList = this.f5414d;
        if (arrayList.isEmpty()) {
            return new a(z3Var);
        }
        a aVar = arrayList.get(arrayList.size() - 1);
        aVar.f5419a = z3Var;
        arrayList.remove(arrayList.size() - 1);
        return aVar;
    }

    public final a4 g() {
        int i5 = this.f5418i;
        ArrayList<a4> arrayList = this.f5415e;
        if (i5 >= arrayList.size()) {
            arrayList.add(new a4());
        }
        a4 a4Var = arrayList.get(this.f5418i);
        this.f5418i++;
        return a4Var;
    }

    public final void h(z3 z3Var) {
        ArrayList<a> arrayList = this.f5411a;
        arrayList.add(f(z3Var));
        arrayList.size();
    }

    public final z3 b(int i5, int i6) {
        return (i5 == 0 ? this.f5412b : this.f5413c).get(i6).f5419a;
    }

    public final void d(double d5, t3 t3Var, boolean z5) {
        t3 t3Var2 = this.f5417h;
        t3Var.h(t3Var2);
        ArrayList<a> arrayList = this.f5411a;
        if (arrayList.size() != 1) {
            throw r.a();
        }
        a aVar = arrayList.get(0);
        if (z5 || aVar.f5419a.z(d5, t3Var.v(), true)) {
            if (androidx.activity.b.e(aVar.f5419a.m()) != 322) {
                throw r.a();
            }
            v vVar = (v) aVar.f5419a;
            double dX = vVar.X(t3Var.v());
            double[] dArr = this.f;
            dArr[0] = dX;
            s3 s3Var = new s3();
            s3 s3Var2 = new s3();
            vVar.G(dX, s3Var2);
            v.a.l(s3Var2, t3Var.v(), 0.5d, s3Var);
            double d6 = 0.0d;
            int i5 = 0;
            int i6 = -1;
            while (i5 <= 1) {
                double d7 = i5 < 1 ? dArr[i5] : 1.0d;
                if (d7 != d6) {
                    a4 a4VarG = g();
                    vVar.V(d6, d7, a4VarG);
                    if (i6 != -1) {
                        a4VarG.f5403c.D(0, s3Var);
                    }
                    if (i5 != 1) {
                        a4VarG.f5403c.D(1, s3Var);
                    }
                    this.f5412b.add(f(a4VarG.f5403c));
                    d6 = d7;
                }
                i6 = i5;
                i5++;
            }
            t3Var2.c();
            double d8 = s3Var.f5730a;
            double d9 = s3Var.f5731c;
            t3Var2.c();
            t3Var2.f5735d = d8;
            t3Var2.f5736e = d9;
        }
    }

    public final boolean e(double d5, boolean z5) {
        double[] dArr;
        double[] dArr2;
        v vVar;
        double[] dArr3;
        v vVar2;
        int i5;
        ArrayList<a> arrayList = this.f5411a;
        if (arrayList.size() != 2) {
            throw r.a();
        }
        double d6 = 0.01d * d5;
        double d7 = d6 * d6;
        int i6 = 0;
        a aVar = arrayList.get(0);
        int i7 = 1;
        a aVar2 = arrayList.get(1);
        if (!z5 && (aVar.f5419a.y(aVar2.f5419a, d5) & 5) == 0) {
            return false;
        }
        if (androidx.activity.b.e(aVar.f5419a.m()) != 322) {
            throw r.a();
        }
        v vVar3 = (v) aVar.f5419a;
        if (androidx.activity.b.e(aVar2.f5419a.m()) != 322) {
            throw r.a();
        }
        v vVar4 = (v) aVar2.f5419a;
        int iQ = v.Q(vVar3, vVar4, this.f, this.f5416g, d5);
        if (iQ == 0) {
            throw r.a();
        }
        int i8 = 9;
        s3[] s3VarArr = new s3[9];
        int i9 = 0;
        boolean z6 = false;
        while (true) {
            dArr = this.f;
            dArr2 = this.f5416g;
            if (i9 >= iQ) {
                break;
            }
            v vVar5 = vVar4;
            v vVar6 = vVar3;
            double d8 = dArr[i9];
            double d9 = dArr2[i9];
            s3 s3Var = new s3();
            s3 s3Var2 = new s3();
            vVar6.G(d8, s3Var2);
            s3 s3Var3 = new s3();
            vVar5.G(d9, s3Var3);
            v.a.l(s3Var2, s3Var3, 0.5d, s3Var);
            if (s3.i(s3Var, s3Var3) + s3.i(s3Var, s3Var2) > d7) {
                z6 = true;
            }
            s3VarArr[i9] = s3Var;
            i9++;
            vVar4 = vVar5;
            i8 = 9;
            i6 = 0;
            i7 = 1;
            vVar3 = vVar6;
        }
        double d10 = 0.0d;
        int i10 = -1;
        int i11 = 0;
        while (true) {
            if (i11 > iQ) {
                break;
            }
            double d11 = i11 < iQ ? dArr[i11] : 1.0d;
            if (d11 != d10) {
                a4 a4VarG = g();
                int i12 = i10;
                vVar = vVar4;
                dArr3 = dArr2;
                double d12 = d10;
                v vVar7 = vVar3;
                int i13 = i11;
                vVar3.V(d12, d11, a4VarG);
                if (i12 != -1) {
                    a4VarG.f5403c.D(i6, s3VarArr[i12]);
                }
                if (i13 != iQ) {
                    a4VarG.f5403c.D(1, s3VarArr[i13]);
                }
                this.f5412b.add(f(a4VarG.f5403c));
                i5 = i13;
                vVar2 = vVar7;
                d10 = d11;
            } else {
                vVar = vVar4;
                dArr3 = dArr2;
                vVar2 = vVar3;
                i5 = i11;
            }
            i11 = i5 + 1;
            i10 = i5;
            vVar3 = vVar2;
            dArr2 = dArr3;
            vVar4 = vVar;
            i8 = 9;
            i7 = 1;
        }
        int[] iArr = new int[i8];
        for (int i14 = 0; i14 < iQ; i14++) {
            iArr[i14] = i14;
        }
        if (iQ > i7) {
            double d13 = dArr2[i6];
            double d14 = dArr2[i7];
            if (d13 > d14) {
                dArr2[i6] = d14;
                dArr2[i7] = d13;
                int i15 = iArr[i6];
                iArr[i6] = iArr[i7];
                iArr[i7] = i15;
            }
        }
        double d15 = 0.0d;
        int i16 = 0;
        int i17 = -1;
        while (i16 <= iQ) {
            double d16 = i16 < iQ ? dArr2[i16] : 1.0d;
            if (d16 != d15) {
                a4 a4VarG2 = g();
                vVar4.V(d15, d16, a4VarG2);
                if (i17 != -1) {
                    a4VarG2.f5403c.D(i6, s3VarArr[iArr[i17]]);
                }
                if (i16 != iQ) {
                    a4VarG2.f5403c.D(i7, s3VarArr[iArr[i16]]);
                }
                this.f5413c.add(f(a4VarG2.f5403c));
                d15 = d16;
            }
            i17 = i16;
            i16++;
        }
        return z6;
    }

    public final void i(ArrayList<a> arrayList) {
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            a aVar = arrayList.get(i5);
            aVar.f5419a = null;
            this.f5414d.add(aVar);
        }
        arrayList.clear();
    }
}
