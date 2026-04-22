package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kvenjoy.kdraw.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f496a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s0 f497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f499e;
    public Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f503j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f504k;

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f;
        if (drawable != null && drawable.isStateful()) {
            this.f.setState(getDrawableState());
        }
        Drawable drawable2 = this.f500g;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f500g.setState(getDrawableState());
        }
        Drawable drawable3 = this.f501h;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f501h.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f497c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f500g;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f501h;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f498d = findViewById(R.id.action_bar);
        this.f499e = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f496a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z5, i5, i6, i7, i8);
        s0 s0Var = this.f497c;
        boolean z6 = true;
        boolean z7 = false;
        boolean z8 = (s0Var == null || s0Var.getVisibility() == 8) ? false : true;
        if (s0Var != null && s0Var.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s0Var.getLayoutParams();
            int measuredHeight2 = measuredHeight - s0Var.getMeasuredHeight();
            int i9 = layoutParams.bottomMargin;
            s0Var.layout(i5, measuredHeight2 - i9, i7, measuredHeight - i9);
        }
        if (this.f502i) {
            Drawable drawable3 = this.f501h;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = false;
            }
        } else {
            if (this.f != null) {
                if (this.f498d.getVisibility() == 0) {
                    drawable2 = this.f;
                    left = this.f498d.getLeft();
                    top = this.f498d.getTop();
                    right = this.f498d.getRight();
                    view = this.f498d;
                } else {
                    View view2 = this.f499e;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f.setBounds(0, 0, 0, 0);
                        z7 = true;
                    } else {
                        drawable2 = this.f;
                        left = this.f499e.getLeft();
                        top = this.f499e.getTop();
                        right = this.f499e.getRight();
                        view = this.f499e;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z7 = true;
            }
            this.f503j = z8;
            if (!z8 || (drawable = this.f500g) == null) {
                z6 = z7;
            } else {
                drawable.setBounds(s0Var.getLeft(), s0Var.getTop(), s0Var.getRight(), s0Var.getBottom());
            }
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f);
        }
        this.f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f498d;
            if (view != null) {
                this.f.setBounds(view.getLeft(), this.f498d.getTop(), this.f498d.getRight(), this.f498d.getBottom());
            }
        }
        boolean z5 = true;
        if (!this.f502i ? this.f != null || this.f500g != null : this.f501h != null) {
            z5 = false;
        }
        setWillNotDraw(z5);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f501h;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f501h);
        }
        this.f501h = drawable;
        boolean z5 = this.f502i;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z5 && (drawable2 = this.f501h) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z5 ? !(this.f != null || this.f500g != null) : this.f501h == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f500g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f500g);
        }
        this.f500g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f503j && (drawable2 = this.f500g) != null) {
                drawable2.setBounds(this.f497c.getLeft(), this.f497c.getTop(), this.f497c.getRight(), this.f497c.getBottom());
            }
        }
        setWillNotDraw(!this.f502i ? !(this.f == null && this.f500g == null) : this.f501h != null);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(s0 s0Var) {
        s0 s0Var2 = this.f497c;
        if (s0Var2 != null) {
            removeView(s0Var2);
        }
        this.f497c = s0Var;
        if (s0Var != null) {
            addView(s0Var);
            ViewGroup.LayoutParams layoutParams = s0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            s0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z5) {
        this.f496a = z5;
        setDescendantFocusability(z5 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z5 = i5 == 0;
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
        Drawable drawable2 = this.f500g;
        if (drawable2 != null) {
            drawable2.setVisible(z5, false);
        }
        Drawable drawable3 = this.f501h;
        if (drawable3 != null) {
            drawable3.setVisible(z5, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i5) {
        if (i5 != 0) {
            return super.startActionModeForChild(view, callback, i5);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f;
        boolean z5 = this.f502i;
        return (drawable == drawable2 && !z5) || (drawable == this.f500g && this.f503j) || ((drawable == this.f501h && z5) || super.verifyDrawable(drawable));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i5, int i6) {
        View view;
        int i7;
        if (this.f498d == null && View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE && (i7 = this.f504k) >= 0) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i7, View.MeasureSpec.getSize(i6)), Integer.MIN_VALUE);
        }
        super.onMeasure(i5, i6);
        if (this.f498d == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        s0 s0Var = this.f497c;
        if (s0Var == null || s0Var.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        View view2 = this.f498d;
        boolean z5 = true;
        int iA = 0;
        if (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) {
            View view3 = this.f499e;
            if (view3 != null && view3.getVisibility() != 8 && view3.getMeasuredHeight() != 0) {
                z5 = false;
            }
            if (!z5) {
                view = this.f499e;
            }
            setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f497c) + iA, mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i6) : Integer.MAX_VALUE));
        }
        view = this.f498d;
        iA = a(view);
        setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f497c) + iA, mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i6) : Integer.MAX_VALUE));
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        setBackground(bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f1925a);
        boolean z5 = false;
        this.f = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f500g = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f504k = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == 2131296861) {
            this.f502i = true;
            this.f501h = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f502i ? !(this.f != null || this.f500g != null) : this.f501h == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
    }
}
