package p3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends x3.d<e3.a, d3.j> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c.a f4300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f4301i;

    public b(c.a aVar, String str, e3.a aVar2, d3.j jVar, long j5, TimeUnit timeUnit) {
        super(str, aVar2, jVar, j5, timeUnit);
        this.f4300h = aVar;
    }

    @Override // x3.d
    public final void a() {
        try {
            e();
        } catch (IOException unused) {
            this.f4300h.getClass();
        }
    }

    @Override // x3.d
    public final boolean b() {
        return !((t2.h) this.f6023c).isOpen();
    }

    @Override // x3.d
    public final boolean c(long j5) {
        boolean zC = super.c(j5);
        if (zC) {
            this.f4300h.getClass();
        }
        return zC;
    }

    public final void e() {
        ((t2.h) this.f6023c).close();
    }
}
