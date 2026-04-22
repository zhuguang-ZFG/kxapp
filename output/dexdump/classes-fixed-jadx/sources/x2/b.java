package x2;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6001a;

    public static class a extends InflaterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6002a;

        public a(PushbackInputStream pushbackInputStream, Inflater inflater) {
            super(pushbackInputStream, inflater);
            this.f6002a = false;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f6002a) {
                return;
            }
            this.f6002a = true;
            ((InflaterInputStream) this).inf.end();
            super.close();
        }
    }

    public b(InputStream inputStream) throws IOException {
        int iInflate;
        byte[] bArr = new byte[6];
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 6);
        int i5 = pushbackInputStream.read(bArr);
        if (i5 == -1) {
            throw new IOException("Unable to read the response");
        }
        byte[] bArr2 = new byte[1];
        Inflater inflater = new Inflater();
        while (true) {
            try {
                try {
                    iInflate = inflater.inflate(bArr2);
                    if (iInflate != 0) {
                        break;
                    }
                    if (inflater.finished()) {
                        throw new IOException("Unable to read the response");
                    }
                    if (inflater.needsDictionary()) {
                        break;
                    } else if (inflater.needsInput()) {
                        inflater.setInput(bArr);
                    }
                } catch (DataFormatException unused) {
                    pushbackInputStream.unread(bArr, 0, i5);
                    this.f6001a = new a(pushbackInputStream, new Inflater(true));
                }
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        }
        if (iInflate == -1) {
            throw new IOException("Unable to read the response");
        }
        pushbackInputStream.unread(bArr, 0, i5);
        this.f6001a = new a(pushbackInputStream, new Inflater());
        inflater.end();
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f6001a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f6001a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i5) {
        this.f6001a.mark(i5);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f6001a.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() {
        return this.f6001a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return this.f6001a.read(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        return this.f6001a.read(bArr, i5, i6);
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        this.f6001a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j5) {
        return this.f6001a.skip(j5);
    }
}
