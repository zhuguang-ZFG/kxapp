package q1;

import android.view.MenuItem;
import androidx.appcompat.view.menu.f;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import q1.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f4495a;

    public e(BottomNavigationView bottomNavigationView) {
        this.f4495a = bottomNavigationView;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f fVar) {
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        g gVar = this.f4495a;
        gVar.getClass();
        g.b bVar = gVar.f4500g;
        return (bVar == null || ((com.kvenjoy.kdraw.f) bVar).f2626c.lambda$onCreate$0(menuItem)) ? false : true;
    }
}
