package u4;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class s implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5164a = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f5165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5166d;

    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            s sVar = s.this;
            if (sVar.f5166d) {
                throw new IOException("closed");
            }
            return (int) Math.min(sVar.f5164a.f5137c, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            s.this.close();
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            s sVar = s.this;
            if (sVar.f5166d) {
                throw new IOException("closed");
            }
            d dVar = sVar.f5164a;
            if (dVar.f5137c == 0 && sVar.f5165c.read(dVar, 8192L) == -1) {
                return -1;
            }
            return sVar.f5164a.readByte() & 255;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i5, int i6) throws IOException {
            s sVar = s.this;
            if (sVar.f5166d) {
                throw new IOException("closed");
            }
            z.a(bArr.length, i5, i6);
            d dVar = sVar.f5164a;
            if (dVar.f5137c == 0 && sVar.f5165c.read(dVar, 8192L) == -1) {
                return -1;
            }
            return sVar.f5164a.read(bArr, i5, i6);
        }

        public final String toString() {
            return s.this + ".inputStream()";
        }
    }

    public s(x xVar) {
        if (xVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f5165c = xVar;
    }

    @Override // u4.f
    public final void Q(long j5) throws EOFException {
        if (!d(j5)) {
            throw new EOFException();
        }
    }

    @Override // u4.f
    public final long U() throws EOFException {
        d dVar;
        byte bD;
        Q(1L);
        int i5 = 0;
        while (true) {
            int i6 = i5 + 1;
            boolean zD = d(i6);
            dVar = this.f5164a;
            if (!zD) {
                break;
            }
            bD = dVar.d(i5);
            if ((bD < 48 || bD > 57) && ((bD < 97 || bD > 102) && (bD < 65 || bD > 70))) {
                break;
            }
            i5 = i6;
        }
        if (i5 == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bD)));
        }
        return dVar.U();
    }

    @Override // u4.f
    public final String V(Charset charset) {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        x xVar = this.f5165c;
        d dVar = this.f5164a;
        dVar.I(xVar);
        return dVar.V(charset);
    }

    @Override // u4.f
    public final InputStream W() {
        return new a();
    }

    public final long a(byte b6, long j5, long j6) {
        if (this.f5166d) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        if (j6 < 0) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", 0L, Long.valueOf(j6)));
        }
        while (jMax < j6) {
            long jE = this.f5164a.e(b6, jMax, j6);
            if (jE != -1) {
                return jE;
            }
            d dVar = this.f5164a;
            long j7 = dVar.f5137c;
            if (j7 >= j6 || this.f5165c.read(dVar, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j7);
        }
        return -1L;
    }

    @Override // u4.f, u4.e
    public final d c() {
        return this.f5164a;
    }

    @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f5166d) {
            return;
        }
        this.f5166d = true;
        this.f5165c.close();
        this.f5164a.a();
    }

    public final boolean d(long j5) {
        d dVar;
        if (j5 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j5);
        }
        if (this.f5166d) {
            throw new IllegalStateException("closed");
        }
        do {
            dVar = this.f5164a;
            if (dVar.f5137c >= j5) {
                return true;
            }
        } while (this.f5165c.read(dVar, 8192L) != -1);
        return false;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f5166d;
    }

    @Override // u4.f
    public final g j(long j5) throws EOFException {
        Q(j5);
        return this.f5164a.j(j5);
    }

    @Override // u4.f
    public final int p(q qVar) throws EOFException {
        d dVar;
        if (this.f5166d) {
            throw new IllegalStateException("closed");
        }
        do {
            dVar = this.f5164a;
            int iU = dVar.u(qVar, true);
            if (iU == -1) {
                return -1;
            }
            if (iU != -2) {
                dVar.skip(qVar.f5159a[iU].j());
                return iU;
            }
        } while (this.f5165c.read(dVar, 8192L) != -1);
        return -1;
    }

    @Override // u4.f
    public final String q() {
        return G(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        d dVar = this.f5164a;
        if (dVar.f5137c == 0 && this.f5165c.read(dVar, 8192L) == -1) {
            return -1;
        }
        return dVar.read(byteBuffer);
    }

    @Override // u4.x
    public final long read(d dVar, long j5) {
        if (dVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j5 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j5);
        }
        if (this.f5166d) {
            throw new IllegalStateException("closed");
        }
        d dVar2 = this.f5164a;
        if (dVar2.f5137c == 0 && this.f5165c.read(dVar2, 8192L) == -1) {
            return -1L;
        }
        return dVar2.read(dVar, Math.min(j5, dVar2.f5137c));
    }

    @Override // u4.f
    public final byte readByte() throws EOFException {
        Q(1L);
        return this.f5164a.readByte();
    }

    @Override // u4.f
    public final int readInt() throws EOFException {
        Q(4L);
        return this.f5164a.readInt();
    }

    @Override // u4.f
    public final short readShort() throws EOFException {
        Q(2L);
        return this.f5164a.readShort();
    }

    @Override // u4.f
    public final byte[] t() {
        x xVar = this.f5165c;
        d dVar = this.f5164a;
        dVar.I(xVar);
        return dVar.t();
    }

    @Override // u4.x
    public final y timeout() {
        return this.f5165c.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f5165c + ")";
    }

    @Override // u4.f
    public final boolean x() {
        if (this.f5166d) {
            throw new IllegalStateException("closed");
        }
        d dVar = this.f5164a;
        return dVar.x() && this.f5165c.read(dVar, 8192L) == -1;
    }

    @Override // u4.f
    public final String G(long j5) throws EOFException {
        if (j5 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j5);
        }
        long j6 = j5 == Long.MAX_VALUE ? Long.MAX_VALUE : j5 + 1;
        long jA = a((byte) 10, 0L, j6);
        d dVar = this.f5164a;
        if (jA != -1) {
            return dVar.r(jA);
        }
        if (j6 < Long.MAX_VALUE && d(j6) && dVar.d(j6 - 1) == 13 && d(1 + j6) && dVar.d(j6) == 10) {
            return dVar.r(j6);
        }
        d dVar2 = new d();
        dVar.b(dVar2, 0L, Math.min(32L, dVar.f5137c));
        throw new EOFException("\\n not found: limit=" + Math.min(dVar.f5137c, j5) + " content=" + new g(dVar2.t()).f() + (char) 8230);
    }

    public final void b(byte[] bArr) throws EOFException {
        d dVar = this.f5164a;
        int i5 = 0;
        try {
            Q(bArr.length);
            dVar.getClass();
            while (i5 < bArr.length) {
                int i6 = dVar.read(bArr, i5, bArr.length - i5);
                if (i6 == -1) {
                    throw new EOFException();
                }
                i5 += i6;
            }
        } catch (EOFException e5) {
            while (true) {
                long j5 = dVar.f5137c;
                if (j5 <= 0) {
                    throw e5;
                }
                int i7 = dVar.read(bArr, i5, (int) j5);
                if (i7 == -1) {
                    throw new AssertionError();
                }
                i5 += i7;
            }
        }
    }

    @Override // u4.f
    public final void skip(long j5) throws EOFException {
        if (this.f5166d) {
            throw new IllegalStateException("closed");
        }
        while (j5 > 0) {
            d dVar = this.f5164a;
            if (dVar.f5137c == 0 && this.f5165c.read(dVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j5, dVar.f5137c);
            dVar.skip(jMin);
            j5 -= jMin;
        }
    }
}
