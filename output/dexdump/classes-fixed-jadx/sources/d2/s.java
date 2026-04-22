package d2;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class s extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f2952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2953c;

    public s(Object obj, Method method) {
        this.f2952b = method;
        this.f2953c = obj;
    }

    @Override // d2.w
    public final <T> T g(Class<T> cls) {
        w.a(cls);
        return (T) this.f2952b.invoke(this.f2953c, cls);
    }
}
