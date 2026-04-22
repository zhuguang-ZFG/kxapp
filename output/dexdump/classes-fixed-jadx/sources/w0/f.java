package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f5484a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5485c;

    public f() {
        throw null;
    }

    public f(int i5, long j5) {
        this.f5484a = null;
        this.f5484a = new long[i5 >= 2 ? i5 : 2];
        this.f5485c = i5;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f5484a[i6] = j5;
        }
    }

    @Override // w0.a
    public final boolean c(a aVar, int i5) {
        if (aVar == null || !(aVar instanceof f)) {
            return false;
        }
        f fVar = (f) aVar;
        int i6 = this.f5485c;
        int i7 = fVar.f5485c;
        if (i5 > i6 || (i5 > i7 && i6 != i7)) {
            return false;
        }
        if (i5 > i6) {
            i5 = i6;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            if (this.f5484a[i8] != fVar.f5484a[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.a
    public final int d() {
        return 3;
    }

    @Override // w0.a
    public final void e(double d5, int i5, int i6, int i7) {
        long[] jArr = this.f5484a;
        System.arraycopy(jArr, i5, jArr, i5 + i6, i7 - i5);
        long j5 = (long) d5;
        for (int i8 = 0; i8 < i6; i8++) {
            this.f5484a[i5 + i8] = j5;
        }
    }

    @Override // w0.a
    public final void f(int i5, a aVar, int i6, int i7, int i8, int i9) {
        long[] jArr = this.f5484a;
        System.arraycopy(jArr, i5, jArr, i5 + i7, i9 - i5);
        long[] jArr2 = this.f5484a;
        long[] jArr3 = ((f) aVar).f5484a;
        if (jArr2 == jArr3 && i5 < i6) {
            i6 += i7;
        }
        System.arraycopy(jArr3, i6, jArr2, i5, i7);
    }

    @Override // w0.a
    public final double g(int i5) {
        return this.f5484a[i5];
    }

    @Override // w0.a
    public final void h(int i5, double d5) {
        if (i5 <= this.f5485c) {
            int i6 = (i5 * 5) / 4;
            long[] jArr = this.f5484a;
            if (i6 < jArr.length) {
                long[] jArr2 = new long[i5];
                System.arraycopy(jArr, 0, jArr2, 0, i5);
                this.f5484a = jArr2;
            }
        } else {
            if (i5 > this.f5484a.length) {
                long[] jArr3 = new long[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
                System.arraycopy(this.f5484a, 0, jArr3, 0, this.f5485c);
                this.f5484a = jArr3;
            }
            for (int i7 = this.f5485c; i7 < i5; i7++) {
                this.f5484a[i7] = (long) d5;
            }
        }
        this.f5485c = i5;
    }

    @Override // w0.a
    public final a i(int i5) {
        int i6 = this.f5485c;
        if (i5 >= i6) {
            i5 = i6;
        }
        long[] jArr = new long[i5];
        System.arraycopy(this.f5484a, 0, jArr, 0, i5);
        this.f5484a = jArr;
        this.f5485c = i5;
        return this;
    }

    @Override // w0.a
    public final int j() {
        return this.f5485c;
    }

    @Override // w0.a
    public final void k(int i5, double d5) {
        this.f5484a[i5] = (long) d5;
    }

    @Override // w0.a
    public final int a(int i5, int i6) {
        int i7 = this.f5485c;
        for (int i8 = 0; i8 < i7 && i8 < i6; i8++) {
            i5 = c.a.M(i5, this.f5484a[i8]);
        }
        return i5;
    }
}
