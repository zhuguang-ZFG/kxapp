package com.google.android.material.datepicker;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h extends RecyclerView.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f2232a;

    public h(g gVar) {
        this.f2232a = gVar;
        b0.d(null);
        b0.d(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void d(RecyclerView recyclerView) {
        if ((recyclerView.getAdapter() instanceof d0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            Iterator<f0.b<Long, Long>> it = this.f2232a.f2221d.d().iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }
}
