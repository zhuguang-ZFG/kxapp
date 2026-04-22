package p3;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k implements b3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Future f4325a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f4326c;

    public k(l lVar, x3.b bVar) {
        this.f4326c = lVar;
        this.f4325a = bVar;
    }

    @Override // b3.a
    public final boolean cancel() {
        return this.f4325a.cancel(true);
    }

    public final c a(long j5, TimeUnit timeUnit) throws InterruptedException, d3.c {
        Future future = this.f4325a;
        l lVar = this.f4326c;
        lVar.getClass();
        try {
            b bVar = (b) future.get(j5, timeUnit);
            if (bVar == null || future.isCancelled()) {
                throw new InterruptedException();
            }
            c.a.o("Pool entry with no connection", bVar.f6023c != 0);
            lVar.f4327a.getClass();
            return new c(bVar);
        } catch (TimeoutException unused) {
            throw new d3.c();
        }
    }
}
