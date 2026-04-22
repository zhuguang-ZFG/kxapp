package q3;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4523b = 0;

    public k() {
    }

    @Override // i3.j
    public final int c() {
        return 0;
    }

    @Override // i3.j
    public final t2.e e() {
        return null;
    }

    public final String toString() {
        switch (this.f4523b) {
            case 1:
                return "netscape";
            default:
                return super.toString();
        }
    }

    public k(i3.b[] bVarArr) {
        super(bVarArr);
    }

    @Override // i3.j
    public final List d(ArrayList arrayList) {
        switch (this.f4523b) {
            case 0:
                return Collections.emptyList();
            default:
                c.a.W(arrayList, "List of cookies");
                a4.b bVar = new a4.b(arrayList.size() * 20);
                bVar.c("Cookie");
                bVar.c(": ");
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    i3.c cVar = (i3.c) arrayList.get(i5);
                    if (i5 > 0) {
                        bVar.c("; ");
                    }
                    bVar.c(cVar.getName());
                    String value = cVar.getValue();
                    if (value != null) {
                        bVar.c("=");
                        bVar.c(value);
                    }
                }
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(new v3.n(bVar));
                return arrayList2;
        }
    }

    @Override // i3.j
    public final List f(t2.e eVar, i3.f fVar) throws i3.l {
        a4.b bVar;
        l2.a aVar;
        switch (this.f4523b) {
            case 0:
                return Collections.emptyList();
            default:
                c.a.Z(eVar, "Header");
                if (!eVar.getName().equalsIgnoreCase("Set-Cookie")) {
                    throw new i3.l("Unrecognized cookie header '" + eVar.toString() + "'");
                }
                BitSet bitSet = p.f4532a;
                if (eVar instanceof t2.d) {
                    t2.d dVar = (t2.d) eVar;
                    bVar = dVar.a();
                    aVar = new l2.a(dVar.c(), bVar.f69c);
                } else {
                    String value = eVar.getValue();
                    if (value == null) {
                        throw new i3.l("Header value is null");
                    }
                    bVar = new a4.b(value.length());
                    bVar.c(value);
                    aVar = new l2.a(0, bVar.f69c);
                }
                return g(new t2.f[]{p.a(bVar, aVar)}, fVar);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(String[] strArr) {
        i3.b[] bVarArr = new i3.b[5];
        bVarArr[0] = new e(1);
        bVarArr[1] = new o();
        bVarArr[2] = new g(0);
        bVarArr[3] = new d(0);
        bVarArr[4] = new f(strArr != null ? (String[]) strArr.clone() : new String[]{"EEE, dd-MMM-yy HH:mm:ss z"});
        super(bVarArr);
    }
}
