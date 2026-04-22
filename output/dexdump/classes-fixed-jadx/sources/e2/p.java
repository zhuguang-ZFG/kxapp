package e2;

import b2.u;
import b2.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f3118a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f3119c;

    public p(Class cls, u uVar) {
        this.f3118a = cls;
        this.f3119c = uVar;
    }

    public final String toString() {
        return "Factory[type=" + this.f3118a.getName() + ",adapter=" + this.f3119c + "]";
    }

    @Override // b2.v
    public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
        if (aVar.f3364a == this.f3118a) {
            return this.f3119c;
        }
        return null;
    }
}
