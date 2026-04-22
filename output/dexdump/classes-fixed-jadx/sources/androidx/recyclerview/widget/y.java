package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y {
    public static int a(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z5) {
        if (lVar.v() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return Math.abs(RecyclerView.l.D(view) - RecyclerView.l.D(view2)) + 1;
        }
        return Math.min(sVar.l(), sVar.b(view2) - sVar.e(view));
    }

    public static int b(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z5, boolean z6) {
        if (lVar.v() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z6 ? Math.max(0, (wVar.b() - Math.max(RecyclerView.l.D(view), RecyclerView.l.D(view2))) - 1) : Math.max(0, Math.min(RecyclerView.l.D(view), RecyclerView.l.D(view2)));
        if (z5) {
            return Math.round((iMax * (Math.abs(sVar.b(view2) - sVar.e(view)) / (Math.abs(RecyclerView.l.D(view) - RecyclerView.l.D(view2)) + 1))) + (sVar.k() - sVar.e(view)));
        }
        return iMax;
    }

    public static int c(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z5) {
        if (lVar.v() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return wVar.b();
        }
        return (int) (((sVar.b(view2) - sVar.e(view)) / (Math.abs(RecyclerView.l.D(view) - RecyclerView.l.D(view2)) + 1)) * wVar.b());
    }
}
