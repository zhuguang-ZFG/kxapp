package x3;

import java.io.IOException;
import java.util.Date;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class e<T> implements Future<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lock f6027a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Condition f6028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f6029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f6030e;
    public T f;

    public e(ReentrantLock reentrantLock) {
        this.f6027a = reentrantLock;
        this.f6028c = reentrantLock.newCondition();
    }

    public final boolean a(Date date) {
        boolean zAwaitUntil;
        this.f6027a.lock();
        try {
            if (this.f6029d) {
                throw new InterruptedException("Operation interrupted");
            }
            if (date != null) {
                zAwaitUntil = this.f6028c.awaitUntil(date);
            } else {
                this.f6028c.await();
                zAwaitUntil = true;
            }
            if (this.f6029d) {
                throw new InterruptedException("Operation interrupted");
            }
            return zAwaitUntil;
        } finally {
            this.f6027a.unlock();
        }
    }

    public abstract d b(long j5, TimeUnit timeUnit);

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        this.f6027a.lock();
        try {
            if (this.f6030e) {
                this.f6027a.unlock();
                return false;
            }
            this.f6030e = true;
            this.f6029d = true;
            this.f6028c.signalAll();
            return true;
        } finally {
            this.f6027a.unlock();
        }
    }

    @Override // java.util.concurrent.Future
    public final T get() throws ExecutionException {
        try {
            return get(0L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e5) {
            throw new ExecutionException(e5);
        }
    }

    @Override // java.util.concurrent.Future
    public final T get(long j5, TimeUnit timeUnit) {
        c.a.Z(timeUnit, "Time unit");
        this.f6027a.lock();
        try {
            try {
                if (!this.f6030e) {
                    this.f = (T) b(j5, timeUnit);
                    this.f6030e = true;
                }
                return this.f;
            } catch (IOException e5) {
                this.f6030e = true;
                this.f = null;
                throw new ExecutionException(e5);
            }
        } finally {
            this.f6027a.unlock();
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6029d;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6030e;
    }
}
