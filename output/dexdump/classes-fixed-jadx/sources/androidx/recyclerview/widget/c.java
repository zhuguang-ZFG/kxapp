package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1763a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1764c;

    public c(k kVar, ArrayList arrayList) {
        this.f1764c = kVar;
        this.f1763a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1763a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f1764c;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f1802m.remove(arrayList);
                return;
            }
            k.b bVar = (k.b) it.next();
            RecyclerView.z zVar = bVar.f1812a;
            kVar.getClass();
            View view = zVar.f1684a;
            int i5 = bVar.f1815d - bVar.f1813b;
            int i6 = bVar.f1816e - bVar.f1814c;
            if (i5 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i6 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.f1804p.add(zVar);
            viewPropertyAnimatorAnimate.setDuration(kVar.f1609e).setListener(new h(kVar, zVar, i5, view, i6, viewPropertyAnimatorAnimate)).start();
        }
    }
}
