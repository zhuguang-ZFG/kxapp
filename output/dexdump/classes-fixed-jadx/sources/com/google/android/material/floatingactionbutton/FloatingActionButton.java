package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.appcompat.widget.j;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c1.b;
import c1.e;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.d;
import com.kvenjoy.kdraw.R;
import g0.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n.h;
import p1.n;
import p1.p;
import v1.f;
import v1.i;
import v1.m;
import y0.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FloatingActionButton extends p implements n1.a, m, CoordinatorLayout.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f2289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f2290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f2291e;
    public PorterDuff.Mode f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f2298m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f2299n;
    public final androidx.appcompat.widget.m o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n1.b f2300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o1.d f2301q;

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f2302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2303b;

        public BaseBehavior() {
            this.f2303b = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.f5197q);
            this.f2303b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void c(CoordinatorLayout.f fVar) {
            if (fVar.f1145h == 0) {
                fVar.f1145h = 80;
            }
        }

        public final boolean t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!s(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f2302a == null) {
                this.f2302a = new Rect();
            }
            Rect rect = this.f2302a;
            p1.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.i(null, false);
                return true;
            }
            floatingActionButton.p(null, false);
            return true;
        }

        public final boolean u(View view, FloatingActionButton floatingActionButton) {
            if (!s(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.i(null, false);
                return true;
            }
            floatingActionButton.p(null, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean a(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f2298m;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                t(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f1139a instanceof BottomSheetBehavior : false) {
                    u(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i5) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListE = coordinatorLayout.e(floatingActionButton);
            int size = arrayListE.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                View view2 = (View) arrayListE.get(i7);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f1139a instanceof BottomSheetBehavior : false) && u(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (t(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.r(floatingActionButton, i5);
            Rect rect = floatingActionButton.f2298m;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
            int i8 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                i6 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                i6 = -rect.top;
            }
            if (i6 != 0) {
                g0.p.i(floatingActionButton, i6);
            }
            if (i8 == 0) {
                return true;
            }
            g0.p.h(floatingActionButton, i8);
            return true;
        }

        public final boolean s(View view, FloatingActionButton floatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
            if (!this.f2303b || fVar.f != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            return true;
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static abstract class a {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b() {
        }
    }

    public class b implements u1.b {
        public b() {
        }

        public final void a(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }
    }

    public class c<T extends FloatingActionButton> implements d.e {
        public c(FloatingActionButton floatingActionButton) {
        }

        @Override // com.google.android.material.floatingactionbutton.d.e
        public final void a() {
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.d.e
        public final void b() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
            throw null;
        }

        public final int hashCode() {
            throw null;
        }
    }

    public static int n(int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i5, size);
        }
        if (mode == 0) {
            return i5;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    @Override // n1.a
    public final boolean a() {
        return this.f2300p.f3934b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().i(getDrawableState());
    }

    public final int g(int i5) {
        int i6 = this.f2294i;
        if (i6 != 0) {
            return i6;
        }
        Resources resources = getResources();
        if (i5 != -1) {
            return resources.getDimensionPixelSize(i5 != 1 ? R.dimen.design_fab_size_normal : R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? g(1) : g(0);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f2289c;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f2290d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().d();
    }

    public int getCustomSize() {
        return this.f2294i;
    }

    public int getExpandedComponentIdHint() {
        return this.f2300p.f3935c;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f2292g;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f2292g;
    }

    public int getSize() {
        return this.f2293h;
    }

    public int getSizeDimension() {
        return g(this.f2293h);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f2291e;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f;
    }

    public boolean getUseCompatPadding() {
        return this.f2297l;
    }

    public final void h() {
        i(null, true);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().g();
    }

    public final void l(Rect rect) {
        int i5 = rect.left;
        Rect rect2 = this.f2298m;
        rect.left = i5 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void m() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f2291e;
        if (colorStateList == null) {
            a0.b.a(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(j.c(colorForState, mode));
    }

    public final void o() {
        p(null, true);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i5, int i6) {
        int sizeDimension = getSizeDimension();
        this.f2295j = (sizeDimension - this.f2296k) / 2;
        getImpl().p();
        int iMin = Math.min(n(sizeDimension, i5), n(sizeDimension, i6));
        Rect rect = this.f2298m;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i5) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    public void setCompatElevationResource(int i5) {
        setCompatElevation(getResources().getDimension(i5));
    }

    public void setCompatHoveredFocusedTranslationZResource(int i5) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i5));
    }

    public void setCompatPressedTranslationZResource(int i5) {
        setCompatPressedTranslationZ(getResources().getDimension(i5));
    }

    public void setCustomSize(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i5 != this.f2294i) {
            this.f2294i = i5;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i5) {
        this.f2300p.f3935c = i5;
    }

    public void setHideMotionSpecResource(int i5) {
        setHideMotionSpec(g.b(getContext(), i5));
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i5) {
        this.o.c(i5);
        m();
    }

    public void setRippleColor(int i5) {
        setRippleColor(ColorStateList.valueOf(i5));
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f2292g != colorStateList) {
            this.f2292g = colorStateList;
            getImpl().l(this.f2292g);
        }
    }

    @Override // v1.m
    public void setShapeAppearanceModel(i iVar) {
        getImpl().m(iVar);
    }

    public void setShowMotionSpecResource(int i5) {
        setShowMotionSpec(g.b(getContext(), i5));
    }

    public void setSize(int i5) {
        this.f2294i = 0;
        if (i5 != this.f2293h) {
            this.f2293h = i5;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f2291e != colorStateList) {
            this.f2291e = colorStateList;
            m();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f != mode) {
            this.f = mode;
            m();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().k();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().k();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().k();
    }

    public void setUseCompatPadding(boolean z5) {
        if (this.f2297l != z5) {
            this.f2297l = z5;
            getImpl().h();
        }
    }

    @Override // p1.p, android.widget.ImageView, android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        super(z1.a.a(context, attributeSet, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton), attributeSet, R.attr.floatingActionButtonStyle);
        this.f2298m = new Rect();
        this.f2299n = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = p1.m.d(context2, attributeSet, v.a.f5196p, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f2289c = s1.c.a(context2, typedArrayD, 1);
        this.f2290d = n.c(typedArrayD.getInt(2, -1), null);
        this.f2292g = s1.c.a(context2, typedArrayD, 12);
        this.f2293h = typedArrayD.getInt(7, -1);
        this.f2294i = typedArrayD.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(3, 0);
        float dimension = typedArrayD.getDimension(4, 0.0f);
        float dimension2 = typedArrayD.getDimension(9, 0.0f);
        float dimension3 = typedArrayD.getDimension(11, 0.0f);
        this.f2297l = typedArrayD.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        int dimensionPixelSize3 = typedArrayD.getDimensionPixelSize(10, 0);
        this.f2296k = dimensionPixelSize3;
        g gVarA = g.a(context2, typedArrayD, 15);
        g gVarA2 = g.a(context2, typedArrayD, 8);
        v1.g gVar = i.f5259m;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, v.a.A, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        i iVar = new i(i.a(context2, resourceId, resourceId2, gVar));
        boolean z5 = typedArrayD.getBoolean(5, false);
        setEnabled(typedArrayD.getBoolean(0, true));
        typedArrayD.recycle();
        androidx.appcompat.widget.m mVar = new androidx.appcompat.widget.m(this);
        this.o = mVar;
        mVar.b(attributeSet, R.attr.floatingActionButtonStyle);
        this.f2300p = new n1.b(this);
        getImpl().m(iVar);
        getImpl().f(this.f2289c, this.f2290d, this.f2292g, dimensionPixelSize);
        getImpl().f2323k = dimensionPixelSize2;
        d impl = getImpl();
        if (impl.f2320h != dimension) {
            impl.f2320h = dimension;
            impl.j(dimension, impl.f2321i, impl.f2322j);
        }
        d impl2 = getImpl();
        if (impl2.f2321i != dimension2) {
            impl2.f2321i = dimension2;
            impl2.j(impl2.f2320h, dimension2, impl2.f2322j);
        }
        d impl3 = getImpl();
        if (impl3.f2322j != dimension3) {
            impl3.f2322j = dimension3;
            impl3.j(impl3.f2320h, impl3.f2321i, dimension3);
        }
        d impl4 = getImpl();
        if (impl4.f2330s != dimensionPixelSize3) {
            impl4.f2330s = dimensionPixelSize3;
            float f = impl4.f2329r;
            impl4.f2329r = f;
            Matrix matrix = impl4.C;
            impl4.a(f, matrix);
            impl4.f2334x.setImageMatrix(matrix);
        }
        getImpl().o = gVarA;
        getImpl().f2327p = gVarA2;
        getImpl().f = z5;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private d getImpl() {
        if (this.f2301q == null) {
            this.f2301q = new o1.d(this, new b());
        }
        return this.f2301q;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof x1.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        x1.a aVar = (x1.a) parcelable;
        super.onRestoreInstanceState(aVar.f3800a);
        Bundle orDefault = aVar.f5998d.getOrDefault("expandableWidgetHelper", null);
        orDefault.getClass();
        Bundle bundle = orDefault;
        n1.b bVar = this.f2300p;
        bVar.getClass();
        bVar.f3934b = bundle.getBoolean("expanded", false);
        bVar.f3935c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.f3934b) {
            View view = bVar.f3933a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).c(view);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f2289c != colorStateList) {
            this.f2289c = colorStateList;
            d impl = getImpl();
            f fVar = impl.f2315b;
            if (fVar != null) {
                fVar.setTintList(colorStateList);
            }
            o1.a aVar = impl.f2317d;
            if (aVar != null) {
                if (colorStateList != null) {
                    aVar.f4091m = colorStateList.getColorForState(aVar.getState(), aVar.f4091m);
                }
                aVar.f4093p = colorStateList;
                aVar.f4092n = true;
                aVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f2290d != mode) {
            this.f2290d = mode;
            f fVar = getImpl().f2315b;
            if (fVar != null) {
                fVar.setTintMode(mode);
            }
        }
    }

    public final void d() {
        d impl = getImpl();
        if (impl.f2332v == null) {
            impl.f2332v = new ArrayList<>();
        }
        impl.f2332v.add(null);
    }

    public final void e(e eVar) {
        d impl = getImpl();
        if (impl.f2331u == null) {
            impl.f2331u = new ArrayList<>();
        }
        impl.f2331u.add(eVar);
    }

    public final void f() {
        d impl = getImpl();
        c cVar = new c(this);
        if (impl.f2333w == null) {
            impl.f2333w = new ArrayList<>();
        }
        impl.f2333w.add(cVar);
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f2321i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f2322j;
    }

    public Drawable getContentBackground() {
        return getImpl().f2318e;
    }

    public g getHideMotionSpec() {
        return getImpl().f2327p;
    }

    public i getShapeAppearanceModel() {
        i iVar = getImpl().f2314a;
        iVar.getClass();
        return iVar;
    }

    public g getShowMotionSpec() {
        return getImpl().o;
    }

    public final void i(c1.b bVar, boolean z5) {
        com.google.android.material.floatingactionbutton.a aVar;
        boolean z6;
        int i5;
        d impl = getImpl();
        if (bVar == null) {
            aVar = null;
        } else {
            aVar = new com.google.android.material.floatingactionbutton.a(this, bVar);
        }
        boolean z7 = false;
        if (impl.f2334x.getVisibility() != 0 ? impl.t != 2 : impl.t == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            Animator animator = impl.f2326n;
            if (animator != null) {
                animator.cancel();
            }
            WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
            FloatingActionButton floatingActionButton = impl.f2334x;
            if (floatingActionButton.isLaidOut() && !floatingActionButton.isInEditMode()) {
                z7 = true;
            }
            if (z7) {
                g gVar = impl.f2327p;
                if (gVar == null) {
                    if (impl.f2325m == null) {
                        impl.f2325m = g.b(floatingActionButton.getContext(), R.animator.design_fab_hide_motion_spec);
                    }
                    gVar = impl.f2325m;
                    gVar.getClass();
                }
                AnimatorSet animatorSetB = impl.b(gVar, 0.0f, 0.0f, 0.0f);
                animatorSetB.addListener(new com.google.android.material.floatingactionbutton.b(impl, z5, aVar));
                ArrayList<Animator.AnimatorListener> arrayList = impl.f2332v;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        animatorSetB.addListener(it.next());
                    }
                }
                animatorSetB.start();
                return;
            }
            if (z5) {
                i5 = 8;
            } else {
                i5 = 4;
            }
            floatingActionButton.b(i5, z5);
            if (aVar != null) {
                aVar.f2305a.a(aVar.f2306b);
            }
        }
    }

    public final boolean j() {
        d impl = getImpl();
        int visibility = impl.f2334x.getVisibility();
        int i5 = impl.t;
        if (visibility == 0) {
            if (i5 == 1) {
                return true;
            }
        } else if (i5 != 2) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        d impl = getImpl();
        int visibility = impl.f2334x.getVisibility();
        int i5 = impl.t;
        if (visibility != 0) {
            if (i5 == 2) {
                return true;
            }
        } else if (i5 != 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d impl = getImpl();
        f fVar = impl.f2315b;
        FloatingActionButton floatingActionButton = impl.f2334x;
        if (fVar != null) {
            c.a.m0(floatingActionButton, fVar);
        }
        if (!(impl instanceof o1.d)) {
            ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
            if (impl.D == null) {
                impl.D = new o1.c(impl);
            }
            viewTreeObserver.addOnPreDrawListener(impl.D);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f2334x.getViewTreeObserver();
        o1.c cVar = impl.D;
        if (cVar != null) {
            viewTreeObserver.removeOnPreDrawListener(cVar);
            impl.D = null;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        x1.a aVar = new x1.a(parcelableOnSaveInstanceState);
        h<String, Bundle> hVar = aVar.f5998d;
        n1.b bVar = this.f2300p;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.f3934b);
        bundle.putInt("expandedComponentIdHint", bVar.f3935c);
        hVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        if (motionEvent.getAction() == 0) {
            WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
            boolean zIsLaidOut = isLaidOut();
            Rect rect = this.f2299n;
            if (zIsLaidOut) {
                rect.set(0, 0, getWidth(), getHeight());
                l(rect);
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(b.a aVar, boolean z5) {
        com.google.android.material.floatingactionbutton.a aVar2;
        boolean z6;
        d impl = getImpl();
        if (aVar == null) {
            aVar2 = null;
        } else {
            aVar2 = new com.google.android.material.floatingactionbutton.a(this, aVar);
        }
        boolean z7 = true;
        if (impl.f2334x.getVisibility() == 0 ? impl.t != 1 : impl.t == 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            Animator animator = impl.f2326n;
            if (animator != null) {
                animator.cancel();
            }
            WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
            FloatingActionButton floatingActionButton = impl.f2334x;
            if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
                z7 = false;
            }
            Matrix matrix = impl.C;
            if (z7) {
                if (floatingActionButton.getVisibility() != 0) {
                    floatingActionButton.setAlpha(0.0f);
                    floatingActionButton.setScaleY(0.0f);
                    floatingActionButton.setScaleX(0.0f);
                    impl.f2329r = 0.0f;
                    impl.a(0.0f, matrix);
                    floatingActionButton.setImageMatrix(matrix);
                }
                g gVar = impl.o;
                if (gVar == null) {
                    if (impl.f2324l == null) {
                        impl.f2324l = g.b(floatingActionButton.getContext(), R.animator.design_fab_show_motion_spec);
                    }
                    gVar = impl.f2324l;
                    gVar.getClass();
                }
                AnimatorSet animatorSetB = impl.b(gVar, 1.0f, 1.0f, 1.0f);
                animatorSetB.addListener(new com.google.android.material.floatingactionbutton.c(impl, z5, aVar2));
                ArrayList<Animator.AnimatorListener> arrayList = impl.f2331u;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        animatorSetB.addListener(it.next());
                    }
                }
                animatorSetB.start();
                return;
            }
            floatingActionButton.b(0, z5);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f2329r = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            if (aVar2 != null) {
                aVar2.f2305a.b();
            }
        }
    }

    public void setCompatElevation(float f) {
        d impl = getImpl();
        if (impl.f2320h != f) {
            impl.f2320h = f;
            impl.j(f, impl.f2321i, impl.f2322j);
        }
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        d impl = getImpl();
        if (impl.f2321i != f) {
            impl.f2321i = f;
            impl.j(impl.f2320h, f, impl.f2322j);
        }
    }

    public void setCompatPressedTranslationZ(float f) {
        d impl = getImpl();
        if (impl.f2322j != f) {
            impl.f2322j = f;
            impl.j(impl.f2320h, impl.f2321i, f);
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        f fVar = getImpl().f2315b;
        if (fVar != null) {
            fVar.i(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z5) {
        if (z5 != getImpl().f) {
            getImpl().f = z5;
            requestLayout();
        }
    }

    public void setHideMotionSpec(g gVar) {
        getImpl().f2327p = gVar;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            d impl = getImpl();
            float f = impl.f2329r;
            impl.f2329r = f;
            Matrix matrix = impl.C;
            impl.a(f, matrix);
            impl.f2334x.setImageMatrix(matrix);
            if (this.f2291e != null) {
                m();
            }
        }
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        ArrayList<d.e> arrayList = getImpl().f2333w;
        if (arrayList != null) {
            Iterator<d.e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        ArrayList<d.e> arrayList = getImpl().f2333w;
        if (arrayList != null) {
            Iterator<d.e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public void setShadowPaddingEnabled(boolean z5) {
        d impl = getImpl();
        impl.f2319g = z5;
        impl.p();
    }

    public void setShowMotionSpec(g gVar) {
        getImpl().o = gVar;
    }
}
