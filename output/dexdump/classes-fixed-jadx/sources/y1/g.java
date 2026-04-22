package y1;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f6082a;

    public g(com.google.android.material.textfield.b bVar) {
        this.f6082a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f6082a.f6089c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
