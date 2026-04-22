package h;

import android.view.View;
import android.view.animation.Interpolator;
import g0.v;
import g0.w;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f3334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f3335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3336e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3333b = -1;
    public final a f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<v> f3332a = new ArrayList<>();

    public class a extends c.a {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f3337j0 = false;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int f3338k0 = 0;

        public a() {
        }

        @Override // c.a, g0.w
        public final void g() {
            if (this.f3337j0) {
                return;
            }
            this.f3337j0 = true;
            w wVar = g.this.f3335d;
            if (wVar != null) {
                wVar.g();
            }
        }

        @Override // g0.w
        public final void a() {
            int i5 = this.f3338k0 + 1;
            this.f3338k0 = i5;
            g gVar = g.this;
            if (i5 == gVar.f3332a.size()) {
                w wVar = gVar.f3335d;
                if (wVar != null) {
                    wVar.a();
                }
                this.f3338k0 = 0;
                this.f3337j0 = false;
                gVar.f3336e = false;
            }
        }
    }

    public final void a() {
        if (this.f3336e) {
            Iterator<v> it = this.f3332a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f3336e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f3336e) {
            return;
        }
        for (v vVar : this.f3332a) {
            long j5 = this.f3333b;
            if (j5 >= 0) {
                vVar.c(j5);
            }
            Interpolator interpolator = this.f3334c;
            if (interpolator != null && (view = vVar.f3228a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f3335d != null) {
                vVar.d(this.f);
            }
            View view2 = vVar.f3228a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f3336e = true;
    }
}
