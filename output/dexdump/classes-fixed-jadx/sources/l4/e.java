package l4;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import k4.a0;
import k4.p;
import k4.s;
import k4.u;
import k4.y;
import u4.f;
import u4.g;
import u4.q;
import u4.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3821a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f3822b = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f3823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a0 f3824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f3825e;
    public static final q f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f3826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Charset f3827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TimeZone f3828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f3829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Method f3830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f3831l;

    public static Charset a(f fVar, Charset charset) {
        int iP = fVar.p(f);
        if (iP == -1) {
            return charset;
        }
        if (iP == 0) {
            return StandardCharsets.UTF_8;
        }
        if (iP == 1) {
            return StandardCharsets.UTF_16BE;
        }
        if (iP == 2) {
            return StandardCharsets.UTF_16LE;
        }
        if (iP == 3) {
            return f3826g;
        }
        if (iP == 4) {
            return f3827h;
        }
        throw new AssertionError();
    }

    public static int c(long j5, TimeUnit timeUnit) {
        if (j5 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        long millis = timeUnit.toMillis(j5);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout too large.");
        }
        if (millis != 0 || j5 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout too small.");
    }

    public static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e5) {
                throw e5;
            } catch (Exception unused) {
            }
        }
    }

    public static void e(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e5) {
                if (!p(e5)) {
                    throw e5;
                }
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused) {
            }
        }
    }

    public static int f(char c6) {
        if (c6 >= '0' && c6 <= '9') {
            return c6 - '0';
        }
        char c7 = 'a';
        if (c6 < 'a' || c6 > 'f') {
            c7 = 'A';
            if (c6 < 'A' || c6 > 'F') {
                return -1;
            }
        }
        return (c6 - c7) + 10;
    }

    public static int h(String str, int i5, int i6, char c6) {
        while (i5 < i6) {
            if (str.charAt(i5) == c6) {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    public static int i(String str, int i5, int i6, String str2) {
        while (i5 < i6) {
            if (str2.indexOf(str.charAt(i5)) != -1) {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    public static boolean j(x xVar, TimeUnit timeUnit) {
        try {
            return s(xVar, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static String k(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static <T> List<T> m(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    @SafeVarargs
    public static <T> List<T> n(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static String[] o(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i5]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i5++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean p(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static boolean q(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean s(x xVar, int i5, TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        long jC = xVar.timeout().e() ? xVar.timeout().c() - jNanoTime : Long.MAX_VALUE;
        xVar.timeout().d(Math.min(jC, timeUnit.toNanos(i5)) + jNanoTime);
        try {
            u4.d dVar = new u4.d();
            while (xVar.read(dVar, 8192L) != -1) {
                dVar.a();
            }
            u4.y yVarTimeout = xVar.timeout();
            if (jC == Long.MAX_VALUE) {
                yVarTimeout.a();
                return true;
            }
            yVarTimeout.d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            u4.y yVarTimeout2 = xVar.timeout();
            if (jC == Long.MAX_VALUE) {
                yVarTimeout2.a();
                return false;
            }
            yVarTimeout2.d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            u4.y yVarTimeout3 = xVar.timeout();
            if (jC == Long.MAX_VALUE) {
                yVarTimeout3.a();
            } else {
                yVarTimeout3.d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static int t(String str, int i5, int i6) {
        while (i5 < i6) {
            char cCharAt = str.charAt(i5);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    public static int u(String str, int i5, int i6) {
        for (int i7 = i6 - 1; i7 >= i5; i7--) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i7 + 1;
            }
        }
        return i5;
    }

    public static String w(String str, int i5, int i6) {
        int iT = t(str, i5, i6);
        return str.substring(iT, u(str, iT, i6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0134, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r2v17, types: [l4.d] */
    static {
        String[] strArr = (String[]) new String[0].clone();
        for (int i5 = 0; i5 < strArr.length; i5++) {
            String str = strArr[i5];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr[i5] = str.trim();
        }
        for (int i6 = 0; i6 < strArr.length; i6 += 2) {
            String str2 = strArr[i6];
            String str3 = strArr[i6 + 1];
            p.a(str2);
            p.b(str3, str2);
        }
        f3823c = new p(strArr);
        byte[] bArr = f3821a;
        Method declaredMethod = null;
        f3824d = a0.create((s) null, bArr);
        f3825e = y.create((s) null, bArr);
        g[] gVarArr = {g.b("efbbbf"), g.b("feff"), g.b("fffe"), g.b("0000ffff"), g.b("ffff0000")};
        int i7 = q.f5158d;
        ArrayList arrayList = new ArrayList(Arrays.asList(gVarArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            arrayList2.add(-1);
        }
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            arrayList2.set(Collections.binarySearch(arrayList, gVarArr[i9]), Integer.valueOf(i9));
        }
        if (((g) arrayList.get(0)).j() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i10 = 0;
        while (i10 < arrayList.size()) {
            g gVar = (g) arrayList.get(i10);
            int i11 = i10 + 1;
            int i12 = i11;
            while (i12 < arrayList.size()) {
                g gVar2 = (g) arrayList.get(i12);
                gVar2.getClass();
                if (!gVar2.i(gVar, gVar.j())) {
                    break;
                }
                if (gVar2.j() == gVar.j()) {
                    throw new IllegalArgumentException("duplicate option: " + gVar2);
                }
                if (((Integer) arrayList2.get(i12)).intValue() > ((Integer) arrayList2.get(i10)).intValue()) {
                    arrayList.remove(i12);
                    arrayList2.remove(i12);
                } else {
                    i12++;
                }
            }
            i10 = i11;
        }
        u4.d dVar = new u4.d();
        q.a(0L, dVar, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i13 = (int) (dVar.f5137c / 4);
        int[] iArr = new int[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            iArr[i14] = dVar.readInt();
        }
        if (!dVar.x()) {
            throw new AssertionError();
        }
        f = new q((g[]) gVarArr.clone(), iArr);
        f3826g = Charset.forName("UTF-32BE");
        f3827h = Charset.forName("UTF-32LE");
        f3828i = TimeZone.getTimeZone("GMT");
        f3829j = new Comparator() { // from class: l4.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((String) obj).compareTo((String) obj2);
            }
        };
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        f3830k = declaredMethod;
        f3831l = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static String b(String str) {
        int i5 = -1;
        boolean z5 = true;
        int i6 = 0;
        if (!str.contains(":")) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= lowerCase.length()) {
                        z5 = false;
                        break;
                    }
                    char cCharAt = lowerCase.charAt(i7);
                    if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                        break;
                    }
                    i7++;
                }
                if (z5) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressG = (str.startsWith("[") && str.endsWith("]")) ? g(str, 1, str.length() - 1) : g(str, 0, str.length());
        if (inetAddressG == null) {
            return null;
        }
        byte[] address = inetAddressG.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressG.getHostAddress();
            }
            throw new AssertionError(androidx.activity.b.l("Invalid IPv6 address: '", str, "'"));
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < address.length) {
            int i10 = i8;
            while (i10 < 16 && address[i10] == 0 && address[i10 + 1] == 0) {
                i10 += 2;
            }
            int i11 = i10 - i8;
            if (i11 > i9 && i11 >= 4) {
                i5 = i8;
                i9 = i11;
            }
            i8 = i10 + 2;
        }
        u4.d dVar = new u4.d();
        while (i6 < address.length) {
            if (i6 == i5) {
                dVar.A(58);
                i6 += i9;
                if (i6 == 16) {
                    dVar.A(58);
                }
            } else {
                if (i6 > 0) {
                    dVar.A(58);
                }
                dVar.E(((address[i6] & 255) << 8) | (address[i6 + 1] & 255));
                i6 += 2;
            }
        }
        return dVar.o();
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d4, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087 A[LOOP:2: B:24:0x004c->B:49:0x0087, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0097 A[EDGE_INSN: B:94:0x0097->B:52:0x0097 BREAK  A[LOOP:2: B:24:0x004c->B:49:0x0087], SYNTHETIC] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InetAddress g(String str, int i5, int i6) {
        boolean z5;
        int i7;
        int i8;
        int i9 = 16;
        byte[] bArr = new byte[16];
        int i10 = 0;
        int i11 = -1;
        int i12 = i5;
        int i13 = 0;
        int i14 = -1;
        int i15 = -1;
        while (true) {
            if (i12 < i6) {
                if (i13 != i9) {
                    int i16 = i12 + 2;
                    if (i16 <= i6 && str.regionMatches(i12, "::", i10, 2)) {
                        if (i14 == i11) {
                            i13 += 2;
                            i14 = i13;
                            if (i16 != i6) {
                                i15 = i16;
                                i12 = i15;
                                int i17 = 0;
                                while (i12 < i6) {
                                }
                                i8 = i12 - i15;
                                if (i8 == 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            break;
                        }
                        return null;
                    }
                    if (i13 != 0) {
                        if (str.regionMatches(i12, ":", i10, 1)) {
                            i12++;
                        } else {
                            if (!str.regionMatches(i12, ".", i10, 1)) {
                                return null;
                            }
                            int i18 = i13 - 2;
                            int i19 = i18;
                            loop2: while (true) {
                                if (i15 < i6) {
                                    if (i19 == i9) {
                                        break;
                                    }
                                    if (i19 == i18) {
                                        i7 = i15;
                                        int i20 = 0;
                                        while (i7 < i6) {
                                            char cCharAt = str.charAt(i7);
                                            if (cCharAt >= '0' && cCharAt <= '9') {
                                                if ((i20 == 0 && i15 != i7) || (i20 = ((i20 * 10) + cCharAt) - 48) > 255) {
                                                    break loop2;
                                                }
                                                i7++;
                                            } else {
                                                break;
                                            }
                                        }
                                        if (i7 - i15 != 0) {
                                            break;
                                        }
                                        bArr[i19] = (byte) i20;
                                        i19++;
                                        i15 = i7;
                                        i9 = 16;
                                    } else {
                                        if (str.charAt(i15) != '.') {
                                            break;
                                        }
                                        i15++;
                                        i7 = i15;
                                        int i202 = 0;
                                        while (i7 < i6) {
                                        }
                                        if (i7 - i15 != 0) {
                                        }
                                    }
                                } else {
                                    if (i19 != i18 + 4) {
                                        break loop2;
                                    }
                                    z5 = true;
                                }
                            }
                            z5 = false;
                            if (!z5) {
                                return null;
                            }
                            i13 += 2;
                        }
                    }
                    i15 = i12;
                    i12 = i15;
                    int i172 = 0;
                    while (i12 < i6) {
                        int iF = f(str.charAt(i12));
                        if (iF == -1) {
                            break;
                        }
                        i172 = (i172 << 4) + iF;
                        i12++;
                    }
                    i8 = i12 - i15;
                    if (i8 == 0 || i8 > 4) {
                        break;
                    }
                    int i21 = i13 + 1;
                    bArr[i13] = (byte) ((i172 >>> 8) & 255);
                    i13 = i21 + 1;
                    bArr[i21] = (byte) (i172 & 255);
                    i9 = 16;
                    i10 = 0;
                    i11 = -1;
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        if (i13 != 16) {
            if (i14 == -1) {
                return null;
            }
            int i22 = i13 - i14;
            System.arraycopy(bArr, i14, bArr, 16 - i22, i22);
            Arrays.fill(bArr, i14, (16 - i13) + i14, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException unused) {
            throw new AssertionError();
        }
    }

    public static String l(k4.q qVar, boolean z5) {
        boolean zContains = qVar.f3672d.contains(":");
        String strL = qVar.f3672d;
        if (zContains) {
            strL = androidx.activity.b.l("[", strL, "]");
        }
        int i5 = qVar.f3673e;
        if (!z5 && i5 == k4.q.c(qVar.f3669a)) {
            return strL;
        }
        return strL + ":" + i5;
    }

    public static boolean r(k4.q qVar, k4.q qVar2) {
        return qVar.f3672d.equals(qVar2.f3672d) && qVar.f3673e == qVar2.f3673e && qVar.f3669a.equals(qVar2.f3669a);
    }

    public static p v(ArrayList arrayList) {
        p.a aVar = new p.a();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            q4.b bVar = (q4.b) it.next();
            u.a aVar2 = a.f3817a;
            String strM = bVar.f4552a.m();
            String strM2 = bVar.f4553b.m();
            aVar2.getClass();
            aVar.a(strM, strM2);
        }
        return new p(aVar);
    }
}
