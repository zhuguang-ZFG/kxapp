package p4;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import k4.p;
import k4.q;
import k4.u;
import k4.z;
import o4.h;
import u4.j;
import u4.w;
import u4.x;
import u4.y;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements o4.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f4337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n4.e f4338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u4.f f4339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u4.e f4340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4341e = 0;
    public long f = 262144;

    /* JADX INFO: renamed from: p4.a$a, reason: collision with other inner class name */
    public abstract class AbstractC0059a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f4342a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4343c;

        @Override // u4.x
        public final y timeout() {
            return this.f4342a;
        }

        public AbstractC0059a() {
            this.f4342a = new j(a.this.f4339c.timeout());
        }

        public final void a() {
            a aVar = a.this;
            int i5 = aVar.f4341e;
            if (i5 == 6) {
                return;
            }
            if (i5 != 5) {
                throw new IllegalStateException("state: " + aVar.f4341e);
            }
            j jVar = this.f4342a;
            y yVar = jVar.f5143e;
            jVar.f5143e = y.f5178d;
            yVar.a();
            yVar.b();
            aVar.f4341e = 6;
        }

        @Override // u4.x
        public long read(u4.d dVar, long j5) throws IOException {
            a aVar = a.this;
            try {
                return aVar.f4339c.read(dVar, j5);
            } catch (IOException e5) {
                aVar.f4338b.i();
                a();
                throw e5;
            }
        }
    }

    public final class b implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f4345a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4346c;

        @Override // u4.w, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f4346c) {
                return;
            }
            this.f4346c = true;
            a.this.f4340d.R("0\r\n\r\n");
            a aVar = a.this;
            j jVar = this.f4345a;
            aVar.getClass();
            y yVar = jVar.f5143e;
            jVar.f5143e = y.f5178d;
            yVar.a();
            yVar.b();
            a.this.f4341e = 3;
        }

        @Override // u4.w, java.io.Flushable
        public final synchronized void flush() {
            if (this.f4346c) {
                return;
            }
            a.this.f4340d.flush();
        }

        @Override // u4.w
        public final y timeout() {
            return this.f4345a;
        }

        public b() {
            this.f4345a = new j(a.this.f4340d.timeout());
        }

        @Override // u4.w
        public final void write(u4.d dVar, long j5) {
            if (this.f4346c) {
                throw new IllegalStateException("closed");
            }
            if (j5 == 0) {
                return;
            }
            a aVar = a.this;
            aVar.f4340d.g(j5);
            u4.e eVar = aVar.f4340d;
            eVar.R("\r\n");
            eVar.write(dVar, j5);
            eVar.R("\r\n");
        }
    }

    public class c extends AbstractC0059a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final q f4348e;
        public long f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4349g;

        public c(q qVar) {
            super();
            this.f = -1L;
            this.f4349g = true;
            this.f4348e = qVar;
        }

        @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f4343c) {
                return;
            }
            if (this.f4349g && !l4.e.j(this, TimeUnit.MILLISECONDS)) {
                a.this.f4338b.i();
                a();
            }
            this.f4343c = true;
        }

        @Override // p4.a.AbstractC0059a, u4.x
        public final long read(u4.d dVar, long j5) throws IOException {
            if (j5 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j5);
            }
            if (this.f4343c) {
                throw new IllegalStateException("closed");
            }
            if (!this.f4349g) {
                return -1L;
            }
            long j6 = this.f;
            a aVar = a.this;
            if (j6 == 0 || j6 == -1) {
                if (j6 != -1) {
                    aVar.f4339c.q();
                }
                try {
                    this.f = aVar.f4339c.U();
                    String strTrim = aVar.f4339c.q().trim();
                    if (this.f < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f + strTrim + "\"");
                    }
                    if (this.f == 0) {
                        this.f4349g = false;
                        o4.e.d(aVar.f4337a.f3705j, this.f4348e, aVar.k());
                        a();
                    }
                    if (!this.f4349g) {
                        return -1L;
                    }
                } catch (NumberFormatException e5) {
                    throw new ProtocolException(e5.getMessage());
                }
            }
            long j7 = super.read(dVar, Math.min(j5, this.f));
            if (j7 != -1) {
                this.f -= j7;
                return j7;
            }
            aVar.f4338b.i();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
    }

    public class d extends AbstractC0059a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f4351e;

        public d(long j5) {
            super();
            this.f4351e = j5;
            if (j5 == 0) {
                a();
            }
        }

        @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f4343c) {
                return;
            }
            if (this.f4351e != 0 && !l4.e.j(this, TimeUnit.MILLISECONDS)) {
                a.this.f4338b.i();
                a();
            }
            this.f4343c = true;
        }

        @Override // p4.a.AbstractC0059a, u4.x
        public final long read(u4.d dVar, long j5) throws IOException {
            if (j5 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j5);
            }
            if (this.f4343c) {
                throw new IllegalStateException("closed");
            }
            long j6 = this.f4351e;
            if (j6 == 0) {
                return -1L;
            }
            long j7 = super.read(dVar, Math.min(j6, j5));
            if (j7 == -1) {
                a.this.f4338b.i();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a();
                throw protocolException;
            }
            long j8 = this.f4351e - j7;
            this.f4351e = j8;
            if (j8 == 0) {
                a();
            }
            return j7;
        }
    }

    public final class e implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f4352a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4353c;

        @Override // u4.w
        public final y timeout() {
            return this.f4352a;
        }

        public e() {
            this.f4352a = new j(a.this.f4340d.timeout());
        }

        @Override // u4.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f4353c) {
                return;
            }
            this.f4353c = true;
            a aVar = a.this;
            aVar.getClass();
            j jVar = this.f4352a;
            y yVar = jVar.f5143e;
            jVar.f5143e = y.f5178d;
            yVar.a();
            yVar.b();
            aVar.f4341e = 3;
        }

        @Override // u4.w, java.io.Flushable
        public final void flush() {
            if (this.f4353c) {
                return;
            }
            a.this.f4340d.flush();
        }

        @Override // u4.w
        public final void write(u4.d dVar, long j5) {
            if (this.f4353c) {
                throw new IllegalStateException("closed");
            }
            long j6 = dVar.f5137c;
            byte[] bArr = l4.e.f3821a;
            if ((0 | j5) < 0 || 0 > j6 || j6 - 0 < j5) {
                throw new ArrayIndexOutOfBoundsException();
            }
            a.this.f4340d.write(dVar, j5);
        }
    }

    public class f extends AbstractC0059a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4355e;

        public f(a aVar) {
            super();
        }

        @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f4343c) {
                return;
            }
            if (!this.f4355e) {
                a();
            }
            this.f4343c = true;
        }

        @Override // p4.a.AbstractC0059a, u4.x
        public final long read(u4.d dVar, long j5) throws IOException {
            if (j5 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j5);
            }
            if (this.f4343c) {
                throw new IllegalStateException("closed");
            }
            if (this.f4355e) {
                return -1L;
            }
            long j6 = super.read(dVar, j5);
            if (j6 != -1) {
                return j6;
            }
            this.f4355e = true;
            a();
            return -1L;
        }
    }

    public a(u uVar, n4.e eVar, u4.f fVar, u4.e eVar2) {
        this.f4337a = uVar;
        this.f4338b = eVar;
        this.f4339c = fVar;
        this.f4340d = eVar2;
    }

    @Override // o4.c
    public final long d(z zVar) {
        if (!o4.e.b(zVar)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(zVar.a("Transfer-Encoding"))) {
            return -1L;
        }
        return o4.e.a(zVar);
    }

    @Override // o4.c
    public final void e() {
        this.f4340d.flush();
    }

    @Override // o4.c
    public final void f() {
        this.f4340d.flush();
    }

    @Override // o4.c
    public final n4.e h() {
        return this.f4338b;
    }

    public final d i(long j5) {
        if (this.f4341e == 4) {
            this.f4341e = 5;
            return new d(j5);
        }
        throw new IllegalStateException("state: " + this.f4341e);
    }

    public final String j() {
        String strG = this.f4339c.G(this.f);
        this.f -= (long) strG.length();
        return strG;
    }

    @Override // o4.c
    public final void a(k4.x xVar) {
        Proxy.Type type = this.f4338b.f4030c.f3582b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(xVar.f3758b);
        sb.append(' ');
        q qVar = xVar.f3757a;
        if (!qVar.f3669a.equals("https") && type == Proxy.Type.HTTP) {
            sb.append(qVar);
        } else {
            sb.append(h.a(qVar));
        }
        sb.append(" HTTP/1.1");
        l(xVar.f3759c, sb.toString());
    }

    @Override // o4.c
    public final w b(k4.x xVar, long j5) throws ProtocolException {
        k4.y yVar = xVar.f3760d;
        if (yVar != null && yVar.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(xVar.a("Transfer-Encoding"))) {
            if (this.f4341e == 1) {
                this.f4341e = 2;
                return new b();
            }
            throw new IllegalStateException("state: " + this.f4341e);
        }
        if (j5 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f4341e == 1) {
            this.f4341e = 2;
            return new e();
        }
        throw new IllegalStateException("state: " + this.f4341e);
    }

    @Override // o4.c
    public final void cancel() {
        n4.e eVar = this.f4338b;
        if (eVar != null) {
            l4.e.e(eVar.f4031d);
        }
    }

    @Override // o4.c
    public final z.a g(boolean z5) throws IOException {
        int i5 = this.f4341e;
        if (i5 != 1 && i5 != 3) {
            throw new IllegalStateException("state: " + this.f4341e);
        }
        try {
            o4.j jVarA = o4.j.a(j());
            int i6 = jVarA.f4166b;
            z.a aVar = new z.a();
            aVar.f3788b = jVarA.f4165a;
            aVar.f3789c = i6;
            aVar.f3790d = jVarA.f4167c;
            aVar.f = k().e();
            if (z5 && i6 == 100) {
                return null;
            }
            if (i6 == 100) {
                this.f4341e = 3;
                return aVar;
            }
            this.f4341e = 4;
            return aVar;
        } catch (EOFException e5) {
            n4.e eVar = this.f4338b;
            throw new IOException(androidx.activity.b.k("unexpected end of stream on ", eVar != null ? eVar.f4030c.f3581a.f3563a.m() : "unknown"), e5);
        }
    }

    public final p k() {
        String strSubstring;
        p.a aVar = new p.a();
        while (true) {
            String strJ = j();
            if (strJ.length() == 0) {
                return new p(aVar);
            }
            l4.a.f3817a.getClass();
            int iIndexOf = strJ.indexOf(":", 1);
            if (iIndexOf != -1) {
                strSubstring = strJ.substring(0, iIndexOf);
                strJ = strJ.substring(iIndexOf + 1);
            } else {
                if (strJ.startsWith(":")) {
                    strJ = strJ.substring(1);
                }
                strSubstring = GcodePreprocessorUtils.EMPTY;
            }
            aVar.a(strSubstring, strJ);
        }
    }

    public final void l(p pVar, String str) {
        if (this.f4341e != 0) {
            throw new IllegalStateException("state: " + this.f4341e);
        }
        u4.e eVar = this.f4340d;
        eVar.R(str).R("\r\n");
        int length = pVar.f3666a.length / 2;
        for (int i5 = 0; i5 < length; i5++) {
            eVar.R(pVar.d(i5)).R(": ").R(pVar.g(i5)).R("\r\n");
        }
        eVar.R("\r\n");
        this.f4341e = 1;
    }

    @Override // o4.c
    public final x c(z zVar) {
        if (!o4.e.b(zVar)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(zVar.a("Transfer-Encoding"))) {
            q qVar = zVar.f3775a.f3757a;
            if (this.f4341e == 4) {
                this.f4341e = 5;
                return new c(qVar);
            }
            throw new IllegalStateException("state: " + this.f4341e);
        }
        long jA = o4.e.a(zVar);
        if (jA != -1) {
            return i(jA);
        }
        if (this.f4341e == 4) {
            this.f4341e = 5;
            this.f4338b.i();
            return new f(this);
        }
        throw new IllegalStateException("state: " + this.f4341e);
    }
}
