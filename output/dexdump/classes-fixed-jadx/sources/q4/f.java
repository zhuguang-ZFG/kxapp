package q4;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import q4.p;
import q4.t;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final ThreadPoolExecutor f4578y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4579a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f4580c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4582e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f4585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThreadPoolExecutor f4586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t.a f4587k;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f4593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f0.d f4594s;
    public final f0.d t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Socket f4595u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final r f4596v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0063f f4597w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinkedHashSet f4598x;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f4581d = new LinkedHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4588l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4589m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4590n = 0;
    public long o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4591p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4592q = 0;

    public class a extends l4.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f4599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f4600d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object[] objArr, int i5, long j5) {
            super("OkHttp Window Update %s stream %d", objArr);
            this.f4599c = i5;
            this.f4600d = j5;
        }

        @Override // l4.b
        public final void a() {
            f fVar = f.this;
            try {
                fVar.f4596v.u(this.f4599c, this.f4600d);
            } catch (IOException e5) {
                fVar.b(e5);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Socket f4602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public u4.f f4604c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public u4.e f4605d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f4606e = d.f4608a;
        public int f;
    }

    public final class c extends l4.b {
        public c() {
            super("OkHttp %s ping", f.this.f4582e);
        }

        @Override // l4.b
        public final void a() {
            f fVar;
            boolean z5;
            synchronized (f.this) {
                fVar = f.this;
                long j5 = fVar.f4589m;
                long j6 = fVar.f4588l;
                if (j5 < j6) {
                    z5 = true;
                } else {
                    fVar.f4588l = j6 + 1;
                    z5 = false;
                }
            }
            if (z5) {
                fVar.a(2, 2, null);
                return;
            }
            try {
                fVar.f4596v.k(1, false, 0);
            } catch (IOException e5) {
                fVar.a(2, 2, e5);
            }
        }
    }

    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4608a = new a();

        public class a extends d {
            @Override // q4.f.d
            public final void b(q qVar) {
                qVar.c(5, null);
            }
        }

        public void a(f fVar) {
        }

        public abstract void b(q qVar);
    }

    public final class e extends l4.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4610d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4611e;

        public e(int i5, int i6) {
            super("OkHttp %s ping %08x%08x", f.this.f4582e, Integer.valueOf(i5), Integer.valueOf(i6));
            this.f4609c = true;
            this.f4610d = i5;
            this.f4611e = i6;
        }

        @Override // l4.b
        public final void a() {
            int i5 = this.f4610d;
            int i6 = this.f4611e;
            boolean z5 = this.f4609c;
            f fVar = f.this;
            fVar.getClass();
            try {
                fVar.f4596v.k(i5, z5, i6);
            } catch (IOException e5) {
                fVar.a(2, 2, e5);
            }
        }
    }

    /* JADX INFO: renamed from: q4.f$f, reason: collision with other inner class name */
    public class C0063f extends l4.b implements p.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p f4612c;

        public C0063f(p pVar) {
            super("OkHttp %s", f.this.f4582e);
            this.f4612c = pVar;
        }

        @Override // l4.b
        public final void a() {
            f fVar = f.this;
            p pVar = this.f4612c;
            try {
                pVar.d(this);
                do {
                } while (pVar.b(false, this));
                fVar.a(1, 6, null);
            } catch (IOException e5) {
                fVar.a(2, 2, e5);
            } catch (Throwable th) {
                fVar.a(3, 3, null);
                l4.e.d(pVar);
                throw th;
            }
            l4.e.d(pVar);
        }
    }

    public final void a(int i5, int i6, @Nullable IOException iOException) {
        q[] qVarArr;
        try {
            o(i5);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f4581d.isEmpty()) {
                qVarArr = null;
            } else {
                qVarArr = (q[]) this.f4581d.values().toArray(new q[this.f4581d.size()]);
                this.f4581d.clear();
            }
        }
        if (qVarArr != null) {
            for (q qVar : qVarArr) {
                try {
                    qVar.c(i6, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f4596v.close();
        } catch (IOException unused3) {
        }
        try {
            this.f4595u.close();
        } catch (IOException unused4) {
        }
        this.f4585i.shutdown();
        this.f4586j.shutdown();
    }

    public final void b(@Nullable IOException iOException) {
        a(2, 2, iOException);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(1, 6, null);
    }

    public final synchronized q d(int i5) {
        return (q) this.f4581d.get(Integer.valueOf(i5));
    }

    public final synchronized int e() {
        f0.d dVar;
        dVar = this.t;
        return (dVar.f3143a & 16) != 0 ? ((int[]) dVar.f3144b)[4] : Integer.MAX_VALUE;
    }

    public final void flush() {
        this.f4596v.flush();
    }

    public final synchronized void h(l4.b bVar) {
        if (!this.f4584h) {
            this.f4586j.execute(bVar);
        }
    }

    public final synchronized q k(int i5) {
        q qVar;
        qVar = (q) this.f4581d.remove(Integer.valueOf(i5));
        notifyAll();
        return qVar;
    }

    public final void o(int i5) {
        synchronized (this.f4596v) {
            synchronized (this) {
                if (this.f4584h) {
                    return;
                }
                this.f4584h = true;
                this.f4596v.e(this.f, i5, l4.e.f3821a);
            }
        }
    }

    public final synchronized void r(long j5) {
        long j6 = this.f4592q + j5;
        this.f4592q = j6;
        if (j6 >= this.f4594s.c() / 2) {
            y(0, this.f4592q);
            this.f4592q = 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.f4596v.f4671e);
        r6 = r3;
        r8.f4593r -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(int i5, boolean z5, u4.d dVar, long j5) {
        int iMin;
        long j6;
        if (j5 == 0) {
            this.f4596v.b(z5, i5, dVar, 0);
            return;
        }
        while (j5 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        long j7 = this.f4593r;
                        if (j7 > 0) {
                            break;
                        } else {
                            if (!this.f4581d.containsKey(Integer.valueOf(i5))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
            }
            j5 -= j6;
            this.f4596v.b(z5 && j5 == 0, i5, dVar, iMin);
        }
    }

    public final void v(int i5, int i6) {
        try {
            this.f4585i.execute(new q4.e(this, new Object[]{this.f4582e, Integer.valueOf(i5)}, i5, i6));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void y(int i5, long j5) {
        try {
            this.f4585i.execute(new a(new Object[]{this.f4582e, Integer.valueOf(i5)}, i5, j5));
        } catch (RejectedExecutionException unused) {
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = l4.e.f3821a;
        f4578y = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new l4.c("OkHttp Http2Connection", true));
    }

    public f(b bVar) {
        f0.d dVar = new f0.d();
        this.f4594s = dVar;
        f0.d dVar2 = new f0.d();
        this.t = dVar2;
        this.f4598x = new LinkedHashSet();
        this.f4587k = t.f4680a;
        this.f4579a = true;
        this.f4580c = bVar.f4606e;
        this.f4583g = 3;
        dVar.d(7, 16777216);
        String str = bVar.f4603b;
        this.f4582e = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new l4.c(l4.e.k("OkHttp %s Writer", str), false));
        this.f4585i = scheduledThreadPoolExecutor;
        if (bVar.f != 0) {
            c cVar = new c();
            long j5 = bVar.f;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(cVar, j5, j5, TimeUnit.MILLISECONDS);
        }
        this.f4586j = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new l4.c(l4.e.k("OkHttp %s Push Observer", str), true));
        dVar2.d(7, 65535);
        dVar2.d(5, 16384);
        this.f4593r = dVar2.c();
        this.f4595u = bVar.f4602a;
        this.f4596v = new r(bVar.f4605d, true);
        this.f4597w = new C0063f(new p(bVar.f4604c, true));
    }
}
