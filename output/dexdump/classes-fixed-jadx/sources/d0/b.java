package d0;

import y.g;
import z.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.a f2858a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2859c;

    public b(c.a aVar, int i5) {
        this.f2858a = aVar;
        this.f2859c = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.a aVar = ((d.a) this.f2858a).f6178j0;
        if (aVar != null) {
            aVar.c(this.f2859c);
        }
    }
}
