package o3;

import androidx.lifecycle.n;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import y2.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i implements y2.b, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4135a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s3.a f4136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d3.f f4137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f4138e;
    public final c3.b<i3.k> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c3.b<u2.c> f4139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v2.d f4140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v2.e f4141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w2.a f4142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<Closeable> f4143k;

    public i(u.a aVar, p3.l lVar, n nVar, c3.d dVar, c3.d dVar2, c cVar, d dVar3, ArrayList arrayList) {
        w2.a aVar2 = w2.a.f5814r;
        i.class.toString();
        this.f4135a = new c.a(i.class);
        this.f4136c = aVar;
        this.f4137d = lVar;
        this.f4138e = nVar;
        this.f = dVar;
        this.f4139g = dVar2;
        this.f4140h = cVar;
        this.f4141i = dVar3;
        this.f4142j = aVar2;
        this.f4143k = arrayList;
    }

    public final void b(z2.a aVar) {
        if (aVar.getAttribute("http.auth.target-scope") == null) {
            aVar.a(new u2.e(), "http.auth.target-scope");
        }
        if (aVar.getAttribute("http.auth.proxy-scope") == null) {
            aVar.a(new u2.e(), "http.auth.proxy-scope");
        }
        if (aVar.getAttribute("http.authscheme-registry") == null) {
            aVar.a(this.f4139g, "http.authscheme-registry");
        }
        if (aVar.getAttribute("http.cookiespec-registry") == null) {
            aVar.a(this.f, "http.cookiespec-registry");
        }
        if (aVar.getAttribute("http.cookie-store") == null) {
            aVar.a(this.f4140h, "http.cookie-store");
        }
        if (aVar.getAttribute("http.auth.credentials-provider") == null) {
            aVar.a(this.f4141i, "http.auth.credentials-provider");
        }
        if (aVar.getAttribute("http.request-config") == null) {
            aVar.a(this.f4142j, "http.request-config");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        List<Closeable> list = this.f4143k;
        if (list != null) {
            Iterator<Closeable> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().close();
                } catch (IOException e5) {
                    e5.getMessage();
                    this.f4135a.getClass();
                }
            }
        }
    }

    @Override // y2.b
    public final w2.a v() {
        return this.f4142j;
    }

    public final s3.c a(y2.g gVar) {
        t2.m mVarB;
        URI uri = gVar.f6119g;
        if (uri.isAbsolute()) {
            mVarB = c.a.B(uri);
            if (mVarB == null) {
                throw new t2.a("URI does not specify a valid host name: " + uri);
            }
        } else {
            mVarB = null;
        }
        try {
            i.a aVar = new i.a(gVar, mVarB);
            z2.a aVarD = z2.a.d(new y3.a());
            w2.a aVarV = gVar.v();
            if (aVarV == null) {
                w3.c cVarK = gVar.k();
                if (!(cVarK instanceof w3.d) || !((w3.d) cVarK).c().isEmpty()) {
                    int iD = cVarK.d(0, "http.socket.timeout");
                    boolean zB = cVarK.b("http.connection.stalecheck", true);
                    int iD2 = cVarK.d(0, "http.connection.timeout");
                    boolean zB2 = cVarK.b("http.protocol.expect-continue", false);
                    t2.m mVar = (t2.m) cVarK.getParameter("http.route.default-proxy");
                    InetAddress inetAddress = (InetAddress) cVarK.getParameter("http.route.local-address");
                    Collection collection = (Collection) cVarK.getParameter("http.auth.proxy-scheme-pref");
                    Collection collection2 = (Collection) cVarK.getParameter("http.auth.target-scheme-pref");
                    boolean zB3 = cVarK.b("http.protocol.handle-authentication", true);
                    aVarV = new w2.a(zB2, mVar, inetAddress, zB, (String) cVarK.getParameter("http.protocol.cookie-policy"), cVarK.b("http.protocol.handle-redirects", true), !cVarK.b("http.protocol.reject-relative-redirect", false), cVarK.b("http.protocol.allow-circular-redirects", false), cVarK.d(50, "http.protocol.max-redirects"), zB3, collection2, collection, (int) cVarK.e(), iD2, iD);
                }
            }
            if (aVarV != null) {
                aVarD.a(aVarV, "http.request-config");
            }
            b(aVarD);
            if (mVarB == null) {
                mVarB = (t2.m) aVar.k().getParameter("http.default-host");
            }
            return this.f4136c.a(this.f4138e.d(mVarB, aVar, aVarD), aVar, aVarD, gVar);
        } catch (t2.l e5) {
            throw new t2.a(e5);
        }
    }
}
