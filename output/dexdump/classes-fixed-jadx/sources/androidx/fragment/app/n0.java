package androidx.fragment.app;

import androidx.fragment.app.p0;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0.a f1351a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f1352c;

    public n0(p0 p0Var, p0.a aVar) {
        this.f1352c = p0Var;
        this.f1351a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList<p0.b> arrayList = this.f1352c.f1362b;
        p0.a aVar = this.f1351a;
        if (arrayList.contains(aVar)) {
            androidx.activity.b.b(aVar.f1367a, aVar.f1369c.mView);
        }
    }
}
