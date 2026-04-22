package z2;

import i3.j;
import i3.l;
import t2.t;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f6224a = new c.a(g.class);

    public final void a(t2.g gVar, j jVar, i3.f fVar, v2.d dVar) {
        c.a aVar = this.f6224a;
        while (gVar.hasNext()) {
            try {
                for (i3.c cVar : jVar.f(gVar.b(), fVar)) {
                    try {
                        jVar.a(cVar, fVar);
                        dVar.c(cVar);
                        aVar.getClass();
                    } catch (l unused) {
                        aVar.getClass();
                    }
                }
            } catch (l unused2) {
                aVar.getClass();
            }
        }
    }

    @Override // t2.t
    public final void b(s3.c cVar, y3.c cVar2) {
        c.a.Z(cVar, "HTTP request");
        a aVarD = a.d(cVar2);
        j jVar = (j) aVarD.b(j.class, "http.cookie-spec");
        c.a aVar = this.f6224a;
        if (jVar == null) {
            aVar.getClass();
            return;
        }
        v2.d dVar = (v2.d) aVarD.b(v2.d.class, "http.cookie-store");
        if (dVar == null) {
            aVar.getClass();
            return;
        }
        i3.f fVar = (i3.f) aVarD.b(i3.f.class, "http.cookie-origin");
        if (fVar == null) {
            aVar.getClass();
            return;
        }
        a(cVar.y("Set-Cookie"), jVar, fVar, dVar);
        if (jVar.c() > 0) {
            a(cVar.y("Set-Cookie2"), jVar, fVar, dVar);
        }
    }
}
