package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t extends o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ u f1878q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Context context) {
        super(context);
        this.f1878q = uVar;
    }

    @Override // androidx.recyclerview.widget.o
    public final float f(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.o
    public final int g(int i5) {
        return Math.min(100, super.g(i5));
    }

    @Override // androidx.recyclerview.widget.o, androidx.recyclerview.widget.RecyclerView.v
    public final void c(View view, RecyclerView.v.a aVar) {
        u uVar = this.f1878q;
        int[] iArrA = uVar.a(uVar.f1747a.getLayoutManager(), view);
        int i5 = iArrA[0];
        int i6 = iArrA[1];
        int iCeil = (int) Math.ceil(((double) g(Math.max(Math.abs(i5), Math.abs(i6)))) / 0.3356d);
        if (iCeil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f1868j;
            aVar.f1658a = i5;
            aVar.f1659b = i6;
            aVar.f1660c = iCeil;
            aVar.f1662e = decelerateInterpolator;
            aVar.f = true;
        }
    }
}
