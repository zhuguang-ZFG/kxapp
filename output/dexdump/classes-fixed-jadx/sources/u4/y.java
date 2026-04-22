package u4;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5178d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5181c;

    public class a extends y {
        @Override // u4.y
        public final y d(long j5) {
            return this;
        }

        @Override // u4.y
        public final void f() {
        }

        @Override // u4.y
        public final y g(long j5, TimeUnit timeUnit) {
            return this;
        }
    }

    public y a() {
        this.f5179a = false;
        return this;
    }

    public y b() {
        this.f5181c = 0L;
        return this;
    }

    public long c() {
        if (this.f5179a) {
            return this.f5180b;
        }
        throw new IllegalStateException("No deadline");
    }

    public y d(long j5) {
        this.f5179a = true;
        this.f5180b = j5;
        return this;
    }

    public boolean e() {
        return this.f5179a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f5179a && this.f5180b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public y g(long j5, TimeUnit timeUnit) {
        if (j5 < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j5);
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.f5181c = timeUnit.toNanos(j5);
        return this;
    }
}
