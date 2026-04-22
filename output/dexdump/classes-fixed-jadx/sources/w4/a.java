package w4;

import java.io.UnsupportedEncodingException;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5830a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f5831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f5832d;

    public a() {
    }

    public a(String str, byte[] bArr, int i5, int i6) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, i5, i6);
        this.f5830a = crc32.getValue();
        try {
            this.f5831c = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e5) {
            throw new RuntimeException("FATAL: UTF-8 encoding not supported.", e5);
        }
    }

    @Override // w4.g0
    public final k0 b() {
        return f();
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) throws ZipException {
        d(i5, i6, bArr);
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) throws ZipException {
        if (i6 < 5) {
            throw new ZipException("UniCode path extra data must have at least 5 bytes.");
        }
        byte b6 = bArr[i5];
        if (b6 != 1) {
            throw new ZipException("Unsupported version [" + ((int) b6) + "] for UniCode path extra data.");
        }
        this.f5830a = i0.b(bArr, i5 + 1);
        int i7 = i6 - 5;
        byte[] bArr2 = new byte[i7];
        this.f5831c = bArr2;
        System.arraycopy(bArr, i5 + 5, bArr2, 0, i7);
        this.f5832d = null;
    }

    @Override // w4.g0
    public final byte[] e() {
        if (this.f5832d == null) {
            h();
        }
        byte[] bArr = this.f5832d;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Override // w4.g0
    public final k0 f() {
        if (this.f5832d == null) {
            h();
        }
        byte[] bArr = this.f5832d;
        return new k0(bArr != null ? bArr.length : 0);
    }

    @Override // w4.g0
    public final byte[] g() {
        return e();
    }

    public final void h() {
        byte[] bArr = this.f5831c;
        if (bArr == null) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        this.f5832d = bArr2;
        bArr2[0] = 1;
        System.arraycopy(i0.a(this.f5830a), 0, this.f5832d, 1, 4);
        byte[] bArr3 = this.f5831c;
        System.arraycopy(bArr3, 0, this.f5832d, 5, bArr3.length);
    }
}
