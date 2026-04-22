package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0022a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f2186a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f2187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f2189e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2190g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    public static class C0022a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a((s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i5) {
            return new a[i5];
        }
    }

    public interface c extends Parcelable {
        boolean e(long j5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2186a.equals(aVar.f2186a) && this.f2187c.equals(aVar.f2187c) && Objects.equals(this.f2189e, aVar.f2189e) && this.f2188d.equals(aVar.f2188d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2186a, this.f2187c, this.f2189e, this.f2188d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeParcelable(this.f2186a, 0);
        parcel.writeParcelable(this.f2187c, 0);
        parcel.writeParcelable(this.f2189e, 0);
        parcel.writeParcelable(this.f2188d, 0);
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f2191e = b0.a(s.j(1900, 0).f2270g);
        public static final long f = b0.a(s.j(2100, 11).f2270g);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f2194c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f2195d;

        public b(a aVar) {
            this.f2192a = f2191e;
            this.f2193b = f;
            this.f2195d = new e(Long.MIN_VALUE);
            this.f2192a = aVar.f2186a.f2270g;
            this.f2193b = aVar.f2187c.f2270g;
            this.f2194c = Long.valueOf(aVar.f2189e.f2270g);
            this.f2195d = aVar.f2188d;
        }
    }

    public a(s sVar, s sVar2, c cVar, s sVar3) {
        this.f2186a = sVar;
        this.f2187c = sVar2;
        this.f2189e = sVar3;
        this.f2188d = cVar;
        if (sVar3 != null && sVar.f2266a.compareTo(sVar3.f2266a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (sVar3 != null && sVar3.f2266a.compareTo(sVar2.f2266a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (sVar.f2266a instanceof GregorianCalendar) {
            int i5 = sVar2.f2268d;
            int i6 = sVar.f2268d;
            this.f2190g = (sVar2.f2267c - sVar.f2267c) + ((i5 - i6) * 12) + 1;
            this.f = (i5 - i6) + 1;
            return;
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }
}
