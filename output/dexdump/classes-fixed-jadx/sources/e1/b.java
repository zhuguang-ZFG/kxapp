package e1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import g0.y;
import p1.n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements n.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f3037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f3038b;

    public b(BottomSheetBehavior bottomSheetBehavior, boolean z5) {
        this.f3038b = bottomSheetBehavior;
        this.f3037a = z5;
    }

    @Override // p1.n.b
    public final y a(View view, y yVar, n.c cVar) {
        int i5;
        int i6;
        int iD = yVar.d();
        BottomSheetBehavior bottomSheetBehavior = this.f3038b;
        bottomSheetBehavior.f2077r = iD;
        boolean zB = n.b(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z5 = bottomSheetBehavior.f2073m;
        if (z5) {
            int iA = yVar.a();
            bottomSheetBehavior.f2076q = iA;
            paddingBottom = iA + cVar.f4295d;
        }
        if (bottomSheetBehavior.f2074n) {
            if (zB) {
                i6 = cVar.f4294c;
            } else {
                i6 = cVar.f4292a;
            }
            paddingLeft = i6 + yVar.b();
        }
        if (bottomSheetBehavior.o) {
            if (zB) {
                i5 = cVar.f4292a;
            } else {
                i5 = cVar.f4294c;
            }
            paddingRight = yVar.c() + i5;
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z6 = this.f3037a;
        if (z6) {
            bottomSheetBehavior.f2071k = yVar.f3230a.f().f6173d;
        }
        if (z5 || z6) {
            bottomSheetBehavior.L();
        }
        return yVar;
    }
}
