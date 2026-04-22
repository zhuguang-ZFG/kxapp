package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.appcompat.view.menu.j;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f364a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f367e;
    public j.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f368g = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f369h = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f371j;

    public a(Context context) {
        this.f364a = context;
        this.f367e = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean c(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return this.f371j;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(j.a aVar) {
        this.f = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean m(h hVar) {
        return false;
    }
}
