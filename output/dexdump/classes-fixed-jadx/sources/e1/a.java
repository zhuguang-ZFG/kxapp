package e1;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import v1.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f3036a;

    public a(BottomSheetBehavior bottomSheetBehavior) {
        this.f3036a = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        f fVar = this.f3036a.f2069i;
        if (fVar != null) {
            f.b bVar = fVar.f5220a;
            if (bVar.f5248j != fFloatValue) {
                bVar.f5248j = fFloatValue;
                fVar.f = true;
                fVar.invalidateSelf();
            }
        }
    }
}
