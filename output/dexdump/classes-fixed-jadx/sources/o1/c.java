package o1;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.d f4096a;

    public c(com.google.android.material.floatingactionbutton.d dVar) {
        this.f4096a = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        com.google.android.material.floatingactionbutton.d dVar = this.f4096a;
        float rotation = dVar.f2334x.getRotation();
        if (dVar.f2328q == rotation) {
            return true;
        }
        dVar.f2328q = rotation;
        dVar.o();
        return true;
    }
}
