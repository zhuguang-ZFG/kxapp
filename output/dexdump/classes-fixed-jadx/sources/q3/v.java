package q3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v extends s {
    public v(boolean z5, i3.b... bVarArr) {
        super(z5, bVarArr);
    }

    public static i3.f j(i3.f fVar) {
        String str;
        boolean z5 = false;
        int i5 = 0;
        while (true) {
            str = fVar.f3440a;
            if (i5 >= str.length()) {
                z5 = true;
                break;
            }
            char cCharAt = str.charAt(i5);
            if (cCharAt == '.' || cCharAt == ':') {
                break;
            }
            i5++;
        }
        if (!z5) {
            return fVar;
        }
        return new i3.f(str.concat(".local"), fVar.f3441b, fVar.f3442c, fVar.f3443d);
    }

    @Override // q3.s, q3.h, i3.j
    public final void a(i3.c cVar, i3.f fVar) throws i3.i {
        c.a.Z(cVar, "Cookie");
        super.a(cVar, j(fVar));
    }

    @Override // q3.h, i3.j
    public final boolean b(i3.c cVar, i3.f fVar) {
        return super.b(cVar, j(fVar));
    }

    @Override // q3.s, i3.j
    public final int c() {
        return 1;
    }

    @Override // q3.s, i3.j
    public final t2.e e() {
        a4.b bVar = new a4.b(40);
        bVar.c("Cookie2");
        bVar.c(": ");
        bVar.c("$Version=");
        bVar.c(Integer.toString(1));
        return new v3.n(bVar);
    }

    @Override // q3.s, i3.j
    public final List<i3.c> f(t2.e eVar, i3.f fVar) throws i3.l {
        c.a.Z(eVar, "Header");
        if (eVar.getName().equalsIgnoreCase("Set-Cookie2")) {
            return k(eVar.b(), j(fVar));
        }
        throw new i3.l("Unrecognized cookie header '" + eVar.toString() + "'");
    }

    @Override // q3.h
    public final ArrayList g(t2.f[] fVarArr, i3.f fVar) {
        return k(fVarArr, j(fVar));
    }

    @Override // q3.s
    public final void h(a4.b bVar, i3.c cVar, int i5) {
        String strJ;
        int[] ports;
        super.h(bVar, cVar, i5);
        if (!(cVar instanceof i3.a) || (strJ = ((i3.a) cVar).j()) == null) {
            return;
        }
        bVar.c("; $Port");
        bVar.c("=\"");
        if (!strJ.trim().isEmpty() && (ports = cVar.getPorts()) != null) {
            int length = ports.length;
            for (int i6 = 0; i6 < length; i6++) {
                if (i6 > 0) {
                    bVar.c(",");
                }
                bVar.c(Integer.toString(ports[i6]));
            }
        }
        bVar.c("\"");
    }

    @Override // q3.s
    public final String toString() {
        return "rfc2965";
    }

    public final ArrayList k(t2.f[] fVarArr, i3.f fVar) throws i3.l {
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (t2.f fVar2 : fVarArr) {
            String name = fVar2.getName();
            String value = fVar2.getValue();
            if (name == null || name.isEmpty()) {
                throw new i3.l("Cookie name may not be empty");
            }
            b bVar = new b(name, value);
            String strSubstring = fVar.f3442c;
            int iLastIndexOf = strSubstring.lastIndexOf(47);
            if (iLastIndexOf >= 0) {
                if (iLastIndexOf == 0) {
                    iLastIndexOf = 1;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf);
            }
            bVar.f4509g = strSubstring;
            bVar.k(fVar.f3440a);
            bVar.f4503k = new int[]{fVar.f3441b};
            t2.x[] xVarArrB = fVar2.b();
            HashMap map = new HashMap(xVarArrB.length);
            for (int length = xVarArrB.length - 1; length >= 0; length--) {
                t2.x xVar = xVarArrB[length];
                map.put(xVar.getName().toLowerCase(Locale.ROOT), xVar);
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                t2.x xVar2 = (t2.x) ((Map.Entry) it.next()).getValue();
                String lowerCase = xVar2.getName().toLowerCase(Locale.ROOT);
                bVar.f4506c.put(lowerCase, xVar2.getValue());
                i3.d dVar = (i3.d) this.f4517a.get(lowerCase);
                if (dVar != null) {
                    dVar.d(bVar, xVar2.getValue());
                }
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }
}
