package d2;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f2956b;

    public u(Method method) {
        this.f2956b = method;
    }

    @Override // d2.w
    public final <T> T g(Class<T> cls) {
        w.a(cls);
        return (T) this.f2956b.invoke(null, cls, Object.class);
    }
}
