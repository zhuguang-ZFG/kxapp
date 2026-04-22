package t3;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import t2.f0;
import t2.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3.d f4967a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a4.b f4968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c3.c f4969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4970e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4972h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4973i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t2.e[] f4974j = new t2.e[0];

    public b(m mVar, c3.c cVar) {
        c.a.Z(mVar, "Session input buffer");
        this.f4967a = mVar;
        this.f4971g = 0;
        this.f4968c = new a4.b(16);
        this.f4969d = cVar == null ? c3.c.f1982d : cVar;
        this.f4970e = 1;
    }

    @Override // java.io.InputStream
    public final int available() {
        u3.d dVar = this.f4967a;
        if (dVar instanceof u3.a) {
            return Math.min(((u3.a) dVar).length(), this.f - this.f4971g);
        }
        return 0;
    }

    public final void b() throws v, t2.a {
        if (this.f4970e == Integer.MAX_VALUE) {
            throw new v("Corrupt data stream");
        }
        try {
            int iA = a();
            this.f = iA;
            if (iA < 0) {
                throw new v("Negative chunk size");
            }
            this.f4970e = 2;
            this.f4971g = 0;
            if (iA == 0) {
                this.f4972h = true;
                d();
            }
        } catch (v e5) {
            this.f4970e = Integer.MAX_VALUE;
            throw e5;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f4973i) {
            throw new IOException("Attempted read from closed stream.");
        }
        if (this.f4972h) {
            return -1;
        }
        if (this.f4970e != 2) {
            b();
            if (this.f4972h) {
                return -1;
            }
        }
        int i5 = this.f4967a.read();
        if (i5 != -1) {
            int i6 = this.f4971g + 1;
            this.f4971g = i6;
            if (i6 >= this.f) {
                this.f4970e = 3;
            }
        }
        return i5;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) throws IOException {
        if (this.f4973i) {
            throw new IOException("Attempted read from closed stream.");
        }
        if (this.f4972h) {
            return -1;
        }
        if (this.f4970e != 2) {
            b();
            if (this.f4972h) {
                return -1;
            }
        }
        int i7 = this.f4967a.read(bArr, i5, Math.min(i6, this.f - this.f4971g));
        if (i7 != -1) {
            int i8 = this.f4971g + i7;
            this.f4971g = i8;
            if (i8 >= this.f) {
                this.f4970e = 3;
            }
            return i7;
        }
        this.f4972h = true;
        throw new f0("Truncated chunk ( expected size: " + this.f + "; actual size: " + this.f4971g + ")");
    }

    public final int a() throws v, t2.a {
        int i5 = this.f4970e;
        u3.d dVar = this.f4967a;
        a4.b bVar = this.f4968c;
        if (i5 != 1) {
            if (i5 != 3) {
                throw new IllegalStateException("Inconsistent codec state");
            }
            bVar.f69c = 0;
            if (dVar.a(bVar) == -1) {
                throw new v("CRLF expected at end of chunk");
            }
            if (!(bVar.f69c == 0)) {
                throw new v("Unexpected content at the end of chunk");
            }
            this.f4970e = 1;
        }
        bVar.f69c = 0;
        if (dVar.a(bVar) == -1) {
            throw new t2.a("Premature end of chunk coded message body: closing chunk expected");
        }
        int iG = bVar.g(59, 0, bVar.f69c);
        if (iG < 0) {
            iG = bVar.f69c;
        }
        try {
            return Integer.parseInt(bVar.i(0, iG), 16);
        } catch (NumberFormatException unused) {
            throw new v("Bad chunk header");
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4973i) {
            return;
        }
        try {
            if (!this.f4972h && this.f4970e != Integer.MAX_VALUE) {
                do {
                } while (read(new byte[2048], 0, 2048) >= 0);
            }
        } finally {
            this.f4972h = true;
            this.f4973i = true;
        }
    }

    public final void d() throws v {
        try {
            u3.d dVar = this.f4967a;
            c3.c cVar = this.f4969d;
            this.f4974j = a.b(dVar, cVar.f1984c, cVar.f1983a, v3.h.f5339b, new ArrayList());
        } catch (t2.l e5) {
            v vVar = new v("Invalid footer: " + e5.getMessage());
            vVar.initCause(e5);
            throw vVar;
        }
    }
}
