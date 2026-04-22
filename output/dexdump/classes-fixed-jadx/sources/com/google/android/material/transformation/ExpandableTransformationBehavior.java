package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AnimatorSet f2487b;

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public void s(View view, View view2, boolean z5, boolean z6) {
        AnimatorSet animatorSet = this.f2487b;
        boolean z7 = animatorSet != null;
        if (z7) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetT = t(view, view2, z5, z7);
        this.f2487b = animatorSetT;
        animatorSetT.addListener(new a2.a(this));
        this.f2487b.start();
        if (z6) {
            return;
        }
        this.f2487b.end();
    }

    public abstract AnimatorSet t(View view, View view2, boolean z5, boolean z6);
}
