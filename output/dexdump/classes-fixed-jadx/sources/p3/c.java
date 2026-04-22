package p3;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSession;
import t2.p;
import t2.r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements d3.j, y3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f4302a;

    public c(b bVar) {
        this.f4302a = bVar;
    }

    public static c b(t2.h hVar) {
        if (c.class.isInstance(hVar)) {
            return (c) c.class.cast(hVar);
        }
        throw new IllegalStateException("Unexpected connection proxy class: " + hVar.getClass());
    }

    @Override // t2.h
    public final void C(t2.k kVar) {
        d().C(kVar);
    }

    @Override // t2.h
    public final r D() {
        return d().D();
    }

    @Override // d3.j
    public final void H(Socket socket) {
        d().H(socket);
    }

    @Override // t2.n
    public final InetAddress M() {
        return d().M();
    }

    @Override // d3.j
    public final SSLSession O() {
        return d().O();
    }

    @Override // y3.c
    public final void a(Object obj, String str) {
        d3.j jVarD = d();
        if (jVarD instanceof y3.c) {
            ((y3.c) jVarD).a(obj, str);
        }
    }

    @Override // t2.i, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b bVar = this.f4302a;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // t2.h
    public final void flush() {
        d().flush();
    }

    @Override // y3.c
    public final Object getAttribute(String str) {
        d3.j jVarD = d();
        if (jVarD instanceof y3.c) {
            return ((y3.c) jVarD).getAttribute(str);
        }
        return null;
    }

    @Override // t2.i
    public final void i(int i5) {
        d().i(i5);
    }

    @Override // t2.i
    public final boolean isOpen() {
        if (this.f4302a != null) {
            return !r0.b();
        }
        return false;
    }

    @Override // t2.h
    public final boolean l(int i5) {
        return d().l(i5);
    }

    @Override // t2.h
    public final void m(r rVar) {
        d().m(rVar);
    }

    @Override // t2.h
    public final void n(p pVar) {
        d().n(pVar);
    }

    @Override // d3.j
    public final Socket s() {
        return d().s();
    }

    @Override // t2.n
    public final int w() {
        return d().w();
    }

    @Override // t2.i
    public final boolean X() {
        b bVar = this.f4302a;
        d3.j jVar = bVar == null ? null : (d3.j) bVar.f6023c;
        if (jVar != null) {
            return jVar.X();
        }
        return true;
    }

    public final d3.j d() {
        b bVar = this.f4302a;
        d3.j jVar = bVar == null ? null : (d3.j) bVar.f6023c;
        if (jVar != null) {
            return jVar;
        }
        throw new d();
    }

    @Override // t2.i
    public final void shutdown() {
        b bVar = this.f4302a;
        if (bVar != null) {
            ((t2.h) bVar.f6023c).shutdown();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CPoolProxy{");
        b bVar = this.f4302a;
        d3.j jVar = bVar == null ? null : (d3.j) bVar.f6023c;
        if (jVar != null) {
            sb.append(jVar);
        } else {
            sb.append("detached");
        }
        sb.append('}');
        return sb.toString();
    }
}
