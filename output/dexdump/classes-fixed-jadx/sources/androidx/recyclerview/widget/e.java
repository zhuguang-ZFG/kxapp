package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1773a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1774c;

    public e(k kVar, ArrayList arrayList) {
        this.f1774c = kVar;
        this.f1773a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1773a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f1774c;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f1801l.remove(arrayList);
                return;
            }
            RecyclerView.z zVar = (RecyclerView.z) it.next();
            kVar.getClass();
            View view = zVar.f1684a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.o.add(zVar);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(kVar.f1607c).setListener(new g(view, viewPropertyAnimatorAnimate, kVar, zVar)).start();
        }
    }
}
