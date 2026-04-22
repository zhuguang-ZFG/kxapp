package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<View> f1373a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<View> f1374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f1375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1376e;

    public final void a(View view) {
        ArrayList<View> arrayList = this.f1374c;
        if (arrayList == null || !arrayList.contains(view)) {
            return;
        }
        if (this.f1373a == null) {
            this.f1373a = new ArrayList<>();
        }
        this.f1373a.add(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        g0.y yVarG;
        g0.y yVarG2 = g0.y.g(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f1375d;
        if (onApplyWindowInsetsListener != null) {
            yVarG = g0.y.g(onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets), null);
        } else {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            WindowInsets windowInsetsF = yVarG2.f();
            if (windowInsetsF != null && !windowInsetsF.equals(windowInsetsF)) {
                yVarG2 = g0.y.g(windowInsetsF, this);
            }
            yVarG = yVarG2;
        }
        if (!yVarG.f3230a.j()) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                WindowInsets windowInsetsF2 = yVarG.f();
                if (windowInsetsF2 != null) {
                    WindowInsets windowInsetsDispatchApplyWindowInsets = childAt.dispatchApplyWindowInsets(windowInsetsF2);
                    if (!windowInsetsDispatchApplyWindowInsets.equals(windowInsetsF2)) {
                        g0.y.g(windowInsetsDispatchApplyWindowInsets, childAt);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f1376e && this.f1373a != null) {
            for (int i5 = 0; i5 < this.f1373a.size(); i5++) {
                super.drawChild(canvas, this.f1373a.get(i5), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j5) {
        ArrayList<View> arrayList;
        if (!this.f1376e || (arrayList = this.f1373a) == null || arrayList.size() <= 0 || !this.f1373a.contains(view)) {
            return super.drawChild(canvas, view, j5);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        ArrayList<View> arrayList = this.f1374c;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList<View> arrayList2 = this.f1373a;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.f1376e = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            a(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z5) {
        if (z5) {
            a(view);
        }
        super.removeDetachedView(view, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i5) {
        a(getChildAt(i5));
        super.removeViewAt(i5);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i5, int i6) {
        for (int i7 = i5; i7 < i5 + i6; i7++) {
            a(getChildAt(i7));
        }
        super.removeViews(i5, i6);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i5, int i6) {
        for (int i7 = i5; i7 < i5 + i6; i7++) {
            a(getChildAt(i7));
        }
        super.removeViewsInLayout(i5, i6);
    }

    public void setDrawDisappearingViewsLast(boolean z5) {
        this.f1376e = z5;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f1375d = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.f1374c == null) {
                this.f1374c = new ArrayList<>();
            }
            this.f1374c.add(view);
        }
        super.startViewTransition(view);
    }

    public q(Context context, AttributeSet attributeSet, w wVar) {
        View view;
        String strConcat;
        super(context, attributeSet);
        this.f1376e = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.J);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        Fragment fragmentB = wVar.B(id);
        if (classAttribute != null && fragmentB == null) {
            if (id <= 0) {
                if (string != null) {
                    strConcat = " with tag ".concat(string);
                } else {
                    strConcat = GcodePreprocessorUtils.EMPTY;
                }
                throw new IllegalStateException(androidx.activity.b.l("FragmentContainerView must have an android:id to add Fragment ", classAttribute, strConcat));
            }
            s sVarD = wVar.D();
            context.getClassLoader();
            Fragment fragmentInstantiate = Fragment.instantiate(w.this.f1401n.f1381c, classAttribute, null);
            fragmentInstantiate.onInflate(context, attributeSet, (Bundle) null);
            a aVar = new a(wVar);
            aVar.o = true;
            fragmentInstantiate.mContainer = this;
            aVar.c(getId(), fragmentInstantiate, string, 1);
            if (!aVar.f1283g) {
                aVar.f1233p.y(aVar, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        for (c0 c0Var : wVar.f1391c.d()) {
            Fragment fragment = c0Var.f1265c;
            if (fragment.mContainerId == getId() && (view = fragment.mView) != null && view.getParent() == null) {
                fragment.mContainer = this;
                c0Var.b();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        Fragment fragment;
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            fragment = (Fragment) tag;
        } else {
            fragment = null;
        }
        if (fragment != null) {
            super.addView(view, i5, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i5, ViewGroup.LayoutParams layoutParams, boolean z5) {
        Fragment fragment;
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            fragment = (Fragment) tag;
        } else {
            fragment = null;
        }
        if (fragment != null) {
            return super.addViewInLayout(view, i5, layoutParams, z5);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }
}
