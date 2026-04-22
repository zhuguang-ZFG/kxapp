package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c1.c;
import c1.d;
import c1.e;
import c1.f;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import n.h;
import p1.n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f2050b0 = 0;
    public Animator Q;
    public Animator R;
    public int S;
    public int T;
    public boolean U;
    public int V;
    public boolean W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Behavior f2051a0;

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Rect f2052e;
        public WeakReference<BottomAppBar> f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2053g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final a f2054h;

        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                Behavior behavior = Behavior.this;
                BottomAppBar bottomAppBar = behavior.f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                int measuredWidth = floatingActionButton.getMeasuredWidth();
                int measuredHeight = floatingActionButton.getMeasuredHeight();
                Rect rect = behavior.f2052e;
                rect.set(0, 0, measuredWidth, measuredHeight);
                floatingActionButton.l(rect);
                int iHeight = rect.height();
                bottomAppBar.y(iHeight);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f5264e.a(new RectF(rect)));
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (behavior.f2053g == 0) {
                    ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    if (n.b(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += 0;
                    }
                }
            }
        }

        public Behavior() {
            this.f2054h = new a();
            this.f2052e = new Rect();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2054h = new a();
            this.f2052e = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5, int i6) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.p(coordinatorLayout, bottomAppBar, view2, view3, i5, i6);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i5) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f = new WeakReference<>(bottomAppBar);
            int i6 = BottomAppBar.f2050b0;
            View viewU = bottomAppBar.u();
            if (viewU != null) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                if (!viewU.isLaidOut()) {
                    CoordinatorLayout.f fVar = (CoordinatorLayout.f) viewU.getLayoutParams();
                    fVar.f1142d = 49;
                    this.f2053g = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                    if (viewU instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewU;
                        floatingActionButton.addOnLayoutChangeListener(this.f2054h);
                        floatingActionButton.d();
                        floatingActionButton.e(new e(bottomAppBar));
                        floatingActionButton.f();
                    }
                    bottomAppBar.x();
                    throw null;
                }
            }
            coordinatorLayout.r(bottomAppBar, i5);
            super.h(coordinatorLayout, bottomAppBar, i5);
            return false;
        }
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActionMenuView f2056a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f2058d;

        public a(ActionMenuView actionMenuView, int i5, boolean z5) {
            this.f2056a = actionMenuView;
            this.f2057c = i5;
            this.f2058d = z5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i5 = this.f2057c;
            boolean z5 = this.f2058d;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            this.f2056a.setTranslationX(bottomAppBar.v(r3, i5, z5));
        }
    }

    public static class b extends l0.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2061e;

        public static class a implements Parcelable.ClassLoaderCreator<b> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new b[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2060d = parcel.readInt();
            this.f2061e = parcel.readInt() != 0;
        }

        public b(Toolbar.g gVar) {
            super(gVar);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            parcel.writeInt(this.f2060d);
            parcel.writeInt(this.f2061e ? 1 : 0);
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return 0;
    }

    private float getFabTranslationX() {
        return w(this.S);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return 0;
    }

    private f getTopEdgeTreatment() {
        throw null;
    }

    public ColorStateList getBackgroundTint() {
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.f2051a0 == null) {
            this.f2051a0 = new Behavior();
        }
        return this.f2051a0;
    }

    public int getFabAlignmentMode() {
        return this.S;
    }

    public int getFabAnimationMode() {
        return this.T;
    }

    public boolean getHideOnScroll() {
        return this.U;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c.a.m0(this, null);
        throw null;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b((Toolbar.g) super.onSaveInstanceState());
        bVar.f2060d = this.S;
        bVar.f2061e = this.W;
        return bVar;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        throw null;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        throw null;
    }

    public void setFabAlignmentMode(int i5) {
        int i6;
        this.V = 0;
        boolean z5 = this.W;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (isLaidOut()) {
            Animator animator = this.R;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            View viewU = u();
            FloatingActionButton floatingActionButton = viewU instanceof FloatingActionButton ? (FloatingActionButton) viewU : null;
            if (floatingActionButton != null && floatingActionButton.k()) {
                i6 = i5;
            } else {
                z5 = false;
                i6 = 0;
            }
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
                if (Math.abs(actionMenuView.getTranslationX() - v(actionMenuView, i6, z5)) > 1.0f) {
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                    objectAnimatorOfFloat2.addListener(new d(this, actionMenuView, i6, z5));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(150L);
                    animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                    arrayList.add(animatorSet);
                } else if (actionMenuView.getAlpha() < 1.0f) {
                    arrayList.add(objectAnimatorOfFloat);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            this.R = animatorSet2;
            animatorSet2.addListener(new c(this));
            this.R.start();
        } else {
            int i7 = this.V;
            if (i7 != 0) {
                this.V = 0;
                getMenu().clear();
                k(i7);
            }
        }
        if (this.S != i5 && isLaidOut()) {
            Animator animator2 = this.Q;
            if (animator2 != null) {
                animator2.cancel();
            }
            ArrayList arrayList2 = new ArrayList();
            if (this.T == 1) {
                View viewU2 = u();
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewU2 instanceof FloatingActionButton ? (FloatingActionButton) viewU2 : null, "translationX", w(i5));
                objectAnimatorOfFloat3.setDuration(300L);
                arrayList2.add(objectAnimatorOfFloat3);
            } else {
                View viewU3 = u();
                FloatingActionButton floatingActionButton2 = viewU3 instanceof FloatingActionButton ? (FloatingActionButton) viewU3 : null;
                if (floatingActionButton2 != null && !floatingActionButton2.j()) {
                    floatingActionButton2.i(new c1.b(this, i5), true);
                }
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(arrayList2);
            this.Q = animatorSet3;
            animatorSet3.addListener(new c1.a(this));
            this.Q.start();
        }
        this.S = i5;
    }

    public void setFabAnimationMode(int i5) {
        this.T = i5;
    }

    public void setHideOnScroll(boolean z5) {
        this.U = z5;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public final int v(ActionMenuView actionMenuView, int i5, boolean z5) {
        if (i5 != 1 || !z5) {
            return 0;
        }
        boolean zB = n.b(this);
        int measuredWidth = zB ? getMeasuredWidth() : 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if ((childAt.getLayoutParams() instanceof Toolbar.e) && (((Toolbar.e) childAt.getLayoutParams()).f187a & 8388615) == 8388611) {
                measuredWidth = zB ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zB ? actionMenuView.getRight() : actionMenuView.getLeft()) + 0);
    }

    public final float w(int i5) {
        boolean zB = n.b(this);
        if (i5 == 1) {
            return ((getMeasuredWidth() / 2) + 0) * (zB ? -1 : 1);
        }
        return 0.0f;
    }

    public final void y(int i5) {
        float f = i5;
        if (f == getTopEdgeTreatment().f1974d) {
            return;
        }
        getTopEdgeTreatment().f1974d = f;
        throw null;
    }

    public final void z(ActionMenuView actionMenuView, int i5, boolean z5, boolean z6) {
        a aVar = new a(actionMenuView, i5, z5);
        if (z6) {
            actionMenuView.post(aVar);
        } else {
            aVar.run();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f3800a);
        this.S = bVar.f2060d;
        this.W = bVar.f2061e;
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().f1975e;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f1975e;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f1973c;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f1972a;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        boolean z6;
        super.onLayout(z5, i5, i6, i7, i8);
        FloatingActionButton floatingActionButton = null;
        if (z5) {
            Animator animator = this.R;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.Q;
            if (animator2 != null) {
                animator2.cancel();
            }
            x();
            throw null;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.R == null) {
            actionMenuView.setAlpha(1.0f);
            View viewU = u();
            if (viewU instanceof FloatingActionButton) {
                floatingActionButton = (FloatingActionButton) viewU;
            }
            if (floatingActionButton != null && floatingActionButton.k()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                z(actionMenuView, 0, false, false);
            } else {
                z(actionMenuView, this.S, this.W, false);
            }
        }
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            f topEdgeTreatment = getTopEdgeTreatment();
            if (f >= 0.0f) {
                topEdgeTreatment.f1975e = f;
                throw null;
            }
            topEdgeTreatment.getClass();
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
    }

    public void setFabCornerSize(float f) {
        if (f == getTopEdgeTreatment().f) {
            return;
        }
        getTopEdgeTreatment().f = f;
        throw null;
    }

    public void setFabCradleMargin(float f) {
        if (f == getFabCradleMargin()) {
            return;
        }
        getTopEdgeTreatment().f1973c = f;
        throw null;
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        if (f == getFabCradleRoundedCornerRadius()) {
            return;
        }
        getTopEdgeTreatment().f1972a = f;
        throw null;
    }

    public final View u() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
        List list = (List) ((h) coordinatorLayout.f1122c.f5017b).getOrDefault(this, null);
        ArrayList<View> arrayList = coordinatorLayout.f1124e;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        for (View view : arrayList) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final void x() {
        FloatingActionButton floatingActionButton;
        f topEdgeTreatment = getTopEdgeTreatment();
        getFabTranslationX();
        topEdgeTreatment.getClass();
        u();
        if (this.W) {
            View viewU = u();
            if (viewU instanceof FloatingActionButton) {
                floatingActionButton = (FloatingActionButton) viewU;
            } else {
                floatingActionButton = null;
            }
            if (floatingActionButton != null) {
                floatingActionButton.k();
                throw null;
            }
            throw null;
        }
        throw null;
    }
}
