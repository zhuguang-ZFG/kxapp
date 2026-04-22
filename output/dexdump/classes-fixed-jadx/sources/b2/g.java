package b2;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends u<AtomicLong> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f1905a;

    public g(u uVar) {
        this.f1905a = uVar;
    }

    @Override // b2.u
    public final AtomicLong a(i2.a aVar) {
        return new AtomicLong(((Number) this.f1905a.a(aVar)).longValue());
    }

    @Override // b2.u
    public final void b(i2.b bVar, AtomicLong atomicLong) {
        this.f1905a.b(bVar, Long.valueOf(atomicLong.get()));
    }
}
