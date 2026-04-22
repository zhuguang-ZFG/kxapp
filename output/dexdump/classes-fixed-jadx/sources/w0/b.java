package w0;

import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f5404a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5405c;

    public b(int i5) {
        this.f5404a = null;
        this.f5404a = new double[i5 >= 2 ? i5 : 2];
        this.f5405c = i5;
    }

    public b(int i5, double d5) {
        this.f5404a = null;
        double[] dArr = new double[i5 >= 2 ? i5 : 2];
        this.f5404a = dArr;
        this.f5405c = i5;
        Arrays.fill(dArr, 0, i5, d5);
    }

    public b(b bVar) {
        this.f5404a = null;
        this.f5404a = (double[]) bVar.f5404a.clone();
        this.f5405c = bVar.f5405c;
    }

    public b(b bVar, int i5) {
        this.f5404a = null;
        int i6 = bVar.f5405c;
        this.f5405c = i6;
        if (i6 > i5) {
            this.f5405c = i5;
        }
        int i7 = this.f5405c;
        double[] dArr = new double[i7 >= 2 ? i7 : 2];
        this.f5404a = dArr;
        System.arraycopy(bVar.f5404a, 0, dArr, 0, i7);
    }

    @Override // w0.a
    public final boolean c(a aVar, int i5) {
        if (aVar == null || !(aVar instanceof b)) {
            return false;
        }
        b bVar = (b) aVar;
        int i6 = this.f5405c;
        int i7 = bVar.f5405c;
        if (i5 > i6 || (i5 > i7 && i6 != i7)) {
            return false;
        }
        if (i5 > i6) {
            i5 = i6;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            if (!c.a.R(this.f5404a[i8], bVar.f5404a[i8])) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.a
    public final int d() {
        return 1;
    }

    @Override // w0.a
    public final void e(double d5, int i5, int i6, int i7) {
        double[] dArr = this.f5404a;
        System.arraycopy(dArr, i5, dArr, i5 + i6, i7 - i5);
        for (int i8 = 0; i8 < i6; i8++) {
            this.f5404a[i5 + i8] = d5;
        }
    }

    @Override // w0.a
    public final void f(int i5, a aVar, int i6, int i7, int i8, int i9) {
        int i10 = this.f5405c;
        int i11 = i10 - i9;
        if (i11 < i7) {
            m((i10 + i7) - i11);
        }
        double[] dArr = this.f5404a;
        System.arraycopy(dArr, i5, dArr, i5 + i7, i9 - i5);
        double[] dArr2 = this.f5404a;
        double[] dArr3 = ((b) aVar).f5404a;
        if (dArr2 == dArr3 && i5 < i6) {
            i6 += i7;
        }
        System.arraycopy(dArr3, i6, dArr2, i5, i7);
    }

    @Override // w0.a
    public final double g(int i5) {
        return this.f5404a[i5];
    }

    @Override // w0.a
    public final void h(int i5, double d5) {
        if (i5 <= this.f5405c) {
            int i6 = (i5 * 5) / 4;
            double[] dArr = this.f5404a;
            if (i6 < dArr.length) {
                double[] dArr2 = new double[i5];
                System.arraycopy(dArr, 0, dArr2, 0, i5);
                this.f5404a = dArr2;
            }
        } else {
            if (i5 > this.f5404a.length) {
                double[] dArr3 = new double[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
                System.arraycopy(this.f5404a, 0, dArr3, 0, this.f5405c);
                this.f5404a = dArr3;
            }
            Arrays.fill(this.f5404a, this.f5405c, i5, d5);
        }
        this.f5405c = i5;
    }

    @Override // w0.a
    public final a i(int i5) {
        return new b(this, i5);
    }

    @Override // w0.a
    public final int j() {
        return this.f5405c;
    }

    @Override // w0.a
    public final void k(int i5, double d5) {
        this.f5404a[i5] = d5;
    }

    public final void l(int i5, s3 s3Var) {
        double[] dArr = this.f5404a;
        s3Var.f5730a = dArr[i5];
        s3Var.f5731c = dArr[i5 + 1];
    }

    public final void m(int i5) {
        if (i5 <= this.f5405c) {
            int i6 = (i5 * 5) / 4;
            double[] dArr = this.f5404a;
            if (i6 < dArr.length) {
                double[] dArr2 = new double[i5];
                System.arraycopy(dArr, 0, dArr2, 0, i5);
                this.f5404a = dArr2;
            }
        } else if (i5 > this.f5404a.length) {
            double[] dArr3 = new double[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
            System.arraycopy(this.f5404a, 0, dArr3, 0, this.f5405c);
            this.f5404a = dArr3;
        }
        this.f5405c = i5;
    }

    public final void n() {
        double[] dArr = this.f5404a;
        if (dArr == null || dArr.length < 0) {
            m(0);
        }
        this.f5405c = 0;
    }

    @Override // w0.a
    public final int a(int i5, int i6) {
        int i7 = this.f5405c;
        for (int i8 = 0; i8 < i7 && i8 < i6; i8++) {
            i5 = c.a.M(i5, this.f5404a[i8]);
        }
        return i5;
    }
}
