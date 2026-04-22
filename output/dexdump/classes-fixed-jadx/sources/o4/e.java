package o4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import k4.k;
import k4.p;
import k4.q;
import k4.z;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {
    static {
        u4.g.d("\"\\");
        u4.g.d("\t ,=");
    }

    public static int c(int i5, String str) {
        try {
            long j5 = Long.parseLong(str);
            if (j5 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j5 < 0) {
                return 0;
            }
            return (int) j5;
        } catch (NumberFormatException unused) {
            return i5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x032e, code lost:
    
        if (r0 == null) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0314 A[LOOP:10: B:215:0x0311->B:217:0x0314, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(k kVar, q qVar, p pVar) {
        List list;
        int i5;
        k4.j jVar;
        long j5;
        String strSubstring;
        int i6;
        String strA;
        String strA2;
        String strA3;
        String[] strArrSplit;
        int i7;
        char cCharAt;
        int i8;
        String[] strArrSplit2;
        String string;
        if (kVar == k.f3654a) {
            return;
        }
        Pattern pattern = k4.j.f3634j;
        int length = pVar.f3666a.length / 2;
        int i9 = 0;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < length; i10++) {
            if ("Set-Cookie".equalsIgnoreCase(pVar.d(i10))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(pVar.g(i10));
            }
        }
        List listUnmodifiableList = arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
        int size = listUnmodifiableList.size();
        int i11 = 0;
        ArrayList arrayList2 = null;
        while (i11 < size) {
            String str = (String) listUnmodifiableList.get(i11);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int length2 = str.length();
            int iH = l4.e.h(str, i9, length2, ';');
            int iH2 = l4.e.h(str, i9, iH, '=');
            if (iH2 == iH) {
                list = listUnmodifiableList;
                i5 = size;
                jVar = null;
            } else {
                String strW = l4.e.w(str, i9, iH2);
                if (!strW.isEmpty()) {
                    int length3 = strW.length();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length3) {
                            list = listUnmodifiableList;
                            i12 = -1;
                            break;
                        }
                        char cCharAt2 = strW.charAt(i12);
                        list = listUnmodifiableList;
                        if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                            break;
                        }
                        i12++;
                        listUnmodifiableList = list;
                    }
                    if (i12 != -1) {
                        i5 = size;
                        i9 = 0;
                    } else {
                        String strW2 = l4.e.w(str, iH2 + 1, iH);
                        int length4 = strW2.length();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length4) {
                                i13 = -1;
                                break;
                            }
                            char cCharAt3 = strW2.charAt(i13);
                            if (cCharAt3 <= 31 || cCharAt3 >= 127) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        if (i13 == -1) {
                            int i14 = iH + 1;
                            long jB = 253402300799999L;
                            String str2 = null;
                            long j6 = -1;
                            boolean z5 = false;
                            boolean z6 = false;
                            boolean z7 = true;
                            boolean z8 = false;
                            String str3 = null;
                            while (true) {
                                if (i14 < length2) {
                                    int iH3 = l4.e.h(str, i14, length2, ';');
                                    int iH4 = l4.e.h(str, i14, iH3, '=');
                                    String strW3 = l4.e.w(str, i14, iH4);
                                    String strW4 = iH4 < iH3 ? l4.e.w(str, iH4 + 1, iH3) : GcodePreprocessorUtils.EMPTY;
                                    if (strW3.equalsIgnoreCase("expires")) {
                                        try {
                                            jB = k4.j.b(strW4, strW4.length());
                                            z8 = true;
                                        } catch (NumberFormatException | IllegalArgumentException unused) {
                                        }
                                    } else if (strW3.equalsIgnoreCase("max-age")) {
                                        try {
                                            j6 = Long.parseLong(strW4);
                                        } catch (NumberFormatException e5) {
                                            if (!strW4.matches("-?\\d+")) {
                                                throw e5;
                                            }
                                            if (!strW4.startsWith("-")) {
                                                j6 = Long.MAX_VALUE;
                                            }
                                        }
                                        if (j6 <= 0) {
                                            j6 = Long.MIN_VALUE;
                                        }
                                        z8 = true;
                                    } else if (strW3.equalsIgnoreCase("domain")) {
                                        if (strW4.endsWith(".")) {
                                            throw new IllegalArgumentException();
                                        }
                                        if (strW4.startsWith(".")) {
                                            strW4 = strW4.substring(1);
                                        }
                                        String strB = l4.e.b(strW4);
                                        if (strB == null) {
                                            throw new IllegalArgumentException();
                                        }
                                        str2 = strB;
                                        z7 = false;
                                    } else if (strW3.equalsIgnoreCase(FileBrowserDialog.EXTRA_PATH)) {
                                        str3 = strW4;
                                    } else if (strW3.equalsIgnoreCase("secure")) {
                                        z5 = true;
                                    } else if (strW3.equalsIgnoreCase("httponly")) {
                                        z6 = true;
                                    }
                                    i14 = iH3 + 1;
                                } else {
                                    if (j6 == Long.MIN_VALUE) {
                                        j5 = Long.MIN_VALUE;
                                    } else if (j6 != -1) {
                                        long j7 = jCurrentTimeMillis + (j6 <= 9223372036854775L ? j6 * 1000 : Long.MAX_VALUE);
                                        j5 = (j7 < jCurrentTimeMillis || j7 > 253402300799999L) ? 253402300799999L : j7;
                                    } else {
                                        j5 = jB;
                                    }
                                    String str4 = qVar.f3672d;
                                    if (str2 == null) {
                                        str2 = str4;
                                    } else if (!(str4.equals(str2) || (str4.endsWith(str2) && str4.charAt((str4.length() - str2.length()) - 1) == '.' && !l4.e.f3831l.matcher(str4).matches()))) {
                                    }
                                    if (str4.length() != str2.length()) {
                                        PublicSuffixDatabase publicSuffixDatabase = PublicSuffixDatabase.f4170h;
                                        publicSuffixDatabase.getClass();
                                        String[] strArrSplit3 = IDN.toUnicode(str2).split("\\.");
                                        if (publicSuffixDatabase.f4171a.get() || !publicSuffixDatabase.f4171a.compareAndSet(false, true)) {
                                            try {
                                                publicSuffixDatabase.f4172b.await();
                                            } catch (InterruptedException unused2) {
                                                Thread.currentThread().interrupt();
                                            }
                                        } else {
                                            boolean z9 = false;
                                            while (true) {
                                                try {
                                                    try {
                                                        publicSuffixDatabase.b();
                                                        break;
                                                    } catch (InterruptedIOException unused3) {
                                                        Thread.interrupted();
                                                        z9 = true;
                                                    } catch (IOException e6) {
                                                        r4.f.f4775a.m(5, "Failed to read public suffix list", e6);
                                                        if (z9) {
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    if (z9) {
                                                        Thread.currentThread().interrupt();
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (z9) {
                                                Thread.currentThread().interrupt();
                                            }
                                        }
                                        synchronized (publicSuffixDatabase) {
                                            if (publicSuffixDatabase.f4173c == null) {
                                                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
                                            }
                                        }
                                        int length5 = strArrSplit3.length;
                                        byte[][] bArr = new byte[length5][];
                                        for (int i15 = 0; i15 < strArrSplit3.length; i15++) {
                                            bArr[i15] = strArrSplit3[i15].getBytes(StandardCharsets.UTF_8);
                                        }
                                        int i16 = 0;
                                        while (true) {
                                            if (i16 >= length5) {
                                                i6 = 1;
                                                strA = null;
                                                break;
                                            } else {
                                                strA = PublicSuffixDatabase.a(publicSuffixDatabase.f4173c, bArr, i16);
                                                if (strA != null) {
                                                    i6 = 1;
                                                    break;
                                                }
                                                i16++;
                                            }
                                        }
                                        if (length5 > i6) {
                                            byte[][] bArr2 = (byte[][]) bArr.clone();
                                            i5 = size;
                                            int i17 = 0;
                                            while (i17 < bArr2.length - i6) {
                                                bArr2[i17] = PublicSuffixDatabase.f4168e;
                                                strA2 = PublicSuffixDatabase.a(publicSuffixDatabase.f4173c, bArr2, i17);
                                                if (strA2 != null) {
                                                    break;
                                                }
                                                i17++;
                                                i6 = 1;
                                            }
                                        } else {
                                            i5 = size;
                                        }
                                        strA2 = null;
                                        if (strA2 != null) {
                                            for (int i18 = 0; i18 < length5 - 1; i18++) {
                                                strA3 = PublicSuffixDatabase.a(publicSuffixDatabase.f4174d, bArr, i18);
                                                if (strA3 != null) {
                                                    break;
                                                }
                                            }
                                            strA3 = null;
                                            if (strA3 == null) {
                                                strArrSplit = "!".concat(strA3).split("\\.");
                                            } else if (strA == null && strA2 == null) {
                                                strArrSplit = PublicSuffixDatabase.f4169g;
                                            } else {
                                                strArrSplit = strA != null ? strA.split("\\.") : PublicSuffixDatabase.f;
                                                String[] strArrSplit4 = strA2 != null ? strA2.split("\\.") : PublicSuffixDatabase.f;
                                                if (strArrSplit.length <= strArrSplit4.length) {
                                                    strArrSplit = strArrSplit4;
                                                }
                                            }
                                            if (strArrSplit3.length != strArrSplit.length) {
                                                i7 = 0;
                                                if (strArrSplit[0].charAt(0) != '!') {
                                                    string = null;
                                                }
                                            } else {
                                                i7 = 0;
                                            }
                                            cCharAt = strArrSplit[i7].charAt(i7);
                                            int length6 = strArrSplit3.length;
                                            int length7 = strArrSplit.length;
                                            if (cCharAt != '!') {
                                                length7++;
                                            }
                                            StringBuilder sb = new StringBuilder();
                                            strArrSplit2 = str2.split("\\.");
                                            for (i8 = length6 - length7; i8 < strArrSplit2.length; i8++) {
                                                sb.append(strArrSplit2[i8]);
                                                sb.append('.');
                                            }
                                            sb.deleteCharAt(sb.length() - 1);
                                            string = sb.toString();
                                        } else {
                                            strA3 = null;
                                            if (strA3 == null) {
                                            }
                                            if (strArrSplit3.length != strArrSplit.length) {
                                            }
                                            cCharAt = strArrSplit[i7].charAt(i7);
                                            int length62 = strArrSplit3.length;
                                            int length72 = strArrSplit.length;
                                            if (cCharAt != '!') {
                                            }
                                            StringBuilder sb2 = new StringBuilder();
                                            strArrSplit2 = str2.split("\\.");
                                            while (i8 < strArrSplit2.length) {
                                            }
                                            sb2.deleteCharAt(sb2.length() - 1);
                                            string = sb2.toString();
                                        }
                                    } else {
                                        i5 = size;
                                    }
                                    String str5 = str3;
                                    if (str5 == null || !str5.startsWith("/")) {
                                        String strE = qVar.e();
                                        int iLastIndexOf = strE.lastIndexOf(47);
                                        i9 = 0;
                                        strSubstring = iLastIndexOf != 0 ? strE.substring(0, iLastIndexOf) : "/";
                                    } else {
                                        strSubstring = str5;
                                        i9 = 0;
                                    }
                                    jVar = new k4.j(strW, strW2, j5, str2, strSubstring, z5, z6, z7, z8);
                                }
                            }
                        }
                    }
                }
                jVar = null;
            }
            if (jVar != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(jVar);
            }
            i11++;
            listUnmodifiableList = list;
            size = i5;
        }
        List<k4.j> listUnmodifiableList2 = arrayList2 != null ? Collections.unmodifiableList(arrayList2) : Collections.emptyList();
        if (listUnmodifiableList2.isEmpty()) {
            return;
        }
        kVar.saveFromResponse(qVar, listUnmodifiableList2);
    }

    public static int e(String str, int i5, String str2) {
        while (i5 < str.length() && str2.indexOf(str.charAt(i5)) == -1) {
            i5++;
        }
        return i5;
    }

    public static long a(z zVar) {
        String strC = zVar.f3779g.c(HttpHeaders.CONTENT_LENGTH);
        if (strC != null) {
            try {
                return Long.parseLong(strC);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    public static boolean b(z zVar) {
        if (zVar.f3775a.f3758b.equals("HEAD")) {
            return false;
        }
        int i5 = zVar.f3777d;
        return (((i5 >= 100 && i5 < 200) || i5 == 204 || i5 == 304) && a(zVar) == -1 && !"chunked".equalsIgnoreCase(zVar.a("Transfer-Encoding"))) ? false : true;
    }
}
