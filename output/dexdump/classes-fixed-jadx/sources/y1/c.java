package y1;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.a f6078a;

    public c(com.google.android.material.textfield.a aVar) {
        this.f6078a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f6078a.f6089c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
