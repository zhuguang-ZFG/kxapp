package n;

import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends g<Object, Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f3890d;

    public c(d dVar) {
        this.f3890d = dVar;
    }

    @Override // n.g
    public final void a() {
        this.f3890d.clear();
    }

    @Override // n.g
    public final Object b(int i5, int i6) {
        return this.f3890d.f3897c[i5];
    }

    @Override // n.g
    public final Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // n.g
    public final int d() {
        return this.f3890d.f3898d;
    }

    @Override // n.g
    public final int e(Object obj) {
        return this.f3890d.indexOf(obj);
    }

    @Override // n.g
    public final int f(Object obj) {
        return this.f3890d.indexOf(obj);
    }

    @Override // n.g
    public final void g(Object obj, Object obj2) {
        this.f3890d.add(obj);
    }

    @Override // n.g
    public final void h(int i5) {
        this.f3890d.e(i5);
    }

    @Override // n.g
    public final Object i(int i5, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
