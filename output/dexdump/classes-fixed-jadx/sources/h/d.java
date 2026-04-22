package h;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContextView;
import h.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends a implements f.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f3290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ActionBarContextView f3291e;
    public final a.InterfaceC0044a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WeakReference<View> f3292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.appcompat.view.menu.f f3294i;

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        return this.f.a(this, menuItem);
    }

    @Override // h.a
    public final void c() {
        if (this.f3293h) {
            return;
        }
        this.f3293h = true;
        this.f3291e.sendAccessibilityEvent(32);
        this.f.c(this);
    }

    @Override // h.a
    public final View d() {
        WeakReference<View> weakReference = this.f3292g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // h.a
    public final androidx.appcompat.view.menu.f e() {
        return this.f3294i;
    }

    @Override // h.a
    public final MenuInflater f() {
        return new f(this.f3291e.getContext());
    }

    @Override // h.a
    public final CharSequence g() {
        return this.f3291e.getSubtitle();
    }

    @Override // h.a
    public final CharSequence h() {
        return this.f3291e.getTitle();
    }

    @Override // h.a
    public final void i() {
        this.f.b(this, this.f3294i);
    }

    @Override // h.a
    public final boolean j() {
        return this.f3291e.t;
    }

    @Override // h.a
    public final void k(View view) {
        this.f3291e.setCustomView(view);
        this.f3292g = view != null ? new WeakReference<>(view) : null;
    }

    @Override // h.a
    public final void l(int i5) {
        m(this.f3290d.getString(i5));
    }

    @Override // h.a
    public final void m(CharSequence charSequence) {
        this.f3291e.setSubtitle(charSequence);
    }

    @Override // h.a
    public final void n(int i5) {
        o(this.f3290d.getString(i5));
    }

    @Override // h.a
    public final void o(CharSequence charSequence) {
        this.f3291e.setTitle(charSequence);
    }

    @Override // h.a
    public final void p(boolean z5) {
        this.f3284c = z5;
        this.f3291e.setTitleOptional(z5);
    }

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0044a interfaceC0044a) {
        this.f3290d = context;
        this.f3291e = actionBarContextView;
        this.f = interfaceC0044a;
        androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(actionBarContextView.getContext());
        fVar.f426l = 1;
        this.f3294i = fVar;
        fVar.f420e = this;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f fVar) {
        i();
        androidx.appcompat.widget.c cVar = this.f3291e.f686e;
        if (cVar != null) {
            cVar.n();
        }
    }
}
