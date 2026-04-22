package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1771a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1772c;

    public d(k kVar, ArrayList arrayList) {
        this.f1772c = kVar;
        this.f1771a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1771a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f1772c;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f1803n.remove(arrayList);
                return;
            }
            k.a aVar = (k.a) it.next();
            kVar.getClass();
            RecyclerView.z zVar = aVar.f1807a;
            View view = zVar == null ? null : zVar.f1684a;
            RecyclerView.z zVar2 = aVar.f1808b;
            View view2 = zVar2 != null ? zVar2.f1684a : null;
            ArrayList<RecyclerView.z> arrayList2 = kVar.f1806r;
            long j5 = kVar.f;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(j5);
                arrayList2.add(aVar.f1807a);
                duration.translationX(aVar.f1811e - aVar.f1809c);
                duration.translationY(aVar.f - aVar.f1810d);
                duration.alpha(0.0f).setListener(new i(kVar, aVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                arrayList2.add(aVar.f1808b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j5).alpha(1.0f).setListener(new j(kVar, aVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
    }
}
