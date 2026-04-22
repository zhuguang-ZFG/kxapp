package g0;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.app.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f3227a;

    public u(z.c cVar, View view) {
        this.f3227a = cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((View) z.this.f310d.getParent()).invalidate();
    }
}
