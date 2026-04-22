package e2;

import b2.u;
import b2.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class s implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f3126a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f3127c;

    public class a extends u<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Class f3128a;

        public a(Class cls) {
            this.f3128a = cls;
        }

        @Override // b2.u
        public final Object a(i2.a aVar) {
            Object objA = s.this.f3127c.a(aVar);
            if (objA != null) {
                Class cls = this.f3128a;
                if (!cls.isInstance(objA)) {
                    throw new b2.s("Expected a " + cls.getName() + " but was " + objA.getClass().getName());
                }
            }
            return objA;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Object obj) {
            s.this.f3127c.b(bVar, obj);
        }
    }

    public s(Class cls, u uVar) {
        this.f3126a = cls;
        this.f3127c = uVar;
    }

    public final String toString() {
        return "Factory[typeHierarchy=" + this.f3126a.getName() + ",adapter=" + this.f3127c + "]";
    }

    @Override // b2.v
    public final <T2> u<T2> a(b2.i iVar, h2.a<T2> aVar) {
        Class<? super T2> cls = aVar.f3364a;
        if (this.f3126a.isAssignableFrom(cls)) {
            return new a(cls);
        }
        return null;
    }
}
