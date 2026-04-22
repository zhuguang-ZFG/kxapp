package y;

import y.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6052a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g.a f6053c;

    public f(g.a aVar, int i5) {
        this.f6053c = aVar;
        this.f6052a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6053c.c(this.f6052a);
    }
}
