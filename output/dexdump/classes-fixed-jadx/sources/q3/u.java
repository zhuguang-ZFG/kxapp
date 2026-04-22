package q3;

import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u implements i3.b {
    @Override // i3.b
    public final String c() {
        return "domain";
    }

    @Override // i3.d
    public final void a(i3.c cVar, i3.f fVar) throws i3.i {
        c.a.Z(cVar, "Cookie");
        Locale locale = Locale.ROOT;
        String lowerCase = fVar.f3440a.toLowerCase(locale);
        if (cVar.f() == null) {
            throw new i3.i("Invalid cookie state: domain not specified");
        }
        String lowerCase2 = cVar.f().toLowerCase(locale);
        if (!(cVar instanceof i3.a) || !((i3.a) cVar).b("domain")) {
            if (cVar.f().equals(lowerCase)) {
                return;
            }
            throw new i3.i("Illegal domain attribute: \"" + cVar.f() + "\".Domain of origin: \"" + lowerCase + "\"");
        }
        if (!lowerCase2.startsWith(".")) {
            throw new i3.i("Domain attribute \"" + cVar.f() + "\" violates RFC 2109: domain must start with a dot");
        }
        boolean z5 = true;
        int iIndexOf = lowerCase2.indexOf(46, 1);
        if ((iIndexOf < 0 || iIndexOf == lowerCase2.length() - 1) && !lowerCase2.equals(".local")) {
            throw new i3.i("Domain attribute \"" + cVar.f() + "\" violates RFC 2965: the value contains no embedded dots and the value is not .local");
        }
        if (!lowerCase.equals(lowerCase2) && (!lowerCase2.startsWith(".") || !lowerCase.endsWith(lowerCase2))) {
            z5 = false;
        }
        if (!z5) {
            throw new i3.i("Domain attribute \"" + cVar.f() + "\" violates RFC 2965: effective host name does not domain-match domain attribute.");
        }
        if (lowerCase.substring(0, lowerCase.length() - lowerCase2.length()).indexOf(46) == -1) {
            return;
        }
        throw new i3.i("Domain attribute \"" + cVar.f() + "\" violates RFC 2965: effective host minus domain may not contain any dots");
    }

    @Override // i3.d
    public final boolean b(i3.c cVar, i3.f fVar) {
        c.a.Z(cVar, "Cookie");
        String lowerCase = fVar.f3440a.toLowerCase(Locale.ROOT);
        String strF = cVar.f();
        return (lowerCase.equals(strF) || (strF.startsWith(".") && lowerCase.endsWith(strF))) && lowerCase.substring(0, lowerCase.length() - strF.length()).indexOf(46) == -1;
    }

    @Override // i3.d
    public final void d(c cVar, String str) throws i3.l {
        if (str == null) {
            throw new i3.l("Missing value for domain attribute");
        }
        if (str.trim().isEmpty()) {
            throw new i3.l("Blank value for domain attribute");
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (!str.startsWith(".")) {
            lowerCase = androidx.activity.b.k(".", lowerCase);
        }
        cVar.k(lowerCase);
    }
}
