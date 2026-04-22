package z2;

import i3.k;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import t2.m;
import t2.p;
import t2.q;
import y2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6218b;

    public c() {
        this.f6217a = 0;
        this.f6218b = new c.a(c.class);
    }

    public c(int i5) {
        this.f6217a = 1;
        this.f6218b = null;
    }

    @Override // t2.q
    public final void a(p pVar, y3.c cVar) {
        c.a aVar;
        c3.b bVar;
        m mVarC;
        e3.b bVar2;
        URI uri;
        t2.e eVarE;
        int i5 = this.f6217a;
        Object obj = this.f6218b;
        switch (i5) {
            case 0:
                if (!pVar.u().c().equalsIgnoreCase("CONNECT")) {
                    a aVarD = a.d(cVar);
                    v2.d dVar = (v2.d) aVarD.b(v2.d.class, "http.cookie-store");
                    if (dVar == null || (bVar = (c3.b) aVarD.b(c3.b.class, "http.cookiespec-registry")) == null || (mVarC = aVarD.c()) == null || (bVar2 = (e3.b) aVarD.b(e3.a.class, "http.route")) == null) {
                        aVar = (c.a) obj;
                    } else {
                        String str = aVarD.e().f;
                        if (str == null) {
                            str = "default";
                        }
                        aVar = (c.a) obj;
                        aVar.getClass();
                        if (pVar instanceof j) {
                            uri = ((j) pVar).E();
                        } else {
                            try {
                                uri = new URI(pVar.u().b());
                            } catch (URISyntaxException unused) {
                                uri = null;
                            }
                        }
                        String path = uri != null ? uri.getPath() : null;
                        int i6 = mVarC.f4957d;
                        if (i6 < 0) {
                            i6 = bVar2.d().f4957d;
                        }
                        boolean z5 = false;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        if (c.a.Q(path)) {
                            path = "/";
                        }
                        i3.f fVar = new i3.f(mVarC.f4955a, i6, path, bVar2.a());
                        k kVar = (k) bVar.a(str);
                        if (kVar != null) {
                            i3.j jVarA = kVar.a();
                            ArrayList<i3.c> arrayListA = dVar.a();
                            ArrayList arrayList = new ArrayList();
                            Date date = new Date();
                            for (i3.c cVar2 : arrayListA) {
                                if (cVar2.d(date)) {
                                    z5 = true;
                                } else if (jVarA.b(cVar2, fVar)) {
                                    arrayList.add(cVar2);
                                }
                            }
                            if (z5) {
                                dVar.b(date);
                            }
                            if (!arrayList.isEmpty()) {
                                Iterator it = jVarA.d(arrayList).iterator();
                                while (it.hasNext()) {
                                    pVar.z((t2.e) it.next());
                                }
                            }
                            if (jVarA.c() > 0 && (eVarE = jVarA.e()) != null) {
                                pVar.z(eVarE);
                            }
                            cVar.a(jVarA, "http.cookie-spec");
                            cVar.a(fVar, "http.cookie-origin");
                        }
                    }
                    aVar.getClass();
                    break;
                }
                break;
            default:
                if (!pVar.u().c().equalsIgnoreCase("CONNECT")) {
                    Collection collection = (Collection) pVar.k().getParameter("http.default-headers");
                    if (collection == null) {
                        collection = (Collection) obj;
                    }
                    if (collection != null) {
                        Iterator it2 = collection.iterator();
                        while (it2.hasNext()) {
                            pVar.z((t2.e) it2.next());
                        }
                    }
                    break;
                }
                break;
        }
    }
}
