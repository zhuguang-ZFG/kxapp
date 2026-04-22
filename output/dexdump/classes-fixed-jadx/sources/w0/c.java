package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f5420a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5421c;

    public c(float f, int i5) {
        this.f5420a = null;
        this.f5420a = new float[i5 >= 2 ? i5 : 2];
        this.f5421c = i5;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f5420a[i6] = f;
        }
    }

    @Override // w0.a
    public final boolean c(a aVar, int i5) {
        if (aVar == null || !(aVar instanceof c)) {
            return false;
        }
        c cVar = (c) aVar;
        int i6 = this.f5421c;
        int i7 = cVar.f5421c;
        if (i5 > i6 || (i5 > i7 && i6 != i7)) {
            return false;
        }
        if (i5 > i6) {
            i5 = i6;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            if (this.f5420a[i8] != cVar.f5420a[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.a
    public final int d() {
        return 0;
    }

    @Override // w0.a
    public final void e(double d5, int i5, int i6, int i7) {
        float[] fArr = this.f5420a;
        System.arraycopy(fArr, i5, fArr, i5 + i6, i7 - i5);
        float f = (float) d5;
        for (int i8 = 0; i8 < i6; i8++) {
            this.f5420a[i5 + i8] = f;
        }
    }

    @Override // w0.a
    public final void f(int i5, a aVar, int i6, int i7, int i8, int i9) {
        float[] fArr = this.f5420a;
        System.arraycopy(fArr, i5, fArr, i5 + i7, i9 - i5);
        float[] fArr2 = this.f5420a;
        float[] fArr3 = ((c) aVar).f5420a;
        if (fArr2 == fArr3 && i5 < i6) {
            i6 += i7;
        }
        System.arraycopy(fArr3, i6, fArr2, i5, i7);
    }

    @Override // w0.a
    public final double g(int i5) {
        return this.f5420a[i5];
    }

    @Override // w0.a
    public final void h(int i5, double d5) {
        if (i5 <= this.f5421c) {
            int i6 = (i5 * 5) / 4;
            float[] fArr = this.f5420a;
            if (i6 < fArr.length) {
                float[] fArr2 = new float[i5];
                System.arraycopy(fArr, 0, fArr2, 0, i5);
                this.f5420a = fArr2;
            }
        } else {
            if (i5 > this.f5420a.length) {
                float[] fArr3 = new float[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
                System.arraycopy(this.f5420a, 0, fArr3, 0, this.f5421c);
                this.f5420a = fArr3;
            }
            for (int i7 = this.f5421c; i7 < i5; i7++) {
                this.f5420a[i7] = (float) d5;
            }
        }
        this.f5421c = i5;
    }

    @Override // w0.a
    public final a i(int i5) {
        int i6 = this.f5421c;
        if (i5 >= i6) {
            i5 = i6;
        }
        float[] fArr = new float[i5];
        System.arraycopy(this.f5420a, 0, fArr, 0, i5);
        this.f5420a = fArr;
        this.f5421c = i5;
        return this;
    }

    @Override // w0.a
    public final int j() {
        return this.f5421c;
    }

    @Override // w0.a
    public final void k(int i5, double d5) {
        this.f5420a[i5] = (float) d5;
    }

    @Override // w0.a
    public final int a(int i5, int i6) {
        int i7 = this.f5421c;
        for (int i8 = 0; i8 < i7 && i8 < i6; i8++) {
            i5 = c.a.M(i5, this.f5420a[i8]);
        }
        return i5;
    }
}
