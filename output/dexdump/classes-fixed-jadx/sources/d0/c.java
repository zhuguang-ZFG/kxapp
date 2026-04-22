package d0;

import android.os.Handler;
import d0.j;
import z.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f2860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2861b;

    public c(d.a aVar, Handler handler) {
        this.f2860a = aVar;
        this.f2861b = handler;
    }

    public final void a(j.a aVar) {
        int i5 = aVar.f2883b;
        boolean z5 = i5 == 0;
        Handler handler = this.f2861b;
        c.a aVar2 = this.f2860a;
        if (z5) {
            handler.post(new a(aVar2, aVar.f2882a));
        } else {
            handler.post(new b(aVar2, i5));
        }
    }
}
