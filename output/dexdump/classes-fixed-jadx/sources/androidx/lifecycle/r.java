package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.f;
import androidx.lifecycle.t;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final r f1490j = new r();
    public Handler f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1491a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1492c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1493d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1494e = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f1495g = new k(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f1496h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f1497i = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            r rVar = r.this;
            int i5 = rVar.f1492c;
            k kVar = rVar.f1495g;
            if (i5 == 0) {
                rVar.f1493d = true;
                kVar.e(f.b.ON_PAUSE);
            }
            if (rVar.f1491a == 0 && rVar.f1493d) {
                kVar.e(f.b.ON_STOP);
                rVar.f1494e = true;
            }
        }
    }

    public class b implements t.a {
        public b() {
        }
    }

    public final void a() {
        int i5 = this.f1492c + 1;
        this.f1492c = i5;
        if (i5 == 1) {
            if (!this.f1493d) {
                this.f.removeCallbacks(this.f1496h);
            } else {
                this.f1495g.e(f.b.ON_RESUME);
                this.f1493d = false;
            }
        }
    }

    @Override // androidx.lifecycle.j
    public final f getLifecycle() {
        return this.f1495g;
    }
}
