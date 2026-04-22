package s3;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements b3.a, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4827a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d3.f f4828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t2.h f4829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f4830e;
    public volatile Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f4831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile TimeUnit f4832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f4833i;

    public b(c.a aVar, d3.f fVar, p3.c cVar) {
        this.f4827a = aVar;
        this.f4828c = fVar;
        this.f4829d = cVar;
    }

    public final void a() {
        d3.f fVar;
        t2.h hVar;
        Object obj;
        long j5;
        TimeUnit timeUnit;
        synchronized (this.f4829d) {
            if (this.f4833i) {
                return;
            }
            this.f4833i = true;
            try {
                try {
                    this.f4829d.shutdown();
                    this.f4827a.getClass();
                    fVar = this.f4828c;
                    hVar = this.f4829d;
                    obj = null;
                    j5 = 0;
                    timeUnit = TimeUnit.MILLISECONDS;
                } catch (IOException unused) {
                    this.f4827a.getClass();
                    fVar = this.f4828c;
                    hVar = this.f4829d;
                    obj = null;
                    j5 = 0;
                    timeUnit = TimeUnit.MILLISECONDS;
                }
                fVar.a(hVar, obj, j5, timeUnit);
            } catch (Throwable th) {
                this.f4828c.a(this.f4829d, null, 0L, TimeUnit.MILLISECONDS);
                throw th;
            }
        }
    }

    public final void b() {
        d3.f fVar;
        t2.h hVar;
        Object obj;
        long j5;
        TimeUnit timeUnit;
        synchronized (this.f4829d) {
            if (this.f4833i) {
                return;
            }
            this.f4833i = true;
            try {
                if (this.f4830e) {
                    fVar = this.f4828c;
                    hVar = this.f4829d;
                    obj = this.f;
                    j5 = this.f4831g;
                    timeUnit = this.f4832h;
                } else {
                    try {
                        this.f4829d.close();
                        this.f4827a.getClass();
                        fVar = this.f4828c;
                        hVar = this.f4829d;
                        obj = null;
                        j5 = 0;
                        timeUnit = TimeUnit.MILLISECONDS;
                    } catch (IOException unused) {
                        this.f4827a.getClass();
                        fVar = this.f4828c;
                        hVar = this.f4829d;
                        obj = null;
                        j5 = 0;
                        timeUnit = TimeUnit.MILLISECONDS;
                    }
                }
                fVar.a(hVar, obj, j5, timeUnit);
            } catch (Throwable th) {
                this.f4828c.a(this.f4829d, null, 0L, TimeUnit.MILLISECONDS);
                throw th;
            }
        }
    }

    @Override // b3.a
    public final boolean cancel() {
        boolean z5 = this.f4833i;
        this.f4827a.getClass();
        a();
        return !z5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    public final void d(long j5, TimeUnit timeUnit) {
        synchronized (this.f4829d) {
            this.f4831g = j5;
            this.f4832h = timeUnit;
        }
    }
}
