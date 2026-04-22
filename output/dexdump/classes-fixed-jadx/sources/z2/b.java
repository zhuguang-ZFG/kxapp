package z2;

import t2.p;
import t2.q;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6216b;

    public b() {
        this.f6215a = 0;
        this.f6216b = "gzip,deflate";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(int i5) {
        this();
        this.f6215a = i5;
        if (i5 != 1) {
        } else {
            this.f6216b = new c.a(b.class);
        }
    }

    @Override // t2.q
    public final void a(p pVar, y3.c cVar) {
        int i5 = this.f6215a;
        Object obj = this.f6216b;
        switch (i5) {
            case 0:
                if (!pVar.F("Accept-Encoding")) {
                    pVar.r("Accept-Encoding", (String) obj);
                }
                break;
            default:
                if (pVar.u().c().equalsIgnoreCase("CONNECT")) {
                    pVar.o();
                    break;
                } else {
                    e3.b bVar = (e3.b) a.d(cVar).b(e3.a.class, "http.route");
                    if (bVar == null) {
                        ((c.a) obj).getClass();
                        break;
                    } else {
                        if ((bVar.b() == 1 || bVar.c()) && !pVar.F("Connection")) {
                            pVar.r("Connection", "Keep-Alive");
                        }
                        if (bVar.b() == 2 && !bVar.c() && !pVar.F("Proxy-Connection")) {
                            pVar.r("Proxy-Connection", "Keep-Alive");
                            break;
                        }
                    }
                }
                break;
        }
    }
}
