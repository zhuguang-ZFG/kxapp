package q3;

import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o extends e {
    public o() {
        super(0);
    }

    @Override // q3.e, i3.d
    public final boolean b(i3.c cVar, i3.f fVar) {
        c.a.Z(cVar, "Cookie");
        String strF = cVar.f();
        if (strF == null) {
            return false;
        }
        return fVar.f3440a.endsWith(strF);
    }

    @Override // q3.e, i3.b
    public final String c() {
        return "domain";
    }

    @Override // q3.e, i3.d
    public final void d(c cVar, String str) throws i3.l {
        if (c.a.P(str)) {
            throw new i3.l("Blank or null value for domain attribute");
        }
        cVar.k(str);
    }

    @Override // q3.e, i3.d
    public final void a(i3.c cVar, i3.f fVar) throws i3.i {
        boolean z5;
        String strF = cVar.f();
        String str = fVar.f3440a;
        if (!str.equals(strF) && !e.e(strF, str)) {
            throw new i3.i("Illegal domain attribute \"" + strF + "\". Domain of origin: \"" + str + "\"");
        }
        if (str.contains(".")) {
            int iCountTokens = new StringTokenizer(strF, ".").countTokens();
            String upperCase = strF.toUpperCase(Locale.ROOT);
            if (!upperCase.endsWith(".COM") && !upperCase.endsWith(".EDU") && !upperCase.endsWith(".NET") && !upperCase.endsWith(".GOV") && !upperCase.endsWith(".MIL") && !upperCase.endsWith(".ORG") && !upperCase.endsWith(".INT")) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                if (iCountTokens < 2) {
                    throw new i3.i(androidx.activity.b.l("Domain attribute \"", strF, "\" violates the Netscape cookie specification for special domains"));
                }
            } else if (iCountTokens < 3) {
                throw new i3.i(androidx.activity.b.l("Domain attribute \"", strF, "\" violates the Netscape cookie specification"));
            }
        }
    }
}
