package t3;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3.e f4996a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4997c = false;

    public l(n nVar) {
        c.a.Z(nVar, "Session output buffer");
        this.f4996a = nVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4997c) {
            return;
        }
        this.f4997c = true;
        this.f4996a.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f4996a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i5) throws IOException {
        if (this.f4997c) {
            throw new IOException("Attempted write to closed stream.");
        }
        this.f4996a.write(i5);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) throws IOException {
        if (this.f4997c) {
            throw new IOException("Attempted write to closed stream.");
        }
        this.f4996a.write(bArr, i5, i6);
    }
}
