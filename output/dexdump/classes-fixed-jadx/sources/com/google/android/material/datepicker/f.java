package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends BaseAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2215e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f2216a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2218d;

    static {
        f2215e = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f2217c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i5) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public final View getView(int i5, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i6 = i5 + this.f2218d;
        int i7 = this.f2217c;
        if (i6 > i7) {
            i6 -= i7;
        }
        Calendar calendar = this.f2216a;
        calendar.set(7, i6);
        textView.setText(calendar.getDisplayName(7, f2215e, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i5) {
        int i6 = this.f2217c;
        if (i5 >= i6) {
            return null;
        }
        int i7 = i5 + this.f2218d;
        if (i7 > i6) {
            i7 -= i6;
        }
        return Integer.valueOf(i7);
    }

    public f() {
        Calendar calendarD = b0.d(null);
        this.f2216a = calendarD;
        this.f2217c = calendarD.getMaximum(7);
        this.f2218d = calendarD.getFirstDayOfWeek();
    }
}
