package androidx.appcompat.view.menu;

import android.view.MenuItem;
import androidx.appcompat.view.menu.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.d f399a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MenuItem f400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b.c f402e;

    public c(b.c cVar, b.d dVar, h hVar, f fVar) {
        this.f402e = cVar;
        this.f399a = dVar;
        this.f400c = hVar;
        this.f401d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.d dVar = this.f399a;
        if (dVar != null) {
            b.c cVar = this.f402e;
            b.this.B = true;
            dVar.f397b.c(false);
            b.this.B = false;
        }
        MenuItem menuItem = this.f400c;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.f401d.q(menuItem, null, 4);
        }
    }
}
