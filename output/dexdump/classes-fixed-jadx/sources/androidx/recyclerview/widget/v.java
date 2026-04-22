package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v implements b.InterfaceC0014b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1881a;

    public v(RecyclerView recyclerView) {
        this.f1881a = recyclerView;
    }

    public final int a() {
        return this.f1881a.getChildCount();
    }

    public final void b(int i5) {
        RecyclerView recyclerView = this.f1881a;
        View childAt = recyclerView.getChildAt(i5);
        if (childAt != null) {
            RecyclerView.I(childAt);
            RecyclerView.d dVar = recyclerView.f1582l;
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i5);
    }
}
