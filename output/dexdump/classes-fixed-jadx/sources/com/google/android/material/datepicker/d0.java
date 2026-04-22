package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kvenjoy.kdraw.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d0 extends RecyclerView.d<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g<?> f2213c;

    public static class a extends RecyclerView.z {
        public final TextView t;

        public a(TextView textView) {
            super(textView);
            this.t = textView;
        }
    }

    public d0(g<?> gVar) {
        this.f2213c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final RecyclerView.z d(RecyclerView recyclerView) {
        return new a((TextView) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_year, (ViewGroup) recyclerView, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final int a() {
        return this.f2213c.f2222e.f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final void c(RecyclerView.z zVar, int i5) {
        g<?> gVar = this.f2213c;
        int i6 = gVar.f2222e.f2186a.f2268d + i5;
        TextView textView = ((a) zVar).t;
        String string = textView.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        textView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i6)));
        textView.setContentDescription(String.format(string, Integer.valueOf(i6)));
        c cVar = gVar.f2224h;
        Calendar calendarC = b0.c();
        b bVar = calendarC.get(1) == i6 ? cVar.f : cVar.f2208d;
        Iterator<Long> it = gVar.f2221d.g().iterator();
        while (it.hasNext()) {
            calendarC.setTimeInMillis(it.next().longValue());
            if (calendarC.get(1) == i6) {
                bVar = cVar.f2209e;
            }
        }
        bVar.b(textView);
        textView.setOnClickListener(new c0(this, i6));
    }
}
