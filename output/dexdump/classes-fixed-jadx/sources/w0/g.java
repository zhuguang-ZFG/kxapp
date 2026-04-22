package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f5493a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5494c;

    public g(int i5) {
        this.f5493a = null;
        this.f5493a = new byte[i5 >= 2 ? i5 : 2];
        this.f5494c = i5;
    }

    public g(int i5, byte b6) {
        this.f5493a = null;
        this.f5493a = new byte[i5 >= 2 ? i5 : 2];
        this.f5494c = i5;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f5493a[i6] = b6;
        }
    }

    public g(g gVar) {
        this.f5493a = null;
        this.f5493a = (byte[]) gVar.f5493a.clone();
        this.f5494c = gVar.f5494c;
    }

    @Override // w0.a
    public final boolean c(a aVar, int i5) {
        if (aVar == null || !(aVar instanceof g)) {
            return false;
        }
        g gVar = (g) aVar;
        int i6 = this.f5494c;
        int i7 = gVar.f5494c;
        if (i5 > i6 || (i5 > i7 && i6 != i7)) {
            return false;
        }
        if (i5 > i6) {
            i5 = i6;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            if (this.f5493a[i8] != gVar.f5493a[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.a
    public final int d() {
        return 4;
    }

    @Override // w0.a
    public final void e(double d5, int i5, int i6, int i7) {
        byte[] bArr = this.f5493a;
        System.arraycopy(bArr, i5, bArr, i5 + i6, i7 - i5);
        byte b6 = (byte) d5;
        for (int i8 = 0; i8 < i6; i8++) {
            this.f5493a[i5 + i8] = b6;
        }
    }

    @Override // w0.a
    public final void f(int i5, a aVar, int i6, int i7, int i8, int i9) {
        byte[] bArr = this.f5493a;
        System.arraycopy(bArr, i5, bArr, i5 + i7, i9 - i5);
        byte[] bArr2 = this.f5493a;
        byte[] bArr3 = ((g) aVar).f5493a;
        if (bArr2 == bArr3 && i5 < i6) {
            i6 += i7;
        }
        System.arraycopy(bArr3, i6, bArr2, i5, i7);
    }

    @Override // w0.a
    public final double g(int i5) {
        return this.f5493a[i5];
    }

    @Override // w0.a
    public final void h(int i5, double d5) {
        if (i5 <= this.f5494c) {
            int i6 = (i5 * 5) / 4;
            byte[] bArr = this.f5493a;
            if (i6 < bArr.length) {
                byte[] bArr2 = new byte[i5];
                System.arraycopy(bArr, 0, bArr2, 0, i5);
                this.f5493a = bArr2;
            }
        } else {
            if (i5 > this.f5493a.length) {
                byte[] bArr3 = new byte[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
                System.arraycopy(this.f5493a, 0, bArr3, 0, this.f5494c);
                this.f5493a = bArr3;
            }
            for (int i7 = this.f5494c; i7 < i5; i7++) {
                this.f5493a[i7] = (byte) d5;
            }
        }
        this.f5494c = i5;
    }

    @Override // w0.a
    public final a i(int i5) {
        int i6 = this.f5494c;
        if (i5 >= i6) {
            i5 = i6;
        }
        byte[] bArr = new byte[i5];
        System.arraycopy(this.f5493a, 0, bArr, 0, i5);
        this.f5493a = bArr;
        this.f5494c = i5;
        return this;
    }

    @Override // w0.a
    public final int j() {
        return this.f5494c;
    }

    @Override // w0.a
    public final void k(int i5, double d5) {
        this.f5493a[i5] = (byte) d5;
    }

    public final void l(int i5) {
        if (i5 <= this.f5494c) {
            int i6 = (i5 * 5) / 4;
            byte[] bArr = this.f5493a;
            if (i6 < bArr.length) {
                byte[] bArr2 = new byte[i5];
                System.arraycopy(bArr, 0, bArr2, 0, i5);
                this.f5493a = bArr2;
            }
        } else if (i5 > this.f5493a.length) {
            byte[] bArr3 = new byte[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
            System.arraycopy(this.f5493a, 0, bArr3, 0, this.f5494c);
            this.f5493a = bArr3;
        }
        this.f5494c = i5;
    }

    @Override // w0.a
    public final int a(int i5, int i6) {
        int i7 = this.f5494c;
        for (int i8 = 0; i8 < i7 && i8 < i6; i8++) {
            i5 = c.a.N(i5, this.f5493a[i8]);
        }
        return i5;
    }
}
