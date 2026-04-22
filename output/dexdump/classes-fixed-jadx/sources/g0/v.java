package g0;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f3228a;

    public v(View view) {
        this.f3228a = new WeakReference<>(view);
    }

    public final void a(float f) {
        View view = this.f3228a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void b() {
        View view = this.f3228a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j5) {
        View view = this.f3228a.get();
        if (view != null) {
            view.animate().setDuration(j5);
        }
    }

    public final void e(float f) {
        View view = this.f3228a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }

    public final void d(w wVar) {
        View view = this.f3228a.get();
        if (view != null) {
            if (wVar != null) {
                view.animate().setListener(new t(wVar, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }
}
