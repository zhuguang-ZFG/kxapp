package q4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import k4.p;
import k4.r;
import k4.v;
import k4.x;
import k4.z;
import q4.q;
import u4.w;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o implements o4.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List<String> f4630g = l4.e.n("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List<String> f4631h = l4.e.n("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r.a f4632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n4.e f4633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f4634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile q f4635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f4636e;
    public volatile boolean f;

    @Override // o4.c
    public final void cancel() {
        this.f = true;
        if (this.f4635d != null) {
            this.f4635d.e(6);
        }
    }

    @Override // o4.c
    public final long d(z zVar) {
        return o4.e.a(zVar);
    }

    @Override // o4.c
    public final void f() {
        this.f4634c.flush();
    }

    @Override // o4.c
    public final n4.e h() {
        return this.f4633b;
    }

    @Override // o4.c
    public final void a(x xVar) throws IOException {
        int i5;
        q qVar;
        boolean z5;
        if (this.f4635d != null) {
            return;
        }
        boolean z6 = xVar.f3760d != null;
        k4.p pVar = xVar.f3759c;
        ArrayList arrayList = new ArrayList((pVar.f3666a.length / 2) + 4);
        arrayList.add(new b(b.f, xVar.f3758b));
        u4.g gVar = b.f4549g;
        k4.q qVar2 = xVar.f3757a;
        arrayList.add(new b(gVar, o4.h.a(qVar2)));
        String strA = xVar.a(HttpHeaders.HOST);
        if (strA != null) {
            arrayList.add(new b(b.f4551i, strA));
        }
        arrayList.add(new b(b.f4550h, qVar2.f3669a));
        int length = pVar.f3666a.length / 2;
        for (int i6 = 0; i6 < length; i6++) {
            String lowerCase = pVar.d(i6).toLowerCase(Locale.US);
            if (!f4630g.contains(lowerCase) || (lowerCase.equals("te") && pVar.g(i6).equals("trailers"))) {
                arrayList.add(new b(lowerCase, pVar.g(i6)));
            }
        }
        f fVar = this.f4634c;
        boolean z7 = !z6;
        synchronized (fVar.f4596v) {
            synchronized (fVar) {
                if (fVar.f4583g > 1073741823) {
                    fVar.o(5);
                }
                if (fVar.f4584h) {
                    throw new a();
                }
                i5 = fVar.f4583g;
                fVar.f4583g = i5 + 2;
                qVar = new q(i5, fVar, z7, false, null);
                z5 = !z6 || fVar.f4593r == 0 || qVar.f4647b == 0;
                if (qVar.g()) {
                    fVar.f4581d.put(Integer.valueOf(i5), qVar);
                }
            }
            fVar.f4596v.h(i5, arrayList, z7);
        }
        if (z5) {
            fVar.f4596v.flush();
        }
        this.f4635d = qVar;
        if (this.f) {
            this.f4635d.e(6);
            throw new IOException("Canceled");
        }
        q.c cVar = this.f4635d.f4653i;
        long j5 = ((o4.f) this.f4632a).f4158h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cVar.g(j5, timeUnit);
        this.f4635d.f4654j.g(((o4.f) this.f4632a).f4159i, timeUnit);
    }

    @Override // o4.c
    public final w b(x xVar, long j5) {
        q qVar = this.f4635d;
        synchronized (qVar) {
            if (!qVar.f && !qVar.f()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return qVar.f4652h;
    }

    @Override // o4.c
    public final u4.x c(z zVar) {
        return this.f4635d.f4651g;
    }

    @Override // o4.c
    public final void e() throws IOException {
        q qVar = this.f4635d;
        synchronized (qVar) {
            if (!qVar.f && !qVar.f()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        qVar.f4652h.close();
    }

    @Override // o4.c
    public final z.a g(boolean z5) throws IOException {
        k4.p pVar;
        q qVar = this.f4635d;
        synchronized (qVar) {
            qVar.f4653i.i();
            while (qVar.f4650e.isEmpty() && qVar.f4655k == 0) {
                try {
                    qVar.j();
                } catch (Throwable th) {
                    qVar.f4653i.o();
                    throw th;
                }
            }
            qVar.f4653i.o();
            if (qVar.f4650e.isEmpty()) {
                IOException iOException = qVar.f4656l;
                if (iOException != null) {
                    throw iOException;
                }
                throw new u(qVar.f4655k);
            }
            pVar = (k4.p) qVar.f4650e.removeFirst();
        }
        v vVar = this.f4636e;
        ArrayList arrayList = new ArrayList(20);
        int length = pVar.f3666a.length / 2;
        o4.j jVarA = null;
        for (int i5 = 0; i5 < length; i5++) {
            String strD = pVar.d(i5);
            String strG = pVar.g(i5);
            if (strD.equals(":status")) {
                jVarA = o4.j.a("HTTP/1.1 " + strG);
            } else if (!f4631h.contains(strD)) {
                l4.a.f3817a.getClass();
                arrayList.add(strD);
                arrayList.add(strG.trim());
            }
        }
        if (jVarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        z.a aVar = new z.a();
        aVar.f3788b = vVar;
        aVar.f3789c = jVarA.f4166b;
        aVar.f3790d = jVarA.f4167c;
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        p.a aVar2 = new p.a();
        Collections.addAll(aVar2.f3667a, strArr);
        aVar.f = aVar2;
        if (z5) {
            l4.a.f3817a.getClass();
            if (aVar.f3789c == 100) {
                return null;
            }
        }
        return aVar;
    }

    public o(k4.u uVar, n4.e eVar, o4.f fVar, f fVar2) {
        this.f4633b = eVar;
        this.f4632a = fVar;
        this.f4634c = fVar2;
        v vVar = v.H2_PRIOR_KNOWLEDGE;
        this.f4636e = uVar.f3700d.contains(vVar) ? vVar : v.HTTP_2;
    }
}
