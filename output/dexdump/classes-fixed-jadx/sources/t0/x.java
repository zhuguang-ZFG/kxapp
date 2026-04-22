package t0;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;
import t0.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class x extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f4927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f4929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f4930d;

    public x(y yVar, ViewGroup viewGroup, View view, View view2) {
        this.f4930d = yVar;
        this.f4927a = viewGroup;
        this.f4928b = view;
        this.f4929c = view2;
    }

    @Override // t0.h.d
    public final void e(h hVar) {
        this.f4929c.setTag(R.id.save_overlay_view, null);
        this.f4927a.getOverlay().remove(this.f4928b);
        hVar.v(this);
    }

    @Override // t0.k, t0.h.d
    public final void b() {
        this.f4927a.getOverlay().remove(this.f4928b);
    }

    @Override // t0.k, t0.h.d
    public final void c() {
        View view = this.f4928b;
        if (view.getParent() == null) {
            this.f4927a.getOverlay().add(view);
            return;
        }
        y yVar = this.f4930d;
        ArrayList<Animator> arrayList = yVar.f4889n;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                arrayList.get(size).cancel();
            }
        }
        ArrayList<h.d> arrayList2 = yVar.f4892r;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) yVar.f4892r.clone();
        int size2 = arrayList3.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ((h.d) arrayList3.get(i5)).d();
        }
    }
}
