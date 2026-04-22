package k4;

import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import k4.w;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ThreadPoolExecutor f3657c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3655a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3656b = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f3658d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f3659e = new ArrayDeque();
    public final ArrayDeque f = new ArrayDeque();

    public final void a(w.a aVar) {
        w.a aVarD;
        synchronized (this) {
            try {
                this.f3658d.add(aVar);
                w wVar = w.this;
                if (!wVar.f3753e && (aVarD = d(wVar.f3752d.f3757a.f3672d)) != null) {
                    aVar.f3755d = aVarD.f3755d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
    }

    public final synchronized void b(w wVar) {
        this.f.add(wVar);
    }

    public final synchronized ExecutorService c() {
        if (this.f3657c == null) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            SynchronousQueue synchronousQueue = new SynchronousQueue();
            byte[] bArr = l4.e.f3821a;
            this.f3657c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new l4.c("OkHttp Dispatcher", false));
        }
        return this.f3657c;
    }

    public final synchronized int h() {
        return this.f3659e.size() + this.f.size();
    }

    public final void i(int i5) {
        if (i5 < 1) {
            throw new IllegalArgumentException(androidx.activity.b.i("max < 1: ", i5));
        }
        synchronized (this) {
            this.f3655a = i5;
        }
        g();
    }

    @Nullable
    public final w.a d(String str) {
        for (w.a aVar : this.f3659e) {
            if (w.this.f3752d.f3757a.f3672d.equals(str)) {
                return aVar;
            }
        }
        for (w.a aVar2 : this.f3658d) {
            if (w.this.f3752d.f3757a.f3672d.equals(str)) {
                return aVar2;
            }
        }
        return null;
    }

    public final void e(w.a aVar) {
        aVar.f3755d.decrementAndGet();
        ArrayDeque arrayDeque = this.f3659e;
        synchronized (this) {
            if (!arrayDeque.remove(aVar)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        g();
    }

    public final void f(w wVar) {
        ArrayDeque arrayDeque = this.f;
        synchronized (this) {
            if (!arrayDeque.remove(wVar)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        g();
    }

    public final void g() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f3658d.iterator();
            while (it.hasNext()) {
                w.a aVar = (w.a) it.next();
                if (this.f3659e.size() >= this.f3655a) {
                    break;
                }
                if (aVar.f3755d.get() < this.f3656b) {
                    it.remove();
                    aVar.f3755d.incrementAndGet();
                    arrayList.add(aVar);
                    this.f3659e.add(aVar);
                }
            }
            h();
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            w.a aVar2 = (w.a) arrayList.get(i5);
            ExecutorService executorServiceC = c();
            w wVar = w.this;
            try {
                try {
                    ((ThreadPoolExecutor) executorServiceC).execute(aVar2);
                } catch (RejectedExecutionException e5) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e5);
                    wVar.f3751c.f(interruptedIOException);
                    aVar2.f3754c.onFailure(wVar, interruptedIOException);
                    wVar.f3750a.f3698a.e(aVar2);
                }
            } catch (Throwable th) {
                wVar.f3750a.f3698a.e(aVar2);
                throw th;
            }
        }
    }
}
