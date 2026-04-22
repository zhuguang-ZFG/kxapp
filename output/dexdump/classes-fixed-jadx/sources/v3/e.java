package v3;

import java.util.ArrayList;
import java.util.BitSet;
import t2.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5328a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BitSet f5329b = v.a.a(61, 59, 44);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BitSet f5330c = v.a.a(59, 44);

    public final t2.f[] b(a4.b bVar, l2.a aVar) {
        c.a.Z(bVar, "Char array buffer");
        ArrayList arrayList = new ArrayList();
        while (!aVar.a()) {
            c cVarA = a(bVar, aVar);
            if (cVarA.f5321a.length() != 0 || cVarA.f5322c != null) {
                arrayList.add(cVarA);
            }
        }
        return (t2.f[]) arrayList.toArray(new t2.f[arrayList.size()]);
    }

    public static j c(a4.b bVar, l2.a aVar) {
        c.a.Z(bVar, "Char array buffer");
        c.a.Z(aVar, "Parser cursor");
        String strM = v.a.m(bVar, aVar, f5329b);
        if (aVar.a()) {
            return new j(strM, null);
        }
        int i5 = aVar.f3808d;
        char c6 = bVar.f68a[i5];
        aVar.b(i5 + 1);
        if (c6 != '=') {
            return new j(strM, null);
        }
        String strN = v.a.n(bVar, aVar, f5330c);
        if (!aVar.a()) {
            aVar.b(aVar.f3808d + 1);
        }
        return new j(strM, strN);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    @Override // v3.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c a(a4.b bVar, l2.a aVar) {
        x[] xVarArr;
        c.a.Z(bVar, "Char array buffer");
        c.a.Z(aVar, "Parser cursor");
        j jVarC = c(bVar, aVar);
        if (!aVar.a()) {
            int i5 = aVar.f3808d;
            if (bVar.f68a[i5 - 1] != ',') {
                int i6 = i5;
                while (i5 < aVar.f3807c && v.a.j(bVar.f68a[i5])) {
                    i6++;
                    i5++;
                }
                aVar.b(i6);
                ArrayList arrayList = new ArrayList();
                while (!aVar.a()) {
                    arrayList.add(c(bVar, aVar));
                    if (bVar.f68a[aVar.f3808d - 1] == ',') {
                        break;
                    }
                }
                xVarArr = (x[]) arrayList.toArray(new x[arrayList.size()]);
            } else {
                xVarArr = null;
            }
        }
        return new c(jVarC.f5345a, jVarC.f5346c, xVarArr);
    }
}
