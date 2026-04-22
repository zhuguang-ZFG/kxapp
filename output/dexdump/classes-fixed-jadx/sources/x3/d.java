package x3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class d<T, C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f6022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f6023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6025e;
    public long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Object f6026g;

    public d(String str, T t, C c6, long j5, TimeUnit timeUnit) {
        c.a.Z(t, "Route");
        c.a.Z(c6, "Connection");
        c.a.Z(timeUnit, "Time unit");
        this.f6021a = str;
        this.f6022b = t;
        this.f6023c = c6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j5 > 0) {
            this.f6024d = timeUnit.toMillis(j5) + jCurrentTimeMillis;
        } else {
            this.f6024d = Long.MAX_VALUE;
        }
        this.f = this.f6024d;
    }

    public abstract void a();

    public abstract boolean b();

    public synchronized boolean c(long j5) {
        return j5 >= this.f;
    }

    public final synchronized void d(long j5, TimeUnit timeUnit) {
        c.a.Z(timeUnit, "Time unit");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f6025e = jCurrentTimeMillis;
        this.f = Math.min(j5 > 0 ? jCurrentTimeMillis + timeUnit.toMillis(j5) : Long.MAX_VALUE, this.f6024d);
    }

    public final String toString() {
        return "[id:" + this.f6021a + "][route:" + this.f6022b + "][state:" + this.f6026g + "]";
    }
}
