package k4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f3666a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f3667a = new ArrayList(20);

        public final void a(String str, String str2) {
            ArrayList arrayList = this.f3667a;
            arrayList.add(str);
            arrayList.add(str2.trim());
        }

        public final void b(String str) {
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.f3667a;
                if (i5 >= arrayList.size()) {
                    return;
                }
                if (str.equalsIgnoreCase((String) arrayList.get(i5))) {
                    arrayList.remove(i5);
                    arrayList.remove(i5);
                    i5 -= 2;
                }
                i5 += 2;
            }
        }

        public final void c(String str, String str2) {
            p.a(str);
            p.b(str2, str);
            b(str);
            a(str, str2);
        }
    }

    public p(a aVar) {
        ArrayList arrayList = aVar.f3667a;
        this.f3666a = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public p(String[] strArr) {
        this.f3666a = strArr;
    }

    public static void a(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                throw new IllegalArgumentException(l4.e.k("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i5), str));
            }
        }
    }

    @Nullable
    public final String c(String str) {
        String[] strArr = this.f3666a;
        int length = strArr.length;
        do {
            length -= 2;
            if (length < 0) {
                return null;
            }
        } while (!str.equalsIgnoreCase(strArr[length]));
        return strArr[length + 1];
    }

    public final String d(int i5) {
        return this.f3666a[i5 * 2];
    }

    public final a e() {
        a aVar = new a();
        Collections.addAll(aVar.f3667a, this.f3666a);
        return aVar;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof p) && Arrays.equals(((p) obj).f3666a, this.f3666a);
    }

    public final String g(int i5) {
        return this.f3666a[(i5 * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3666a);
    }

    public static void b(String str, String str2) {
        if (str == null) {
            throw new NullPointerException(androidx.activity.b.l("value for name ", str2, " == null"));
        }
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                throw new IllegalArgumentException(l4.e.k("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i5), str2, str));
            }
        }
    }

    public final TreeMap f() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int length = this.f3666a.length / 2;
        for (int i5 = 0; i5 < length; i5++) {
            String lowerCase = d(i5).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(g(i5));
        }
        return treeMap;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.f3666a.length / 2;
        for (int i5 = 0; i5 < length; i5++) {
            sb.append(d(i5));
            sb.append(": ");
            sb.append(g(i5));
            sb.append("\n");
        }
        return sb.toString();
    }
}
