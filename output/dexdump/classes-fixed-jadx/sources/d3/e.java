package d3;

import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f2958a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s3.g f2960d;

    public e(InputStream inputStream, s3.g gVar) {
        c.a.Z(inputStream, "Wrapped stream");
        this.f2958a = inputStream;
        this.f2959c = false;
        this.f2960d = gVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        if (!d()) {
            return 0;
        }
        try {
            return this.f2958a.available();
        } catch (IOException e5) {
            a();
            throw e5;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2959c = true;
        InputStream inputStream = this.f2958a;
        if (inputStream != null) {
            try {
                s3.g gVar = this.f2960d;
                if (gVar != null) {
                    try {
                        s3.b bVar = gVar.f4848a;
                        z = (bVar == null || bVar.f4833i) ? false : true;
                        try {
                            inputStream.close();
                            gVar.b();
                        } catch (SocketException e5) {
                            if (z) {
                                throw e5;
                            }
                        }
                        z = false;
                    } finally {
                        gVar.a();
                    }
                }
                if (z) {
                    this.f2958a.close();
                }
            } finally {
                this.f2958a = null;
            }
        }
    }

    public final boolean d() throws IOException {
        if (this.f2959c) {
            throw new IOException("Attempted read on closed stream.");
        }
        return this.f2958a != null;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!d()) {
            return -1;
        }
        try {
            int i5 = this.f2958a.read();
            b(i5);
            return i5;
        } catch (IOException e5) {
            a();
            throw e5;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) throws IOException {
        if (!d()) {
            return -1;
        }
        try {
            int i7 = this.f2958a.read(bArr, i5, i6);
            b(i7);
            return i7;
        } catch (IOException e5) {
            a();
            throw e5;
        }
    }

    public final void a() {
        boolean z5;
        if (this.f2958a != null) {
            try {
                s3.g gVar = this.f2960d;
                if (gVar != null) {
                    gVar.a();
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    this.f2958a.close();
                }
            } finally {
                this.f2958a = null;
            }
        }
    }

    public final void b(int i5) {
        boolean z5;
        InputStream inputStream = this.f2958a;
        if (inputStream == null || i5 >= 0) {
            return;
        }
        try {
            s3.g gVar = this.f2960d;
            if (gVar != null) {
                gVar.getClass();
                try {
                    inputStream.close();
                    gVar.b();
                    gVar.a();
                    z5 = false;
                } catch (Throwable th) {
                    gVar.a();
                    throw th;
                }
            } else {
                z5 = true;
            }
            if (z5) {
                this.f2958a.close();
            }
        } finally {
            this.f2958a = null;
        }
    }
}
