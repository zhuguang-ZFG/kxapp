package u4;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5161a = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f5162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5163d;

    public r(w wVar) {
        this.f5162c = wVar;
    }

    @Override // u4.e
    public final long I(x xVar) throws IOException {
        long j5 = 0;
        while (true) {
            long j6 = ((n) xVar).read(this.f5161a, 8192L);
            if (j6 == -1) {
                return j5;
            }
            j5 += j6;
            a();
        }
    }

    @Override // u4.e
    public final e N(int i5, int i6, byte[] bArr) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        this.f5161a.y(i5, i6, bArr);
        a();
        return this;
    }

    @Override // u4.e
    public final e T(long j5) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        this.f5161a.B(j5);
        a();
        return this;
    }

    @Override // u4.e
    public final d c() {
        return this.f5161a;
    }

    @Override // u4.e
    public final e f(g gVar) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        this.f5161a.z(gVar);
        a();
        return this;
    }

    @Override // u4.e, u4.w, java.io.Flushable
    public final void flush() {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        d dVar = this.f5161a;
        long j5 = dVar.f5137c;
        w wVar = this.f5162c;
        if (j5 > 0) {
            wVar.write(dVar, j5);
        }
        wVar.flush();
    }

    @Override // u4.e
    public final e g(long j5) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        this.f5161a.E(j5);
        a();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f5163d;
    }

    @Override // u4.w
    public final y timeout() {
        return this.f5162c.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f5162c + ")";
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f5161a.write(byteBuffer);
        a();
        return iWrite;
    }

    @Override // u4.e
    public final e write(byte[] bArr) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        d dVar = this.f5161a;
        dVar.getClass();
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        dVar.y(0, bArr.length, bArr);
        a();
        return this;
    }

    @Override // u4.w
    public final void write(d dVar, long j5) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        this.f5161a.write(dVar, j5);
        a();
    }

    @Override // u4.e
    public final e writeByte(int i5) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        this.f5161a.A(i5);
        a();
        return this;
    }

    @Override // u4.e
    public final e writeInt(int i5) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        this.f5161a.F(i5);
        a();
        return this;
    }

    @Override // u4.e
    public final e writeShort(int i5) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        this.f5161a.J(i5);
        a();
        return this;
    }

    @Override // u4.e
    public final e R(String str) {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        d dVar = this.f5161a;
        dVar.getClass();
        dVar.L(str, 0, str.length());
        a();
        return this;
    }

    public final e a() {
        if (this.f5163d) {
            throw new IllegalStateException("closed");
        }
        d dVar = this.f5161a;
        long j5 = dVar.f5137c;
        if (j5 == 0) {
            j5 = 0;
        } else {
            t tVar = dVar.f5136a.f5173g;
            int i5 = tVar.f5170c;
            if (i5 < 8192 && tVar.f5172e) {
                j5 -= (long) (i5 - tVar.f5169b);
            }
        }
        if (j5 > 0) {
            this.f5162c.write(dVar, j5);
        }
        return this;
    }

    @Override // u4.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        w wVar = this.f5162c;
        if (this.f5163d) {
            return;
        }
        try {
            d dVar = this.f5161a;
            long j5 = dVar.f5137c;
            if (j5 > 0) {
                wVar.write(dVar, j5);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            wVar.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f5163d = true;
        if (th == null) {
            return;
        }
        Charset charset = z.f5182a;
        throw th;
    }
}
