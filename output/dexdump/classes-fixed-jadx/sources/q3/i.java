package q3;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i implements i3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f4518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f4519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f4520c;

    public i(v vVar, s sVar, k kVar) {
        this.f4518a = vVar;
        this.f4519b = sVar;
        this.f4520c = kVar;
    }

    @Override // i3.j
    public final void a(i3.c cVar, i3.f fVar) throws i3.i {
        c.a.Z(cVar, "Cookie");
        if (cVar.c() <= 0) {
            this.f4520c.a(cVar, fVar);
        } else if (cVar instanceof i3.m) {
            this.f4518a.a(cVar, fVar);
        } else {
            this.f4519b.a(cVar, fVar);
        }
    }

    @Override // i3.j
    public final boolean b(i3.c cVar, i3.f fVar) {
        return cVar.c() > 0 ? cVar instanceof i3.m ? this.f4518a.b(cVar, fVar) : this.f4519b.b(cVar, fVar) : this.f4520c.b(cVar, fVar);
    }

    @Override // i3.j
    public final int c() {
        this.f4518a.getClass();
        return 1;
    }

    @Override // i3.j
    public final List d(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        int iC = Integer.MAX_VALUE;
        boolean z5 = true;
        while (it.hasNext()) {
            i3.c cVar = (i3.c) it.next();
            if (!(cVar instanceof i3.m)) {
                z5 = false;
            }
            if (cVar.c() < iC) {
                iC = cVar.c();
            }
        }
        return iC > 0 ? z5 ? this.f4518a.d(arrayList) : this.f4519b.d(arrayList) : this.f4520c.d(arrayList);
    }

    @Override // i3.j
    public final t2.e e() {
        return null;
    }

    public final String toString() {
        return "default";
    }

    @Override // i3.j
    public final List<i3.c> f(t2.e eVar, i3.f fVar) throws i3.l {
        a4.b bVar;
        l2.a aVar;
        c.a.Z(eVar, "Header");
        t2.f[] fVarArrB = eVar.b();
        boolean z5 = false;
        boolean z6 = false;
        for (t2.f fVar2 : fVarArrB) {
            if (fVar2.a("version") != null) {
                z6 = true;
            }
            if (fVar2.a("expires") != null) {
                z5 = true;
            }
        }
        if (!z5 && z6) {
            if (!"Set-Cookie2".equals(eVar.getName())) {
                return this.f4519b.g(fVarArrB, fVar);
            }
            v vVar = this.f4518a;
            vVar.getClass();
            return vVar.k(fVarArrB, v.j(fVar));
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
        return this.f4520c.g(new t2.f[]{p.a(bVar, aVar)}, fVar);
    }
}
