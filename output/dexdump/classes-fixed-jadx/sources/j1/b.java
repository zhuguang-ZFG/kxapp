package j1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewAnimationUtils;
import j1.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static AnimatorSet a(d dVar, float f, float f5, float f6) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(dVar, d.b.f3490a, d.a.f3488b, new d.C0049d(f, f5, f6));
        d.C0049d revealInfo = dVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) dVar, (int) f, (int) f5, revealInfo.f3494c, f6);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }
}
