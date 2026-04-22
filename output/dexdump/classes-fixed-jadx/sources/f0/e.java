package f0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e<T> extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3145c;

    public e(int i5) {
        super(i5);
        this.f3145c = new Object();
    }

    @Override // f0.d, f0.c
    public final boolean a(T t) {
        boolean zA;
        synchronized (this.f3145c) {
            zA = super.a(t);
        }
        return zA;
    }

    @Override // f0.d, f0.c
    public final T b() {
        T t;
        synchronized (this.f3145c) {
            t = (T) super.b();
        }
        return t;
    }
}
