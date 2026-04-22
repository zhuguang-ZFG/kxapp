package u4;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j extends y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y f5143e;

    public j(y yVar) {
        if (yVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f5143e = yVar;
    }

    @Override // u4.y
    public final y a() {
        return this.f5143e.a();
    }

    @Override // u4.y
    public final y b() {
        return this.f5143e.b();
    }

    @Override // u4.y
    public final long c() {
        return this.f5143e.c();
    }

    @Override // u4.y
    public final y d(long j5) {
        return this.f5143e.d(j5);
    }

    @Override // u4.y
    public final boolean e() {
        return this.f5143e.e();
    }

    @Override // u4.y
    public final void f() throws InterruptedIOException {
        this.f5143e.f();
    }

    @Override // u4.y
    public final y g(long j5, TimeUnit timeUnit) {
        return this.f5143e.g(j5, timeUnit);
    }
}
