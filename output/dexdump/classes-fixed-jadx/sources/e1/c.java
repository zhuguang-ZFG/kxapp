package e1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import h0.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f3040b;

    public c(BottomSheetBehavior bottomSheetBehavior, int i5) {
        this.f3040b = bottomSheetBehavior;
        this.f3039a = i5;
    }

    @Override // h0.f
    public final boolean a(View view) {
        this.f3040b.C(this.f3039a);
        return true;
    }
}
