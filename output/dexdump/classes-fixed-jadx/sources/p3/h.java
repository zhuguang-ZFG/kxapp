package p3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import t2.p;
import t2.r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class h extends m3.a implements d3.j, y3.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f4313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f4314l;

    public h(String str, int i5, int i6, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, c3.c cVar, cz.msebera.android.httpclient.entity.d dVar, cz.msebera.android.httpclient.entity.d dVar2, u3.c<p> cVar2, u3.b<r> bVar) {
        super(i5, i6, charsetDecoder, charsetEncoder, cVar, dVar, dVar2, cVar2, bVar);
        this.f4313k = new ConcurrentHashMap();
    }

    @Override // y3.c
    public final void a(Object obj, String str) {
        this.f4313k.put(str, obj);
    }

    @Override // y3.c
    public final Object getAttribute(String str) {
        return this.f4313k.get(str);
    }

    @Override // d3.j
    public final Socket s() {
        return (Socket) this.f3879h.get();
    }

    @Override // t2.i
    public void shutdown() throws IOException {
        this.f4314l = true;
        Socket socket = (Socket) this.f3879h.getAndSet(null);
        if (socket != null) {
            try {
                socket.setSoLinger(true, 0);
            } catch (IOException unused) {
            } catch (Throwable th) {
                socket.close();
                throw th;
            }
            socket.close();
        }
    }

    @Override // d3.j
    public final void H(Socket socket) throws IOException {
        if (this.f4314l) {
            socket.close();
            throw new InterruptedIOException("Connection already shutdown");
        }
        c.a.Z(socket, "Socket");
        this.f3879h.set(socket);
        this.f3874a.f5003g = null;
        this.f3875c.f5012e = null;
    }

    @Override // d3.j
    public final SSLSession O() {
        Socket socket = (Socket) this.f3879h.get();
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getSession();
        }
        return null;
    }
}
