package com.google.android.material.datepicker;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t extends BaseAdapter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f2272g = b0.d(null).getMaximum(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f2273a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<?> f2274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Collection<Long> f2275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f2276e;
    public final a f;

    public t(s sVar, d<?> dVar, a aVar) {
        this.f2273a = sVar;
        this.f2274c = dVar;
        this.f = aVar;
        this.f2275d = dVar.g();
    }

    public final int b() {
        return this.f2273a.l();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return b() + this.f2273a.f;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i5) {
        return i5 / this.f2273a.f2269e;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i5) {
        s sVar = this.f2273a;
        if (i5 < sVar.l() || i5 > (sVar.l() + sVar.f) - 1) {
            return null;
        }
        int iL = (i5 - sVar.l()) + 1;
        Calendar calendarB = b0.b(sVar.f2266a);
        calendarB.set(5, iL);
        return Long.valueOf(calendarB.getTimeInMillis());
    }

    public final void d(TextView textView, long j5) {
        b bVar;
        if (textView == null) {
            return;
        }
        boolean z5 = false;
        if (this.f.f2188d.e(j5)) {
            textView.setEnabled(true);
            Iterator<Long> it = this.f2274c.g().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (b0.a(j5) == b0.a(it.next().longValue())) {
                    z5 = true;
                    break;
                }
            }
            if (z5) {
                bVar = this.f2276e.f2206b;
            } else {
                long timeInMillis = b0.c().getTimeInMillis();
                c cVar = this.f2276e;
                bVar = timeInMillis == j5 ? cVar.f2207c : cVar.f2205a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f2276e.f2210g;
        }
        bVar.b(textView);
    }

    public final void e(MaterialCalendarGridView materialCalendarGridView, long j5) {
        s sVarK = s.k(j5);
        s sVar = this.f2273a;
        if (sVarK.equals(sVar)) {
            Calendar calendarB = b0.b(sVar.f2266a);
            calendarB.setTimeInMillis(j5);
            d((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.getAdapter().b() + (calendarB.get(5) - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00fb  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View getView(int i5, View view, ViewGroup viewGroup) {
        CharSequence charSequence;
        Context context = viewGroup.getContext();
        if (this.f2276e == null) {
            this.f2276e = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i5 - b();
        if (iB >= 0) {
            s sVar = this.f2273a;
            if (iB < sVar.f) {
                int i6 = iB + 1;
                textView.setTag(sVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i6)));
                Calendar calendarB = b0.b(sVar.f2266a);
                calendarB.set(5, i6);
                long timeInMillis = calendarB.getTimeInMillis();
                Calendar calendarC = b0.c();
                calendarC.set(5, 1);
                Calendar calendarB2 = b0.b(calendarC);
                calendarB2.get(2);
                int i7 = calendarB2.get(1);
                calendarB2.getMaximum(7);
                calendarB2.getActualMaximum(5);
                calendarB2.getTimeInMillis();
                if (sVar.f2268d == i7) {
                    Locale locale = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                        charSequence = instanceForSkeleton.format(new Date(timeInMillis));
                    } else {
                        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(0, locale);
                        dateInstance.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
                        charSequence = dateInstance.format(new Date(timeInMillis));
                    }
                } else {
                    Locale locale2 = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                        instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                        charSequence = instanceForSkeleton2.format(new Date(timeInMillis));
                    } else {
                        java.text.DateFormat dateInstance2 = java.text.DateFormat.getDateInstance(0, locale2);
                        dateInstance2.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
                        charSequence = dateInstance2.format(new Date(timeInMillis));
                    }
                }
                textView.setContentDescription(charSequence);
                textView.setVisibility(0);
                textView.setEnabled(true);
            } else {
                textView.setVisibility(8);
                textView.setEnabled(false);
            }
        }
        Long item = getItem(i5);
        if (item != null) {
            d(textView, item.longValue());
        }
        return textView;
    }
}
