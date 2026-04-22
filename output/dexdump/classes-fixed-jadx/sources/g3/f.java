package g3;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import t2.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements f3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f3272a = new c.a(f.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SSLSocketFactory f3273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HostnameVerifier f3274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f3275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f3276e;

    static {
        int i5 = b.f3262c;
        int i6 = c.f3263c;
        int i7 = g.f3277c;
    }

    @Override // f3.a
    public final Socket a() {
        return SocketFactory.getDefault().createSocket();
    }

    @Override // f3.a
    public final Socket b(int i5, Socket socket, m mVar, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, y3.c cVar) throws IOException {
        c.a aVar = this.f3272a;
        c.a.Z(mVar, "HTTP host");
        if (inetSocketAddress2 != null) {
            socket.bind(inetSocketAddress2);
        }
        if (i5 > 0) {
            try {
                if (socket.getSoTimeout() == 0) {
                    socket.setSoTimeout(i5);
                }
            } catch (IOException e5) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
                throw e5;
            }
        }
        aVar.getClass();
        socket.connect(inetSocketAddress, i5);
        boolean z5 = socket instanceof SSLSocket;
        String str = mVar.f4955a;
        if (!z5) {
            return c(socket, str, inetSocketAddress.getPort());
        }
        SSLSocket sSLSocket = (SSLSocket) socket;
        sSLSocket.startHandshake();
        d(sSLSocket, str);
        return socket;
    }

    @Override // f3.b
    public final SSLSocket c(Socket socket, String str, int i5) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f3273b.createSocket(socket, str, i5, true);
        String[] strArr = this.f3275d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        } else {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            ArrayList arrayList = new ArrayList(enabledProtocols.length);
            for (String str2 : enabledProtocols) {
                if (!str2.startsWith("SSL")) {
                    arrayList.add(str2);
                }
            }
            if (!arrayList.isEmpty()) {
                sSLSocket.setEnabledProtocols((String[]) arrayList.toArray(new String[arrayList.size()]));
            }
        }
        String[] strArr2 = this.f3276e;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
        this.f3272a.getClass();
        sSLSocket.startHandshake();
        d(sSLSocket, str);
        return sSLSocket;
    }

    public final void d(SSLSocket sSLSocket, String str) throws IOException {
        try {
            SSLSession session = sSLSocket.getSession();
            if (session == null) {
                sSLSocket.getInputStream().available();
                session = sSLSocket.getSession();
                if (session == null) {
                    sSLSocket.startHandshake();
                    session = sSLSocket.getSession();
                }
            }
            if (session == null) {
                throw new SSLHandshakeException("SSL session not available");
            }
            this.f3272a.getClass();
            if (this.f3274c.verify(str, session)) {
                return;
            }
            throw new SSLPeerUnverifiedException("Host name '" + str + "' does not match the certificate subject provided by the peer (" + ((X509Certificate) session.getPeerCertificates()[0]).getSubjectX500Principal().toString() + ")");
        } catch (IOException e5) {
            try {
                sSLSocket.close();
            } catch (Exception unused) {
            }
            throw e5;
        }
    }

    public f(SSLSocketFactory sSLSocketFactory, d dVar) {
        c.a.Z(sSLSocketFactory, "SSL socket factory");
        this.f3273b = sSLSocketFactory;
        this.f3275d = null;
        this.f3276e = null;
        this.f3274c = dVar;
    }
}
