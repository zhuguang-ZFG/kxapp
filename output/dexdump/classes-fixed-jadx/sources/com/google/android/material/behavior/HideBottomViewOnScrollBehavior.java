package com.google.android.material.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b1.a;
import o0.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewPropertyAnimator f2038d;

    public HideBottomViewOnScrollBehavior() {
        this.f2035a = 0;
        this.f2036b = 2;
        this.f2037c = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2035a = 0;
        this.f2036b = 2;
        this.f2037c = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v5, int i5) {
        this.f2035a = v5.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v5.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i5, int i6) {
        return i5 == 2;
    }

    public final void s(View view, int i5, long j5, d dVar) {
        this.f2038d = view.animate().translationY(i5).setInterpolator(dVar).setDuration(j5).setListener(new a(this));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int[] iArr) {
        if (i5 > 0) {
            if (this.f2036b == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f2038d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f2036b = 1;
            s(view, this.f2035a + this.f2037c, 175L, y0.a.f6059c);
            return;
        }
        if (i5 >= 0 || this.f2036b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f2038d;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f2036b = 2;
        s(view, 0, 225L, y0.a.f6060d);
    }
}
