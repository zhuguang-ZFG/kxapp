package f4;

import d2.w;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f3173a;

    public b(a aVar) {
        this.f3173a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f3173a;
        aVar.getClass();
        try {
            if (aVar.f3168c.isEmpty()) {
                return;
            }
            for (j4.c cVar : aVar.f3168c) {
                List<String> list = cVar.f3519b;
                if (list == null || list.isEmpty()) {
                    aVar.c(w.c(null, cVar.f3520c));
                } else {
                    Iterator<String> it = cVar.f3519b.iterator();
                    while (it.hasNext()) {
                        aVar.c(w.c(it.next(), cVar.f3520c));
                    }
                }
            }
        } catch (IOException e5) {
            if (!aVar.f3171g.isClosed() || f.b(1, aVar.f3170e)) {
                aVar.f3169d.onFailed(e5);
            }
        }
    }
}
