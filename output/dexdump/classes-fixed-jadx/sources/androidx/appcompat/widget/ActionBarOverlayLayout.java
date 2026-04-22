package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.appcompat.app.l;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.y;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements e0, g0.h, g0.i {
    public static final int[] C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public final c A;
    public final g0.j B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f516a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ContentFrameLayout f518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ActionBarContainer f519e;
    public f0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f525l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f526m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f527n;
    public final Rect o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f528p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f529q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g0.y f530r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g0.y f531s;
    public g0.y t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g0.y f532u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f533v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public OverScroller f534w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ViewPropertyAnimator f535x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a f536y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final b f537z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f535x = null;
            actionBarOverlayLayout.f525l = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f535x = null;
            actionBarOverlayLayout.f525l = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.f535x = actionBarOverlayLayout.f519e.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f536y);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.f535x = actionBarOverlayLayout.f519e.animate().translationY(-actionBarOverlayLayout.f519e.getHeight()).setListener(actionBarOverlayLayout.f536y);
        }
    }

    public interface d {
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e() {
            super(-1, -1);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f517c = 0;
        this.o = new Rect();
        this.f528p = new Rect();
        this.f529q = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        g0.y yVar = g0.y.f3229b;
        this.f530r = yVar;
        this.f531s = yVar;
        this.t = yVar;
        this.f532u = yVar;
        this.f536y = new a();
        this.f537z = new b();
        this.A = new c();
        r(context);
        this.B = new g0.j();
    }

    public static boolean p(FrameLayout frameLayout, Rect rect, boolean z5) {
        boolean z6;
        e eVar = (e) frameLayout.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int i6 = rect.left;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i6;
            z6 = true;
        } else {
            z6 = false;
        }
        int i7 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int i8 = rect.top;
        if (i7 != i8) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i8;
            z6 = true;
        }
        int i9 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int i10 = rect.right;
        if (i9 != i10) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i10;
            z6 = true;
        }
        if (z5) {
            int i11 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i12 = rect.bottom;
            if (i11 != i12) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i12;
                return true;
            }
        }
        return z6;
    }

    @Override // androidx.appcompat.widget.e0
    public final boolean a() {
        s();
        return this.f.a();
    }

    @Override // androidx.appcompat.widget.e0
    public final void b() {
        s();
        this.f.b();
    }

    @Override // androidx.appcompat.widget.e0
    public final boolean c() {
        s();
        return this.f.c();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.e0
    public final void d(androidx.appcompat.view.menu.f fVar, l.c cVar) {
        s();
        this.f.d(fVar, cVar);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f520g == null || this.f521h) {
            return;
        }
        if (this.f519e.getVisibility() == 0) {
            translationY = (int) (this.f519e.getTranslationY() + this.f519e.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f520g.setBounds(0, translationY, getWidth(), this.f520g.getIntrinsicHeight() + translationY);
        this.f520g.draw(canvas);
    }

    @Override // androidx.appcompat.widget.e0
    public final boolean e() {
        s();
        return this.f.e();
    }

    @Override // androidx.appcompat.widget.e0
    public final boolean f() {
        s();
        return this.f.f();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.e0
    public final boolean g() {
        s();
        return this.f.g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f519e;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public CharSequence getTitle() {
        s();
        return this.f.getTitle();
    }

    @Override // g0.h
    public final void h(View view, View view2, int i5, int i6) {
        if (i6 == 0) {
            onNestedScrollAccepted(view, view2, i5);
        }
    }

    @Override // g0.h
    public final void i(View view, int i5) {
        if (i5 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // g0.h
    public final void j(View view, int i5, int i6, int[] iArr, int i7) {
        if (i7 == 0) {
            onNestedPreScroll(view, i5, i6, iArr);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public final void k(int i5) {
        s();
        if (i5 == 2) {
            this.f.t();
        } else if (i5 == 5) {
            this.f.u();
        } else {
            if (i5 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public final void l() {
        s();
        this.f.h();
    }

    @Override // g0.i
    public final void m(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        n(view, i5, i6, i7, i8, i9);
    }

    @Override // g0.h
    public final void n(View view, int i5, int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            onNestedScroll(view, i5, i6, i7, i8);
        }
    }

    @Override // g0.h
    public final boolean o(View view, View view2, int i5, int i6) {
        return i6 == 0 && onStartNestedScroll(view, view2, i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i11 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i10, i11, measuredWidth + i10, measuredHeight + i11);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f5) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        int i9 = this.f526m + i6;
        this.f526m = i9;
        setActionBarHideOffset(i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i5) {
        if ((i5 & 2) == 0 || this.f519e.getVisibility() != 0) {
            return false;
        }
        return this.f524k;
    }

    public final void q() {
        removeCallbacks(this.f537z);
        removeCallbacks(this.A);
        ViewPropertyAnimator viewPropertyAnimator = this.f535x;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(C);
        this.f516a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f520g = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f521h = context.getApplicationInfo().targetSdkVersion < 19;
        this.f534w = new OverScroller(context);
    }

    public void setActionBarHideOffset(int i5) {
        q();
        this.f519e.setTranslationY(-Math.max(0, Math.min(i5, this.f519e.getHeight())));
    }

    public void setHasNonEmbeddedTabs(boolean z5) {
        this.f523j = z5;
    }

    public void setHideOnContentScrollEnabled(boolean z5) {
        if (z5 != this.f524k) {
            this.f524k = z5;
            if (z5) {
                return;
            }
            q();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i5) {
        s();
        this.f.setIcon(i5);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.f.setIcon(drawable);
    }

    public void setLogo(int i5) {
        s();
        this.f.q(i5);
    }

    public void setOverlayMode(boolean z5) {
        this.f522i = z5;
        this.f521h = z5 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z5) {
    }

    public void setUiOptions(int i5) {
    }

    @Override // androidx.appcompat.widget.e0
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.f.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.e0
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.f.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        g0.j jVar = this.B;
        return jVar.f3203b | jVar.f3202a;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f5, boolean z5) {
        if (!this.f524k || !z5) {
            return false;
        }
        this.f534w.fling(0, 0, 0, (int) f5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f534w.getFinalY() > this.f519e.getHeight()) {
            q();
            this.A.run();
        } else {
            q();
            this.f537z.run();
        }
        this.f525l = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i5) {
        androidx.appcompat.app.z zVar;
        h.g gVar;
        this.B.f3202a = i5;
        this.f526m = getActionBarHideOffset();
        q();
        d dVar = this.f533v;
        if (dVar == null || (gVar = (zVar = (androidx.appcompat.app.z) dVar).t) == null) {
            return;
        }
        gVar.a();
        zVar.t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f524k || this.f525l) {
            return;
        }
        if (this.f526m <= this.f519e.getHeight()) {
            q();
            postDelayed(this.f537z, 600L);
        } else {
            q();
            postDelayed(this.A, 600L);
        }
    }

    public final void s() {
        f0 wrapper;
        if (this.f518d == null) {
            this.f518d = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f519e = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof f0) {
                wrapper = (f0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f = wrapper;
        }
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f533v = dVar;
        if (getWindowToken() != null) {
            ((androidx.appcompat.app.z) this.f533v).o = this.f517c;
            int i5 = this.f527n;
            if (i5 != 0) {
                onWindowSystemUiVisibilityChanged(i5);
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                requestApplyInsets();
            }
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        s();
        g0.y yVarG = g0.y.g(windowInsets, this);
        boolean zP = p(this.f519e, new Rect(yVarG.b(), yVarG.d(), yVarG.c(), yVarG.a()), false);
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        Rect rect = this.o;
        p.c.b(this, yVarG, rect);
        int i5 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        y.k kVar = yVarG.f3230a;
        g0.y yVarI = kVar.i(i5, i6, i7, i8);
        this.f530r = yVarI;
        boolean z5 = true;
        if (!this.f531s.equals(yVarI)) {
            this.f531s = this.f530r;
            zP = true;
        }
        Rect rect2 = this.f528p;
        if (!rect2.equals(rect)) {
            rect2.set(rect);
        } else {
            z5 = zP;
        }
        if (z5) {
            requestLayout();
        }
        return kVar.a().f3230a.c().f3230a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        boolean z5;
        int measuredHeight;
        y.e bVar;
        g0.y yVarB;
        s();
        measureChildWithMargins(this.f519e, i5, 0, i6, 0);
        e eVar = (e) this.f519e.getLayoutParams();
        int iMax = Math.max(0, this.f519e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f519e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f519e.getMeasuredState());
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        if ((getWindowSystemUiVisibility() & 256) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            measuredHeight = this.f516a;
            if (this.f523j && this.f519e.getTabContainer() != null) {
                measuredHeight += this.f516a;
            }
        } else {
            measuredHeight = this.f519e.getVisibility() != 8 ? this.f519e.getMeasuredHeight() : 0;
        }
        Rect rect = this.o;
        Rect rect2 = this.f529q;
        rect2.set(rect);
        g0.y yVar = this.f530r;
        this.t = yVar;
        if (!this.f522i && !z5) {
            rect2.top += measuredHeight;
            rect2.bottom += 0;
            yVarB = yVar.f3230a.i(0, measuredHeight, 0, 0);
        } else {
            z.b bVarA = z.b.a(yVar.b(), this.t.d() + measuredHeight, this.t.c(), this.t.a() + 0);
            g0.y yVar2 = this.t;
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 30) {
                bVar = new y.d(yVar2);
            } else if (i7 >= 29) {
                bVar = new y.c(yVar2);
            } else {
                bVar = new y.b(yVar2);
            }
            bVar.d(bVarA);
            yVarB = bVar.b();
        }
        this.t = yVarB;
        p(this.f518d, rect2, true);
        if (!this.f532u.equals(this.t)) {
            g0.y yVar3 = this.t;
            this.f532u = yVar3;
            ContentFrameLayout contentFrameLayout = this.f518d;
            WindowInsets windowInsetsF = yVar3.f();
            if (windowInsetsF != null) {
                WindowInsets windowInsetsDispatchApplyWindowInsets = contentFrameLayout.dispatchApplyWindowInsets(windowInsetsF);
                if (!windowInsetsDispatchApplyWindowInsets.equals(windowInsetsF)) {
                    g0.y.g(windowInsetsDispatchApplyWindowInsets, contentFrameLayout);
                }
            }
        }
        measureChildWithMargins(this.f518d, i5, 0, i6, 0);
        e eVar2 = (e) this.f518d.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f518d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f518d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f518d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i5, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    @Deprecated
    public final void onWindowSystemUiVisibilityChanged(int i5) {
        boolean z5;
        boolean z6;
        super.onWindowSystemUiVisibilityChanged(i5);
        s();
        int i6 = this.f527n ^ i5;
        this.f527n = i5;
        if ((i5 & 4) == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((i5 & 256) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        d dVar = this.f533v;
        if (dVar != null) {
            ((androidx.appcompat.app.z) dVar).f320p = !z6;
            if (!z5 && z6) {
                androidx.appcompat.app.z zVar = (androidx.appcompat.app.z) dVar;
                if (!zVar.f321q) {
                    zVar.f321q = true;
                    zVar.s(true);
                }
            } else {
                androidx.appcompat.app.z zVar2 = (androidx.appcompat.app.z) dVar;
                if (zVar2.f321q) {
                    zVar2.f321q = false;
                    zVar2.s(true);
                }
            }
        }
        if ((i6 & 256) != 0 && this.f533v != null) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i5) {
        super.onWindowVisibilityChanged(i5);
        this.f517c = i5;
        d dVar = this.f533v;
        if (dVar != null) {
            ((androidx.appcompat.app.z) dVar).o = i5;
        }
    }
}
