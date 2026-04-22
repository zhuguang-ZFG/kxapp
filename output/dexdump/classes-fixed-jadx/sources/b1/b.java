package b1;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import g0.p;
import g0.v;
import h0.f;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f1901a;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f1901a = swipeDismissBehavior;
    }

    @Override // h0.f
    public final boolean a(View view) {
        SwipeDismissBehavior swipeDismissBehavior = this.f1901a;
        boolean z5 = false;
        if (!swipeDismissBehavior.s(view)) {
            return false;
        }
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        boolean z6 = view.getLayoutDirection() == 1;
        int i5 = swipeDismissBehavior.f2041c;
        if ((i5 == 0 && z6) || (i5 == 1 && !z6)) {
            z5 = true;
        }
        int width = view.getWidth();
        if (z5) {
            width = -width;
        }
        p.h(view, width);
        view.setAlpha(0.0f);
        return true;
    }
}
