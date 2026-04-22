package a3;

import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f48b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f51e;
    public String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f52g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f53h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f54i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f55j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f56k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Charset f57l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f58m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f59n;

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        int i5 = 0;
        while (i5 < str.length() && str.charAt(i5) == '/') {
            i5++;
        }
        return i5 > 1 ? str.substring(i5 - 1) : str;
    }

    public final void c(int i5) {
        if (i5 < 0) {
            i5 = -1;
        }
        this.f52g = i5;
        this.f48b = null;
        this.f49c = null;
    }

    public final String toString() {
        return a();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() {
        String strE;
        String str;
        String strE2;
        StringBuilder sb = new StringBuilder();
        String str2 = this.f47a;
        if (str2 != null) {
            sb.append(str2);
            sb.append(':');
        }
        String strB = this.f48b;
        if (strB == null) {
            if (this.f49c != null) {
                sb.append("//");
                sb.append(this.f49c);
            } else if (this.f != null) {
                sb.append("//");
                String strE3 = this.f51e;
                if (strE3 == null) {
                    String str3 = this.f50d;
                    if (str3 != null) {
                        Charset charset = this.f57l;
                        if (charset == null) {
                            charset = t2.c.f4952a;
                        }
                        strE3 = c.e(str3, charset, c.f62c, false);
                        sb.append(strE3);
                        sb.append("@");
                    }
                    if (h3.a.a(this.f)) {
                        str = this.f;
                    } else {
                        sb.append("[");
                        sb.append(this.f);
                        str = "]";
                    }
                    sb.append(str);
                    if (this.f52g >= 0) {
                        sb.append(":");
                        sb.append(this.f52g);
                    }
                } else {
                    sb.append(strE3);
                    sb.append("@");
                    if (h3.a.a(this.f)) {
                    }
                    sb.append(str);
                    if (this.f52g >= 0) {
                    }
                }
            }
            String str4 = this.f54i;
            if (str4 != null) {
                strE2 = b(str4);
            } else {
                String str5 = this.f53h;
                if (str5 != null) {
                    String strB2 = b(str5);
                    Charset charset2 = this.f57l;
                    if (charset2 == null) {
                        charset2 = t2.c.f4952a;
                    }
                    strE2 = c.e(strB2, charset2, c.f63d, false);
                }
                if (this.f55j == null) {
                    sb.append("?");
                    strB = this.f55j;
                } else if (this.f56k != null) {
                    sb.append("?");
                    ArrayList arrayList = this.f56k;
                    Charset charset3 = this.f57l;
                    if (charset3 == null) {
                        charset3 = t2.c.f4952a;
                    }
                    strB = c.b(arrayList, charset3);
                }
                sb.append(strB);
            }
            sb.append(strE2);
            if (this.f55j == null) {
            }
            sb.append(strB);
        } else {
            sb.append(strB);
        }
        if (this.f59n == null) {
            if (this.f58m != null) {
                sb.append("#");
                String str6 = this.f58m;
                Charset charset4 = this.f57l;
                if (charset4 == null) {
                    charset4 = t2.c.f4952a;
                }
                strE = c.e(str6, charset4, c.f64e, false);
            }
            return sb.toString();
        }
        sb.append("#");
        strE = this.f59n;
        sb.append(strE);
        return sb.toString();
    }

    public b(URI uri) {
        ArrayList arrayListC;
        this.f47a = uri.getScheme();
        this.f48b = uri.getRawSchemeSpecificPart();
        this.f49c = uri.getRawAuthority();
        this.f = uri.getHost();
        this.f52g = uri.getPort();
        this.f51e = uri.getRawUserInfo();
        this.f50d = uri.getUserInfo();
        this.f54i = uri.getRawPath();
        this.f53h = uri.getPath();
        this.f55j = uri.getRawQuery();
        String rawQuery = uri.getRawQuery();
        Charset charset = this.f57l;
        charset = charset == null ? t2.c.f4952a : charset;
        if (rawQuery != null && !rawQuery.isEmpty()) {
            BitSet bitSet = c.f60a;
            a4.b bVar = new a4.b(rawQuery.length());
            bVar.c(rawQuery);
            arrayListC = c.c(bVar, charset, '&', ';');
        } else {
            arrayListC = null;
        }
        this.f56k = arrayListC;
        this.f59n = uri.getRawFragment();
        this.f58m = uri.getFragment();
    }
}
