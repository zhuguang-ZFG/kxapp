package p3;

import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l implements d3.f, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4327a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p3.a f4329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d3.g f4330e;
    public final AtomicBoolean f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConcurrentHashMap f4331a = new ConcurrentHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConcurrentHashMap f4332b = new ConcurrentHashMap();
    }

    public static class b implements x3.c<e3.a, d3.j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f4333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d3.h<e3.a, d3.j> f4334b = j.f4318i;

        public b(a aVar) {
            this.f4333a = aVar;
        }

        @Override // x3.c
        public final i a(Object obj) {
            c3.a aVar;
            CharsetDecoder charsetDecoder;
            CharsetEncoder charsetEncoder;
            e3.a aVar2 = (e3.a) obj;
            t2.m mVarE = aVar2.e();
            a aVar3 = this.f4333a;
            if (mVarE != null) {
                aVar = (c3.a) aVar3.f4332b.get(aVar2.e());
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = (c3.a) aVar3.f4332b.get(aVar2.f3130a);
            }
            if (aVar == null) {
                aVar3.getClass();
                aVar = null;
            }
            if (aVar == null) {
                aVar = c3.a.f1976h;
            }
            j jVar = (j) this.f4334b;
            jVar.getClass();
            CodingErrorAction codingErrorAction = aVar.f1980e;
            if (codingErrorAction == null) {
                codingErrorAction = CodingErrorAction.REPORT;
            }
            CodingErrorAction codingErrorAction2 = aVar.f;
            if (codingErrorAction2 == null) {
                codingErrorAction2 = CodingErrorAction.REPORT;
            }
            Charset charset = aVar.f1979d;
            if (charset != null) {
                CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
                charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
                charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction2);
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                charsetEncoderNewEncoder.onMalformedInput(codingErrorAction);
                charsetEncoderNewEncoder.onUnmappableCharacter(codingErrorAction2);
                charsetDecoder = charsetDecoderNewDecoder;
                charsetEncoder = charsetEncoderNewEncoder;
            } else {
                charsetDecoder = null;
                charsetEncoder = null;
            }
            return new i("http-outgoing-" + Long.toString(j.f4317h.getAndIncrement()), jVar.f4319a, jVar.f4320b, jVar.f4321c, aVar.f1977a, aVar.f1978c, charsetDecoder, charsetEncoder, aVar.f1981g, jVar.f, jVar.f4324g, jVar.f4322d, jVar.f4323e);
        }
    }

    @Override // d3.f
    public final void b(c cVar, e3.a aVar, y3.c cVar2) {
        d3.j jVar;
        synchronized (cVar) {
            p3.b bVar = c.b(cVar).f4302a;
            if (bVar == null) {
                throw new d();
            }
            jVar = (d3.j) bVar.f6023c;
        }
        this.f4330e.a(jVar, aVar.f3130a, cVar2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        shutdown();
    }

    @Override // d3.f
    public final void d(c cVar, e3.a aVar) {
        synchronized (cVar) {
            try {
                p3.b bVar = c.b(cVar).f4302a;
                if (bVar == null) {
                    throw new d();
                }
                bVar.f4301i = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // d3.f
    public final void e(c cVar, e3.a aVar, int i5, y3.c cVar2) {
        d3.j jVar;
        synchronized (cVar) {
            p3.b bVar = c.b(cVar).f4302a;
            if (bVar == null) {
                throw new d();
            }
            jVar = (d3.j) bVar.f6023c;
        }
        t2.m mVarE = aVar.e() != null ? aVar.e() : aVar.f3130a;
        InetAddress inetAddress = aVar.f3131c;
        c3.e eVar = null;
        InetSocketAddress inetSocketAddress = inetAddress != null ? new InetSocketAddress(inetAddress, 0) : null;
        c3.e eVar2 = (c3.e) this.f4328c.f4331a.get(mVarE);
        if (eVar2 == null) {
            this.f4328c.getClass();
        } else {
            eVar = eVar2;
        }
        this.f4330e.b(jVar, mVarE, inetSocketAddress, i5, eVar == null ? c3.e.f1986j : eVar, cVar2);
    }

    public final void finalize() throws Throwable {
        try {
            shutdown();
        } finally {
            super.finalize();
        }
    }

    @Override // d3.f
    public final void shutdown() {
        if (this.f.compareAndSet(false, true)) {
            c.a aVar = this.f4327a;
            aVar.getClass();
            try {
                this.f4329d.c();
            } catch (IOException unused) {
                aVar.getClass();
            }
            aVar.getClass();
        }
    }

    public l(c3.d dVar, TimeUnit timeUnit) {
        e eVar = new e(dVar);
        this.f4327a = new c.a(l.class);
        a aVar = new a();
        this.f4328c = aVar;
        p3.a aVar2 = new p3.a(new b(aVar), timeUnit);
        this.f4329d = aVar2;
        aVar2.f6016k = 5000;
        this.f4330e = eVar;
        this.f = new AtomicBoolean(false);
    }

    @Override // d3.f
    public final void a(t2.h hVar, Object obj, long j5, TimeUnit timeUnit) {
        c.a.Z(hVar, "Managed connection");
        synchronized (hVar) {
            try {
                c cVarB = c.b(hVar);
                p3.b bVar = cVarB.f4302a;
                cVarB.f4302a = null;
                if (bVar == null) {
                    return;
                }
                d3.j jVar = (d3.j) bVar.f6023c;
                boolean z5 = false;
                try {
                    if (jVar.isOpen()) {
                        if (timeUnit == null) {
                            timeUnit = TimeUnit.MILLISECONDS;
                        }
                        bVar.f6026g = obj;
                        bVar.d(j5, timeUnit);
                        this.f4327a.getClass();
                    }
                } finally {
                    p3.a aVar = this.f4329d;
                    if (jVar.isOpen() && bVar.f4301i) {
                        z5 = true;
                    }
                    aVar.b(bVar, z5);
                    this.f4327a.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // d3.f
    public final k h(e3.a aVar, Object obj) {
        this.f4327a.getClass();
        p3.a aVar2 = this.f4329d;
        aVar2.getClass();
        c.a.o("Connection pool shut down", !aVar2.f6013h);
        return new k(this, new x3.b(aVar2, aVar2.f6007a, aVar, obj));
    }
}
