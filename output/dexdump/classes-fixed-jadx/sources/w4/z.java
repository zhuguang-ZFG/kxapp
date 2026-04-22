package w4;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class z implements g0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k0 f5991g = new k0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f5992h = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f5993a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d0 f5994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f5995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i0 f5996e;
    public byte[] f;

    @Override // w4.g0
    public final k0 a() {
        return f5991g;
    }

    @Override // w4.g0
    public final k0 b() {
        return new k0(this.f5993a != null ? 16 : 0);
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) throws ZipException {
        byte[] bArr2 = new byte[i6];
        this.f = bArr2;
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        if (i6 >= 28) {
            d(i5, i6, bArr);
            return;
        }
        if (i6 != 24) {
            if (i6 % 8 == 4) {
                this.f5996e = new i0(bArr, (i5 + i6) - 4);
            }
        } else {
            this.f5993a = new d0(bArr, i5);
            int i7 = i5 + 8;
            this.f5994c = new d0(bArr, i7);
            this.f5995d = new d0(bArr, i7 + 8);
        }
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) throws ZipException {
        if (i6 == 0) {
            return;
        }
        if (i6 < 16) {
            throw new ZipException("Zip64 extended information must contain both size values in the local file header.");
        }
        this.f5993a = new d0(bArr, i5);
        int i7 = i5 + 8;
        this.f5994c = new d0(bArr, i7);
        int i8 = i7 + 8;
        int i9 = i6 - 16;
        if (i9 >= 8) {
            this.f5995d = new d0(bArr, i8);
            i8 += 8;
            i9 -= 8;
        }
        if (i9 >= 4) {
            this.f5996e = new i0(bArr, i8);
        }
    }

    @Override // w4.g0
    public final k0 f() {
        return new k0((this.f5993a != null ? 8 : 0) + (this.f5994c != null ? 8 : 0) + (this.f5995d == null ? 0 : 8) + (this.f5996e != null ? 4 : 0));
    }

    @Override // w4.g0
    public final byte[] g() {
        d0 d0Var = this.f5993a;
        if (d0Var == null && this.f5994c == null) {
            return f5992h;
        }
        if (d0Var == null || this.f5994c == null) {
            throw new IllegalArgumentException("Zip64 extended information must contain both size values in the local file header.");
        }
        byte[] bArr = new byte[16];
        h(bArr);
        return bArr;
    }

    public final int h(byte[] bArr) {
        int i5;
        d0 d0Var = this.f5993a;
        if (d0Var != null) {
            System.arraycopy(d0Var.a(), 0, bArr, 0, 8);
            i5 = 8;
        } else {
            i5 = 0;
        }
        d0 d0Var2 = this.f5994c;
        if (d0Var2 == null) {
            return i5;
        }
        System.arraycopy(d0Var2.a(), 0, bArr, i5, 8);
        return i5 + 8;
    }

    @Override // w4.g0
    public final byte[] e() {
        byte[] bArr = new byte[f().f5947a];
        int iH = h(bArr);
        d0 d0Var = this.f5995d;
        if (d0Var != null) {
            System.arraycopy(d0Var.a(), 0, bArr, iH, 8);
            iH += 8;
        }
        i0 i0Var = this.f5996e;
        if (i0Var != null) {
            System.arraycopy(i0.a(i0Var.f5933a), 0, bArr, iH, 4);
        }
        return bArr;
    }
}
