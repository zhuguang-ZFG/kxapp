package k4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3588e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3591i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f3592j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public String f3595m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3597b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3598c;
    }

    public c(a aVar) {
        this.f3584a = aVar.f3596a;
        this.f3585b = false;
        this.f3586c = -1;
        this.f3587d = -1;
        this.f3588e = false;
        this.f = false;
        this.f3589g = false;
        this.f3590h = aVar.f3597b;
        this.f3591i = -1;
        this.f3592j = aVar.f3598c;
        this.f3593k = false;
        this.f3594l = false;
    }

    public c(boolean z5, boolean z6, int i5, int i6, boolean z7, boolean z8, boolean z9, int i7, int i8, boolean z10, boolean z11, boolean z12, @Nullable String str) {
        this.f3584a = z5;
        this.f3585b = z6;
        this.f3586c = i5;
        this.f3587d = i6;
        this.f3588e = z7;
        this.f = z8;
        this.f3589g = z9;
        this.f3590h = i7;
        this.f3591i = i8;
        this.f3592j = z10;
        this.f3593k = z11;
        this.f3594l = z12;
        this.f3595m = str;
    }

    static {
        a aVar = new a();
        aVar.f3596a = true;
        new c(aVar);
        a aVar2 = new a();
        aVar2.f3598c = true;
        long seconds = TimeUnit.SECONDS.toSeconds(Integer.MAX_VALUE);
        aVar2.f3597b = seconds <= 2147483647L ? (int) seconds : Integer.MAX_VALUE;
        new c(aVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c a(p pVar) {
        int i5;
        int iE;
        String strTrim;
        char cCharAt;
        p pVar2 = pVar;
        int length = pVar2.f3666a.length / 2;
        int i6 = 0;
        boolean z5 = true;
        String str = null;
        boolean z6 = false;
        boolean z7 = false;
        int iC = -1;
        int iC2 = -1;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        int iC3 = -1;
        int iC4 = -1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (i6 < length) {
            String strD = pVar2.d(i6);
            String strG = pVar2.g(i6);
            if (strD.equalsIgnoreCase(HttpHeaders.CACHE_CONTROL)) {
                if (str == null) {
                    str = strG;
                }
                for (i5 = 0; i5 < strG.length(); i5 = iE) {
                    int iE2 = o4.e.e(strG, i5, "=,;");
                    String strTrim2 = strG.substring(i5, iE2).trim();
                    if (iE2 == strG.length() || strG.charAt(iE2) == ',' || strG.charAt(iE2) == ';') {
                        iE = iE2 + 1;
                        strTrim = null;
                    } else {
                        while (true) {
                            iE2++;
                            if (iE2 >= strG.length() || ((cCharAt = strG.charAt(iE2)) != ' ' && cCharAt != '\t')) {
                                break;
                            }
                        }
                        if (iE2 >= strG.length() || strG.charAt(iE2) != '\"') {
                            iE = o4.e.e(strG, iE2, ",;");
                            strTrim = strG.substring(iE2, iE).trim();
                        } else {
                            int i7 = iE2 + 1;
                            int iE3 = o4.e.e(strG, i7, "\"");
                            strTrim = strG.substring(i7, iE3);
                            iE = iE3 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(strTrim2)) {
                        z6 = true;
                    } else if ("no-store".equalsIgnoreCase(strTrim2)) {
                        z7 = true;
                    } else if ("max-age".equalsIgnoreCase(strTrim2)) {
                        iC = o4.e.c(-1, strTrim);
                    } else if ("s-maxage".equalsIgnoreCase(strTrim2)) {
                        iC2 = o4.e.c(-1, strTrim);
                    } else if ("private".equalsIgnoreCase(strTrim2)) {
                        z8 = true;
                    } else if ("public".equalsIgnoreCase(strTrim2)) {
                        z9 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(strTrim2)) {
                        z10 = true;
                    } else if ("max-stale".equalsIgnoreCase(strTrim2)) {
                        iC3 = o4.e.c(Integer.MAX_VALUE, strTrim);
                    } else if ("min-fresh".equalsIgnoreCase(strTrim2)) {
                        iC4 = o4.e.c(-1, strTrim);
                    } else if ("only-if-cached".equalsIgnoreCase(strTrim2)) {
                        z11 = true;
                    } else if ("no-transform".equalsIgnoreCase(strTrim2)) {
                        z12 = true;
                    } else if ("immutable".equalsIgnoreCase(strTrim2)) {
                        z13 = true;
                    }
                }
                i6++;
                pVar2 = pVar;
            } else if (!strD.equalsIgnoreCase("Pragma")) {
                i6++;
                pVar2 = pVar;
            }
            z5 = false;
            while (i5 < strG.length()) {
            }
            i6++;
            pVar2 = pVar;
        }
        return new c(z6, z7, iC, iC2, z8, z9, z10, iC3, iC4, z11, z12, z13, !z5 ? null : str);
    }

    public final String toString() {
        String string = this.f3595m;
        if (string == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f3584a) {
                sb.append("no-cache, ");
            }
            if (this.f3585b) {
                sb.append("no-store, ");
            }
            int i5 = this.f3586c;
            if (i5 != -1) {
                sb.append("max-age=");
                sb.append(i5);
                sb.append(", ");
            }
            int i6 = this.f3587d;
            if (i6 != -1) {
                sb.append("s-maxage=");
                sb.append(i6);
                sb.append(", ");
            }
            if (this.f3588e) {
                sb.append("private, ");
            }
            if (this.f) {
                sb.append("public, ");
            }
            if (this.f3589g) {
                sb.append("must-revalidate, ");
            }
            int i7 = this.f3590h;
            if (i7 != -1) {
                sb.append("max-stale=");
                sb.append(i7);
                sb.append(", ");
            }
            int i8 = this.f3591i;
            if (i8 != -1) {
                sb.append("min-fresh=");
                sb.append(i8);
                sb.append(", ");
            }
            if (this.f3592j) {
                sb.append("only-if-cached, ");
            }
            if (this.f3593k) {
                sb.append("no-transform, ");
            }
            if (this.f3594l) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                string = GcodePreprocessorUtils.EMPTY;
            } else {
                sb.delete(sb.length() - 2, sb.length());
                string = sb.toString();
            }
            this.f3595m = string;
        }
        return string;
    }
}
