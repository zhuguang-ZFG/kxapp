package z2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends y3.d {
    public a() {
    }

    public a(y3.c cVar) {
        super(cVar);
    }

    public static a d(y3.c cVar) {
        return cVar instanceof a ? (a) cVar : new a(cVar);
    }

    public final w2.a e() {
        w2.a aVar = (w2.a) b(w2.a.class, "http.request-config");
        return aVar != null ? aVar : w2.a.f5814r;
    }

    public final Object f() {
        return getAttribute("http.user-token");
    }
}
