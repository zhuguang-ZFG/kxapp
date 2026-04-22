package n3;

import java.util.Locale;
import t2.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a implements u2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3941a;

    @Override // u2.h
    public t2.e a(u2.i iVar, p pVar) {
        return a(iVar, pVar);
    }

    public abstract void g(a4.b bVar, int i5, int i6);

    public String toString() {
        String strF = f();
        return strF != null ? strF.toUpperCase(Locale.ROOT) : super.toString();
    }

    @Override // u2.b
    public void b(t2.e eVar) throws u2.k {
        int i5;
        a4.b bVar;
        int iC;
        String name = eVar.getName();
        if (name.equalsIgnoreCase("WWW-Authenticate")) {
            i5 = 1;
        } else if (name.equalsIgnoreCase("Proxy-Authenticate")) {
            i5 = 2;
        } else {
            throw new u2.k("Unexpected header name: ".concat(name));
        }
        this.f3941a = i5;
        if (eVar instanceof t2.d) {
            t2.d dVar = (t2.d) eVar;
            bVar = dVar.a();
            iC = dVar.c();
        } else {
            String value = eVar.getValue();
            if (value != null) {
                bVar = new a4.b(value.length());
                bVar.c(value);
                iC = 0;
            } else {
                throw new u2.k("Header value is null");
            }
        }
        while (iC < bVar.f69c && y3.b.a(bVar.f68a[iC])) {
            iC++;
        }
        int i6 = iC;
        while (i6 < bVar.f69c && !y3.b.a(bVar.f68a[i6])) {
            i6++;
        }
        String strH = bVar.h(iC, i6);
        if (strH.equalsIgnoreCase(f())) {
            g(bVar, i6, bVar.f69c);
            return;
        }
        throw new u2.k("Invalid scheme identifier: ".concat(strH));
    }
}
