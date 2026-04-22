package t3;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3.e f4983a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4985d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4986e = false;

    public e(long j5, n nVar) {
        c.a.Z(nVar, "Session output buffer");
        this.f4983a = nVar;
        c.a.Y(j5);
        this.f4984c = j5;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4986e) {
            return;
        }
        this.f4986e = true;
        this.f4983a.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f4983a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i5) throws IOException {
        if (this.f4986e) {
            throw new IOException("Attempted write to closed stream.");
        }
        if (this.f4985d < this.f4984c) {
            this.f4983a.write(i5);
            this.f4985d++;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) throws IOException {
        if (this.f4986e) {
            throw new IOException("Attempted write to closed stream.");
        }
        long j5 = this.f4985d;
        long j6 = this.f4984c;
        if (j5 < j6) {
            long j7 = j6 - j5;
            if (i6 > j7) {
                i6 = (int) j7;
            }
            this.f4983a.write(bArr, i5, i6);
            this.f4985d += (long) i6;
        }
    }
}
