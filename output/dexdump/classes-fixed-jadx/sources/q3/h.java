package q3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class h implements i3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f4517a;

    public h() {
        this.f4517a = new ConcurrentHashMap(10);
    }

    public h(i3.b... bVarArr) {
        this.f4517a = new ConcurrentHashMap(bVarArr.length);
        for (i3.b bVar : bVarArr) {
            this.f4517a.put(bVar.c(), bVar);
        }
    }

    @Override // i3.j
    public void a(i3.c cVar, i3.f fVar) {
        c.a.Z(cVar, "Cookie");
        Iterator it = this.f4517a.values().iterator();
        while (it.hasNext()) {
            ((i3.d) it.next()).a(cVar, fVar);
        }
    }

    @Override // i3.j
    public boolean b(i3.c cVar, i3.f fVar) {
        Iterator it = this.f4517a.values().iterator();
        while (it.hasNext()) {
            if (!((i3.d) it.next()).b(cVar, fVar)) {
                return false;
            }
        }
        return true;
    }

    public ArrayList g(t2.f[] fVarArr, i3.f fVar) throws i3.l {
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (t2.f fVar2 : fVarArr) {
            String name = fVar2.getName();
            String value = fVar2.getValue();
            if (name == null || name.isEmpty()) {
                throw new i3.l("Cookie name may not be empty");
            }
            c cVar = new c(name, value);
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
            t2.x[] xVarArrB = fVar2.b();
            int length = xVarArrB.length;
            while (true) {
                length--;
                if (length >= 0) {
                    t2.x xVar = xVarArrB[length];
                    String lowerCase = xVar.getName().toLowerCase(Locale.ROOT);
                    cVar.f4506c.put(lowerCase, xVar.getValue());
                    i3.d dVar = (i3.d) this.f4517a.get(lowerCase);
                    if (dVar != null) {
                        dVar.d(cVar, xVar.getValue());
                    }
                }
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
