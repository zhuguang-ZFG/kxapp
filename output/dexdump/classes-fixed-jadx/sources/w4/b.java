package w4;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements g0, Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k0 f5833h = new k0(30062);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5834a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5835c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5836d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5837e = GcodePreprocessorUtils.EMPTY;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CRC32 f5838g = new CRC32();

    @Override // w4.g0
    public final k0 a() {
        return f5833h;
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) throws ZipException {
        d(i5, i6, bArr);
    }

    public final Object clone() {
        try {
            b bVar = (b) super.clone();
            bVar.f5838g = new CRC32();
            return bVar;
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // w4.g0
    public final byte[] e() {
        return g();
    }

    @Override // w4.g0
    public final k0 f() {
        return b();
    }

    @Override // w4.g0
    public final k0 b() {
        return new k0(this.f5837e.getBytes().length + 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(int i5) {
        int i6;
        boolean z5 = true;
        if (this.f5837e.length() != 0) {
            i6 = 40960;
        } else if (this.f) {
            if (this.f5837e.length() != 0) {
            }
            if (!z5) {
            }
        } else {
            z5 = false;
            i6 = !z5 ? 16384 : 32768;
        }
        return (i5 & 4095) | i6;
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) throws ZipException {
        long jB = i0.b(bArr, i5);
        int i7 = i6 - 4;
        byte[] bArr2 = new byte[i7];
        boolean z5 = false;
        System.arraycopy(bArr, i5 + 4, bArr2, 0, i7);
        this.f5838g.reset();
        this.f5838g.update(bArr2);
        long value = this.f5838g.getValue();
        if (jB == value) {
            int iC = k0.c(bArr2, 0);
            int iB = (int) i0.b(bArr2, 2);
            byte[] bArr3 = new byte[iB];
            this.f5835c = k0.c(bArr2, 6);
            this.f5836d = k0.c(bArr2, 8);
            if (iB == 0) {
                this.f5837e = GcodePreprocessorUtils.EMPTY;
            } else {
                System.arraycopy(bArr2, 10, bArr3, 0, iB);
                this.f5837e = new String(bArr3);
            }
            if ((iC & 16384) != 0) {
                z5 = true;
            }
            this.f = z5;
            this.f5834a = h(this.f5834a);
            this.f5834a = h(iC);
            return;
        }
        throw new ZipException("bad CRC checksum " + Long.toHexString(jB) + " instead of " + Long.toHexString(value));
    }

    @Override // w4.g0
    public final byte[] g() {
        int i5 = b().f5947a - 4;
        byte[] bArr = new byte[i5];
        System.arraycopy(k0.b(this.f5834a), 0, bArr, 0, 2);
        byte[] bytes = this.f5837e.getBytes();
        System.arraycopy(i0.a(bytes.length), 0, bArr, 2, 4);
        System.arraycopy(k0.b(this.f5835c), 0, bArr, 6, 2);
        System.arraycopy(k0.b(this.f5836d), 0, bArr, 8, 2);
        System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.f5838g.reset();
        this.f5838g.update(bArr);
        byte[] bArr2 = new byte[i5 + 4];
        System.arraycopy(i0.a(this.f5838g.getValue()), 0, bArr2, 0, 4);
        System.arraycopy(bArr, 0, bArr2, 4, i5);
        return bArr2;
    }
}
