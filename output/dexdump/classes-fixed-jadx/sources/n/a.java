package n;

import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends g<Object, Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f3888d;

    public a(b bVar) {
        this.f3888d = bVar;
    }

    @Override // n.g
    public final void a() {
        this.f3888d.clear();
    }

    @Override // n.g
    public final Object b(int i5, int i6) {
        return this.f3888d.f3927c[(i5 << 1) + i6];
    }

    @Override // n.g
    public final Map<Object, Object> c() {
        return this.f3888d;
    }

    @Override // n.g
    public final int d() {
        return this.f3888d.f3928d;
    }

    @Override // n.g
    public final int e(Object obj) {
        return this.f3888d.e(obj);
    }

    @Override // n.g
    public final int f(Object obj) {
        return this.f3888d.g(obj);
    }

    @Override // n.g
    public final void g(Object obj, Object obj2) {
        this.f3888d.put(obj, obj2);
    }

    @Override // n.g
    public final void h(int i5) {
        this.f3888d.i(i5);
    }

    @Override // n.g
    public final Object i(int i5, Object obj) {
        int i6 = (i5 << 1) + 1;
        Object[] objArr = this.f3888d.f3927c;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }
}
