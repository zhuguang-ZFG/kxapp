package k4;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final char[] f3668i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3673e;

    @Nullable
    public final List<String> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f3674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3675h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public String f3676a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public String f3679d;
        public final ArrayList f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public ArrayList f3681g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public String f3682h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3677b = GcodePreprocessorUtils.EMPTY;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f3678c = GcodePreprocessorUtils.EMPTY;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3680e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add(GcodePreprocessorUtils.EMPTY);
        }

        public final q a() {
            if (this.f3676a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f3679d != null) {
                return new q(this);
            }
            throw new IllegalStateException("host == null");
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(@Nullable q qVar, String str) {
            int i5;
            char c6;
            char c7;
            int i6;
            ArrayList arrayList;
            int i7;
            int i8;
            int i9;
            ArrayList arrayList2;
            int i10;
            a aVar;
            Object obj;
            String str2;
            int i11;
            ArrayList arrayList3;
            int i12;
            String str3;
            int i13;
            String str4;
            a aVar2;
            char c8;
            char cCharAt;
            int iT = l4.e.t(str, 0, str.length());
            int iU = l4.e.u(str, iT, str.length());
            if (iU - iT >= 2) {
                char cCharAt2 = str.charAt(iT);
                char c9 = 'Z';
                if ((cCharAt2 >= 'a' && cCharAt2 <= 'z') || (cCharAt2 >= 'A' && cCharAt2 <= 'Z')) {
                    int i14 = iT;
                    while (true) {
                        i14++;
                        if (i14 >= iU) {
                            break;
                        }
                        char cCharAt3 = str.charAt(i14);
                        if ((cCharAt3 < 'a' || cCharAt3 > 'z') && ((cCharAt3 < 'A' || cCharAt3 > c9) && !((cCharAt3 >= '0' && cCharAt3 <= '9') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                            i5 = cCharAt3 == ':' ? i14 : -1;
                        } else {
                            c9 = 'Z';
                        }
                    }
                }
            }
            if (i5 != -1) {
                int i15 = i5;
                if (str.regionMatches(true, iT, "https:", 0, 6)) {
                    this.f3676a = "https";
                    iT += 6;
                } else {
                    if (!str.regionMatches(true, iT, "http:", 0, 5)) {
                        throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i15) + "'");
                    }
                    this.f3676a = "http";
                    iT += 5;
                }
            } else {
                if (qVar == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f3676a = qVar.f3669a;
            }
            int i16 = iT;
            int i17 = 0;
            while (true) {
                c6 = '\\';
                c7 = '/';
                if (i16 >= iU || !((cCharAt = str.charAt(i16)) == '\\' || cCharAt == '/')) {
                    break;
                }
                i17++;
                i16++;
            }
            ArrayList arrayList4 = this.f;
            char c10 = '?';
            char c11 = '#';
            if (i17 >= 2 || qVar == null || !qVar.f3669a.equals(this.f3676a)) {
                int i18 = iT + i17;
                boolean z5 = false;
                boolean z6 = false;
                while (true) {
                    i6 = l4.e.i(str, i18, iU, "@/\\?#");
                    byte bCharAt = i6 != iU ? str.charAt(i6) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c11 || bCharAt == c7 || bCharAt == c6 || bCharAt == c10) {
                        break;
                    }
                    if (bCharAt != 64) {
                        arrayList2 = arrayList4;
                    } else {
                        if (z5) {
                            arrayList2 = arrayList4;
                            i10 = i6;
                            this.f3678c += "%40" + q.a(str, i18, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                        } else {
                            int iH = l4.e.h(str, i18, i6, ':');
                            arrayList2 = arrayList4;
                            i10 = i6;
                            String strA = q.a(str, i18, iH, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                            if (z6) {
                                strA = this.f3677b + "%40" + strA;
                            }
                            this.f3677b = strA;
                            if (iH != i10) {
                                this.f3678c = q.a(str, iH + 1, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                                z5 = true;
                            }
                            z6 = true;
                        }
                        i18 = i10 + 1;
                    }
                    arrayList4 = arrayList2;
                    c11 = '#';
                    c10 = '?';
                    c7 = '/';
                    c6 = '\\';
                }
                arrayList = arrayList4;
                int i19 = i18;
                while (true) {
                    if (i19 < i6) {
                        char cCharAt4 = str.charAt(i19);
                        if (cCharAt4 == ':') {
                            i7 = i19;
                            break;
                        }
                        if (cCharAt4 != '[') {
                            i9 = 1;
                        } else {
                            i9 = 1;
                            do {
                                i19++;
                                if (i19 < i6) {
                                }
                            } while (str.charAt(i19) != ']');
                        }
                        i19 += i9;
                    } else {
                        i7 = i6;
                        break;
                    }
                }
                int i20 = i7 + 1;
                if (i20 < i6) {
                    this.f3679d = l4.e.b(q.i(str, i18, i7, false));
                    try {
                        i8 = Integer.parseInt(q.a(str, i20, i6, GcodePreprocessorUtils.EMPTY, false, false, false, true));
                    } catch (NumberFormatException unused) {
                    }
                    if (i8 <= 0 || i8 > 65535) {
                        i8 = -1;
                    }
                    this.f3680e = i8;
                    if (i8 == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i20, i6) + '\"');
                    }
                } else {
                    this.f3679d = l4.e.b(q.i(str, i18, i7, false));
                    this.f3680e = q.c(this.f3676a);
                }
                if (this.f3679d == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i18, i7) + '\"');
                }
                iT = i6;
            } else {
                this.f3677b = qVar.h();
                this.f3678c = qVar.d();
                this.f3679d = qVar.f3672d;
                this.f3680e = qVar.f3673e;
                arrayList4.clear();
                arrayList4.addAll(qVar.f());
                if (iT == iU || str.charAt(iT) == '#') {
                    String strG = qVar.g();
                    this.f3681g = strG != null ? q.l(q.b(strG, " \"'<>#", true, false, true, true)) : null;
                }
                arrayList = arrayList4;
            }
            int i21 = l4.e.i(str, iT, iU, "?#");
            if (iT == i21) {
                aVar2 = this;
                str4 = str;
                str2 = str4;
            } else {
                char cCharAt5 = str.charAt(iT);
                if (cCharAt5 == '/' || cCharAt5 == '\\') {
                    ArrayList arrayList5 = arrayList;
                    arrayList5.clear();
                    arrayList5.add(GcodePreprocessorUtils.EMPTY);
                    aVar = this;
                    obj = GcodePreprocessorUtils.EMPTY;
                    int i22 = iT;
                    str2 = str;
                    i11 = i21;
                    arrayList3 = arrayList5;
                    i12 = i11;
                    str3 = str2;
                    i13 = i22 + 1;
                } else {
                    ArrayList arrayList6 = arrayList;
                    arrayList6.set(arrayList.size() - 1, GcodePreprocessorUtils.EMPTY);
                    aVar = this;
                    obj = GcodePreprocessorUtils.EMPTY;
                    i13 = iT;
                    str2 = str;
                    i11 = i21;
                    arrayList3 = arrayList6;
                    i12 = i11;
                    str3 = str2;
                }
                while (i13 < i12) {
                    int i23 = l4.e.i(str3, i13, i12, "/\\");
                    boolean z7 = i23 < i12;
                    String strA2 = q.a(str3, i13, i23, " \"<>^`{}|/\\?#", true, false, false, true);
                    if (!(strA2.equals(".") || strA2.equalsIgnoreCase("%2e"))) {
                        if (!(strA2.equals("..") || strA2.equalsIgnoreCase("%2e.") || strA2.equalsIgnoreCase(".%2e") || strA2.equalsIgnoreCase("%2e%2e"))) {
                            if (((String) arrayList3.get(arrayList3.size() - 1)).isEmpty()) {
                                arrayList3.set(arrayList3.size() - 1, strA2);
                            } else {
                                arrayList3.add(strA2);
                            }
                            if (z7) {
                                arrayList3.add(obj);
                            }
                        } else if (!((String) arrayList3.remove(arrayList3.size() - 1)).isEmpty() || arrayList3.isEmpty()) {
                            arrayList3.add(obj);
                        } else {
                            arrayList3.set(arrayList3.size() - 1, obj);
                        }
                    }
                    i13 = i23;
                    if (z7) {
                        i13++;
                    }
                }
                i21 = i11;
                str4 = str;
                aVar2 = aVar;
            }
            if (i21 >= iU || str2.charAt(i21) != '?') {
                c8 = '#';
            } else {
                c8 = '#';
                int iH2 = l4.e.h(str2, i21, iU, '#');
                aVar2.f3681g = q.l(q.a(str4, i21 + 1, iH2, " \"'<>#", true, false, true, true));
                i21 = iH2;
            }
            if (i21 >= iU || str2.charAt(i21) != c8) {
                return;
            }
            aVar2.f3682h = q.a(str4, i21 + 1, iU, GcodePreprocessorUtils.EMPTY, true, false, false, false);
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            String str2 = this.f3676a;
            if (str2 != null) {
                sb.append(str2);
                str = "://";
            } else {
                str = "//";
            }
            sb.append(str);
            if (!this.f3677b.isEmpty() || !this.f3678c.isEmpty()) {
                sb.append(this.f3677b);
                if (!this.f3678c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f3678c);
                }
                sb.append('@');
            }
            String str3 = this.f3679d;
            if (str3 != null) {
                if (str3.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f3679d);
                    sb.append(']');
                } else {
                    sb.append(this.f3679d);
                }
            }
            int iC = this.f3680e;
            if (iC != -1 || this.f3676a != null) {
                if (iC == -1) {
                    iC = q.c(this.f3676a);
                }
                String str4 = this.f3676a;
                if (str4 == null || iC != q.c(str4)) {
                    sb.append(':');
                    sb.append(iC);
                }
            }
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                sb.append('/');
                sb.append((String) arrayList.get(i5));
            }
            if (this.f3681g != null) {
                sb.append('?');
                ArrayList arrayList2 = this.f3681g;
                int size2 = arrayList2.size();
                for (int i6 = 0; i6 < size2; i6 += 2) {
                    String str5 = (String) arrayList2.get(i6);
                    String str6 = (String) arrayList2.get(i6 + 1);
                    if (i6 > 0) {
                        sb.append('&');
                    }
                    sb.append(str5);
                    if (str6 != null) {
                        sb.append('=');
                        sb.append(str6);
                    }
                }
            }
            if (this.f3682h != null) {
                sb.append('#');
                sb.append(this.f3682h);
            }
            return sb.toString();
        }
    }

    public static String a(String str, int i5, int i6, String str2, boolean z5, boolean z6, boolean z7, boolean z8) {
        int iCharCount = i5;
        while (iCharCount < i6) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z8) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && (!z5 || (z6 && !k(str, iCharCount, i6)))) || (iCodePointAt == 43 && z7)))) {
                u4.d dVar = new u4.d();
                dVar.L(str, i5, iCharCount);
                u4.d dVar2 = null;
                while (iCharCount < i6) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z5 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z7) {
                            String str3 = z5 ? "+" : "%2B";
                            dVar.L(str3, 0, str3.length());
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && z8) || str2.indexOf(iCodePointAt2) != -1 || (iCodePointAt2 == 37 && (!z5 || (z6 && !k(str, iCharCount, i6)))))) {
                            if (dVar2 == null) {
                                dVar2 = new u4.d();
                            }
                            dVar2.P(iCodePointAt2);
                            while (!dVar2.x()) {
                                int i7 = dVar2.readByte() & 255;
                                dVar.A(37);
                                char[] cArr = f3668i;
                                dVar.A(cArr[(i7 >> 4) & 15]);
                                dVar.A(cArr[i7 & 15]);
                            }
                        } else {
                            dVar.P(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return dVar.o();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i5, i6);
    }

    public static String b(String str, String str2, boolean z5, boolean z6, boolean z7, boolean z8) {
        return a(str, 0, str.length(), str2, z5, z6, z7, z8);
    }

    public static int c(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String i(String str, int i5, int i6, boolean z5) {
        int i7;
        int iCharCount = i5;
        while (iCharCount < i6) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z5)) {
                u4.d dVar = new u4.d();
                dVar.L(str, i5, iCharCount);
                while (iCharCount < i6) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i7 = iCharCount + 2) < i6) {
                        int iF = l4.e.f(str.charAt(iCharCount + 1));
                        int iF2 = l4.e.f(str.charAt(i7));
                        if (iF != -1 && iF2 != -1) {
                            dVar.A((iF << 4) + iF2);
                            iCharCount = i7;
                        }
                    } else if (iCodePointAt == 43 && z5) {
                        dVar.A(32);
                    } else {
                        dVar.P(iCodePointAt);
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                return dVar.o();
            }
            iCharCount++;
        }
        return str.substring(i5, i6);
    }

    public static boolean k(String str, int i5, int i6) {
        int i7 = i5 + 2;
        return i7 < i6 && str.charAt(i5) == '%' && l4.e.f(str.charAt(i5 + 1)) != -1 && l4.e.f(str.charAt(i7)) != -1;
    }

    public static ArrayList l(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (i5 <= str.length()) {
            int iIndexOf = str.indexOf(38, i5);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i5);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i5, iIndexOf));
                strSubstring = null;
            } else {
                arrayList.add(str.substring(i5, iIndexOf2));
                strSubstring = str.substring(iIndexOf2 + 1, iIndexOf);
            }
            arrayList.add(strSubstring);
            i5 = iIndexOf + 1;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f3671c.isEmpty()) {
            return GcodePreprocessorUtils.EMPTY;
        }
        int length = this.f3669a.length() + 3;
        String str = this.f3675h;
        return str.substring(str.indexOf(58, length) + 1, str.indexOf(64));
    }

    public final String e() {
        int length = this.f3669a.length() + 3;
        String str = this.f3675h;
        int iIndexOf = str.indexOf(47, length);
        return str.substring(iIndexOf, l4.e.i(str, iIndexOf, str.length(), "?#"));
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof q) && ((q) obj).f3675h.equals(this.f3675h);
    }

    public final ArrayList f() {
        int length = this.f3669a.length() + 3;
        String str = this.f3675h;
        int iIndexOf = str.indexOf(47, length);
        int i5 = l4.e.i(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < i5) {
            int i6 = iIndexOf + 1;
            int iH = l4.e.h(str, i6, i5, '/');
            arrayList.add(str.substring(i6, iH));
            iIndexOf = iH;
        }
        return arrayList;
    }

    @Nullable
    public final String g() {
        if (this.f == null) {
            return null;
        }
        String str = this.f3675h;
        int iIndexOf = str.indexOf(63) + 1;
        return str.substring(iIndexOf, l4.e.h(str, iIndexOf, str.length(), '#'));
    }

    public final String h() {
        if (this.f3670b.isEmpty()) {
            return GcodePreprocessorUtils.EMPTY;
        }
        int length = this.f3669a.length() + 3;
        String str = this.f3675h;
        return str.substring(length, l4.e.i(str, length, str.length(), ":@"));
    }

    public final int hashCode() {
        return this.f3675h.hashCode();
    }

    public final String toString() {
        return this.f3675h;
    }

    public final String m() {
        a aVar;
        try {
            aVar = new a();
            aVar.b(this, "/...");
        } catch (IllegalArgumentException unused) {
            aVar = null;
        }
        aVar.getClass();
        aVar.f3677b = b(GcodePreprocessorUtils.EMPTY, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        aVar.f3678c = b(GcodePreprocessorUtils.EMPTY, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return aVar.a().f3675h;
    }

    public final URI n() {
        a aVar = new a();
        String str = this.f3669a;
        aVar.f3676a = str;
        aVar.f3677b = h();
        aVar.f3678c = d();
        aVar.f3679d = this.f3672d;
        int iC = c(str);
        int i5 = this.f3673e;
        if (i5 == iC) {
            i5 = -1;
        }
        aVar.f3680e = i5;
        ArrayList arrayList = aVar.f;
        arrayList.clear();
        arrayList.addAll(f());
        String strG = g();
        String strSubstring = null;
        aVar.f3681g = strG != null ? l(b(strG, " \"'<>#", true, false, true, true)) : null;
        if (this.f3674g != null) {
            String str2 = this.f3675h;
            strSubstring = str2.substring(str2.indexOf(35) + 1);
        }
        aVar.f3682h = strSubstring;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.set(i6, b((String) arrayList.get(i6), "[]", true, true, false, true));
        }
        ArrayList arrayList2 = aVar.f3681g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                String str3 = (String) aVar.f3681g.get(i7);
                if (str3 != null) {
                    aVar.f3681g.set(i7, b(str3, "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str4 = aVar.f3682h;
        if (str4 != null) {
            aVar.f3682h = b(str4, " \"#<>\\^`{|}", true, true, false, false);
        }
        String string = aVar.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e5) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", GcodePreprocessorUtils.EMPTY));
            } catch (Exception unused) {
                throw new RuntimeException(e5);
            }
        }
    }

    public q(a aVar) {
        List<String> listJ;
        this.f3669a = aVar.f3676a;
        String str = aVar.f3677b;
        this.f3670b = i(str, 0, str.length(), false);
        String str2 = aVar.f3678c;
        this.f3671c = i(str2, 0, str2.length(), false);
        this.f3672d = aVar.f3679d;
        int i5 = aVar.f3680e;
        this.f3673e = i5 == -1 ? c(aVar.f3676a) : i5;
        j(aVar.f, false);
        ArrayList arrayList = aVar.f3681g;
        if (arrayList != null) {
            listJ = j(arrayList, true);
        } else {
            listJ = null;
        }
        this.f = listJ;
        String str3 = aVar.f3682h;
        this.f3674g = str3 != null ? i(str3, 0, str3.length(), false) : null;
        this.f3675h = aVar.toString();
    }

    public static List j(List list, boolean z5) {
        String strI;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i5 = 0; i5 < size; i5++) {
            String str = (String) list.get(i5);
            if (str != null) {
                strI = i(str, 0, str.length(), z5);
            } else {
                strI = null;
            }
            arrayList.add(strI);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
