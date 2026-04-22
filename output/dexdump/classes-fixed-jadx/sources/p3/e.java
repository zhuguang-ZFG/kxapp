package p3;

import java.net.ConnectException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NoRouteToHostException;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements d3.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c3.b<f3.a> f4304b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4303a = new c.a(e.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d3.k f4305c = c.a.N;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d3.d f4306d = c.a.O;

    public e(c3.b bVar) {
        this.f4304b = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    @Override // d3.g
    public final void b(d3.j jVar, t2.m mVar, InetSocketAddress inetSocketAddress, int i5, c3.e eVar, y3.c cVar) throws SocketException, d3.l, d3.a, UnknownHostException {
        InetAddress[] allByName;
        c3.b<f3.a> bVar = (c3.b) cVar.getAttribute("http.socket-factory-registry");
        if (bVar == null) {
            bVar = this.f4304b;
        }
        f3.a aVarA = bVar.a(mVar.f4958e);
        if (aVarA == null) {
            throw new d3.l(androidx.activity.b.m(new StringBuilder(), mVar.f4958e, " protocol is not supported"));
        }
        ?? r0 = 1;
        InetAddress inetAddress = mVar.f;
        if (inetAddress != null) {
            allByName = new InetAddress[]{inetAddress};
        } else {
            ((c.a) this.f4306d).getClass();
            allByName = InetAddress.getAllByName(mVar.f4955a);
        }
        InetAddress[] inetAddressArr = allByName;
        int iG0 = ((c.a) this.f4305c).g0(mVar);
        int i6 = 0;
        while (i6 < inetAddressArr.length) {
            InetAddress inetAddress2 = inetAddressArr[i6];
            boolean z5 = i6 == inetAddressArr.length - r0;
            Socket socketA = aVarA.a();
            socketA.setSoTimeout(eVar.f1987a);
            socketA.setReuseAddress(eVar.f1988c);
            socketA.setTcpNoDelay(eVar.f);
            socketA.setKeepAlive(eVar.f1990e);
            int i7 = eVar.f1989d;
            if (i7 >= 0) {
                socketA.setSoLinger(r0, i7);
            }
            jVar.H(socketA);
            InetSocketAddress inetSocketAddress2 = new InetSocketAddress(inetAddress2, iG0);
            this.f4303a.getClass();
            int i8 = i6;
            try {
                jVar.H(aVarA.b(i5, socketA, mVar, inetSocketAddress2, inetSocketAddress, cVar));
                return;
            } catch (ConnectException e5) {
                if (z5) {
                    if (!"Connection timed out".equals(e5.getMessage())) {
                        throw new d3.i(e5, mVar, inetAddressArr);
                    }
                    throw new d3.a(e5, mVar, inetAddressArr);
                }
                i6 = i8 + 1;
                r0 = 1;
            } catch (NoRouteToHostException e6) {
                if (z5) {
                    throw e6;
                }
                i6 = i8 + 1;
                r0 = 1;
            } catch (SocketTimeoutException e7) {
                if (z5) {
                    throw new d3.a(e7, mVar, inetAddressArr);
                }
                i6 = i8 + 1;
                r0 = 1;
            }
        }
    }

    @Override // d3.g
    public final void a(d3.j jVar, t2.m mVar, y3.c cVar) throws d3.l {
        c3.b<f3.a> bVar = (c3.b) z2.a.d(cVar).getAttribute("http.socket-factory-registry");
        if (bVar == null) {
            bVar = this.f4304b;
        }
        f3.a aVarA = bVar.a(mVar.f4958e);
        String str = mVar.f4958e;
        if (aVarA != null) {
            if (aVarA instanceof f3.b) {
                jVar.H(((f3.b) aVarA).c(jVar.s(), mVar.f4955a, ((c.a) this.f4305c).g0(mVar)));
                return;
            }
            throw new d3.l(p.f.c(str, " protocol does not support connection upgrade"));
        }
        throw new d3.l(p.f.c(str, " protocol is not supported"));
    }
}
