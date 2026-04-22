package s3;

import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import o3.l;
import t2.k;
import t2.p;
import t2.y;
import y2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4849a = new c.a(h.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v2.f f4851c;

    public h(j3.c cVar, o3.e eVar) {
        c.a.Z(eVar, "HTTP request retry handler");
        this.f4850b = cVar;
        this.f4851c = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    @Override // s3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c a(e3.a aVar, y2.i iVar, z2.a aVar2, y2.d dVar) throws v2.g, IOException {
        p pVar;
        boolean z5;
        boolean z6;
        t2.e[] eVarArrK = iVar.K();
        int i5 = 1;
        while (true) {
            try {
                return this.f4850b.a(aVar, iVar, aVar2, dVar);
            } catch (IOException e5) {
                c.a aVar3 = this.f4849a;
                if (dVar != null && dVar.d()) {
                    aVar3.getClass();
                    throw e5;
                }
                o3.e eVar = (o3.e) this.f4851c;
                eVar.getClass();
                boolean z7 = false;
                if (i5 <= eVar.f4129a) {
                    HashSet hashSet = eVar.f4130b;
                    if (!hashSet.contains(e5.getClass())) {
                        Iterator it = hashSet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((Class) it.next()).isInstance(e5)) {
                                    break;
                                }
                            } else {
                                z2.a aVarD = z2.a.d(aVar2);
                                p pVar2 = (p) aVarD.b(p.class, "http.request");
                                if (pVar2 instanceof l) {
                                    ((l) pVar2).getClass();
                                    pVar = null;
                                } else {
                                    pVar = pVar2;
                                }
                                if ((pVar instanceof j) && ((j) pVar).d()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (!z5) {
                                    if (!(!(pVar2 instanceof k))) {
                                        Boolean bool = (Boolean) aVarD.b(Boolean.class, "http.request_sent");
                                        if (bool != null && bool.booleanValue()) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (!z6) {
                                            z7 = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (z7) {
                    aVar3.getClass();
                    if (f.a(iVar)) {
                        iVar.B(eVarArrK);
                        i5++;
                    } else {
                        throw new v2.g(e5);
                    }
                } else {
                    if (e5 instanceof y) {
                        y yVar = new y(aVar.f3130a.a() + " failed to respond");
                        yVar.setStackTrace(e5.getStackTrace());
                        throw yVar;
                    }
                    throw e5;
                }
            }
        }
    }
}
