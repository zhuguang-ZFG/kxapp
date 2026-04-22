package n4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import k4.b0;
import k4.n;
import k4.o;
import k4.u;
import k4.v;
import k4.x;
import k4.z;
import p4.a;
import q4.f;
import q4.q;
import u4.p;
import u4.r;
import u4.s;
import u4.y;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends f.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f4029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f4030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Socket f4031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Socket f4032e;
    public o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v f4033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q4.f f4034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f4035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r f4036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4040n;
    public int o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f4041p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4042q = Long.MAX_VALUE;

    public e(f fVar, b0 b0Var) {
        this.f4029b = fVar;
        this.f4030c = b0Var;
    }

    @Override // q4.f.d
    public final void a(q4.f fVar) {
        synchronized (this.f4029b) {
            this.o = fVar.e();
        }
    }

    @Override // q4.f.d
    public final void b(q qVar) {
        qVar.c(5, null);
    }

    public final void i() {
        synchronized (this.f4029b) {
            this.f4037k = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c2 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i5, int i6, int i7, int i8, boolean z5, n nVar) throws Throwable {
        boolean z6;
        b0 b0Var;
        if (this.f4033g != null) {
            throw new IllegalStateException("already connected");
        }
        k4.a aVar = this.f4030c.f3581a;
        List<k4.i> list = aVar.f;
        b bVar = new b(list);
        if (aVar.f3570i == null) {
            if (!list.contains(k4.i.f)) {
                throw new g(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f4030c.f3581a.f3563a.f3672d;
            if (!r4.f.f4775a.l(str)) {
                throw new g(new UnknownServiceException(androidx.activity.b.l("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (aVar.f3567e.contains(v.H2_PRIOR_KNOWLEDGE)) {
            throw new g(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        g gVar = null;
        do {
            z6 = false;
            try {
                b0 b0Var2 = this.f4030c;
                if (b0Var2.f3581a.f3570i != null && b0Var2.f3582b.type() == Proxy.Type.HTTP) {
                    e(i5, i6, i7, nVar);
                    if (this.f4031d == null) {
                    }
                    b0Var = this.f4030c;
                    if (!(b0Var.f3581a.f3570i == null && b0Var.f3582b.type() == Proxy.Type.HTTP) && this.f4031d == null) {
                        throw new g(new ProtocolException("Too many tunnel connections attempted: 21"));
                    }
                    if (this.f4034h == null) {
                        synchronized (this.f4029b) {
                            this.o = this.f4034h.e();
                        }
                        return;
                    }
                    return;
                }
                d(i5, i6, nVar);
                f(bVar, i8, nVar);
                InetSocketAddress inetSocketAddress = this.f4030c.f3583c;
                nVar.getClass();
                b0Var = this.f4030c;
                if (!(b0Var.f3581a.f3570i == null && b0Var.f3582b.type() == Proxy.Type.HTTP)) {
                }
                if (this.f4034h == null) {
                }
            } catch (IOException e5) {
                l4.e.e(this.f4032e);
                l4.e.e(this.f4031d);
                this.f4032e = null;
                this.f4031d = null;
                this.f4035i = null;
                this.f4036j = null;
                this.f = null;
                this.f4033g = null;
                this.f4034h = null;
                InetSocketAddress inetSocketAddress2 = this.f4030c.f3583c;
                nVar.getClass();
                if (gVar == null) {
                    gVar = new g(e5);
                } else {
                    IOException iOException = gVar.f4049a;
                    Method method = l4.e.f3830k;
                    if (method != null) {
                        try {
                            method.invoke(iOException, e5);
                        } catch (IllegalAccessException | InvocationTargetException unused) {
                        }
                    }
                    gVar.f4050c = e5;
                }
                if (!z5) {
                    throw gVar;
                }
                bVar.f4006d = true;
                if (bVar.f4005c && !(e5 instanceof ProtocolException) && !(e5 instanceof InterruptedIOException) && ((!(e5 instanceof SSLHandshakeException) || !(e5.getCause() instanceof CertificateException)) && !(e5 instanceof SSLPeerUnverifiedException))) {
                    z6 = e5 instanceof SSLException;
                }
            }
        } while (z6);
        throw gVar;
    }

    public final void d(int i5, int i6, n nVar) throws IOException {
        b0 b0Var = this.f4030c;
        Proxy proxy = b0Var.f3582b;
        InetSocketAddress inetSocketAddress = b0Var.f3583c;
        this.f4031d = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? b0Var.f3581a.f3565c.createSocket() : new Socket(proxy);
        nVar.getClass();
        this.f4031d.setSoTimeout(i6);
        try {
            r4.f.f4775a.h(this.f4031d, inetSocketAddress, i5);
            try {
                this.f4035i = new s(p.b(this.f4031d));
                this.f4036j = new r(p.a(this.f4031d));
            } catch (NullPointerException e5) {
                if ("throw with null exception".equals(e5.getMessage())) {
                    throw new IOException(e5);
                }
            }
        } catch (ConnectException e6) {
            ConnectException connectException = new ConnectException("Failed to connect to " + inetSocketAddress);
            connectException.initCause(e6);
            throw connectException;
        }
    }

    public final void e(int i5, int i6, int i7, n nVar) throws IOException {
        x.a aVar = new x.a();
        b0 b0Var = this.f4030c;
        k4.q qVar = b0Var.f3581a.f3563a;
        if (qVar == null) {
            throw new NullPointerException("url == null");
        }
        aVar.f3762a = qVar;
        aVar.b("CONNECT", null);
        k4.a aVar2 = b0Var.f3581a;
        aVar.f3764c.c(HttpHeaders.HOST, l4.e.l(aVar2.f3563a, true));
        aVar.f3764c.c("Proxy-Connection", "Keep-Alive");
        aVar.f3764c.c(HttpHeaders.USER_AGENT, "okhttp/3.14.9");
        x xVarA = aVar.a();
        z.a aVar3 = new z.a();
        aVar3.f3787a = xVarA;
        aVar3.f3788b = v.HTTP_1_1;
        aVar3.f3789c = 407;
        aVar3.f3790d = "Preemptive Authenticate";
        aVar3.f3792g = l4.e.f3824d;
        aVar3.f3796k = -1L;
        aVar3.f3797l = -1L;
        aVar3.f.c("Proxy-Authenticate", "OkHttp-Preemptive");
        aVar3.a();
        aVar2.f3566d.getClass();
        d(i5, i6, nVar);
        String str = "CONNECT " + l4.e.l(xVarA.f3757a, true) + " HTTP/1.1";
        s sVar = this.f4035i;
        p4.a aVar4 = new p4.a(null, null, sVar, this.f4036j);
        y yVarTimeout = sVar.timeout();
        long j5 = i6;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        yVarTimeout.g(j5, timeUnit);
        this.f4036j.timeout().g(i7, timeUnit);
        aVar4.l(xVarA.f3759c, str);
        aVar4.e();
        z.a aVarG = aVar4.g(false);
        aVarG.f3787a = xVarA;
        z zVarA = aVarG.a();
        long jA = o4.e.a(zVarA);
        if (jA != -1) {
            a.d dVarI = aVar4.i(jA);
            l4.e.s(dVarI, Integer.MAX_VALUE, timeUnit);
            dVarI.close();
        }
        int i8 = zVarA.f3777d;
        if (i8 != 200) {
            if (i8 != 407) {
                throw new IOException(androidx.activity.b.i("Unexpected response code for CONNECT: ", i8));
            }
            aVar2.f3566d.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!this.f4035i.f5164a.x() || !this.f4036j.f5161a.x()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    public final void f(b bVar, int i5, n nVar) throws Throwable {
        SSLSocket sSLSocket;
        b0 b0Var = this.f4030c;
        k4.a aVar = b0Var.f3581a;
        SSLSocketFactory sSLSocketFactory = aVar.f3570i;
        v vVarA = v.HTTP_1_1;
        if (sSLSocketFactory == null) {
            v vVar = v.H2_PRIOR_KNOWLEDGE;
            if (!aVar.f3567e.contains(vVar)) {
                this.f4032e = this.f4031d;
                this.f4033g = vVarA;
                return;
            } else {
                this.f4032e = this.f4031d;
                this.f4033g = vVar;
                j(i5);
                return;
            }
        }
        nVar.getClass();
        k4.a aVar2 = b0Var.f3581a;
        SSLSocketFactory sSLSocketFactory2 = aVar2.f3570i;
        k4.q qVar = aVar2.f3563a;
        try {
            try {
                sSLSocket = (SSLSocket) sSLSocketFactory2.createSocket(this.f4031d, qVar.f3672d, qVar.f3673e, true);
            } catch (AssertionError e5) {
                e = e5;
            }
        } catch (Throwable th) {
            th = th;
            sSLSocket = null;
        }
        try {
            k4.i iVarA = bVar.a(sSLSocket);
            String str = qVar.f3672d;
            boolean z5 = iVarA.f3627b;
            if (z5) {
                r4.f.f4775a.g(sSLSocket, str, aVar2.f3567e);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            o oVarA = o.a(session);
            boolean zVerify = aVar2.f3571j.verify(str, session);
            List<Certificate> list = oVarA.f3664c;
            if (zVerify) {
                aVar2.f3572k.a(str, list);
                String strJ = z5 ? r4.f.f4775a.j(sSLSocket) : null;
                this.f4032e = sSLSocket;
                this.f4035i = new s(p.b(sSLSocket));
                this.f4036j = new r(p.a(this.f4032e));
                this.f = oVarA;
                if (strJ != null) {
                    vVarA = v.a(strJ);
                }
                this.f4033g = vVarA;
                r4.f.f4775a.a(sSLSocket);
                if (this.f4033g == v.HTTP_2) {
                    j(i5);
                    return;
                }
                return;
            }
            if (list.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + str + " not verified (no certificates)");
            }
            X509Certificate x509Certificate = (X509Certificate) list.get(0);
            throw new SSLPeerUnverifiedException("Hostname " + str + " not verified:\n    certificate: " + k4.f.b(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + t4.c.b(x509Certificate));
        } catch (AssertionError e6) {
            e = e6;
            if (!l4.e.p(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            if (sSLSocket != null) {
                r4.f.f4775a.a(sSLSocket);
            }
            l4.e.e(sSLSocket);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        if (r3 >= r0.f4591p) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(boolean z5) {
        if (this.f4032e.isClosed() || this.f4032e.isInputShutdown() || this.f4032e.isOutputShutdown()) {
            return false;
        }
        q4.f fVar = this.f4034h;
        if (fVar != null) {
            long jNanoTime = System.nanoTime();
            synchronized (fVar) {
                if (!fVar.f4584h) {
                    if (fVar.o < fVar.f4590n) {
                    }
                    return true;
                }
                return false;
            }
        }
        if (z5) {
            try {
                int soTimeout = this.f4032e.getSoTimeout();
                try {
                    this.f4032e.setSoTimeout(1);
                    return !this.f4035i.x();
                } finally {
                    this.f4032e.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public final o4.c h(u uVar, o4.f fVar) throws SocketException {
        if (this.f4034h != null) {
            return new q4.o(uVar, this, fVar, this.f4034h);
        }
        Socket socket = this.f4032e;
        int i5 = fVar.f4158h;
        socket.setSoTimeout(i5);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f4035i.timeout().g(i5, timeUnit);
        this.f4036j.timeout().g(fVar.f4159i, timeUnit);
        return new p4.a(uVar, this, this.f4035i, this.f4036j);
    }

    public final void j(int i5) throws SocketException {
        this.f4032e.setSoTimeout(0);
        f.b bVar = new f.b();
        Socket socket = this.f4032e;
        String str = this.f4030c.f3581a.f3563a.f3672d;
        s sVar = this.f4035i;
        r rVar = this.f4036j;
        bVar.f4602a = socket;
        bVar.f4603b = str;
        bVar.f4604c = sVar;
        bVar.f4605d = rVar;
        bVar.f4606e = this;
        bVar.f = i5;
        q4.f fVar = new q4.f(bVar);
        this.f4034h = fVar;
        q4.r rVar2 = fVar.f4596v;
        synchronized (rVar2) {
            if (rVar2.f) {
                throw new IOException("closed");
            }
            if (rVar2.f4669c) {
                Logger logger = q4.r.f4667h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(l4.e.k(">> CONNECTION %s", q4.d.f4571a.f()));
                }
                rVar2.f4668a.write((byte[]) q4.d.f4571a.f5140a.clone());
                rVar2.f4668a.flush();
            }
        }
        fVar.f4596v.r(fVar.f4594s);
        if (fVar.f4594s.c() != 65535) {
            fVar.f4596v.u(0, r0 - 65535);
        }
        new Thread(fVar.f4597w).start();
    }

    public final boolean k(k4.q qVar) {
        int i5 = qVar.f3673e;
        k4.q qVar2 = this.f4030c.f3581a.f3563a;
        if (i5 != qVar2.f3673e) {
            return false;
        }
        String str = qVar.f3672d;
        if (str.equals(qVar2.f3672d)) {
            return true;
        }
        o oVar = this.f;
        return oVar != null && t4.c.d(str, (X509Certificate) oVar.f3664c.get(0));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        b0 b0Var = this.f4030c;
        sb.append(b0Var.f3581a.f3563a.f3672d);
        sb.append(":");
        sb.append(b0Var.f3581a.f3563a.f3673e);
        sb.append(", proxy=");
        sb.append(b0Var.f3582b);
        sb.append(" hostAddress=");
        sb.append(b0Var.f3583c);
        sb.append(" cipherSuite=");
        o oVar = this.f;
        sb.append(oVar != null ? oVar.f3663b : "none");
        sb.append(" protocol=");
        sb.append(this.f4033g);
        sb.append('}');
        return sb.toString();
    }
}
