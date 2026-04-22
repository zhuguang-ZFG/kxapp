package n3;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f3949a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f3951d;

    public g(MessageDigest messageDigest) {
        this.f3949a = messageDigest;
        messageDigest.reset();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f3950c) {
            return;
        }
        this.f3950c = true;
        this.f3951d = this.f3949a.digest();
        super.close();
    }

    @Override // java.io.OutputStream
    public final void write(int i5) throws IOException {
        if (this.f3950c) {
            throw new IOException("Stream has been already closed");
        }
        this.f3949a.update((byte) i5);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) throws IOException {
        if (this.f3950c) {
            throw new IOException("Stream has been already closed");
        }
        this.f3949a.update(bArr, i5, i6);
    }
}
