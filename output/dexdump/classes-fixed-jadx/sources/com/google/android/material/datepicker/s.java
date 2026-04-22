package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class s implements Comparable<s>, Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f2266a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2269e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f2270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2271h;

    public static class a implements Parcelable.Creator<s> {
        @Override // android.os.Parcelable.Creator
        public final s createFromParcel(Parcel parcel) {
            return s.j(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final s[] newArray(int i5) {
            return new s[i5];
        }
    }

    public s(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = b0.b(calendar);
        this.f2266a = calendarB;
        this.f2267c = calendarB.get(2);
        this.f2268d = calendarB.get(1);
        this.f2269e = calendarB.getMaximum(7);
        this.f = calendarB.getActualMaximum(5);
        this.f2270g = calendarB.getTimeInMillis();
    }

    public static s j(int i5, int i6) {
        Calendar calendarD = b0.d(null);
        calendarD.set(1, i5);
        calendarD.set(2, i6);
        return new s(calendarD);
    }

    public static s k(long j5) {
        Calendar calendarD = b0.d(null);
        calendarD.setTimeInMillis(j5);
        return new s(calendarD);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f2267c == sVar.f2267c && this.f2268d == sVar.f2268d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2267c), Integer.valueOf(this.f2268d)});
    }

    public final int l() {
        Calendar calendar = this.f2266a;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f2269e : firstDayOfWeek;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f2268d);
        parcel.writeInt(this.f2267c);
    }

    @Override // java.lang.Comparable
    public final int compareTo(s sVar) {
        return this.f2266a.compareTo(sVar.f2266a);
    }

    public final String m(Context context) {
        if (this.f2271h == null) {
            long timeInMillis = this.f2266a.getTimeInMillis();
            this.f2271h = DateUtils.formatDateTime(context, timeInMillis - ((long) TimeZone.getDefault().getOffset(timeInMillis)), 36);
        }
        return this.f2271h;
    }
}
