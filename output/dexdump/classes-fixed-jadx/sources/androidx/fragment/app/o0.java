package androidx.fragment.app;

import androidx.fragment.app.p0;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0.a f1359a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f1360c;

    public o0(p0 p0Var, p0.a aVar) {
        this.f1360c = p0Var;
        this.f1359a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p0 p0Var = this.f1360c;
        ArrayList<p0.b> arrayList = p0Var.f1362b;
        p0.a aVar = this.f1359a;
        arrayList.remove(aVar);
        p0Var.f1363c.remove(aVar);
    }
}
