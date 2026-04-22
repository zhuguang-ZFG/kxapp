package p3;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import t2.p;
import t2.r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i extends h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c.a f4315m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c.a f4316n;
    public final m o;

    public i(String str, c.a aVar, c.a aVar2, c.a aVar3, int i5, int i6, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, c3.c cVar, cz.msebera.android.httpclient.entity.d dVar, cz.msebera.android.httpclient.entity.d dVar2, u3.c<p> cVar2, u3.b<r> bVar) {
        super(str, i5, i6, charsetDecoder, charsetEncoder, cVar, dVar, dVar2, cVar2, bVar);
        this.f4315m = aVar;
        this.f4316n = aVar2;
        this.o = new m(aVar3, str);
    }

    @Override // m3.a, t2.i, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f4315m.getClass();
        close();
    }

    @Override // m3.a
    public final void o(p pVar) {
        this.f4316n.getClass();
    }

    @Override // m3.a
    public final void r(r rVar) {
        if (rVar != null) {
            this.f4316n.getClass();
        }
    }

    @Override // p3.h, t2.i
    public final void shutdown() throws IOException {
        this.f4315m.getClass();
        super.shutdown();
    }

    @Override // m3.a
    public final InputStream h(Socket socket) throws IOException {
        InputStream inputStream = socket.getInputStream();
        ((c.a) this.o.f4335a).getClass();
        return inputStream;
    }

    @Override // m3.a
    public final OutputStream k(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        ((c.a) this.o.f4335a).getClass();
        return outputStream;
    }
}
