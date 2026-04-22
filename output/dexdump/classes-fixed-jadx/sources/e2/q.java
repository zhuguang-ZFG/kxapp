package e2;

import b2.u;
import b2.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f3120a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Class f3121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f3122d;

    public q(Class cls, Class cls2, u uVar) {
        this.f3120a = cls;
        this.f3121c = cls2;
        this.f3122d = uVar;
    }

    public final String toString() {
        return "Factory[type=" + this.f3121c.getName() + "+" + this.f3120a.getName() + ",adapter=" + this.f3122d + "]";
    }

    @Override // b2.v
    public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
        Class<? super T> cls = aVar.f3364a;
        if (cls == this.f3120a || cls == this.f3121c) {
            return this.f3122d;
        }
        return null;
    }
}
