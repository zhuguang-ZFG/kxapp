package i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import n.h;
import t3.n;
import v3.q;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3394c;

    public /* synthetic */ b(n nVar, q qVar) {
        this.f3392a = nVar;
        this.f3394c = qVar == null ? v.a.f : qVar;
        this.f3393b = new a4.b(128);
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof b0.b)) {
            return menuItem;
        }
        b0.b bVar = (b0.b) menuItem;
        if (((h) this.f3393b) == null) {
            this.f3393b = new h();
        }
        MenuItem menuItem2 = (MenuItem) ((h) this.f3393b).getOrDefault(menuItem, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c((Context) this.f3392a, bVar);
        ((h) this.f3393b).put(bVar, cVar);
        return cVar;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof b0.c)) {
            return subMenu;
        }
        b0.c cVar = (b0.c) subMenu;
        if (((h) this.f3394c) == null) {
            this.f3394c = new h();
        }
        SubMenu subMenu2 = (SubMenu) ((h) this.f3394c).getOrDefault(cVar, null);
        if (subMenu2 != null) {
            return subMenu2;
        }
        g gVar = new g((Context) this.f3392a, cVar);
        ((h) this.f3394c).put(cVar, gVar);
        return gVar;
    }
}
