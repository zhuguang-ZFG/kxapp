package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference<a0> f2204a = new AtomicReference<>();

    public static long a(long j5) {
        Calendar calendarD = d(null);
        calendarD.setTimeInMillis(j5);
        return b(calendarD).getTimeInMillis();
    }

    public static Calendar c() {
        a0 a0Var = f2204a.get();
        if (a0Var == null) {
            a0Var = a0.f2196c;
        }
        TimeZone timeZone = a0Var.f2198b;
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l5 = a0Var.f2197a;
        if (l5 != null) {
            calendar.setTimeInMillis(l5.longValue());
        }
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        return calendar;
    }

    public static Calendar d(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    public static Calendar b(Calendar calendar) {
        Calendar calendarD = d(calendar);
        Calendar calendarD2 = d(null);
        calendarD2.set(calendarD.get(1), calendarD.get(2), calendarD.get(5));
        return calendarD2;
    }
}
