package w4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k0 f5954a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f5955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f5956d;

    @Override // w4.g0
    public final k0 a() {
        return this.f5954a;
    }

    @Override // w4.g0
    public final k0 b() {
        byte[] bArr = this.f5955c;
        return new k0(bArr != null ? bArr.length : 0);
    }

    @Override // w4.g0
    public final byte[] e() {
        byte[] bArr = this.f5956d;
        return bArr != null ? l0.b(bArr) : g();
    }

    @Override // w4.g0
    public final k0 f() {
        byte[] bArr = this.f5956d;
        return bArr != null ? new k0(bArr.length) : b();
    }

    @Override // w4.g0
    public final byte[] g() {
        return l0.b(this.f5955c);
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        this.f5956d = l0.b(bArr2);
        if (this.f5955c == null) {
            this.f5955c = l0.b(bArr2);
        }
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        this.f5955c = l0.b(bArr2);
    }
}
