package com.google.android.material.datepicker;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.g;
import com.kvenjoy.kdraw.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v extends RecyclerView.d<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.datepicker.a f2280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d<?> f2281e;
    public final g.e f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2282g;

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final int a() {
        return this.f2280d.f2190g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final RecyclerView.z d(RecyclerView recyclerView) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, (ViewGroup) recyclerView, false);
        if (!o.b(recyclerView.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.m(-1, this.f2282g));
        return new a(linearLayout, true);
    }

    public static class a extends RecyclerView.z {
        public final TextView t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final MaterialCalendarGridView f2283u;

        public a(LinearLayout linearLayout, boolean z5) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.t = textView;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            new g0.r().d(textView, Boolean.TRUE);
            this.f2283u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (!z5) {
                textView.setVisibility(8);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final long b(int i5) {
        Calendar calendarB = b0.b(this.f2280d.f2186a.f2266a);
        calendarB.add(2, i5);
        return new s(calendarB).f2266a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final void c(RecyclerView.z zVar, int i5) {
        a aVar = (a) zVar;
        com.google.android.material.datepicker.a aVar2 = this.f2280d;
        Calendar calendarB = b0.b(aVar2.f2186a.f2266a);
        calendarB.add(2, i5);
        s sVar = new s(calendarB);
        aVar.t.setText(sVar.m(aVar.f1684a.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.f2283u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !sVar.equals(materialCalendarGridView.getAdapter().f2273a)) {
            t tVar = new t(sVar, this.f2281e, aVar2);
            materialCalendarGridView.setNumColumns(sVar.f2269e);
            materialCalendarGridView.setAdapter((ListAdapter) tVar);
        } else {
            materialCalendarGridView.invalidate();
            t tVarA = materialCalendarGridView.getAdapter();
            Iterator<Long> it = tVarA.f2275d.iterator();
            while (it.hasNext()) {
                tVarA.e(materialCalendarGridView, it.next().longValue());
            }
            d<?> dVar = tVarA.f2274c;
            if (dVar != null) {
                Iterator<Long> it2 = dVar.g().iterator();
                while (it2.hasNext()) {
                    tVarA.e(materialCalendarGridView, it2.next().longValue());
                }
                tVarA.f2275d = dVar.g();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new u(this, materialCalendarGridView));
    }

    public v(ContextThemeWrapper contextThemeWrapper, d dVar, com.google.android.material.datepicker.a aVar, g.d dVar2) {
        int dimensionPixelSize;
        Calendar calendar = aVar.f2186a.f2266a;
        s sVar = aVar.f2189e;
        if (calendar.compareTo(sVar.f2266a) <= 0) {
            if (sVar.f2266a.compareTo(aVar.f2187c.f2266a) <= 0) {
                int i5 = t.f2272g;
                int i6 = g.f2219m;
                int dimensionPixelSize2 = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i5;
                if (o.b(contextThemeWrapper)) {
                    dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
                } else {
                    dimensionPixelSize = 0;
                }
                this.f2279c = contextThemeWrapper;
                this.f2282g = dimensionPixelSize2 + dimensionPixelSize;
                this.f2280d = aVar;
                this.f2281e = dVar;
                this.f = dVar2;
                if (!this.f1603a.a()) {
                    this.f1604b = true;
                    return;
                }
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }
}
