package w4;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import java.io.IOException;
import java.nio.ByteOrder;
import w4.h0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p extends x4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5957a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z4.a f5958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5960e;
    public byte f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f5963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f5964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f5965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5966l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean[] f5967m;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void close() throws IOException {
        this.f5958c.close();
    }

    @Override // java.io.InputStream
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final int read() throws IOException {
        byte[] bArr = this.f5957a;
        int i5 = read(bArr);
        return i5 < 0 ? i5 : bArr[0] & 255;
    }

    public p(h0.b bVar) {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        this.f5957a = new byte[1];
        this.f5959d = -1;
        this.f5960e = 9;
        this.f5961g = -1;
        this.f5958c = new z4.a(bVar, byteOrder);
        this.f5959d = 256;
        this.f5963i = new int[OSSConstants.DEFAULT_BUFFER_SIZE];
        this.f5964j = new byte[OSSConstants.DEFAULT_BUFFER_SIZE];
        this.f5965k = new byte[OSSConstants.DEFAULT_BUFFER_SIZE];
        this.f5966l = OSSConstants.DEFAULT_BUFFER_SIZE;
        for (int i5 = 0; i5 < 256; i5++) {
            this.f5963i[i5] = -1;
            this.f5964j[i5] = (byte) i5;
        }
        this.f5967m = new boolean[this.f5963i.length];
        for (int i6 = 0; i6 < 256; i6++) {
            this.f5967m[i6] = true;
        }
        this.f5962h = this.f5959d + 1;
    }

    public final int b(int i5, byte b6) {
        boolean[] zArr;
        int i6 = this.f5962h;
        while (true) {
            zArr = this.f5967m;
            if (i6 >= 8192 || !zArr[i6]) {
                break;
            }
            i6++;
        }
        this.f5962h = i6;
        if (i6 < 8192) {
            this.f5963i[i6] = i5;
            this.f5964j[i6] = b6;
            this.f5962h = i6 + 1;
        } else {
            i6 = -1;
        }
        if (i6 >= 0) {
            zArr[i6] = true;
        }
        return i6;
    }

    @Override // java.io.InputStream
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final int read(byte[] bArr, int i5, int i6) throws IOException {
        int iMin;
        int iMin2;
        int i7;
        int length = this.f5965k.length - this.f5966l;
        if (length > 0) {
            iMin = Math.min(length, i6);
            System.arraycopy(this.f5965k, this.f5966l, bArr, i5, iMin);
            this.f5966l += iMin;
        } else {
            iMin = 0;
        }
        while (true) {
            int i8 = i6 - iMin;
            if (i8 <= 0) {
                return iMin;
            }
            int i9 = this.f5960e;
            if (i9 > 31) {
                throw new IllegalArgumentException("code size must not be bigger than 31");
            }
            z4.a aVar = this.f5958c;
            int iA = (int) aVar.a(i9);
            int i10 = -1;
            if (iA >= 0) {
                int i11 = this.f5959d;
                boolean z5 = true;
                boolean[] zArr = this.f5967m;
                if (iA == i11) {
                    int i12 = this.f5960e;
                    if (i12 > 31) {
                        throw new IllegalArgumentException("code size must not be bigger than 31");
                    }
                    int iA2 = (int) aVar.a(i12);
                    if (iA2 < 0) {
                        throw new IOException("Unexpected EOF;");
                    }
                    if (iA2 == 1) {
                        int i13 = this.f5960e;
                        if (i13 >= 13) {
                            throw new IOException("Attempt to increase code size beyond maximum");
                        }
                        this.f5960e = i13 + 1;
                    } else {
                        if (iA2 != 2) {
                            throw new IOException(androidx.activity.b.i("Invalid clear code subcode ", iA2));
                        }
                        boolean[] zArr2 = new boolean[OSSConstants.DEFAULT_BUFFER_SIZE];
                        for (int i14 = 0; i14 < zArr.length; i14++) {
                            if (zArr[i14] && (i7 = this.f5963i[i14]) != -1) {
                                zArr2[i7] = true;
                            }
                        }
                        for (int i15 = this.f5959d + 1; i15 < 8192; i15++) {
                            if (!zArr2[i15]) {
                                zArr[i15] = false;
                                this.f5963i[i15] = -1;
                            }
                        }
                        this.f5962h = this.f5959d + 1;
                    }
                    i10 = 0;
                } else {
                    if (zArr[iA]) {
                        z5 = false;
                    } else {
                        int i16 = this.f5961g;
                        if (i16 == -1) {
                            throw new IOException("The first code can't be a reference to its preceding code");
                        }
                        iA = b(i16, this.f);
                    }
                    int i17 = iA;
                    while (i17 >= 0) {
                        byte[] bArr2 = this.f5965k;
                        int i18 = this.f5966l - 1;
                        this.f5966l = i18;
                        bArr2[i18] = this.f5964j[i17];
                        i17 = this.f5963i[i17];
                    }
                    int i19 = this.f5961g;
                    if (i19 != -1 && !z5) {
                        b(i19, this.f5965k[this.f5966l]);
                    }
                    this.f5961g = iA;
                    byte[] bArr3 = this.f5965k;
                    i10 = this.f5966l;
                    this.f = bArr3[i10];
                }
            }
            if (i10 < 0) {
                return iMin > 0 ? iMin : i10;
            }
            int i20 = i5 + iMin;
            int length2 = this.f5965k.length - this.f5966l;
            if (length2 > 0) {
                iMin2 = Math.min(length2, i8);
                System.arraycopy(this.f5965k, this.f5966l, bArr, i20, iMin2);
                this.f5966l += iMin2;
            } else {
                iMin2 = 0;
            }
            iMin += iMin2;
        }
    }
}
