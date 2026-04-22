package d2;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f2954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2955c;

    public t(int i5, Method method) {
        this.f2954b = method;
        this.f2955c = i5;
    }

    @Override // d2.w
    public final <T> T g(Class<T> cls) {
        w.a(cls);
        return (T) this.f2954b.invoke(null, cls, Integer.valueOf(this.f2955c));
    }
}
