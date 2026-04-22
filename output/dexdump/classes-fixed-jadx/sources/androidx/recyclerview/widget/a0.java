package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a0 extends RecyclerView.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f1747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1748b = new a();

    public class a extends RecyclerView.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1749a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public final void a(RecyclerView recyclerView, int i5) {
            if (i5 == 0 && this.f1749a) {
                this.f1749a = false;
                a0.this.b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public final void b(RecyclerView recyclerView, int i5, int i6) {
            if (i5 == 0 && i6 == 0) {
                return;
            }
            this.f1749a = true;
        }
    }

    public abstract int[] a(RecyclerView.l lVar, View view);

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        RecyclerView.l layoutManager;
        s sVarD;
        RecyclerView recyclerView = this.f1747a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        u uVar = (u) this;
        View view = null;
        if (!layoutManager.e()) {
            if (layoutManager.d()) {
                sVarD = uVar.d(layoutManager);
            }
            if (view != null) {
                return;
            }
            int[] iArrA = a(layoutManager, view);
            int i5 = iArrA[0];
            if (i5 == 0 && iArrA[1] == 0) {
                return;
            }
            this.f1747a.a0(i5, iArrA[1], false);
            return;
        }
        sVarD = uVar.e(layoutManager);
        int iV = layoutManager.v();
        if (iV != 0) {
            int iL = (sVarD.l() / 2) + sVarD.k();
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iV; i7++) {
                View viewU = layoutManager.u(i7);
                int iAbs = Math.abs(((sVarD.c(viewU) / 2) + sVarD.e(viewU)) - iL);
                if (iAbs < i6) {
                    view = viewU;
                    i6 = iAbs;
                }
            }
        }
        if (view != null) {
        }
    }
}
