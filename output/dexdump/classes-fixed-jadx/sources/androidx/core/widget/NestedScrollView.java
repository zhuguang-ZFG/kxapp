package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.appcompat.app.AlertController;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import g0.f;
import g0.g;
import g0.i;
import g0.j;
import g0.p;
import g0.v;
import h0.d;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NestedScrollView extends FrameLayout implements i, f {
    public static final a B = new a();
    public static final int[] C = {R.attr.fillViewport};
    public b A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1177a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f1179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f1180e;
    public EdgeEffect f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f1184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f1186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1188n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1189p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1190q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1191r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f1192s;
    public final int[] t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1193u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1194v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public c f1195w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final j f1196x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final g f1197y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1198z;

    public static class a extends g0.a {
        @Override // g0.a
        public final void d(View view, d dVar) {
            int scrollRange;
            View.AccessibilityDelegate accessibilityDelegate = this.f3178a;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            dVar.g(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            accessibilityNodeInfo.setScrollable(true);
            if (nestedScrollView.getScrollY() > 0) {
                dVar.b(d.a.f3349g);
                dVar.b(d.a.f3353k);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                dVar.b(d.a.f);
                dVar.b(d.a.f3354l);
            }
        }

        @Override // g0.a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            boolean z5;
            super.c(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            if (nestedScrollView.getScrollRange() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            accessibilityEvent.setScrollable(z5);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
        }

        @Override // g0.a
        public final boolean g(View view, int i5, Bundle bundle) {
            if (super.g(view, i5, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i5 != 4096) {
                if (i5 != 8192 && i5 != 16908344) {
                    if (i5 != 16908346) {
                        return false;
                    }
                } else {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.u(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                    return true;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.u(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
            return true;
        }
    }

    public interface b {
    }

    public static class c extends View.BaseSavedState {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1199a;

        public class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public final c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final c[] newArray(int i5) {
                return new c[i5];
            }
        }

        public c(Parcel parcel) {
            super(parcel);
            this.f1199a = parcel.readInt();
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f1199a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f1199a);
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f1178c = new Rect();
        this.f1182h = true;
        this.f1183i = false;
        this.f1184j = null;
        this.f1185k = false;
        this.f1188n = true;
        this.f1191r = -1;
        this.f1192s = new int[2];
        this.t = new int[2];
        this.f1179d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.o = viewConfiguration.getScaledTouchSlop();
        this.f1189p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1190q = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C, 0, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f1196x = new j();
        this.f1197y = new g(this);
        setNestedScrollingEnabled(true);
        p.n(this, B);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f1198z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f1198z = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f1198z;
    }

    public static boolean l(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && l((View) parent, view2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i5);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i5, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }

    public final int b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i5 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i6 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i5 - verticalFadingEdgeLength : i5;
        int i7 = rect.bottom;
        if (i7 > i6 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i6) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i5);
        }
        if (rect.top >= scrollY || i7 >= i6) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i6 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public final void d() {
        this.f1185k = false;
        VelocityTracker velocityTracker = this.f1186l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1186l = null;
        }
        w(0);
        EdgeEffect edgeEffect = this.f1180e;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f.onRelease();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || f(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f5, boolean z5) {
        return this.f1197y.a(f, f5, z5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f5) {
        return this.f1197y.b(f, f5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i5, int i6, int[] iArr, int[] iArr2) {
        return this.f1197y.c(i5, i6, iArr, iArr2, 0);
    }

    public final void e() {
        if (getOverScrollMode() == 2) {
            this.f1180e = null;
            this.f = null;
        } else if (this.f1180e == null) {
            Context context = getContext();
            this.f1180e = new EdgeEffect(context);
            this.f = new EdgeEffect(context);
        }
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // g0.h
    public final void h(View view, View view2, int i5, int i6) {
        j jVar = this.f1196x;
        if (i6 == 1) {
            jVar.f3203b = i5;
        } else {
            jVar.f3202a = i5;
        }
        v(2, i6);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f1197y.f(0) != null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f1197y.f3200d;
    }

    @Override // g0.h
    public final void j(View view, int i5, int i6, int[] iArr, int i7) {
        this.f1197y.c(i5, i6, iArr, null, i7);
    }

    public final boolean k(int i5) {
        int childCount;
        boolean z5 = i5 == 130;
        int height = getHeight();
        Rect rect = this.f1178c;
        rect.top = 0;
        rect.bottom = height;
        if (z5 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            rect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.top = rect.bottom - height;
        }
        return t(i5, rect.top, rect.bottom);
    }

    @Override // g0.i
    public final void m(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        q(i8, i9, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i5, int i6) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // g0.h
    public final void n(View view, int i5, int i6, int i7, int i8, int i9) {
        q(i8, i9, null);
    }

    @Override // g0.h
    public final boolean o(View view, View view2, int i5, int i6) {
        return (i5 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1183i = false;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f1185k) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i5 = scrollY - verticalScrollFactorCompat;
                if (i5 < 0) {
                    scrollRange = 0;
                } else if (i5 <= scrollRange) {
                    scrollRange = i5;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (this.f1187m && View.MeasureSpec.getMode(i6) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f5, boolean z5) {
        if (z5) {
            return false;
        }
        dispatchNestedFling(0.0f, f5, true);
        g((int) f5);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f5) {
        return dispatchNestedPreFling(f, f5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
        j(view, i5, i6, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        q(i8, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i5) {
        h(view, view2, i5, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i5, int i6, boolean z5, boolean z6) {
        super.scrollTo(i5, i6);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i5, Rect rect) {
        if (i5 == 2) {
            i5 = 130;
        } else if (i5 == 1) {
            i5 = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i5) : focusFinder.findNextFocusFromRect(this, rect, i5);
        if (viewFindNextFocus == null || (true ^ p(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i5, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        this.f1195w = cVar;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f1199a = getScrollY();
        return cVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !p(viewFindFocus, 0, i8)) {
            return;
        }
        Rect rect = this.f1178c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        c(b(rect));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i5) {
        return o(view, view2, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        i(view, 0);
    }

    public final boolean p(View view, int i5, int i6) {
        Rect rect = this.f1178c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i5 >= getScrollY() && rect.top - i5 <= getScrollY() + i6;
    }

    public final void q(int i5, int i6, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i5);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f1197y.d(scrollY2, i5 - scrollY2, i6, iArr);
    }

    public final void r(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1191r) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.f1181g = (int) motionEvent.getY(i5);
            this.f1191r = motionEvent.getPointerId(i5);
            VelocityTracker velocityTracker = this.f1186l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f1182h = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public final void scrollTo(int i5, int i6) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i5 < 0) {
                i5 = 0;
            } else if (width + i5 > width2) {
                i5 = width2 - width;
            }
            if (height >= height2 || i6 < 0) {
                i6 = 0;
            } else if (height + i6 > height2) {
                i6 = height2 - height;
            }
            if (i5 == getScrollX() && i6 == getScrollY()) {
                return;
            }
            super.scrollTo(i5, i6);
        }
    }

    public void setFillViewport(boolean z5) {
        if (z5 != this.f1187m) {
            this.f1187m = z5;
            requestLayout();
        }
    }

    public void setOnScrollChangeListener(b bVar) {
        this.A = bVar;
    }

    public void setSmoothScrollingEnabled(boolean z5) {
        this.f1188n = z5;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i5) {
        return v(i5, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final boolean v(int i5, int i6) {
        return this.f1197y.g(i5, i6);
    }

    public final void w(int i5) {
        this.f1197y.h(i5);
    }

    public final void c(int i5) {
        if (i5 != 0) {
            if (this.f1188n) {
                u(0, i5, false);
            } else {
                scrollBy(0, i5);
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        EdgeEffect edgeEffect;
        if (this.f1179d.isFinished()) {
            return;
        }
        this.f1179d.computeScrollOffset();
        int currY = this.f1179d.getCurrY();
        int i5 = currY - this.f1194v;
        this.f1194v = currY;
        int[] iArr = this.t;
        boolean z5 = false;
        iArr[1] = 0;
        this.f1197y.c(0, i5, iArr, null, 1);
        int i6 = i5 - iArr[1];
        int scrollRange = getScrollRange();
        if (i6 != 0) {
            int scrollY = getScrollY();
            s(i6, getScrollX(), scrollY, scrollRange);
            int scrollY2 = getScrollY() - scrollY;
            int i7 = i6 - scrollY2;
            iArr[1] = 0;
            this.f1197y.e(0, scrollY2, 0, i7, this.f1192s, 1, iArr);
            i6 = i7 - iArr[1];
        }
        if (i6 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                z5 = true;
            }
            if (z5) {
                e();
                if (i6 < 0) {
                    if (this.f1180e.isFinished()) {
                        edgeEffect = this.f1180e;
                        edgeEffect.onAbsorb((int) this.f1179d.getCurrVelocity());
                    }
                } else if (this.f.isFinished()) {
                    edgeEffect = this.f;
                    edgeEffect.onAbsorb((int) this.f1179d.getCurrVelocity());
                }
            }
            this.f1179d.abortAnimation();
            w(1);
        }
        if (this.f1179d.isFinished()) {
            w(1);
        } else {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i5, int i6, int i7, int i8, int[] iArr) {
        return this.f1197y.e(i5, i6, i7, i8, iArr, 0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(KeyEvent keyEvent) {
        boolean z5;
        Rect rect = this.f1178c;
        rect.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            z5 = (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
        }
        if (!z5) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? a(33) : k(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? a(130) : k(130);
        }
        if (keyCode != 62) {
            return false;
        }
        int i5 = keyEvent.isShiftPressed() ? 33 : 130;
        boolean z6 = i5 == 130;
        int height = getHeight();
        if (z6) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt2 = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt2.getBottom() + ((FrameLayout.LayoutParams) childAt2.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i6 = rect.top;
        int i7 = height + i6;
        rect.bottom = i7;
        t(i5, i6, i7);
        return false;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        j jVar = this.f1196x;
        return jVar.f3203b | jVar.f3202a;
    }

    @Override // g0.h
    public final void i(View view, int i5) {
        j jVar = this.f1196x;
        if (i5 == 1) {
            jVar.f3203b = 0;
        } else {
            jVar.f3202a = 0;
        }
        w(i5);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        if (this.f1186l == null) {
            this.f1186l = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1193u = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f1193u);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f1186l;
                velocityTracker.computeCurrentVelocity(1000, this.f1190q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f1191r);
                if (Math.abs(yVelocity) >= this.f1189p) {
                    int i5 = -yVelocity;
                    float f = i5;
                    if (!dispatchNestedPreFling(0.0f, f)) {
                        dispatchNestedFling(0.0f, f, true);
                        g(i5);
                    }
                } else if (this.f1179d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    postInvalidateOnAnimation();
                }
                this.f1191r = -1;
                d();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f1191r);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f1191r + " in onTouchEvent");
                } else {
                    int y5 = (int) motionEvent.getY(iFindPointerIndex);
                    int i6 = this.f1181g - y5;
                    if (!this.f1185k && Math.abs(i6) > this.o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f1185k = true;
                        int i7 = this.o;
                        i6 = i6 > 0 ? i6 - i7 : i6 + i7;
                    }
                    if (this.f1185k) {
                        boolean zC = this.f1197y.c(0, i6, this.t, this.f1192s, 0);
                        int[] iArr = this.t;
                        int[] iArr2 = this.f1192s;
                        if (zC) {
                            i6 -= iArr[1];
                            this.f1193u += iArr2[1];
                        }
                        this.f1181g = y5 - iArr2[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z5 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (s(i6, 0, getScrollY(), scrollRange)) {
                            if (!(this.f1197y.f(0) != null)) {
                                this.f1186l.clear();
                            }
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        iArr[1] = 0;
                        this.f1197y.e(0, scrollY2, 0, i6 - scrollY2, this.f1192s, 0, iArr);
                        int i8 = this.f1181g;
                        int i9 = iArr2[1];
                        this.f1181g = i8 - i9;
                        this.f1193u += i9;
                        if (z5) {
                            int i10 = i6 - iArr[1];
                            e();
                            int i11 = scrollY + i10;
                            if (i11 < 0) {
                                this.f1180e.onPull(i10 / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!this.f.isFinished()) {
                                    edgeEffect = this.f;
                                    edgeEffect.onRelease();
                                }
                                edgeEffect2 = this.f1180e;
                                if (edgeEffect2 != null && (!edgeEffect2.isFinished() || !this.f.isFinished())) {
                                    WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                                    postInvalidateOnAnimation();
                                }
                            } else {
                                if (i11 > scrollRange) {
                                    this.f.onPull(i10 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                    if (!this.f1180e.isFinished()) {
                                        edgeEffect = this.f1180e;
                                        edgeEffect.onRelease();
                                    }
                                }
                                edgeEffect2 = this.f1180e;
                                if (edgeEffect2 != null) {
                                    WeakHashMap<View, v> weakHashMap22 = p.f3208a;
                                    postInvalidateOnAnimation();
                                }
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f1185k && getChildCount() > 0 && this.f1179d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, v> weakHashMap3 = p.f3208a;
                    postInvalidateOnAnimation();
                }
                this.f1191r = -1;
                d();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1181g = (int) motionEvent.getY(actionIndex);
                this.f1191r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                r(motionEvent);
                this.f1181g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f1191r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            boolean z6 = !this.f1179d.isFinished();
            this.f1185k = z6;
            if (z6 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f1179d.isFinished()) {
                this.f1179d.abortAnimation();
                w(1);
            }
            this.f1181g = (int) motionEvent.getY();
            this.f1191r = motionEvent.getPointerId(0);
            v(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f1186l;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f1182h) {
            this.f1184j = view2;
        } else {
            Rect rect = this.f1178c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        VelocityTracker velocityTracker;
        if (z5 && (velocityTracker = this.f1186l) != null) {
            velocityTracker.recycle();
            this.f1186l = null;
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        g gVar = this.f1197y;
        if (gVar.f3200d) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            gVar.f3199c.stopNestedScroll();
        }
        gVar.f3200d = z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(int i5, int i6, int i7) {
        boolean z5;
        int height = getHeight();
        int scrollY = getScrollY();
        int i8 = height + scrollY;
        boolean z6 = i5 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z7 = false;
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = focusables.get(i9);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i6 < bottom && top < i7) {
                boolean z8 = i6 < top && bottom < i7;
                if (view == null) {
                    view = view2;
                    z7 = z8;
                } else {
                    boolean z9 = (z6 && top < view.getTop()) || (!z6 && bottom > view.getBottom());
                    if (z7) {
                        if (z8 && z9) {
                            view = view2;
                        }
                    } else if (z8) {
                        view = view2;
                        z7 = true;
                    } else if (z9) {
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i6 < scrollY || i7 > i8) {
            c(z6 ? i6 - scrollY : i7 - i8);
            z5 = true;
        } else {
            z5 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i5);
        }
        return z5;
    }

    public final void u(int i5, int i6, boolean z5) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1177a > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f1179d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i6 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z5) {
                v(2, 1);
            } else {
                w(1);
            }
            this.f1194v = getScrollY();
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            postInvalidateOnAnimation();
        } else {
            if (!this.f1179d.isFinished()) {
                this.f1179d.abortAnimation();
                w(1);
            }
            scrollBy(i5, i6);
        }
        this.f1177a = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean a(int i5) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i5);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus != null && p(viewFindNextFocus, maxScrollAmount, getHeight())) {
            Rect rect = this.f1178c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            c(b(rect));
            viewFindNextFocus.requestFocus(i5);
        } else {
            if (i5 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i5 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i5 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            c(maxScrollAmount);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!p(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(OSSConstants.DEFAULT_STREAM_BUFFER_SIZE);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        if (this.f1180e != null) {
            int scrollY = getScrollY();
            int paddingLeft2 = 0;
            if (!this.f1180e.isFinished()) {
                int iSave = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int iMin = Math.min(0, scrollY);
                if (getClipToPadding()) {
                    width -= getPaddingRight() + getPaddingLeft();
                    paddingLeft = getPaddingLeft() + 0;
                } else {
                    paddingLeft = 0;
                }
                if (getClipToPadding()) {
                    height -= getPaddingBottom() + getPaddingTop();
                    iMin += getPaddingTop();
                }
                canvas.translate(paddingLeft, iMin);
                this.f1180e.setSize(width, height);
                if (this.f1180e.draw(canvas)) {
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    postInvalidateOnAnimation();
                }
                canvas.restoreToCount(iSave);
            }
            if (!this.f.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = getHeight();
                int iMax = Math.max(getScrollRange(), scrollY) + height2;
                if (getClipToPadding()) {
                    width2 -= getPaddingRight() + getPaddingLeft();
                    paddingLeft2 = 0 + getPaddingLeft();
                }
                if (getClipToPadding()) {
                    height2 -= getPaddingBottom() + getPaddingTop();
                    iMax -= getPaddingBottom();
                }
                canvas.translate(paddingLeft2 - width2, iMax);
                canvas.rotate(180.0f, width2, 0.0f);
                this.f.setSize(width2, height2);
                if (this.f.draw(canvas)) {
                    WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                    postInvalidateOnAnimation();
                }
                canvas.restoreToCount(iSave2);
            }
        }
    }

    public final void g(int i5) {
        if (getChildCount() > 0) {
            this.f1179d.fling(getScrollX(), getScrollY(), 0, i5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            v(2, 1);
            this.f1194v = getScrollY();
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        int action = motionEvent.getAction();
        if (action == 2 && this.f1185k) {
            return true;
        }
        int i5 = action & 255;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 6) {
                            r(motionEvent);
                        }
                    }
                } else {
                    int i6 = this.f1191r;
                    if (i6 != -1) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(i6);
                        if (iFindPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i6 + " in onInterceptTouchEvent");
                        } else {
                            int y5 = (int) motionEvent.getY(iFindPointerIndex);
                            if (Math.abs(y5 - this.f1181g) > this.o && (2 & getNestedScrollAxes()) == 0) {
                                this.f1185k = true;
                                this.f1181g = y5;
                                if (this.f1186l == null) {
                                    this.f1186l = VelocityTracker.obtain();
                                }
                                this.f1186l.addMovement(motionEvent);
                                this.f1193u = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                }
            } else {
                this.f1185k = false;
                this.f1191r = -1;
                VelocityTracker velocityTracker = this.f1186l;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f1186l = null;
                }
                if (this.f1179d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    postInvalidateOnAnimation();
                }
                w(0);
            }
        } else {
            int y6 = (int) motionEvent.getY();
            int x5 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 >= childAt.getTop() - scrollY && y6 < childAt.getBottom() - scrollY && x5 >= childAt.getLeft() && x5 < childAt.getRight()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    this.f1185k = false;
                    VelocityTracker velocityTracker2 = this.f1186l;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f1186l = null;
                    }
                } else {
                    this.f1181g = y6;
                    this.f1191r = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f1186l;
                    if (velocityTracker3 == null) {
                        this.f1186l = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f1186l.addMovement(motionEvent);
                    this.f1179d.computeScrollOffset();
                    this.f1185k = !this.f1179d.isFinished();
                    v(2, 0);
                }
            }
        }
        return this.f1185k;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int measuredHeight;
        super.onLayout(z5, i5, i6, i7, i8);
        int i9 = 0;
        this.f1182h = false;
        View view = this.f1184j;
        if (view != null && l(view, this)) {
            View view2 = this.f1184j;
            Rect rect = this.f1178c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        this.f1184j = null;
        if (!this.f1183i) {
            if (this.f1195w != null) {
                scrollTo(getScrollX(), this.f1195w.f1199a);
                this.f1195w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i9 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i9 != scrollY) {
                scrollTo(getScrollX(), i9);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f1183i = true;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i5, int i6, int i7, int i8) {
        super.onScrollChanged(i5, i6, i7, i8);
        b bVar = this.A;
        if (bVar != null) {
            androidx.appcompat.app.c cVar = (androidx.appcompat.app.c) bVar;
            AlertController.b(this, cVar.f188a, cVar.f189b);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        boolean z6;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iB = b(rect);
        if (iB != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            if (z5) {
                scrollBy(0, iB);
            } else {
                u(0, iB, false);
            }
        }
        return z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(int i5, int i6, int i7, int i8) {
        boolean z5;
        boolean z6;
        boolean z7;
        getOverScrollMode();
        computeHorizontalScrollRange();
        computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        computeVerticalScrollExtent();
        int i9 = i6 + 0;
        int i10 = i7 + i5;
        int i11 = i8 + 0;
        if (i9 > 0 || i9 < 0) {
            z5 = true;
            i9 = 0;
        } else {
            z5 = false;
        }
        if (i10 > i11) {
            i10 = i11;
        } else if (i10 < 0) {
            i10 = 0;
        } else {
            z6 = false;
            if (z6) {
                if (this.f1197y.f(1) != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (!z7) {
                    this.f1179d.springBack(i9, i10, 0, 0, 0, getScrollRange());
                }
            }
            onOverScrolled(i9, i10, z5, z6);
            if (z5 && !z6) {
                return false;
            }
        }
        z6 = true;
        if (z6) {
        }
        onOverScrolled(i9, i10, z5, z6);
        return z5 ? true : true;
    }
}
