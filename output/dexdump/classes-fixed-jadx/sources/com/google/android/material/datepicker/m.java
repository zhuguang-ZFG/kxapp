package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f2240a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2241c;

    public m(g gVar, v vVar) {
        this.f2241c = gVar;
        this.f2240a = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f2241c;
        int iG0 = ((LinearLayoutManager) gVar.f2226j.getLayoutManager()).G0() - 1;
        if (iG0 >= 0) {
            Calendar calendarB = b0.b(this.f2240a.f2280d.f2186a.f2266a);
            calendarB.add(2, iG0);
            gVar.c(new s(calendarB));
        }
    }
}
