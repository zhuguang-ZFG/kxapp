package q3;

import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class e implements i3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4514a;

    @Override // i3.b
    public String c() {
        switch (this.f4514a) {
        }
        return "domain";
    }

    public static boolean e(String str, String str2) {
        if (h3.a.f3367a.matcher(str2).matches() || h3.a.a(str2)) {
            return false;
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        if (!str2.endsWith(str)) {
            return false;
        }
        int length = str2.length() - str.length();
        if (length == 0) {
            return true;
        }
        return length > 1 && str2.charAt(length - 1) == '.';
    }

    @Override // i3.d
    public void a(i3.c cVar, i3.f fVar) throws i3.i {
        String str = fVar.f3440a;
        switch (this.f4514a) {
            case 0:
                c.a.Z(cVar, "Cookie");
                String strF = cVar.f();
                if (strF == null) {
                    throw new i3.i("Cookie 'domain' may not be null");
                }
                if (str.equals(strF) || e(strF, str)) {
                    return;
                }
                throw new i3.i("Illegal 'domain' attribute \"" + strF + "\". Domain of origin: \"" + str + "\"");
            case 1:
                if (b(cVar, fVar)) {
                    return;
                }
                StringBuilder sb = new StringBuilder("Illegal 'path' attribute \"");
                sb.append(cVar.e());
                sb.append("\". Path of origin: \"");
                throw new i3.i(androidx.activity.b.m(sb, fVar.f3442c, "\""));
            case 2:
                c.a.Z(cVar, "Cookie");
                String strF2 = cVar.f();
                if (strF2 == null) {
                    throw new i3.i("Cookie domain may not be null");
                }
                if (strF2.equals(str)) {
                    return;
                }
                if (strF2.indexOf(46) == -1) {
                    throw new i3.i("Domain attribute \"" + strF2 + "\" does not match the host \"" + str + "\"");
                }
                if (!strF2.startsWith(".")) {
                    throw new i3.i(androidx.activity.b.l("Domain attribute \"", strF2, "\" violates RFC 2109: domain must start with a dot"));
                }
                int iIndexOf = strF2.indexOf(46, 1);
                if (iIndexOf < 0 || iIndexOf == strF2.length() - 1) {
                    throw new i3.i(androidx.activity.b.l("Domain attribute \"", strF2, "\" violates RFC 2109: domain must contain an embedded dot"));
                }
                String lowerCase = str.toLowerCase(Locale.ROOT);
                if (lowerCase.endsWith(strF2)) {
                    if (lowerCase.substring(0, lowerCase.length() - strF2.length()).indexOf(46) != -1) {
                        throw new i3.i(androidx.activity.b.l("Domain attribute \"", strF2, "\" violates RFC 2109: host minus domain may not contain any dots"));
                    }
                    return;
                }
                throw new i3.i("Illegal domain attribute \"" + strF2 + "\". Domain of origin: \"" + lowerCase + "\"");
            case 3:
                return;
            default:
                c.a.Z(cVar, "Cookie");
                if ((cVar instanceof i3.m) && (cVar instanceof i3.a) && !((i3.a) cVar).b("version")) {
                    throw new i3.i("Violates RFC 2965. Version attribute is required.");
                }
                return;
        }
    }

    @Override // i3.d
    public boolean b(i3.c cVar, i3.f fVar) {
        String str = fVar.f3440a;
        switch (this.f4514a) {
            case 0:
                c.a.Z(cVar, "Cookie");
                String strF = cVar.f();
                if (strF == null) {
                    return false;
                }
                if (strF.startsWith(".")) {
                    strF = strF.substring(1);
                }
                String lowerCase = strF.toLowerCase(Locale.ROOT);
                if (str.equals(lowerCase)) {
                    return true;
                }
                if ((cVar instanceof i3.a) && ((i3.a) cVar).b("domain")) {
                    return e(lowerCase, str);
                }
                return false;
            case 1:
                c.a.Z(cVar, "Cookie");
                String strE = cVar.e();
                if (strE == null) {
                    strE = "/";
                }
                if (strE.length() > 1 && strE.endsWith("/")) {
                    strE = strE.substring(0, strE.length() - 1);
                }
                String str2 = fVar.f3442c;
                if (str2.startsWith(strE)) {
                    return strE.equals("/") || str2.length() == strE.length() || str2.charAt(strE.length()) == '/';
                }
                return false;
            case 2:
                c.a.Z(cVar, "Cookie");
                String strF2 = cVar.f();
                if (strF2 == null) {
                    return false;
                }
                return str.equals(strF2) || (strF2.startsWith(".") && str.endsWith(strF2));
            default:
                return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i3.d
    public void d(c cVar, String str) throws i3.l {
        int i5;
        switch (this.f4514a) {
            case 0:
                if (c.a.P(str)) {
                    throw new i3.l("Blank or null value for domain attribute");
                }
                if (str.endsWith(".")) {
                    return;
                }
                if (str.startsWith(".")) {
                    str = str.substring(1);
                }
                cVar.k(str.toLowerCase(Locale.ROOT));
                return;
            case 1:
                if (c.a.P(str)) {
                    str = "/";
                }
                cVar.f4509g = str;
                return;
            case 2:
                if (str == null) {
                    throw new i3.l("Missing value for domain attribute");
                }
                if (str.trim().isEmpty()) {
                    throw new i3.l("Blank value for domain attribute");
                }
                cVar.k(str);
                return;
            case 3:
                if (cVar instanceof i3.m) {
                    ((i3.m) cVar).h();
                    return;
                }
                return;
            default:
                if (str == null) {
                    throw new i3.l("Missing value for version attribute");
                }
                try {
                    i5 = Integer.parseInt(str);
                    break;
                } catch (NumberFormatException unused) {
                    i5 = -1;
                }
                if (i5 < 0) {
                    throw new i3.l("Invalid cookie version.");
                }
                cVar.f4511i = i5;
                return;
        }
    }
}
