package q4;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.concurrent.RejectedExecutionException;
import javax.annotation.Nullable;
import u4.w;
import u4.x;
import u4.y;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4646a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f4649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f4650e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f4651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f4652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f4653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f4654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public int f4655k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public IOException f4656l;

    public final class a implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u4.d f4657a = new u4.d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4659d;

        public a() {
        }

        @Override // u4.w
        public final y timeout() {
            return q.this.f4654j;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(boolean z5) throws IOException {
            q qVar;
            long jMin;
            q qVar2;
            boolean z6;
            synchronized (q.this) {
                q.this.f4654j.i();
                while (true) {
                    try {
                        qVar = q.this;
                        if (qVar.f4647b > 0 || this.f4659d || this.f4658c || qVar.f4655k != 0) {
                            break;
                        } else {
                            qVar.j();
                        }
                    } finally {
                        q.this.f4654j.o();
                    }
                }
                qVar.f4654j.o();
                q.this.b();
                jMin = Math.min(q.this.f4647b, this.f4657a.f5137c);
                qVar2 = q.this;
                qVar2.f4647b -= jMin;
            }
            qVar2.f4654j.i();
            if (z5) {
                try {
                    z6 = jMin == this.f4657a.f5137c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            q qVar3 = q.this;
            qVar3.f4649d.u(qVar3.f4648c, z6, this.f4657a, jMin);
        }

        @Override // u4.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            synchronized (q.this) {
                if (this.f4658c) {
                    return;
                }
                q qVar = q.this;
                if (!qVar.f4652h.f4659d) {
                    if (this.f4657a.f5137c > 0) {
                        while (this.f4657a.f5137c > 0) {
                            a(true);
                        }
                    } else {
                        qVar.f4649d.u(qVar.f4648c, true, null, 0L);
                    }
                }
                synchronized (q.this) {
                    this.f4658c = true;
                }
                q.this.f4649d.flush();
                q.this.a();
            }
        }

        @Override // u4.w, java.io.Flushable
        public final void flush() throws IOException {
            synchronized (q.this) {
                q.this.b();
            }
            while (this.f4657a.f5137c > 0) {
                a(false);
                q.this.f4649d.flush();
            }
        }

        @Override // u4.w
        public final void write(u4.d dVar, long j5) throws IOException {
            u4.d dVar2 = this.f4657a;
            dVar2.write(dVar, j5);
            while (dVar2.f5137c >= 16384) {
                a(false);
            }
        }
    }

    public final class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u4.d f4661a = new u4.d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final u4.d f4662c = new u4.d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f4663d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4664e;
        public boolean f;

        public b(long j5) {
            this.f4663d = j5;
        }

        @Override // u4.x
        public final y timeout() {
            return q.this.f4653i;
        }

        @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j5;
            synchronized (q.this) {
                this.f4664e = true;
                u4.d dVar = this.f4662c;
                j5 = dVar.f5137c;
                dVar.a();
                q.this.notifyAll();
            }
            if (j5 > 0) {
                q.this.f4649d.r(j5);
            }
            q.this.a();
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
        @Override // u4.x
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final long read(u4.d dVar, long j5) throws Throwable {
            Throwable uVar;
            long j6;
            if (j5 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j5);
            }
            while (true) {
                synchronized (q.this) {
                    q.this.f4653i.i();
                    try {
                        q qVar = q.this;
                        if (qVar.f4655k != 0) {
                            uVar = qVar.f4656l;
                            if (uVar == null) {
                                uVar = new u(q.this.f4655k);
                            }
                        } else {
                            uVar = null;
                        }
                        if (this.f4664e) {
                            throw new IOException("stream closed");
                        }
                        u4.d dVar2 = this.f4662c;
                        long j7 = dVar2.f5137c;
                        if (j7 > 0) {
                            j6 = dVar2.read(dVar, Math.min(j5, j7));
                            q qVar2 = q.this;
                            long j8 = qVar2.f4646a + j6;
                            qVar2.f4646a = j8;
                            if (uVar == null && j8 >= qVar2.f4649d.f4594s.c() / 2) {
                                q qVar3 = q.this;
                                qVar3.f4649d.y(qVar3.f4648c, qVar3.f4646a);
                                q.this.f4646a = 0L;
                            }
                        } else {
                            if (this.f || uVar != null) {
                                break;
                            }
                            q.this.j();
                        }
                    } finally {
                        q.this.f4653i.o();
                    }
                }
                if (j6 == -1) {
                    q.this.f4649d.r(j6);
                    return j6;
                }
                if (uVar == null) {
                    return -1L;
                }
                throw uVar;
            }
            j6 = -1;
            if (j6 == -1) {
            }
        }
    }

    public class c extends u4.c {
        public c() {
        }

        @Override // u4.c
        public final IOException m(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public final void o() throws IOException {
            if (l()) {
                throw m(null);
            }
        }

        @Override // u4.c
        public final void n() {
            q.this.e(6);
            f fVar = q.this.f4649d;
            synchronized (fVar) {
                long j5 = fVar.o;
                long j6 = fVar.f4590n;
                if (j5 < j6) {
                    return;
                }
                fVar.f4590n = j6 + 1;
                fVar.f4591p = System.nanoTime() + 1000000000;
                try {
                    fVar.f4585i.execute(new g(fVar, fVar.f4582e));
                } catch (RejectedExecutionException unused) {
                }
            }
        }
    }

    public q(int i5, f fVar, boolean z5, boolean z6, @Nullable k4.p pVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f4650e = arrayDeque;
        this.f4653i = new c();
        this.f4654j = new c();
        if (fVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.f4648c = i5;
        this.f4649d = fVar;
        this.f4647b = fVar.t.c();
        b bVar = new b(fVar.f4594s.c());
        this.f4651g = bVar;
        a aVar = new a();
        this.f4652h = aVar;
        bVar.f = z6;
        aVar.f4659d = z5;
        if (pVar != null) {
            arrayDeque.add(pVar);
        }
        if (f() && pVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!f() && pVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z5;
        boolean zG;
        synchronized (this) {
            b bVar = this.f4651g;
            if (bVar.f || !bVar.f4664e) {
                z5 = false;
                zG = g();
            } else {
                a aVar = this.f4652h;
                if (aVar.f4659d || aVar.f4658c) {
                    z5 = true;
                }
                zG = g();
            }
        }
        if (z5) {
            c(6, null);
        } else {
            if (zG) {
                return;
            }
            this.f4649d.k(this.f4648c);
        }
    }

    public final void b() throws IOException {
        a aVar = this.f4652h;
        if (aVar.f4658c) {
            throw new IOException("stream closed");
        }
        if (aVar.f4659d) {
            throw new IOException("stream finished");
        }
        if (this.f4655k != 0) {
            IOException iOException = this.f4656l;
            if (iOException == null) {
                throw new u(this.f4655k);
            }
        }
    }

    public final boolean d(int i5, @Nullable IOException iOException) {
        synchronized (this) {
            if (this.f4655k != 0) {
                return false;
            }
            if (this.f4651g.f && this.f4652h.f4659d) {
                return false;
            }
            this.f4655k = i5;
            this.f4656l = iOException;
            notifyAll();
            this.f4649d.k(this.f4648c);
            return true;
        }
    }

    public final void e(int i5) {
        if (d(i5, null)) {
            this.f4649d.v(this.f4648c, i5);
        }
    }

    public final boolean f() {
        return this.f4649d.f4579a == ((this.f4648c & 1) == 1);
    }

    public final synchronized boolean g() {
        if (this.f4655k != 0) {
            return false;
        }
        b bVar = this.f4651g;
        if (bVar.f || bVar.f4664e) {
            a aVar = this.f4652h;
            if (aVar.f4659d || aVar.f4658c) {
                if (this.f) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void h(k4.p pVar, boolean z5) {
        boolean zG;
        synchronized (this) {
            if (this.f && z5) {
                this.f4651g.getClass();
            } else {
                this.f = true;
                this.f4650e.add(pVar);
            }
            if (z5) {
                this.f4651g.f = true;
            }
            zG = g();
            notifyAll();
        }
        if (zG) {
            return;
        }
        this.f4649d.k(this.f4648c);
    }

    public final synchronized void i(int i5) {
        if (this.f4655k == 0) {
            this.f4655k = i5;
            notifyAll();
        }
    }

    public final void j() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final void c(int i5, @Nullable IOException iOException) {
        if (!d(i5, iOException)) {
            return;
        }
        this.f4649d.f4596v.o(this.f4648c, i5);
    }
}
