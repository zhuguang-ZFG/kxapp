package t3;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4979a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4980c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4981d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u3.d f4982e;

    public d(long j5, m mVar) {
        this.f4982e = null;
        c.a.Z(mVar, "Session input buffer");
        this.f4982e = mVar;
        c.a.Y(j5);
        this.f4979a = j5;
    }

    @Override // java.io.InputStream
    public final int available() {
        u3.d dVar = this.f4982e;
        if (dVar instanceof u3.a) {
            return Math.min(((u3.a) dVar).length(), (int) (this.f4979a - this.f4980c));
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f4981d) {
            throw new IOException("Attempted read from closed stream.");
        }
        long j5 = this.f4980c;
        long j6 = this.f4979a;
        if (j5 >= j6) {
            return -1;
        }
        int i5 = this.f4982e.read();
        if (i5 != -1) {
            this.f4980c++;
        } else if (this.f4980c < j6) {
            throw new t2.a("Premature end of Content-Length delimited message body (expected: " + j6 + "; received: " + this.f4980c);
        }
        return i5;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) throws IOException {
        if (this.f4981d) {
            throw new IOException("Attempted read from closed stream.");
        }
        long j5 = this.f4980c;
        long j6 = this.f4979a;
        if (j5 >= j6) {
            return -1;
        }
        if (((long) i6) + j5 > j6) {
            i6 = (int) (j6 - j5);
        }
        int i7 = this.f4982e.read(bArr, i5, i6);
        if (i7 != -1 || this.f4980c >= j6) {
            if (i7 > 0) {
                this.f4980c += (long) i7;
            }
            return i7;
        }
        throw new t2.a("Premature end of Content-Length delimited message body (expected: " + j6 + "; received: " + this.f4980c);
    }

    @Override // java.io.InputStream
    public final long skip(long j5) {
        int i5;
        if (j5 <= 0) {
            return 0L;
        }
        byte[] bArr = new byte[2048];
        long jMin = Math.min(j5, this.f4979a - this.f4980c);
        long j6 = 0;
        while (jMin > 0 && (i5 = read(bArr, 0, (int) Math.min(2048L, jMin))) != -1) {
            long j7 = i5;
            j6 += j7;
            jMin -= j7;
        }
        return j6;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4981d) {
            return;
        }
        try {
            if (this.f4980c < this.f4979a) {
                do {
                } while (read(new byte[2048], 0, 2048) >= 0);
            }
        } finally {
            this.f4981d = true;
        }
    }
}
