package q3;

import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BitSet f4532a = v.a.a(61, 59);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BitSet f4533b = v.a.a(59);

    public static v3.c a(a4.b bVar, l2.a aVar) {
        v3.j jVarB = b(bVar, aVar);
        ArrayList arrayList = new ArrayList();
        while (!aVar.a()) {
            arrayList.add(b(bVar, aVar));
        }
        t2.x[] xVarArr = (t2.x[]) arrayList.toArray(new t2.x[arrayList.size()]);
        return new v3.c(jVarB.f5345a, jVarB.f5346c, xVarArr);
    }

    public static v3.j b(a4.b bVar, l2.a aVar) {
        String strM = v.a.m(bVar, aVar, f4532a);
        if (aVar.a()) {
            return new v3.j(strM, null);
        }
        int i5 = aVar.f3808d;
        char c6 = bVar.f68a[i5];
        aVar.b(i5 + 1);
        if (c6 != '=') {
            return new v3.j(strM, null);
        }
        String strM2 = v.a.m(bVar, aVar, f4533b);
        if (!aVar.a()) {
            aVar.b(aVar.f3808d + 1);
        }
        return new v3.j(strM, strM2);
    }
}
