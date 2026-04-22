package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f5431a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5432c;

    public d(int i5, short s5) {
        this.f5431a = null;
        this.f5431a = new short[i5 >= 2 ? i5 : 2];
        this.f5432c = i5;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f5431a[i6] = s5;
        }
    }

    @Override // w0.a
    public final boolean c(a aVar, int i5) {
        if (aVar == null || !(aVar instanceof d)) {
            return false;
        }
        d dVar = (d) aVar;
        int i6 = this.f5432c;
        int i7 = dVar.f5432c;
        if (i5 > i6 || (i5 > i7 && i6 != i7)) {
            return false;
        }
        if (i5 > i6) {
            i5 = i6;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            if (this.f5431a[i8] != dVar.f5431a[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.a
    public final int d() {
        return 5;
    }

    @Override // w0.a
    public final void e(double d5, int i5, int i6, int i7) {
        short[] sArr = this.f5431a;
        System.arraycopy(sArr, i5, sArr, i5 + i6, i7 - i5);
        short s5 = (short) d5;
        for (int i8 = 0; i8 < i6; i8++) {
            this.f5431a[i5 + i8] = s5;
        }
    }

    @Override // w0.a
    public final void f(int i5, a aVar, int i6, int i7, int i8, int i9) {
        short[] sArr = this.f5431a;
        System.arraycopy(sArr, i5, sArr, i5 + i7, i9 - i5);
        short[] sArr2 = this.f5431a;
        short[] sArr3 = ((d) aVar).f5431a;
        if (sArr2 == sArr3 && i5 < i6) {
            i6 += i7;
        }
        System.arraycopy(sArr3, i6, sArr2, i5, i7);
    }

    @Override // w0.a
    public final double g(int i5) {
        return this.f5431a[i5];
    }

    @Override // w0.a
    public final void h(int i5, double d5) {
        if (i5 <= this.f5432c) {
            int i6 = (i5 * 5) / 4;
            short[] sArr = this.f5431a;
            if (i6 < sArr.length) {
                short[] sArr2 = new short[i5];
                System.arraycopy(sArr, 0, sArr2, 0, i5);
                this.f5431a = sArr2;
            }
        } else {
            if (i5 > this.f5431a.length) {
                short[] sArr3 = new short[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
                System.arraycopy(this.f5431a, 0, sArr3, 0, this.f5432c);
                this.f5431a = sArr3;
            }
            for (int i7 = this.f5432c; i7 < i5; i7++) {
                this.f5431a[i7] = (short) d5;
            }
        }
        this.f5432c = i5;
    }

    @Override // w0.a
    public final a i(int i5) {
        int i6 = this.f5432c;
        if (i5 >= i6) {
            i5 = i6;
        }
        short[] sArr = new short[i5];
        System.arraycopy(this.f5431a, 0, sArr, 0, i5);
        this.f5431a = sArr;
        this.f5432c = i5;
        return this;
    }

    @Override // w0.a
    public final int j() {
        return this.f5432c;
    }

    @Override // w0.a
    public final void k(int i5, double d5) {
        this.f5431a[i5] = (short) d5;
    }

    @Override // w0.a
    public final int a(int i5, int i6) {
        int i7 = this.f5432c;
        for (int i8 = 0; i8 < i7 && i8 < i6; i8++) {
            i5 = c.a.N(i5, this.f5431a[i8]);
        }
        return i5;
    }
}
