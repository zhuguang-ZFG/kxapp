package u4;

import com.hoho.android.usbserial.driver.FtdiSerialDriver;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements f, e, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f5135d = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public t f5136a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5137c;

    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() {
            return (int) Math.min(d.this.f5137c, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.InputStream
        public final int read() {
            d dVar = d.this;
            if (dVar.f5137c > 0) {
                return dVar.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i5, int i6) {
            return d.this.read(bArr, i5, i6);
        }

        public final String toString() {
            return d.this + ".inputStream()";
        }
    }

    public final void A(int i5) {
        t tVarV = v(1);
        int i6 = tVarV.f5170c;
        tVarV.f5170c = i6 + 1;
        tVarV.f5168a[i6] = (byte) i5;
        this.f5137c++;
    }

    public final d E(long j5) {
        if (j5 == 0) {
            A(48);
            return this;
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j5)) / 4) + 1;
        t tVarV = v(iNumberOfTrailingZeros);
        int i5 = tVarV.f5170c;
        int i6 = i5 + iNumberOfTrailingZeros;
        while (true) {
            i6--;
            if (i6 < i5) {
                tVarV.f5170c += iNumberOfTrailingZeros;
                this.f5137c += (long) iNumberOfTrailingZeros;
                return this;
            }
            tVarV.f5168a[i6] = f5135d[(int) (15 & j5)];
            j5 >>>= 4;
        }
    }

    public final void F(int i5) {
        t tVarV = v(4);
        int i6 = tVarV.f5170c;
        int i7 = i6 + 1;
        byte[] bArr = tVarV.f5168a;
        bArr[i6] = (byte) ((i5 >>> 24) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i5 >>> 16) & 255);
        int i9 = i8 + 1;
        bArr[i8] = (byte) ((i5 >>> 8) & 255);
        bArr[i9] = (byte) (i5 & 255);
        tVarV.f5170c = i9 + 1;
        this.f5137c += 4;
    }

    @Override // u4.e
    public final long I(x xVar) {
        if (xVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j5 = 0;
        while (true) {
            long j6 = xVar.read(this, 8192L);
            if (j6 == -1) {
                return j5;
            }
            j5 += j6;
        }
    }

    public final void J(int i5) {
        t tVarV = v(2);
        int i6 = tVarV.f5170c;
        int i7 = i6 + 1;
        byte[] bArr = tVarV.f5168a;
        bArr[i6] = (byte) ((i5 >>> 8) & 255);
        bArr[i7] = (byte) (i5 & 255);
        tVarV.f5170c = i7 + 1;
        this.f5137c += 2;
    }

    @Override // u4.e
    public final /* bridge */ /* synthetic */ e N(int i5, int i6, byte[] bArr) {
        y(i5, i6, bArr);
        return this;
    }

    public final void P(int i5) {
        int i6;
        int i7;
        if (i5 >= 128) {
            if (i5 < 2048) {
                i7 = (i5 >> 6) | FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE;
            } else {
                if (i5 < 65536) {
                    if (i5 >= 55296 && i5 <= 57343) {
                        A(63);
                        return;
                    }
                    i6 = (i5 >> 12) | 224;
                } else {
                    if (i5 > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i5));
                    }
                    A((i5 >> 18) | 240);
                    i6 = ((i5 >> 12) & 63) | 128;
                }
                A(i6);
                i7 = ((i5 >> 6) & 63) | 128;
            }
            A(i7);
            i5 = (i5 & 63) | 128;
        }
        A(i5);
    }

    @Override // u4.f
    public final void Q(long j5) throws EOFException {
        if (this.f5137c < j5) {
            throw new EOFException();
        }
    }

    @Override // u4.e
    public final e R(String str) {
        L(str, 0, str.length());
        return this;
    }

    @Override // u4.e
    public final /* bridge */ /* synthetic */ e T(long j5) {
        B(j5);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094 A[EDGE_INSN: B:44:0x0094->B:38:0x0094 BREAK  A[LOOP:0: B:5:0x000b->B:46:?], SYNTHETIC] */
    @Override // u4.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long U() {
        int i5;
        int i6;
        if (this.f5137c == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i7 = 0;
        long j5 = 0;
        boolean z5 = false;
        do {
            t tVar = this.f5136a;
            byte[] bArr = tVar.f5168a;
            int i8 = tVar.f5169b;
            int i9 = tVar.f5170c;
            while (i8 < i9) {
                byte b6 = bArr[i8];
                if (b6 < 48 || b6 > 57) {
                    if (b6 >= 97 && b6 <= 102) {
                        i5 = b6 - 97;
                    } else if (b6 >= 65 && b6 <= 70) {
                        i5 = b6 - 65;
                    } else {
                        if (i7 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b6));
                        }
                        z5 = true;
                        if (i8 != i9) {
                            this.f5136a = tVar.a();
                            u.a(tVar);
                        } else {
                            tVar.f5169b = i8;
                        }
                        if (!z5) {
                            break;
                        }
                    }
                    i6 = i5 + 10;
                } else {
                    i6 = b6 - 48;
                }
                if (((-1152921504606846976L) & j5) != 0) {
                    d dVar = new d();
                    dVar.E(j5);
                    dVar.A(b6);
                    throw new NumberFormatException("Number too large: ".concat(dVar.o()));
                }
                j5 = (j5 << 4) | ((long) i6);
                i8++;
                i7++;
            }
            if (i8 != i9) {
            }
            if (!z5) {
            }
        } while (this.f5136a != null);
        this.f5137c -= (long) i7;
        return j5;
    }

    @Override // u4.f
    public final String V(Charset charset) {
        try {
            return k(this.f5137c, charset);
        } catch (EOFException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // u4.f
    public final InputStream W() {
        return new a();
    }

    public final void a() {
        try {
            skip(this.f5137c);
        } catch (EOFException e5) {
            throw new AssertionError(e5);
        }
    }

    public final void b(d dVar, long j5, long j6) {
        if (dVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        z.a(this.f5137c, j5, j6);
        if (j6 == 0) {
            return;
        }
        dVar.f5137c += j6;
        t tVar = this.f5136a;
        while (true) {
            long j7 = tVar.f5170c - tVar.f5169b;
            if (j5 < j7) {
                break;
            }
            j5 -= j7;
            tVar = tVar.f;
        }
        while (j6 > 0) {
            t tVarC = tVar.c();
            int i5 = (int) (((long) tVarC.f5169b) + j5);
            tVarC.f5169b = i5;
            tVarC.f5170c = Math.min(i5 + ((int) j6), tVarC.f5170c);
            t tVar2 = dVar.f5136a;
            if (tVar2 == null) {
                tVarC.f5173g = tVarC;
                tVarC.f = tVarC;
                dVar.f5136a = tVarC;
            } else {
                tVar2.f5173g.b(tVarC);
            }
            j6 -= (long) (tVarC.f5170c - tVarC.f5169b);
            tVar = tVar.f;
            j5 = 0;
        }
    }

    @Override // u4.f, u4.e
    public final d c() {
        return this;
    }

    public final Object clone() {
        d dVar = new d();
        if (this.f5137c != 0) {
            t tVarC = this.f5136a.c();
            dVar.f5136a = tVarC;
            tVarC.f5173g = tVarC;
            tVarC.f = tVarC;
            t tVar = this.f5136a;
            while (true) {
                tVar = tVar.f;
                if (tVar == this.f5136a) {
                    break;
                }
                dVar.f5136a.f5173g.b(tVar.c());
            }
            dVar.f5137c = this.f5137c;
        }
        return dVar;
    }

    @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final byte d(long j5) {
        int i5;
        z.a(this.f5137c, j5, 1L);
        long j6 = this.f5137c;
        if (j6 - j5 <= j5) {
            long j7 = j5 - j6;
            t tVar = this.f5136a;
            do {
                tVar = tVar.f5173g;
                int i6 = tVar.f5170c;
                i5 = tVar.f5169b;
                j7 += (long) (i6 - i5);
            } while (j7 < 0);
            return tVar.f5168a[i5 + ((int) j7)];
        }
        t tVar2 = this.f5136a;
        while (true) {
            int i7 = tVar2.f5170c;
            int i8 = tVar2.f5169b;
            long j8 = i7 - i8;
            if (j5 < j8) {
                return tVar2.f5168a[i8 + ((int) j5)];
            }
            j5 -= j8;
            tVar2 = tVar2.f;
        }
    }

    public final long e(byte b6, long j5, long j6) {
        t tVar;
        long j7 = 0;
        if (j5 < 0 || j6 < j5) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f5137c), Long.valueOf(j5), Long.valueOf(j6)));
        }
        long j8 = this.f5137c;
        long j9 = j6 > j8 ? j8 : j6;
        if (j5 == j9 || (tVar = this.f5136a) == null) {
            return -1L;
        }
        if (j8 - j5 < j5) {
            while (j8 > j5) {
                tVar = tVar.f5173g;
                j8 -= (long) (tVar.f5170c - tVar.f5169b);
            }
        } else {
            while (true) {
                long j10 = ((long) (tVar.f5170c - tVar.f5169b)) + j7;
                if (j10 >= j5) {
                    break;
                }
                tVar = tVar.f;
                j7 = j10;
            }
            j8 = j7;
        }
        long j11 = j5;
        while (j8 < j9) {
            byte[] bArr = tVar.f5168a;
            int iMin = (int) Math.min(tVar.f5170c, (((long) tVar.f5169b) + j9) - j8);
            for (int i5 = (int) ((((long) tVar.f5169b) + j11) - j8); i5 < iMin; i5++) {
                if (bArr[i5] == b6) {
                    return ((long) (i5 - tVar.f5169b)) + j8;
                }
            }
            j8 += (long) (tVar.f5170c - tVar.f5169b);
            tVar = tVar.f;
            j11 = j8;
        }
        return -1L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        long j5 = this.f5137c;
        if (j5 != dVar.f5137c) {
            return false;
        }
        long j6 = 0;
        if (j5 == 0) {
            return true;
        }
        t tVar = this.f5136a;
        t tVar2 = dVar.f5136a;
        int i5 = tVar.f5169b;
        int i6 = tVar2.f5169b;
        while (j6 < this.f5137c) {
            long jMin = Math.min(tVar.f5170c - i5, tVar2.f5170c - i6);
            int i7 = 0;
            while (i7 < jMin) {
                int i8 = i5 + 1;
                int i9 = i6 + 1;
                if (tVar.f5168a[i5] != tVar2.f5168a[i6]) {
                    return false;
                }
                i7++;
                i5 = i8;
                i6 = i9;
            }
            if (i5 == tVar.f5170c) {
                tVar = tVar.f;
                i5 = tVar.f5169b;
            }
            if (i6 == tVar2.f5170c) {
                tVar2 = tVar2.f;
                i6 = tVar2.f5169b;
            }
            j6 += jMin;
        }
        return true;
    }

    @Override // u4.e
    public final /* bridge */ /* synthetic */ e f(g gVar) {
        z(gVar);
        return this;
    }

    @Override // u4.e, u4.w, java.io.Flushable
    public final void flush() {
    }

    @Override // u4.e
    public final /* bridge */ /* synthetic */ e g(long j5) {
        E(j5);
        return this;
    }

    public final int hashCode() {
        t tVar = this.f5136a;
        if (tVar == null) {
            return 0;
        }
        int i5 = 1;
        do {
            int i6 = tVar.f5170c;
            for (int i7 = tVar.f5169b; i7 < i6; i7++) {
                i5 = (i5 * 31) + tVar.f5168a[i7];
            }
            tVar = tVar.f;
        } while (tVar != this.f5136a);
        return i5;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // u4.f
    public final g j(long j5) {
        return new g(h(j5));
    }

    public final String k(long j5, Charset charset) {
        z.a(this.f5137c, 0L, j5);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j5 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j5);
        }
        if (j5 == 0) {
            return GcodePreprocessorUtils.EMPTY;
        }
        t tVar = this.f5136a;
        int i5 = tVar.f5169b;
        if (((long) i5) + j5 > tVar.f5170c) {
            return new String(h(j5), charset);
        }
        String str = new String(tVar.f5168a, i5, (int) j5, charset);
        int i6 = (int) (((long) tVar.f5169b) + j5);
        tVar.f5169b = i6;
        this.f5137c -= j5;
        if (i6 == tVar.f5170c) {
            this.f5136a = tVar.a();
            u.a(tVar);
        }
        return str;
    }

    public final String o() {
        try {
            return k(this.f5137c, z.f5182a);
        } catch (EOFException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // u4.f
    public final int p(q qVar) {
        int iU = u(qVar, false);
        if (iU == -1) {
            return -1;
        }
        try {
            skip(qVar.f5159a[iU].j());
            return iU;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    @Override // u4.f
    public final String q() {
        return G(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        t tVar = this.f5136a;
        if (tVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), tVar.f5170c - tVar.f5169b);
        byteBuffer.put(tVar.f5168a, tVar.f5169b, iMin);
        int i5 = tVar.f5169b + iMin;
        tVar.f5169b = i5;
        this.f5137c -= (long) iMin;
        if (i5 == tVar.f5170c) {
            this.f5136a = tVar.a();
            u.a(tVar);
        }
        return iMin;
    }

    public final int read(byte[] bArr, int i5, int i6) {
        z.a(bArr.length, i5, i6);
        t tVar = this.f5136a;
        if (tVar == null) {
            return -1;
        }
        int iMin = Math.min(i6, tVar.f5170c - tVar.f5169b);
        System.arraycopy(tVar.f5168a, tVar.f5169b, bArr, i5, iMin);
        int i7 = tVar.f5169b + iMin;
        tVar.f5169b = i7;
        this.f5137c -= (long) iMin;
        if (i7 == tVar.f5170c) {
            this.f5136a = tVar.a();
            u.a(tVar);
        }
        return iMin;
    }

    @Override // u4.x
    public final long read(d dVar, long j5) {
        if (dVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j5 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j5);
        }
        long j6 = this.f5137c;
        if (j6 == 0) {
            return -1L;
        }
        if (j5 > j6) {
            j5 = j6;
        }
        dVar.write(this, j5);
        return j5;
    }

    @Override // u4.f
    public final byte readByte() {
        long j5 = this.f5137c;
        if (j5 == 0) {
            throw new IllegalStateException("size == 0");
        }
        t tVar = this.f5136a;
        int i5 = tVar.f5169b;
        int i6 = tVar.f5170c;
        int i7 = i5 + 1;
        byte b6 = tVar.f5168a[i5];
        this.f5137c = j5 - 1;
        if (i7 == i6) {
            this.f5136a = tVar.a();
            u.a(tVar);
        } else {
            tVar.f5169b = i7;
        }
        return b6;
    }

    @Override // u4.f
    public final int readInt() {
        long j5 = this.f5137c;
        if (j5 < 4) {
            throw new IllegalStateException("size < 4: " + this.f5137c);
        }
        t tVar = this.f5136a;
        int i5 = tVar.f5169b;
        int i6 = tVar.f5170c;
        if (i6 - i5 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        int i7 = i5 + 1;
        byte[] bArr = tVar.f5168a;
        int i8 = i7 + 1;
        int i9 = ((bArr[i5] & 255) << 24) | ((bArr[i7] & 255) << 16);
        int i10 = i8 + 1;
        int i11 = i9 | ((bArr[i8] & 255) << 8);
        int i12 = i10 + 1;
        int i13 = i11 | (bArr[i10] & 255);
        this.f5137c = j5 - 4;
        if (i12 == i6) {
            this.f5136a = tVar.a();
            u.a(tVar);
        } else {
            tVar.f5169b = i12;
        }
        return i13;
    }

    @Override // u4.f
    public final short readShort() {
        long j5 = this.f5137c;
        if (j5 < 2) {
            throw new IllegalStateException("size < 2: " + this.f5137c);
        }
        t tVar = this.f5136a;
        int i5 = tVar.f5169b;
        int i6 = tVar.f5170c;
        if (i6 - i5 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        int i7 = i5 + 1;
        byte[] bArr = tVar.f5168a;
        int i8 = i7 + 1;
        int i9 = ((bArr[i5] & 255) << 8) | (bArr[i7] & 255);
        this.f5137c = j5 - 2;
        if (i8 == i6) {
            this.f5136a = tVar.a();
            u.a(tVar);
        } else {
            tVar.f5169b = i8;
        }
        return (short) i9;
    }

    @Override // u4.f
    public final void skip(long j5) throws EOFException {
        while (j5 > 0) {
            if (this.f5136a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j5, r0.f5170c - r0.f5169b);
            long j6 = iMin;
            this.f5137c -= j6;
            j5 -= j6;
            t tVar = this.f5136a;
            int i5 = tVar.f5169b + iMin;
            tVar.f5169b = i5;
            if (i5 == tVar.f5170c) {
                this.f5136a = tVar.a();
                u.a(tVar);
            }
        }
    }

    @Override // u4.f
    public final byte[] t() {
        try {
            return h(this.f5137c);
        } catch (EOFException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // u4.x
    public final y timeout() {
        return y.f5178d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r19 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int u(q qVar, boolean z5) {
        int i5;
        int i6;
        byte[] bArr;
        int i7;
        t tVar;
        t tVar2 = this.f5136a;
        int i8 = -2;
        if (tVar2 != null) {
            int i9 = tVar2.f5169b;
            int i10 = tVar2.f5170c;
            int[] iArr = qVar.f5160c;
            byte[] bArr2 = tVar2.f5168a;
            t tVar3 = tVar2;
            int i11 = 0;
            int i12 = -1;
            loop0: while (true) {
                int i13 = i11 + 1;
                int i14 = iArr[i11];
                int i15 = i13 + 1;
                int i16 = iArr[i13];
                if (i16 != -1) {
                    i12 = i16;
                }
                if (tVar3 == null) {
                    break;
                }
                if (i14 >= 0) {
                    int i17 = i9 + 1;
                    int i18 = bArr2[i9] & 255;
                    int i19 = i15 + i14;
                    while (i15 != i19) {
                        if (i18 == iArr[i15]) {
                            i5 = iArr[i15 + i14];
                            if (i17 == i10) {
                                tVar3 = tVar3.f;
                                i6 = tVar3.f5169b;
                                i10 = tVar3.f5170c;
                                bArr2 = tVar3.f5168a;
                                if (tVar3 == tVar2) {
                                    tVar3 = null;
                                }
                            } else {
                                i6 = i17;
                            }
                        } else {
                            i15++;
                        }
                    }
                    return i12;
                }
                int i20 = (i14 * (-1)) + i15;
                while (true) {
                    int i21 = i9 + 1;
                    int i22 = i15 + 1;
                    if ((bArr2[i9] & 255) != iArr[i15]) {
                        return i12;
                    }
                    boolean z6 = i22 == i20;
                    if (i21 == i10) {
                        t tVar4 = tVar3.f;
                        i7 = tVar4.f5169b;
                        int i23 = tVar4.f5170c;
                        bArr = tVar4.f5168a;
                        if (tVar4 != tVar2) {
                            tVar = tVar4;
                            i10 = i23;
                        } else {
                            if (!z6) {
                                break loop0;
                            }
                            i10 = i23;
                            tVar = null;
                        }
                    } else {
                        t tVar5 = tVar3;
                        bArr = bArr2;
                        i7 = i21;
                        tVar = tVar5;
                    }
                    if (z6) {
                        i5 = iArr[i22];
                        i6 = i7;
                        bArr2 = bArr;
                        tVar3 = tVar;
                        break;
                    }
                    i9 = i7;
                    bArr2 = bArr;
                    i15 = i22;
                    tVar3 = tVar;
                }
                if (i5 >= 0) {
                    return i5;
                }
                i11 = -i5;
                i9 = i6;
                i8 = -2;
            }
        } else {
            if (z5) {
                return -2;
            }
            return qVar.indexOf(g.f);
        }
    }

    public final t v(int i5) {
        if (i5 < 1 || i5 > 8192) {
            throw new IllegalArgumentException();
        }
        t tVar = this.f5136a;
        if (tVar == null) {
            t tVarB = u.b();
            this.f5136a = tVarB;
            tVarB.f5173g = tVarB;
            tVarB.f = tVarB;
            return tVarB;
        }
        t tVar2 = tVar.f5173g;
        if (tVar2.f5170c + i5 <= 8192 && tVar2.f5172e) {
            return tVar2;
        }
        t tVarB2 = u.b();
        tVar2.b(tVarB2);
        return tVarB2;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i5 = iRemaining;
        while (i5 > 0) {
            t tVarV = v(1);
            int iMin = Math.min(i5, 8192 - tVarV.f5170c);
            byteBuffer.get(tVarV.f5168a, tVarV.f5170c, iMin);
            i5 -= iMin;
            tVarV.f5170c += iMin;
        }
        this.f5137c += (long) iRemaining;
        return iRemaining;
    }

    @Override // u4.e
    public final e write(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        y(0, bArr.length, bArr);
        return this;
    }

    @Override // u4.e
    public final /* bridge */ /* synthetic */ e writeByte(int i5) {
        A(i5);
        return this;
    }

    @Override // u4.e
    public final /* bridge */ /* synthetic */ e writeInt(int i5) {
        F(i5);
        return this;
    }

    @Override // u4.e
    public final /* bridge */ /* synthetic */ e writeShort(int i5) {
        J(i5);
        return this;
    }

    @Override // u4.f
    public final boolean x() {
        return this.f5137c == 0;
    }

    public final void y(int i5, int i6, byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j5 = i6;
        z.a(bArr.length, i5, j5);
        int i7 = i6 + i5;
        while (i5 < i7) {
            t tVarV = v(1);
            int iMin = Math.min(i7 - i5, 8192 - tVarV.f5170c);
            System.arraycopy(bArr, i5, tVarV.f5168a, tVarV.f5170c, iMin);
            i5 += iMin;
            tVarV.f5170c += iMin;
        }
        this.f5137c += j5;
    }

    public final void z(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        gVar.n(this);
    }

    public final d B(long j5) {
        byte[] bArr;
        if (j5 == 0) {
            A(48);
            return this;
        }
        int i5 = 1;
        boolean z5 = false;
        if (j5 < 0) {
            j5 = -j5;
            if (j5 < 0) {
                L("-9223372036854775808", 0, 20);
                return this;
            }
            z5 = true;
        }
        if (j5 >= 100000000) {
            i5 = j5 < 1000000000000L ? j5 < 10000000000L ? j5 < 1000000000 ? 9 : 10 : j5 < 100000000000L ? 11 : 12 : j5 < 1000000000000000L ? j5 < 10000000000000L ? 13 : j5 < 100000000000000L ? 14 : 15 : j5 < 100000000000000000L ? j5 < 10000000000000000L ? 16 : 17 : j5 < 1000000000000000000L ? 18 : 19;
        } else if (j5 >= 10000) {
            i5 = j5 < 1000000 ? j5 < 100000 ? 5 : 6 : j5 < 10000000 ? 7 : 8;
        } else if (j5 >= 100) {
            i5 = j5 < 1000 ? 3 : 4;
        } else if (j5 >= 10) {
            i5 = 2;
        }
        if (z5) {
            i5++;
        }
        t tVarV = v(i5);
        int i6 = tVarV.f5170c + i5;
        while (true) {
            bArr = tVarV.f5168a;
            if (j5 == 0) {
                break;
            }
            i6--;
            bArr[i6] = f5135d[(int) (j5 % 10)];
            j5 /= 10;
        }
        if (z5) {
            bArr[i6 - 1] = 45;
        }
        tVarV.f5170c += i5;
        this.f5137c += (long) i5;
        return this;
    }

    @Override // u4.f
    public final String G(long j5) throws EOFException {
        if (j5 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j5);
        }
        long j6 = j5 != Long.MAX_VALUE ? j5 + 1 : Long.MAX_VALUE;
        long jE = e((byte) 10, 0L, j6);
        if (jE != -1) {
            return r(jE);
        }
        if (j6 < this.f5137c && d(j6 - 1) == 13 && d(j6) == 10) {
            return r(j6);
        }
        d dVar = new d();
        b(dVar, 0L, Math.min(32L, this.f5137c));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f5137c, j5) + " content=" + new g(dVar.t()).f() + (char) 8230);
    }

    public final d K(String str, int i5, int i6, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i5 < 0) {
            throw new IllegalAccessError(androidx.activity.b.i("beginIndex < 0: ", i5));
        }
        if (i6 < i5) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i6 + " < " + i5);
        }
        if (i6 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i6 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(z.f5182a)) {
            L(str, i5, i6);
            return this;
        }
        byte[] bytes = str.substring(i5, i6).getBytes(charset);
        y(0, bytes.length, bytes);
        return this;
    }

    public final void L(String str, int i5, int i6) {
        char cCharAt;
        int i7;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i5 < 0) {
            throw new IllegalArgumentException(androidx.activity.b.i("beginIndex < 0: ", i5));
        }
        if (i6 < i5) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i6 + " < " + i5);
        }
        if (i6 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i6 + " > " + str.length());
        }
        while (i5 < i6) {
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 128) {
                t tVarV = v(1);
                int i8 = tVarV.f5170c - i5;
                int iMin = Math.min(i6, 8192 - i8);
                int i9 = i5 + 1;
                byte[] bArr = tVarV.f5168a;
                bArr[i5 + i8] = (byte) cCharAt2;
                while (true) {
                    i5 = i9;
                    if (i5 >= iMin || (cCharAt = str.charAt(i5)) >= 128) {
                        break;
                    }
                    i9 = i5 + 1;
                    bArr[i5 + i8] = (byte) cCharAt;
                }
                int i10 = tVarV.f5170c;
                int i11 = (i8 + i5) - i10;
                tVarV.f5170c = i10 + i11;
                this.f5137c += (long) i11;
            } else {
                if (cCharAt2 < 2048) {
                    i7 = (cCharAt2 >> 6) | FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    A((cCharAt2 >> '\f') | 224);
                    i7 = ((cCharAt2 >> 6) & 63) | 128;
                } else {
                    int i12 = i5 + 1;
                    char cCharAt3 = i12 < i6 ? str.charAt(i12) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        A(63);
                        i5 = i12;
                    } else {
                        int i13 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        A((i13 >> 18) | 240);
                        A(((i13 >> 12) & 63) | 128);
                        A(((i13 >> 6) & 63) | 128);
                        A((i13 & 63) | 128);
                        i5 += 2;
                    }
                }
                A(i7);
                A((cCharAt2 & '?') | 128);
                i5++;
            }
        }
    }

    public final byte[] h(long j5) throws EOFException {
        z.a(this.f5137c, 0L, j5);
        if (j5 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j5);
        }
        int i5 = (int) j5;
        byte[] bArr = new byte[i5];
        int i6 = 0;
        while (i6 < i5) {
            int i7 = read(bArr, i6, i5 - i6);
            if (i7 == -1) {
                throw new EOFException();
            }
            i6 += i7;
        }
        return bArr;
    }

    public final String r(long j5) throws EOFException {
        if (j5 > 0) {
            long j6 = j5 - 1;
            if (d(j6) == 13) {
                String strK = k(j6, z.f5182a);
                skip(2L);
                return strK;
            }
        }
        String strK2 = k(j5, z.f5182a);
        skip(1L);
        return strK2;
    }

    public final String toString() {
        long j5 = this.f5137c;
        if (j5 <= 2147483647L) {
            int i5 = (int) j5;
            return (i5 == 0 ? g.f : new v(this, i5)).toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f5137c);
    }

    @Override // u4.w
    public final void write(d dVar, long j5) {
        t tVarB;
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (dVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        z.a(dVar.f5137c, 0L, j5);
        while (j5 > 0) {
            t tVar = dVar.f5136a;
            int i5 = tVar.f5170c - tVar.f5169b;
            if (j5 < i5) {
                t tVar2 = this.f5136a;
                t tVar3 = tVar2 != null ? tVar2.f5173g : null;
                if (tVar3 != null && tVar3.f5172e) {
                    if ((((long) tVar3.f5170c) + j5) - ((long) (tVar3.f5171d ? 0 : tVar3.f5169b)) <= 8192) {
                        tVar.d(tVar3, (int) j5);
                        dVar.f5137c -= j5;
                        this.f5137c += j5;
                        return;
                    }
                }
                int i6 = (int) j5;
                if (i6 <= 0 || i6 > i5) {
                    throw new IllegalArgumentException();
                }
                if (i6 >= 1024) {
                    tVarB = tVar.c();
                } else {
                    tVarB = u.b();
                    System.arraycopy(tVar.f5168a, tVar.f5169b, tVarB.f5168a, 0, i6);
                }
                tVarB.f5170c = tVarB.f5169b + i6;
                tVar.f5169b += i6;
                tVar.f5173g.b(tVarB);
                dVar.f5136a = tVarB;
            }
            t tVar4 = dVar.f5136a;
            long j6 = tVar4.f5170c - tVar4.f5169b;
            dVar.f5136a = tVar4.a();
            t tVar5 = this.f5136a;
            if (tVar5 == null) {
                this.f5136a = tVar4;
                tVar4.f5173g = tVar4;
                tVar4.f = tVar4;
            } else {
                tVar5.f5173g.b(tVar4);
                t tVar6 = tVar4.f5173g;
                if (tVar6 == tVar4) {
                    throw new IllegalStateException();
                }
                if (tVar6.f5172e) {
                    int i7 = tVar4.f5170c - tVar4.f5169b;
                    if (i7 <= (8192 - tVar6.f5170c) + (tVar6.f5171d ? 0 : tVar6.f5169b)) {
                        tVar4.d(tVar6, i7);
                        tVar4.a();
                        u.a(tVar4);
                    }
                }
            }
            dVar.f5137c -= j6;
            this.f5137c += j6;
            j5 -= j6;
        }
    }
}
