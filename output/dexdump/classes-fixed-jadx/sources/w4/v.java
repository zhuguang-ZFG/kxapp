package w4;

import w4.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5976e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f5977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f5978h;

    public v() {
        super(new k0(23));
    }

    @Override // w4.i, w4.g0
    public final void c(int i5, int i6, byte[] bArr) {
        super.c(i5, i6, bArr);
        k0.c(bArr, i5);
        i.a.f5927c.get(Integer.valueOf(k0.c(bArr, i5 + 2)));
        k0.c(bArr, i5 + 4);
        k0.c(bArr, i5 + 6);
        long jB = i0.b(bArr, i5 + 8);
        this.f5976e = jB;
        if (jB > 0) {
            i.b.a(k0.c(bArr, i5 + 12));
            this.f = k0.c(bArr, i5 + 14);
            for (int i7 = 0; i7 < this.f5976e; i7++) {
                for (int i8 = 0; i8 < this.f; i8++) {
                }
            }
        }
    }

    @Override // w4.i, w4.g0
    public final void d(int i5, int i6, byte[] bArr) {
        super.d(i5, i6, bArr);
        int iC = k0.c(bArr, i5);
        System.arraycopy(bArr, i5 + 4, new byte[iC], 0, iC);
        int i7 = i5 + iC;
        k0.c(bArr, i7 + 6);
        i.a.f5927c.get(Integer.valueOf(k0.c(bArr, i7 + 8)));
        k0.c(bArr, i7 + 10);
        k0.c(bArr, i7 + 12);
        int iC2 = k0.c(bArr, i7 + 14);
        int i8 = i7 + 16;
        System.arraycopy(bArr, i8, new byte[iC2], 0, iC2);
        this.f5976e = i0.b(bArr, i8 + iC2);
        System.out.println("rcount: " + this.f5976e);
        long j5 = this.f5976e;
        int iC3 = k0.c(bArr, i7 + 20 + iC2);
        if (j5 == 0) {
            int i9 = iC3 - 4;
            this.f5978h = new byte[4];
            int i10 = i7 + 22 + iC2;
            System.arraycopy(bArr, i10, new byte[i9], 0, i9);
            System.arraycopy(bArr, (i10 + iC3) - 4, this.f5978h, 0, 4);
            return;
        }
        i.b.a(iC3);
        int i11 = i7 + 22 + iC2;
        this.f = k0.c(bArr, i11);
        int i12 = i7 + 24 + iC2;
        int iC4 = k0.c(bArr, i12);
        int i13 = this.f;
        this.f5977g = new byte[iC4 - i13];
        System.arraycopy(bArr, i12, new byte[i13], 0, i13);
        int i14 = this.f;
        System.arraycopy(bArr, i12 + i14, this.f5977g, 0, iC4 - i14);
        int iC5 = k0.c(bArr, i7 + 26 + iC2 + iC4);
        int i15 = iC5 - 4;
        this.f5978h = new byte[4];
        int i16 = i11 + iC4;
        System.arraycopy(bArr, i16, new byte[i15], 0, i15);
        System.arraycopy(bArr, (i16 + iC5) - 4, this.f5978h, 0, 4);
    }
}
