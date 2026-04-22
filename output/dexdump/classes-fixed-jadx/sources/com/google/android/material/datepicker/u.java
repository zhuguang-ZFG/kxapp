package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.g;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f2277a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f2278c;

    public u(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f2278c = vVar;
        this.f2277a = materialCalendarGridView;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        boolean z5;
        MaterialCalendarGridView materialCalendarGridView = this.f2277a;
        t adapter = materialCalendarGridView.getAdapter();
        if (i5 >= adapter.b()) {
            s sVar = adapter.f2273a;
            z5 = i5 <= (sVar.l() + sVar.f) + (-1);
        }
        if (z5) {
            g.e eVar = this.f2278c.f;
            long jLongValue = materialCalendarGridView.getAdapter().getItem(i5).longValue();
            g gVar = g.this;
            if (gVar.f2222e.f2188d.e(jLongValue)) {
                gVar.f2221d.a();
                Iterator it = gVar.f2284a.iterator();
                while (it.hasNext()) {
                    ((w) it.next()).a(gVar.f2221d.h());
                }
                gVar.f2226j.getAdapter().f1603a.b();
                RecyclerView recyclerView = gVar.f2225i;
                if (recyclerView != null) {
                    recyclerView.getAdapter().f1603a.b();
                }
            }
        }
    }
}
