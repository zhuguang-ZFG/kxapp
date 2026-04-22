package androidx.fragment.app;

import androidx.fragment.app.p0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f1260a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0.b f1261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f1262d;

    public c(l lVar, ArrayList arrayList, p0.b bVar) {
        this.f1262d = lVar;
        this.f1260a = arrayList;
        this.f1261c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f1260a;
        p0.b bVar = this.f1261c;
        if (list.contains(bVar)) {
            list.remove(bVar);
            this.f1262d.getClass();
            androidx.activity.b.b(bVar.f1367a, bVar.f1369c.mView);
        }
    }
}
