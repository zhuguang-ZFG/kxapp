package u4;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class c extends y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f5130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f5131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public static c f5132j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5133e;

    @Nullable
    public c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5134g;

    public static final class a extends Thread {
        public a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.n();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            while (true) {
                synchronized (c.class) {
                    c cVarH = c.h();
                    if (cVarH != null) {
                        if (cVarH == c.f5132j) {
                            c.f5132j = null;
                            return;
                        }
                    }
                }
            }
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f5130h = millis;
        f5131i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final IOException j(IOException iOException) {
        return !l() ? iOException : m(iOException);
    }

    public final void k(boolean z5) throws IOException {
        if (l() && z5) {
            throw m(null);
        }
    }

    public IOException m(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void n() {
    }

    @Nullable
    public static c h() throws InterruptedException {
        c cVar = f5132j.f;
        long jNanoTime = System.nanoTime();
        if (cVar == null) {
            c.class.wait(f5130h);
            if (f5132j.f != null || System.nanoTime() - jNanoTime < f5131i) {
                return null;
            }
            return f5132j;
        }
        long j5 = cVar.f5134g - jNanoTime;
        if (j5 > 0) {
            long j6 = j5 / 1000000;
            c.class.wait(j6, (int) (j5 - (1000000 * j6)));
            return null;
        }
        f5132j.f = cVar.f;
        cVar.f = null;
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x0017, B:12:0x001b, B:13:0x002a, B:16:0x0032, B:18:0x003e, B:21:0x004a, B:22:0x004f, B:24:0x0053, B:28:0x005d, B:30:0x0065, B:20:0x0044, B:33:0x006c, B:34:0x0071), top: B:40:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        c cVar;
        c cVar2;
        if (this.f5133e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jMin = this.f5181c;
        boolean z5 = this.f5179a;
        if (jMin != 0 || z5) {
            this.f5133e = true;
            synchronized (c.class) {
                if (f5132j == null) {
                    f5132j = new c();
                    new a().start();
                }
                long jNanoTime = System.nanoTime();
                if (jMin == 0 || !z5) {
                    if (jMin == 0) {
                        if (!z5) {
                            throw new AssertionError();
                        }
                        this.f5134g = c();
                    }
                    long j5 = this.f5134g - jNanoTime;
                    cVar = f5132j;
                    while (true) {
                        cVar2 = cVar.f;
                        if (cVar2 != null || j5 < cVar2.f5134g - jNanoTime) {
                            break;
                        } else {
                            cVar = cVar2;
                        }
                    }
                    this.f = cVar2;
                    cVar.f = this;
                    if (cVar == f5132j) {
                        c.class.notify();
                    }
                } else {
                    jMin = Math.min(jMin, c() - jNanoTime);
                }
                this.f5134g = jMin + jNanoTime;
                long j52 = this.f5134g - jNanoTime;
                cVar = f5132j;
                while (true) {
                    cVar2 = cVar.f;
                    if (cVar2 != null) {
                        break;
                        break;
                    }
                    cVar = cVar2;
                }
                this.f = cVar2;
                cVar.f = this;
                if (cVar == f5132j) {
                }
            }
        }
    }

    public final boolean l() {
        if (!this.f5133e) {
            return false;
        }
        this.f5133e = false;
        synchronized (c.class) {
            c cVar = f5132j;
            while (cVar != null) {
                c cVar2 = cVar.f;
                if (cVar2 == this) {
                    cVar.f = this.f;
                    this.f = null;
                    return false;
                }
                cVar = cVar2;
            }
            return true;
        }
    }
}
