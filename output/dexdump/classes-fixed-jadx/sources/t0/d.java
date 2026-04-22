package t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends y {

    public static class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f4865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4866b = false;

        public a(View view) {
            this.f4865a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            t tVar = q.f4921a;
            View view = this.f4865a;
            tVar.t0(view, 1.0f);
            if (this.f4866b) {
                view.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            View view = this.f4865a;
            if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                this.f4866b = true;
                view.setLayerType(2, null);
            }
        }
    }

    public final ObjectAnimator J(View view, float f, float f5) {
        if (f == f5) {
            return null;
        }
        q.f4921a.t0(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, q.f4922b, f5);
        objectAnimatorOfFloat.addListener(new a(view));
        a(new c(view));
        return objectAnimatorOfFloat;
    }

    public d(int i5) {
        if ((i5 & (-4)) == 0) {
            this.f4932y = i5;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // t0.h
    public final void g(o oVar) {
        H(oVar);
        oVar.f4917a.put("android:fade:transitionAlpha", Float.valueOf(q.f4921a.s0(oVar.f4918b)));
    }
}
