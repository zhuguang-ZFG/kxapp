package n4;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import k4.n;
import k4.u;
import k4.w;
import k4.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f4060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f4061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k4.d f4062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f4063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4064e;

    @Nullable
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x f4065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f4066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f4067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public c f4068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4072n;
    public boolean o;

    public class a extends u4.c {
        public a() {
        }

        @Override // u4.c
        public final void n() {
            i.this.a();
        }
    }

    public static final class b extends WeakReference<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f4074a;

        public b(i iVar, Object obj) {
            super(iVar);
            this.f4074a = obj;
        }
    }

    public final void b() {
        synchronized (this.f4061b) {
            if (this.o) {
                throw new IllegalStateException();
            }
            this.f4068j = null;
        }
    }

    @Nullable
    public final IOException c(c cVar, boolean z5, boolean z6, @Nullable IOException iOException) {
        boolean z7;
        synchronized (this.f4061b) {
            c cVar2 = this.f4068j;
            if (cVar != cVar2) {
                return iOException;
            }
            boolean z8 = true;
            if (z5) {
                z7 = !this.f4069k;
                this.f4069k = true;
            } else {
                z7 = false;
            }
            if (z6) {
                if (!this.f4070l) {
                    z7 = true;
                }
                this.f4070l = true;
            }
            if (this.f4069k && this.f4070l && z7) {
                cVar2.a().f4039m++;
                this.f4068j = null;
            } else {
                z8 = false;
            }
            return z8 ? e(iOException, false) : iOException;
        }
    }

    public final boolean d() {
        boolean z5;
        synchronized (this.f4061b) {
            z5 = this.f4071m;
        }
        return z5;
    }

    @Nullable
    public final IOException f(@Nullable IOException iOException) {
        synchronized (this.f4061b) {
            this.o = true;
        }
        return e(iOException, false);
    }

    public final void a() {
        c cVar;
        e eVar;
        synchronized (this.f4061b) {
            this.f4071m = true;
            cVar = this.f4068j;
            d dVar = this.f4066h;
            if (dVar == null || (eVar = dVar.f4026h) == null) {
                eVar = this.f4067i;
            }
        }
        if (cVar != null) {
            cVar.f4011e.cancel();
        } else if (eVar != null) {
            l4.e.e(eVar.f4031d);
        }
    }

    @Nullable
    public final IOException e(@Nullable IOException iOException, boolean z5) {
        e eVar;
        Socket socketG;
        boolean z6;
        synchronized (this.f4061b) {
            if (z5) {
                if (this.f4068j != null) {
                    throw new IllegalStateException("cannot release connection while it is in use");
                }
            }
            eVar = this.f4067i;
            socketG = (eVar != null && this.f4068j == null && (z5 || this.o)) ? g() : null;
            if (this.f4067i != null) {
                eVar = null;
            }
            z6 = this.o && this.f4068j == null;
        }
        l4.e.e(socketG);
        if (eVar != null) {
            this.f4063d.getClass();
        }
        if (z6) {
            if (!this.f4072n && this.f4064e.l()) {
                InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
                if (iOException != null) {
                    interruptedIOException.initCause(iOException);
                }
                iOException = interruptedIOException;
            }
            this.f4063d.getClass();
        }
        return iOException;
    }

    @Nullable
    public final Socket g() {
        int size = this.f4067i.f4041p.size();
        boolean z5 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            }
            if (((Reference) this.f4067i.f4041p.get(i5)).get() == this) {
                break;
            }
            i5++;
        }
        if (i5 == -1) {
            throw new IllegalStateException();
        }
        e eVar = this.f4067i;
        eVar.f4041p.remove(i5);
        this.f4067i = null;
        if (eVar.f4041p.isEmpty()) {
            eVar.f4042q = System.nanoTime();
            f fVar = this.f4061b;
            fVar.getClass();
            if (eVar.f4037k || fVar.f4044a == 0) {
                fVar.f4047d.remove(eVar);
                z5 = true;
            } else {
                fVar.notifyAll();
            }
            if (z5) {
                return eVar.f4032e;
            }
        }
        return null;
    }

    public i(u uVar, w wVar) {
        a aVar = new a();
        this.f4064e = aVar;
        this.f4060a = uVar;
        u.a aVar2 = l4.a.f3817a;
        androidx.appcompat.app.u uVar2 = uVar.f3712r;
        aVar2.getClass();
        this.f4061b = (f) uVar2.f276b;
        this.f4062c = wVar;
        this.f4063d = (n) ((com.kvenjoy.kdraw.w) uVar.f3703h).f2837d;
        aVar.g(uVar.f3716w, TimeUnit.MILLISECONDS);
    }
}
