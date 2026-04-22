package t3;

import java.io.InputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3.d f4994a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4995c = false;

    public k(m mVar) {
        c.a.Z(mVar, "Session input buffer");
        this.f4994a = mVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        u3.d dVar = this.f4994a;
        if (dVar instanceof u3.a) {
            return ((u3.a) dVar).length();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4995c = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f4995c) {
            return -1;
        }
        return this.f4994a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        if (this.f4995c) {
            return -1;
        }
        return this.f4994a.read(bArr, i5, i6);
    }
}
