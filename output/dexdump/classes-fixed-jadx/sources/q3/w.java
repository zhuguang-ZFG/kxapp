package q3;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class w implements i3.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BitSet f4539d = v.a.a(61, 59);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BitSet f4540e = v.a.a(59);
    public static final BitSet f = v.a.a(32, 34, 44, 59, 92);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i3.d[] f4541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f4542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v.a f4543c;

    public w(i3.b... bVarArr) {
        this.f4541a = (i3.d[]) bVarArr.clone();
        this.f4542b = new ConcurrentHashMap(bVarArr.length);
        for (i3.b bVar : bVarArr) {
            this.f4542b.put(bVar.c().toLowerCase(Locale.ROOT), bVar);
        }
        this.f4543c = v.a.f5188g;
    }

    @Override // i3.j
    public final void a(i3.c cVar, i3.f fVar) {
        c.a.Z(cVar, "Cookie");
        for (i3.d dVar : this.f4541a) {
            dVar.a(cVar, fVar);
        }
    }

    @Override // i3.j
    public final boolean b(i3.c cVar, i3.f fVar) {
        for (i3.d dVar : this.f4541a) {
            if (!dVar.b(cVar, fVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // i3.j
    public final int c() {
        return 0;
    }

    @Override // i3.j
    public final t2.e e() {
        return null;
    }

    @Override // i3.j
    public final List d(ArrayList arrayList) {
        boolean z5;
        c.a.W(arrayList, "List of cookies");
        if (arrayList.size() > 1) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2, i3.h.f3445a);
            arrayList = arrayList2;
        }
        a4.b bVar = new a4.b(arrayList.size() * 20);
        bVar.c("Cookie");
        bVar.c(": ");
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            i3.c cVar = (i3.c) arrayList.get(i5);
            if (i5 > 0) {
                bVar.a(';');
                bVar.a(' ');
            }
            bVar.c(cVar.getName());
            String value = cVar.getValue();
            if (value != null) {
                bVar.a('=');
                BitSet bitSet = f;
                int i6 = 0;
                while (true) {
                    if (i6 >= value.length()) {
                        z5 = false;
                        break;
                    }
                    if (bitSet.get(value.charAt(i6))) {
                        z5 = true;
                        break;
                    }
                    i6++;
                }
                if (z5) {
                    bVar.a('\"');
                    for (int i7 = 0; i7 < value.length(); i7++) {
                        char cCharAt = value.charAt(i7);
                        if (cCharAt == '\"' || cCharAt == '\\') {
                            bVar.a('\\');
                        }
                        bVar.a(cCharAt);
                    }
                    bVar.a('\"');
                } else {
                    bVar.c(value);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(1);
        arrayList3.add(new v3.n(bVar));
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d4  */
    @Override // i3.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<i3.c> f(t2.e eVar, i3.f fVar) throws i3.l {
        a4.b bVar;
        l2.a aVar;
        String strM;
        c.a.Z(eVar, "Header");
        if (!eVar.getName().equalsIgnoreCase("Set-Cookie")) {
            throw new i3.l("Unrecognized cookie header: '" + eVar.toString() + "'");
        }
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
        BitSet bitSet = f4539d;
        this.f4543c.getClass();
        String strM2 = v.a.m(bVar, aVar, bitSet);
        if (strM2.length() == 0) {
            throw new i3.l("Cookie name is invalid: '" + eVar.toString() + "'");
        }
        if (aVar.a()) {
            throw new i3.l("Cookie value is invalid: '" + eVar.toString() + "'");
        }
        int i5 = aVar.f3808d;
        char c6 = bVar.f68a[i5];
        aVar.b(i5 + 1);
        if (c6 != '=') {
            throw new i3.l("Cookie value is invalid: '" + eVar.toString() + "'");
        }
        BitSet bitSet2 = f4540e;
        String strN = v.a.n(bVar, aVar, bitSet2);
        if (!aVar.a()) {
            aVar.b(aVar.f3808d + 1);
        }
        c cVar = new c(strM2, strN);
        String strSubstring = fVar.f3442c;
        int iLastIndexOf = strSubstring.lastIndexOf(47);
        if (iLastIndexOf >= 0) {
            if (iLastIndexOf == 0) {
                iLastIndexOf = 1;
            }
            strSubstring = strSubstring.substring(0, iLastIndexOf);
        }
        cVar.f4509g = strSubstring;
        cVar.k(fVar.f3440a);
        cVar.f4512j = new Date();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (!aVar.a()) {
            String strM3 = v.a.m(bVar, aVar, bitSet);
            if (!aVar.a()) {
                int i6 = aVar.f3808d;
                char c7 = bVar.f68a[i6];
                aVar.b(i6 + 1);
                if (c7 == '=') {
                    strM = v.a.m(bVar, aVar, bitSet2);
                    if (!aVar.a()) {
                        aVar.b(aVar.f3808d + 1);
                    }
                } else {
                    strM = null;
                }
            }
            cVar.f4506c.put(strM3.toLowerCase(Locale.ROOT), strM);
            linkedHashMap.put(strM3, strM);
        }
        if (linkedHashMap.containsKey("max-age")) {
            linkedHashMap.remove("expires");
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            i3.d dVar2 = (i3.d) this.f4542b.get(str);
            if (dVar2 != null) {
                dVar2.d(cVar, str2);
            }
        }
        return Collections.singletonList(cVar);
    }
}
