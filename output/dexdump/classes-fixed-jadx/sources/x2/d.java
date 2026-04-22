package x2;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f6003a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f6004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InputStream f6005d;

    public d(InputStream inputStream, c cVar) {
        this.f6003a = inputStream;
        this.f6004c = cVar;
    }

    public final void a() {
        if (this.f6005d == null) {
            this.f6005d = this.f6004c.a(this.f6003a);
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        a();
        return this.f6005d.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.f6003a;
        try {
            InputStream inputStream2 = this.f6005d;
            if (inputStream2 != null) {
                inputStream2.close();
            }
        } finally {
            inputStream.close();
        }
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public final int read() {
        a();
        return this.f6005d.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        a();
        return this.f6005d.read(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        a();
        return this.f6005d.read(bArr, i5, i6);
    }

    @Override // java.io.InputStream
    public final long skip(long j5) {
        a();
        return this.f6005d.skip(j5);
    }
}
