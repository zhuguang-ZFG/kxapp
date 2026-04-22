package e2;

import b2.u;
import e2.j;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n<T> extends u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.i f3089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u<T> f3090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f3091c;

    public n(b2.i iVar, u<T> uVar, Type type) {
        this.f3089a = iVar;
        this.f3090b = uVar;
        this.f3091c = type;
    }

    @Override // b2.u
    public final T a(i2.a aVar) {
        return this.f3090b.a(aVar);
    }

    @Override // b2.u
    public final void b(i2.b bVar, T t) {
        Type type = this.f3091c;
        Type type2 = (t == null || !(type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) ? type : t.getClass();
        u<T> uVar = this.f3090b;
        if (type2 != type) {
            u<T> uVarF = this.f3089a.f(new h2.a<>(type2));
            if (!(uVarF instanceof j.a) || (uVar instanceof j.a)) {
                uVar = uVarF;
            }
        }
        uVar.b(bVar, t);
    }
}
