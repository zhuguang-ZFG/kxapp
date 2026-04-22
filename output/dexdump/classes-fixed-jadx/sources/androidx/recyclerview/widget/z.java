package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class z extends RecyclerView.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1887g = true;

    public abstract boolean g(RecyclerView.z zVar, int i5, int i6, int i7, int i8);

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public final boolean a(RecyclerView.z zVar, RecyclerView.z zVar2, RecyclerView.i.c cVar, RecyclerView.i.c cVar2) {
        int i5;
        int i6;
        int i7 = cVar.f1610a;
        int i8 = cVar.f1611b;
        if (zVar2.o()) {
            int i9 = cVar.f1610a;
            i6 = cVar.f1611b;
            i5 = i9;
        } else {
            i5 = cVar2.f1610a;
            i6 = cVar2.f1611b;
        }
        k kVar = (k) this;
        if (zVar == zVar2) {
            return kVar.g(zVar, i7, i8, i5, i6);
        }
        View view = zVar.f1684a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        kVar.l(zVar);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        kVar.l(zVar2);
        float f = -((int) ((i5 - i7) - translationX));
        View view2 = zVar2.f1684a;
        view2.setTranslationX(f);
        view2.setTranslationY(-((int) ((i6 - i8) - translationY)));
        view2.setAlpha(0.0f);
        kVar.f1800k.add(new k.a(zVar, zVar2, i7, i8, i5, i6));
        return true;
    }
}
