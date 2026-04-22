package androidx.appcompat.app;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p extends c.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final /* synthetic */ l f264j0;

    public p(l lVar) {
        this.f264j0 = lVar;
    }

    @Override // g0.w
    public final void a() {
        l lVar = this.f264j0;
        lVar.f221p.setAlpha(1.0f);
        lVar.f224s.d(null);
        lVar.f224s = null;
    }

    @Override // c.a, g0.w
    public final void g() {
        l lVar = this.f264j0;
        lVar.f221p.setVisibility(0);
        lVar.f221p.sendAccessibilityEvent(32);
        if (lVar.f221p.getParent() instanceof View) {
            View view = (View) lVar.f221p.getParent();
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            view.requestApplyInsets();
        }
    }
}
