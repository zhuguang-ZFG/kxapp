package k4;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class w implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f3750a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n4.i f3751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f3752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3753e;
    public boolean f;

    public final class a extends l4.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e f3754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile AtomicInteger f3755d;

        public a(e eVar) {
            super("OkHttp %s", w.this.f3752d.f3757a.m());
            this.f3755d = new AtomicInteger(0);
            this.f3754c = eVar;
        }

        @Override // l4.b
        public final void a() {
            e eVar = this.f3754c;
            w wVar = w.this;
            n4.i iVar = wVar.f3751c;
            u uVar = wVar.f3750a;
            iVar.f4064e.i();
            boolean z5 = false;
            try {
                try {
                } catch (Throwable th) {
                    uVar.f3698a.e(this);
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                eVar.onResponse(wVar, wVar.c());
            } catch (IOException e6) {
                e = e6;
                z5 = true;
                if (z5) {
                    r4.f.f4775a.m(4, "Callback failure for " + wVar.e(), e);
                } else {
                    eVar.onFailure(wVar, e);
                }
            } catch (Throwable th3) {
                th = th3;
                z5 = true;
                wVar.cancel();
                if (!z5) {
                    IOException iOException = new IOException("canceled due to " + th);
                    iOException.addSuppressed(th);
                    eVar.onFailure(wVar, iOException);
                }
                throw th;
            }
            uVar.f3698a.e(this);
        }
    }

    public w(u uVar, x xVar, boolean z5) {
        this.f3750a = uVar;
        this.f3752d = xVar;
        this.f3753e = z5;
    }

    public static w d(u uVar, x xVar, boolean z5) {
        w wVar = new w(uVar, xVar, z5);
        wVar.f3751c = new n4.i(uVar, wVar);
        return wVar;
    }

    public final void a(e eVar) {
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        n4.i iVar = this.f3751c;
        iVar.getClass();
        iVar.f = r4.f.f4775a.k();
        iVar.f4063d.getClass();
        this.f3750a.f3698a.a(new a(eVar));
    }

    public final z b() {
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        this.f3751c.f4064e.i();
        n4.i iVar = this.f3751c;
        iVar.getClass();
        iVar.f = r4.f.f4775a.k();
        iVar.f4063d.getClass();
        try {
            this.f3750a.f3698a.b(this);
            return c();
        } finally {
            this.f3750a.f3698a.f(this);
        }
    }

    @Override // k4.d
    public final void cancel() {
        this.f3751c.a();
    }

    public final Object clone() {
        return d(this.f3750a, this.f3752d, this.f3753e);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z c() throws Throwable {
        boolean z5;
        ArrayList arrayList = new ArrayList();
        u uVar = this.f3750a;
        arrayList.addAll(uVar.f);
        arrayList.add(new o4.i(uVar));
        arrayList.add(new o4.a(uVar.f3705j));
        arrayList.add(new m4.a());
        arrayList.add(new n4.a());
        boolean z6 = this.f3753e;
        if (!z6) {
            arrayList.addAll(uVar.f3702g);
        }
        arrayList.add(new o4.b(z6));
        n4.i iVar = this.f3751c;
        x xVar = this.f3752d;
        try {
            z zVarA = new o4.f(arrayList, iVar, null, 0, xVar, this, uVar.f3717x, uVar.f3718y, uVar.f3719z).a(xVar);
            if (this.f3751c.d()) {
                l4.e.d(zVarA);
                throw new IOException("Canceled");
            }
            this.f3751c.f(null);
            return zVarA;
        } catch (IOException e5) {
            try {
                throw this.f3751c.f(e5);
            } catch (Throwable th) {
                th = th;
                z5 = true;
                if (!z5) {
                    this.f3751c.f(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z5 = false;
            if (!z5) {
            }
            throw th;
        }
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3751c.d() ? "canceled " : GcodePreprocessorUtils.EMPTY);
        sb.append(this.f3753e ? "web socket" : "call");
        sb.append(" to ");
        sb.append(this.f3752d.f3757a.m());
        return sb.toString();
    }
}
