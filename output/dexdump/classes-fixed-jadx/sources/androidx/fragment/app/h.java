package androidx.fragment.app;

import androidx.fragment.app.p0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0.b f1308a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0.b f1309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f1310d;

    public h(p0.b bVar, p0.b bVar2, boolean z5, n.b bVar3) {
        this.f1308a = bVar;
        this.f1309c = bVar2;
        this.f1310d = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0.a(this.f1308a.f1369c, this.f1309c.f1369c, this.f1310d);
    }
}
