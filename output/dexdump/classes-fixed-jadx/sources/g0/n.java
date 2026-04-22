package g0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3204a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewTreeObserver f3205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f3206d;

    public n(ViewGroup viewGroup, Runnable runnable) {
        this.f3204a = viewGroup;
        this.f3205c = viewGroup.getViewTreeObserver();
        this.f3206d = runnable;
    }

    public static void a(ViewGroup viewGroup, Runnable runnable) {
        if (viewGroup == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        n nVar = new n(viewGroup, runnable);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(nVar);
        viewGroup.addOnAttachStateChangeListener(nVar);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f3205c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f3205c.isAlive();
        View view2 = this.f3204a;
        (zIsAlive ? this.f3205c : view2.getViewTreeObserver()).removeOnPreDrawListener(this);
        view2.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f3205c.isAlive();
        View view = this.f3204a;
        (zIsAlive ? this.f3205c : view.getViewTreeObserver()).removeOnPreDrawListener(this);
        view.removeOnAttachStateChangeListener(this);
        this.f3206d.run();
        return true;
    }
}
