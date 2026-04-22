package y3;

import t2.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f6130a;

    public d() {
        this.f6130a = new a();
    }

    public d(c cVar) {
        this.f6130a = cVar;
    }

    @Override // y3.c
    public final void a(Object obj, String str) {
        this.f6130a.a(obj, str);
    }

    public final Object b(Class cls, String str) {
        Object attribute = getAttribute(str);
        if (attribute == null) {
            return null;
        }
        return cls.cast(attribute);
    }

    public final m c() {
        return (m) b(m.class, "http.target_host");
    }

    @Override // y3.c
    public final Object getAttribute(String str) {
        return this.f6130a.getAttribute(str);
    }
}
