package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f2238a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2239c;

    public l(g gVar, v vVar) {
        this.f2239c = gVar;
        this.f2238a = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f2239c;
        int iF0 = ((LinearLayoutManager) gVar.f2226j.getLayoutManager()).F0() + 1;
        if (iF0 < gVar.f2226j.getAdapter().a()) {
            Calendar calendarB = b0.b(this.f2238a.f2280d.f2186a.f2266a);
            calendarB.add(2, iF0);
            gVar.c(new s(calendarB));
        }
    }
}
