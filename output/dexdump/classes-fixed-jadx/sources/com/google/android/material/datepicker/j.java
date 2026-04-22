package com.google.android.material.datepicker;

import android.text.format.DateUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j extends RecyclerView.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f2234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f2235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2236c;

    public j(g gVar, v vVar, MaterialButton materialButton) {
        this.f2236c = gVar;
        this.f2234a = vVar;
        this.f2235b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void a(RecyclerView recyclerView, int i5) {
        if (i5 == 0) {
            recyclerView.announceForAccessibility(this.f2235b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(RecyclerView recyclerView, int i5, int i6) {
        g gVar = this.f2236c;
        int iF0 = i5 < 0 ? ((LinearLayoutManager) gVar.f2226j.getLayoutManager()).F0() : ((LinearLayoutManager) gVar.f2226j.getLayoutManager()).G0();
        v vVar = this.f2234a;
        Calendar calendarB = b0.b(vVar.f2280d.f2186a.f2266a);
        calendarB.add(2, iF0);
        gVar.f = new s(calendarB);
        Calendar calendarB2 = b0.b(vVar.f2280d.f2186a.f2266a);
        calendarB2.add(2, iF0);
        calendarB2.set(5, 1);
        Calendar calendarB3 = b0.b(calendarB2);
        calendarB3.get(2);
        calendarB3.get(1);
        calendarB3.getMaximum(7);
        calendarB3.getActualMaximum(5);
        calendarB3.getTimeInMillis();
        long timeInMillis = calendarB3.getTimeInMillis();
        this.f2235b.setText(DateUtils.formatDateTime(vVar.f2279c, timeInMillis - ((long) TimeZone.getDefault().getOffset(timeInMillis)), 36));
    }
}
