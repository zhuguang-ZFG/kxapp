package w4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n implements g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k0 f5951d = new k0(44225);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f5952a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f5953c;

    @Override // w4.g0
    public final k0 a() {
        return f5951d;
    }

    @Override // w4.g0
    public final k0 b() {
        byte[] bArr = this.f5952a;
        return new k0(bArr == null ? 0 : bArr.length);
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        this.f5953c = bArr2;
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        if (this.f5952a == null) {
            d(i5, i6, bArr);
        }
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        this.f5952a = bArr2;
        System.arraycopy(bArr, i5, bArr2, 0, i6);
    }

    @Override // w4.g0
    public final byte[] e() {
        byte[] bArr = this.f5953c;
        return bArr == null ? g() : l0.b(bArr);
    }

    @Override // w4.g0
    public final k0 f() {
        byte[] bArr = this.f5953c;
        return bArr == null ? b() : new k0(bArr.length);
    }

    @Override // w4.g0
    public final byte[] g() {
        return l0.b(this.f5952a);
    }
}
