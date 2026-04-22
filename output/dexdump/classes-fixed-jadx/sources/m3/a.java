package m3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import cz.msebera.android.httpclient.entity.d;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import t2.a0;
import t2.e;
import t2.h;
import t2.i;
import t2.n;
import t2.p;
import t2.r;
import t2.z;
import t3.f;
import t3.g;
import t3.j;
import t3.k;
import t3.l;
import t3.m;
import v3.q;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a implements h, i, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f3874a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t3.n f3875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c3.c f3876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.a f3877e;
    public final d f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f3878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f3879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t3.a f3880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f3881j;

    public a(int i5, int i6, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, c3.c cVar, d dVar, d dVar2, u3.c<p> cVar2, u3.b<r> bVar) {
        c.a.e0(i5, "Buffer size");
        c.a aVar = new c.a();
        c.a aVar2 = new c.a();
        m mVar = new m(aVar, i5, cVar != null ? cVar : c3.c.f1982d, charsetDecoder);
        this.f3874a = mVar;
        t3.n nVar = new t3.n(aVar2, i5, i6, charsetEncoder);
        this.f3875c = nVar;
        this.f3876d = cVar;
        this.f3877e = new c.a();
        this.f = dVar == null ? c.a.R : dVar;
        this.f3878g = dVar2 == null ? d2.b.f2910a : dVar2;
        this.f3879h = new AtomicReference();
        if (cVar2 == null) {
            g gVar = g.f4987a;
        }
        this.f3881j = new f(nVar, v.a.f);
        this.f3880i = (bVar == null ? t3.i.f4990c : bVar).a(mVar, cVar);
    }

    @Override // t2.n
    public final InetAddress M() {
        Socket socket = (Socket) this.f3879h.get();
        if (socket != null) {
            return socket.getInetAddress();
        }
        return null;
    }

    @Override // t2.i
    public final boolean X() {
        if (!isOpen()) {
            return true;
        }
        try {
        } catch (SocketTimeoutException unused) {
        } catch (IOException unused2) {
            return true;
        }
        return e(1) < 0;
    }

    public final int e(int i5) throws SocketException {
        Socket socket = (Socket) this.f3879h.get();
        int soTimeout = socket.getSoTimeout();
        try {
            socket.setSoTimeout(i5);
            return this.f3874a.c();
        } finally {
            socket.setSoTimeout(soTimeout);
        }
    }

    public InputStream h(Socket socket) {
        return socket.getInputStream();
    }

    @Override // t2.i
    public final void i(int i5) {
        Socket socket = (Socket) this.f3879h.get();
        if (socket != null) {
            try {
                socket.setSoTimeout(i5);
            } catch (SocketException unused) {
            }
        }
    }

    @Override // t2.i
    public final boolean isOpen() {
        return this.f3879h.get() != null;
    }

    public OutputStream k(Socket socket) {
        return socket.getOutputStream();
    }

    public void o(p pVar) {
    }

    public void r(r rVar) {
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        Socket socket = (Socket) this.f3879h.get();
        if (socket == null) {
            return "[Not bound]";
        }
        StringBuilder sb = new StringBuilder();
        SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        SocketAddress localSocketAddress = socket.getLocalSocketAddress();
        if (remoteSocketAddress != null && localSocketAddress != null) {
            c.a.C(sb, localSocketAddress);
            sb.append("<->");
            c.a.C(sb, remoteSocketAddress);
        }
        return sb.toString();
    }

    @Override // t2.n
    public final int w() {
        Socket socket = (Socket) this.f3879h.get();
        if (socket != null) {
            return socket.getPort();
        }
        return -1;
    }

    @Override // t2.i, java.io.Closeable, java.lang.AutoCloseable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void close() throws IOException {
        Socket socket = (Socket) this.f3879h.getAndSet(null);
        if (socket != null) {
            try {
                m mVar = this.f3874a;
                mVar.f5004h = 0;
                mVar.f5005i = 0;
                this.f3875c.flush();
                try {
                    try {
                        socket.shutdownOutput();
                    } catch (IOException unused) {
                    }
                    socket.shutdownInput();
                } catch (IOException | UnsupportedOperationException unused2) {
                }
            } finally {
                socket.close();
            }
        }
    }

    public final void d() {
        Socket socket = (Socket) this.f3879h.get();
        c.a.o("Connection is not open", socket != null);
        m mVar = this.f3874a;
        if (!(mVar.f5003g != null)) {
            mVar.f5003g = h(socket);
        }
        t3.n nVar = this.f3875c;
        if (nVar.f5012e != null) {
            return;
        }
        nVar.f5012e = k(socket);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    @Override // t2.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(r rVar) {
        e eVarJ;
        e eVarJ2;
        c.a.Z(rVar, "HTTP response");
        d();
        cz.msebera.android.httpclient.entity.b bVar = new cz.msebera.android.httpclient.entity.b();
        long jB = this.f.b(rVar);
        m mVar = this.f3874a;
        InputStream bVar2 = jB == -2 ? new t3.b(mVar, this.f3876d) : jB == -1 ? new k(mVar) : jB == 0 ? j.f4993a : new t3.d(jB, mVar);
        if (jB != -2) {
            bVar.f2844d = false;
            if (jB != -1) {
                bVar.f = jB;
            }
            bVar.f2845e = bVar2;
            eVarJ = rVar.J(HttpHeaders.CONTENT_TYPE);
            if (eVarJ != null) {
                bVar.f2842a = eVarJ;
            }
            eVarJ2 = rVar.J(HttpHeaders.CONTENT_ENCODING);
            if (eVarJ2 != null) {
                bVar.f2843c = eVarJ2;
            }
            rVar.b(bVar);
        }
        bVar.f2844d = true;
        bVar.f = -1L;
        bVar.f2845e = bVar2;
        eVarJ = rVar.J(HttpHeaders.CONTENT_TYPE);
        if (eVarJ != null) {
        }
        eVarJ2 = rVar.J(HttpHeaders.CONTENT_ENCODING);
        if (eVarJ2 != null) {
        }
        rVar.b(bVar);
    }

    @Override // t2.h
    public final void C(t2.k kVar) throws IOException {
        OutputStream eVar;
        d();
        t2.j jVarE = kVar.e();
        if (jVarE == null) {
            return;
        }
        long jB = this.f3878g.b(kVar);
        t3.n nVar = this.f3875c;
        if (jB == -2) {
            eVar = new t3.c(nVar);
        } else if (jB == -1) {
            eVar = new l(nVar);
        } else {
            eVar = new t3.e(jB, nVar);
        }
        jVarE.writeTo(eVar);
        eVar.close();
    }

    @Override // t2.h
    public final r D() throws a0 {
        d();
        t3.a aVar = this.f3880i;
        int i5 = aVar.f4966e;
        u3.d dVar = aVar.f4962a;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("Inconsistent parser state");
            }
        } else {
            try {
                aVar.f = aVar.a(dVar);
                aVar.f4966e = 1;
            } catch (z e5) {
                throw new a0(e5.getMessage(), e5);
            }
        }
        c3.c cVar = aVar.f4963b;
        int i6 = cVar.f1984c;
        ArrayList arrayList = aVar.f4964c;
        aVar.f.B(t3.a.b(dVar, i6, cVar.f1983a, aVar.f4965d, arrayList));
        T t = aVar.f;
        aVar.f = null;
        arrayList.clear();
        aVar.f4966e = 0;
        r rVar = (r) t;
        r(rVar);
        if (rVar.S().b() >= 200) {
            this.f3877e.getClass();
        }
        return rVar;
    }

    @Override // t2.h
    public final void flush() throws IOException {
        d();
        this.f3875c.flush();
    }

    @Override // t2.h
    public final boolean l(int i5) throws SocketException {
        d();
        try {
            m mVar = this.f3874a;
            if (mVar.e()) {
                return true;
            }
            e(i5);
            return mVar.e();
        } catch (SocketTimeoutException unused) {
            return false;
        }
    }

    @Override // t2.h
    public final void n(p pVar) {
        d();
        f fVar = this.f3881j;
        fVar.getClass();
        fVar.e(pVar);
        t2.g gVarL = pVar.L();
        while (true) {
            boolean zHasNext = gVarL.hasNext();
            Object obj = fVar.f3392a;
            if (zHasNext) {
                e eVarB = gVarL.b();
                ((u3.e) obj).b(((v.a) ((q) fVar.f3394c)).e((a4.b) fVar.f3393b, eVarB));
            } else {
                a4.b bVar = (a4.b) fVar.f3393b;
                bVar.f69c = 0;
                ((u3.e) obj).b(bVar);
                o(pVar);
                this.f3877e.getClass();
                return;
            }
        }
    }
}
