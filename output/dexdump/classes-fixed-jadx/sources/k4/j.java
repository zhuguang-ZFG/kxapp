package k4;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f3634j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f3635k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f3636l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f3637m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3642e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3645i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public String f3646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f3647b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public String f3649d;
        public boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f3651g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3652h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f3653i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f3648c = 253402300799999L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f3650e = "/";

        public final void a(String str, boolean z5) {
            if (str == null) {
                throw new NullPointerException("domain == null");
            }
            String strB = l4.e.b(str);
            if (strB == null) {
                throw new IllegalArgumentException("unexpected domain: ".concat(str));
            }
            this.f3649d = strB;
            this.f3653i = z5;
        }
    }

    public j(String str, String str2, long j5, String str3, String str4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f3638a = str;
        this.f3639b = str2;
        this.f3640c = j5;
        this.f3641d = str3;
        this.f3642e = str4;
        this.f = z5;
        this.f3643g = z6;
        this.f3645i = z7;
        this.f3644h = z8;
    }

    public j(a aVar) {
        String str = aVar.f3646a;
        if (str == null) {
            throw new NullPointerException("builder.name == null");
        }
        String str2 = aVar.f3647b;
        if (str2 == null) {
            throw new NullPointerException("builder.value == null");
        }
        String str3 = aVar.f3649d;
        if (str3 == null) {
            throw new NullPointerException("builder.domain == null");
        }
        this.f3638a = str;
        this.f3639b = str2;
        this.f3640c = aVar.f3648c;
        this.f3641d = str3;
        this.f3642e = aVar.f3650e;
        this.f = aVar.f;
        this.f3643g = aVar.f3651g;
        this.f3644h = aVar.f3652h;
        this.f3645i = aVar.f3653i;
    }

    public static int a(String str, int i5, int i6, boolean z5) {
        while (i5 < i6) {
            char cCharAt = str.charAt(i5);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z5)) {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(String str, int i5) {
        int iA = a(str, 0, i5, false);
        Pattern pattern = f3637m;
        Matcher matcher = pattern.matcher(str);
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int iIndexOf = -1;
        int i9 = -1;
        int i10 = -1;
        while (iA < i5) {
            int iA2 = a(str, iA + 1, i5, true);
            matcher.region(iA, iA2);
            if (i7 == -1 && matcher.usePattern(pattern).matches()) {
                i7 = Integer.parseInt(matcher.group(1));
                i9 = Integer.parseInt(matcher.group(2));
                i10 = Integer.parseInt(matcher.group(3));
            } else if (i8 == -1 && matcher.usePattern(f3636l).matches()) {
                i8 = Integer.parseInt(matcher.group(1));
            } else if (iIndexOf == -1) {
                Pattern pattern2 = f3635k;
                if (matcher.usePattern(pattern2).matches()) {
                    iIndexOf = pattern2.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                } else if (i6 == -1 && matcher.usePattern(f3634j).matches()) {
                    i6 = Integer.parseInt(matcher.group(1));
                }
            }
            iA = a(str, iA2 + 1, i5, false);
        }
        if (i6 >= 70 && i6 <= 99) {
            i6 += 1900;
        }
        if (i6 >= 0 && i6 <= 69) {
            i6 += 2000;
        }
        if (i6 < 1601) {
            throw new IllegalArgumentException();
        }
        if (iIndexOf == -1) {
            throw new IllegalArgumentException();
        }
        if (i8 < 1 || i8 > 31) {
            throw new IllegalArgumentException();
        }
        if (i7 < 0 || i7 > 23) {
            throw new IllegalArgumentException();
        }
        if (i9 < 0 || i9 > 59) {
            throw new IllegalArgumentException();
        }
        if (i10 < 0 || i10 > 59) {
            throw new IllegalArgumentException();
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(l4.e.f3828i);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i6);
        gregorianCalendar.set(2, iIndexOf - 1);
        gregorianCalendar.set(5, i8);
        gregorianCalendar.set(11, i7);
        gregorianCalendar.set(12, i9);
        gregorianCalendar.set(13, i10);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.f3638a.equals(this.f3638a) && jVar.f3639b.equals(this.f3639b) && jVar.f3641d.equals(this.f3641d) && jVar.f3642e.equals(this.f3642e) && jVar.f3640c == this.f3640c && jVar.f == this.f && jVar.f3643g == this.f3643g && jVar.f3644h == this.f3644h && jVar.f3645i == this.f3645i;
    }

    public final int hashCode() {
        int iHashCode = (this.f3642e.hashCode() + ((this.f3641d.hashCode() + ((this.f3639b.hashCode() + ((this.f3638a.hashCode() + 527) * 31)) * 31)) * 31)) * 31;
        long j5 = this.f3640c;
        return ((((((((iHashCode + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (!this.f ? 1 : 0)) * 31) + (!this.f3643g ? 1 : 0)) * 31) + (!this.f3644h ? 1 : 0)) * 31) + (!this.f3645i ? 1 : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3638a);
        sb.append('=');
        sb.append(this.f3639b);
        if (this.f3644h) {
            long j5 = this.f3640c;
            if (j5 == Long.MIN_VALUE) {
                str = "; max-age=0";
            } else {
                sb.append("; expires=");
                str = o4.d.f4151a.get().format(new Date(j5));
            }
            sb.append(str);
        }
        if (!this.f3645i) {
            sb.append("; domain=");
            sb.append(this.f3641d);
        }
        sb.append("; path=");
        sb.append(this.f3642e);
        if (this.f) {
            sb.append("; secure");
        }
        if (this.f3643g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
