package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SwitchCompat extends CompoundButton {
    public static final a N = new a();
    public static final int[] O = {R.attr.state_checked};
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public final TextPaint G;
    public ColorStateList H;
    public StaticLayout I;
    public StaticLayout J;
    public g.a K;
    public ObjectAnimator L;
    public final Rect M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f626a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f629e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f636m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f637n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f641s;
    public final int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f642u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f643v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final VelocityTracker f644w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f645x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f647z;

    public class a extends Property<SwitchCompat, Float> {
        public a() {
            super(Float.class, "thumbPos");
        }

        @Override // android.util.Property
        public final Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f646y);
        }

        @Override // android.util.Property
        public final void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean getTargetCheckedState() {
        return this.f646y > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((g1.a(this) ? 1.0f - this.f646y : this.f646y) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f630g;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.M;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f626a;
        Rect rectC = drawable2 != null ? g0.c(drawable2) : g0.f788c;
        return ((((this.f647z - this.B) - rect.left) - rect.right) - rectC.left) - rectC.right;
    }

    public final StaticLayout c(CharSequence charSequence) {
        g.a aVar = this.K;
        if (aVar != null) {
            charSequence = aVar.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        return new StaticLayout(charSequence2, this.G, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f626a;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f630g;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!g1.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f647z;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f637n : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (g1.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f647z;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f637n : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f640r;
    }

    public boolean getSplitTrack() {
        return this.o;
    }

    public int getSwitchMinWidth() {
        return this.f636m;
    }

    public int getSwitchPadding() {
        return this.f637n;
    }

    public CharSequence getTextOff() {
        return this.f639q;
    }

    public CharSequence getTextOn() {
        return this.f638p;
    }

    public Drawable getThumbDrawable() {
        return this.f626a;
    }

    public int getThumbTextPadding() {
        return this.f635l;
    }

    public ColorStateList getThumbTintList() {
        return this.f627c;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f628d;
    }

    public Drawable getTrackDrawable() {
        return this.f630g;
    }

    public ColorStateList getTrackTintList() {
        return this.f631h;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f632i;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f626a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f630g;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.L;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.L.end();
        this.L = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i5 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, O);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f630g;
        Rect rect = this.M;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i5 = this.D;
        int i6 = this.F;
        int i7 = i5 + rect.top;
        int i8 = i6 - rect.bottom;
        Drawable drawable2 = this.f626a;
        if (drawable != null) {
            if (!this.o || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectC = g0.c(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectC.left;
                rect.right -= rectC.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.I : this.J;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.H;
            TextPaint textPaint = this.G;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i7 + i8) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f638p : this.f639q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z5, i5, i6, i7, i8);
        int iMax2 = 0;
        if (this.f626a != null) {
            Drawable drawable = this.f630g;
            Rect rect = this.M;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectC = g0.c(this.f626a);
            iMax = Math.max(0, rectC.left - rect.left);
            iMax2 = Math.max(0, rectC.right - rect.right);
        } else {
            iMax = 0;
        }
        if (g1.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f647z + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f647z) + iMax + iMax2;
        }
        int gravity = getGravity() & com.kvenjoy.kdraw.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i9 = this.A;
            int i10 = height2 - (i9 / 2);
            height = i9 + i10;
            paddingTop = i10;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.A + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.A;
        }
        this.C = paddingLeft;
        this.D = paddingTop;
        this.F = height;
        this.E = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i5, int i6) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        if (this.f640r) {
            if (this.I == null) {
                this.I = c(this.f638p);
            }
            if (this.J == null) {
                this.J = c(this.f639q);
            }
        }
        Drawable drawable = this.f626a;
        int intrinsicHeight2 = 0;
        Rect rect = this.M;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f626a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f626a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f640r) {
            iMax = (this.f635l * 2) + Math.max(this.I.getWidth(), this.J.getWidth());
        } else {
            iMax = 0;
        }
        this.B = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f630g;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f630g.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f626a;
        if (drawable3 != null) {
            Rect rectC = g0.c(drawable3);
            iMax2 = Math.max(iMax2, rectC.left);
            iMax3 = Math.max(iMax3, rectC.right);
        }
        int iMax4 = Math.max(this.f636m, (this.B * 2) + iMax2 + iMax3);
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f647z = iMax4;
        this.A = iMax5;
        super.onMeasure(i5, i6);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f638p : this.f639q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.f.f(callback, this));
    }

    public void setShowText(boolean z5) {
        if (this.f640r != z5) {
            this.f640r = z5;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z5) {
        this.o = z5;
        invalidate();
    }

    public void setSwitchMinWidth(int i5) {
        this.f636m = i5;
        requestLayout();
    }

    public void setSwitchPadding(int i5) {
        this.f637n = i5;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.G;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f626a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f626a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.f646y = f;
        invalidate();
    }

    public void setThumbResource(int i5) {
        setThumbDrawable(d.a.c(getContext(), i5));
    }

    public void setThumbTextPadding(int i5) {
        this.f635l = i5;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f627c = colorStateList;
        this.f629e = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f628d = mode;
        this.f = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f630g;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f630g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i5) {
        setTrackDrawable(d.a.c(getContext(), i5));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f631h = colorStateList;
        this.f633j = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f632i = mode;
        this.f634k = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f626a || drawable == this.f630g;
    }

    public final void a() {
        Drawable drawable = this.f626a;
        if (drawable != null) {
            if (this.f629e || this.f) {
                Drawable drawableMutate = a0.b.g(drawable).mutate();
                this.f626a = drawableMutate;
                if (this.f629e) {
                    drawableMutate.setTintList(this.f627c);
                }
                if (this.f) {
                    this.f626a.setTintMode(this.f628d);
                }
                if (this.f626a.isStateful()) {
                    this.f626a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f630g;
        if (drawable != null) {
            if (this.f633j || this.f634k) {
                Drawable drawableMutate = a0.b.g(drawable).mutate();
                this.f630g = drawableMutate;
                if (this.f633j) {
                    drawableMutate.setTintList(this.f631h);
                }
                if (this.f634k) {
                    this.f630g.setTintMode(this.f632i);
                }
                if (this.f630g.isStateful()) {
                    this.f630g.setState(getDrawableState());
                }
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i5;
        int i6;
        int i7 = this.C;
        int i8 = this.D;
        int i9 = this.E;
        int i10 = this.F;
        int thumbOffset = getThumbOffset() + i7;
        Drawable drawable = this.f626a;
        Rect rectC = drawable != null ? g0.c(drawable) : g0.f788c;
        Drawable drawable2 = this.f630g;
        Rect rect = this.M;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i11 = rect.left;
            thumbOffset += i11;
            if (rectC != null) {
                int i12 = rectC.left;
                if (i12 > i11) {
                    i7 += i12 - i11;
                }
                int i13 = rectC.top;
                int i14 = rect.top;
                i5 = i13 > i14 ? (i13 - i14) + i8 : i8;
                int i15 = rectC.right;
                int i16 = rect.right;
                if (i15 > i16) {
                    i9 -= i15 - i16;
                }
                int i17 = rectC.bottom;
                int i18 = rect.bottom;
                if (i17 > i18) {
                    i6 = i10 - (i17 - i18);
                }
                this.f630g.setBounds(i7, i5, i9, i6);
            } else {
                i5 = i8;
            }
            i6 = i10;
            this.f630g.setBounds(i7, i5, i9, i6);
        }
        Drawable drawable3 = this.f626a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i19 = thumbOffset - rect.left;
            int i20 = thumbOffset + this.B + rect.right;
            this.f626a.setBounds(i19, i8, i20, i10);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i19, i8, i20, i10);
            }
        }
        super.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean targetCheckedState;
        VelocityTracker velocityTracker = this.f644w;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i5 = this.t;
        boolean z5 = false;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (this.f641s == 2) {
                    this.f641s = 0;
                    boolean z6 = motionEvent.getAction() == 1 && isEnabled();
                    boolean zIsChecked = isChecked();
                    if (z6) {
                        velocityTracker.computeCurrentVelocity(1000);
                        float xVelocity = velocityTracker.getXVelocity();
                        targetCheckedState = Math.abs(xVelocity) > ((float) this.f645x) ? !g1.a(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f : getTargetCheckedState();
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f641s = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i6 = this.f641s;
                if (i6 == 1) {
                    float x5 = motionEvent.getX();
                    float y5 = motionEvent.getY();
                    if (Math.abs(x5 - this.f642u) > i5 || Math.abs(y5 - this.f643v) > i5) {
                        this.f641s = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f642u = x5;
                        this.f643v = y5;
                        return true;
                    }
                } else if (i6 == 2) {
                    float x6 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f = x6 - this.f642u;
                    float f5 = thumbScrollRange != 0 ? f / thumbScrollRange : f > 0.0f ? 1.0f : -1.0f;
                    if (g1.a(this)) {
                        f5 = -f5;
                    }
                    float f6 = this.f646y;
                    float f7 = f5 + f6;
                    float f8 = f7 >= 0.0f ? f7 > 1.0f ? 1.0f : f7 : 0.0f;
                    if (f8 != f6) {
                        this.f642u = x6;
                        setThumbPosition(f8);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
            }
        } else {
            float x7 = motionEvent.getX();
            float y6 = motionEvent.getY();
            if (isEnabled()) {
                if (this.f626a != null) {
                    int thumbOffset = getThumbOffset();
                    Drawable drawable = this.f626a;
                    Rect rect = this.M;
                    drawable.getPadding(rect);
                    int i7 = this.D - i5;
                    int i8 = (this.C + thumbOffset) - i5;
                    int i9 = this.B + i8 + rect.left + rect.right + i5;
                    int i10 = this.F + i5;
                    if (x7 > i8 && x7 < i9 && y6 > i7 && y6 < i10) {
                        z5 = true;
                    }
                }
                if (z5) {
                    this.f641s = 1;
                    this.f642u = x7;
                    this.f643v = y6;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setTextOff(CharSequence charSequence) {
        this.f639q = charSequence;
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f639q;
        if (string == null) {
            string = getResources().getString(com.kvenjoy.kdraw.R.string.abc_capital_off);
        }
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        new g0.q().d(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        this.f638p = charSequence;
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f638p;
        if (string == null) {
            string = getResources().getString(com.kvenjoy.kdraw.R.string.abc_capital_on);
        }
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        new g0.q().d(this, string);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i5) {
        Typeface typeface;
        Typeface typefaceCreate;
        int style;
        int resourceId;
        super(context, attributeSet, com.kvenjoy.kdraw.R.attr.switchStyle);
        this.f627c = null;
        this.f628d = null;
        this.f629e = false;
        this.f = false;
        this.f631h = null;
        this.f632i = null;
        this.f633j = false;
        this.f634k = false;
        this.f644w = VelocityTracker.obtain();
        this.M = new Rect();
        u0.a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.G = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = c.a.f1952v;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, com.kvenjoy.kdraw.R.attr.switchStyle, 0);
        z0 z0Var = new z0(context, typedArrayObtainStyledAttributes);
        g0.p.m(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, com.kvenjoy.kdraw.R.attr.switchStyle);
        Drawable drawableE = z0Var.e(2);
        this.f626a = drawableE;
        if (drawableE != null) {
            drawableE.setCallback(this);
        }
        Drawable drawableE2 = z0Var.e(11);
        this.f630g = drawableE2;
        if (drawableE2 != null) {
            drawableE2.setCallback(this);
        }
        this.f638p = z0Var.k(0);
        this.f639q = z0Var.k(1);
        this.f640r = z0Var.a(3, true);
        this.f635l = z0Var.d(8, 0);
        this.f636m = z0Var.d(5, 0);
        this.f637n = z0Var.d(6, 0);
        this.o = z0Var.a(4, false);
        ColorStateList colorStateListB = z0Var.b(9);
        if (colorStateListB != null) {
            this.f627c = colorStateListB;
            this.f629e = true;
        }
        PorterDuff.Mode modeD = g0.d(z0Var.h(10, -1), null);
        if (this.f628d != modeD) {
            this.f628d = modeD;
            this.f = true;
        }
        if (this.f629e || this.f) {
            a();
        }
        ColorStateList colorStateListB2 = z0Var.b(12);
        if (colorStateListB2 != null) {
            this.f631h = colorStateListB2;
            this.f633j = true;
        }
        PorterDuff.Mode modeD2 = g0.d(z0Var.h(13, -1), null);
        if (this.f632i != modeD2) {
            this.f632i = modeD2;
            this.f634k = true;
        }
        if (this.f633j || this.f634k) {
            b();
        }
        int i6 = z0Var.i(7, 0);
        if (i6 != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i6, c.a.f1953w);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes2.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(3, 0)) == 0 || (colorStateList = d.a.b(context, resourceId)) == null) ? typedArrayObtainStyledAttributes2.getColorStateList(3) : colorStateList;
            this.H = colorStateList == null ? getTextColors() : colorStateList;
            int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i7 = typedArrayObtainStyledAttributes2.getInt(1, -1);
            int i8 = typedArrayObtainStyledAttributes2.getInt(2, -1);
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        typeface = null;
                    } else {
                        typeface = Typeface.MONOSPACE;
                    }
                } else {
                    typeface = Typeface.SERIF;
                }
            } else {
                typeface = Typeface.SANS_SERIF;
            }
            if (i8 > 0) {
                if (typeface == null) {
                    typefaceCreate = Typeface.defaultFromStyle(i8);
                } else {
                    typefaceCreate = Typeface.create(typeface, i8);
                }
                setSwitchTypeface(typefaceCreate);
                if (typefaceCreate != null) {
                    style = typefaceCreate.getStyle();
                } else {
                    style = 0;
                }
                int i9 = (~style) & i8;
                textPaint.setFakeBoldText((i9 & 1) != 0);
                textPaint.setTextSkewX((i9 & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            this.K = typedArrayObtainStyledAttributes2.getBoolean(14, false) ? new g.a(getContext()) : null;
            typedArrayObtainStyledAttributes2.recycle();
        }
        new y(this).d(attributeSet, com.kvenjoy.kdraw.R.attr.switchStyle);
        z0Var.n();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.t = viewConfiguration.getScaledTouchSlop();
        this.f645x = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f5) {
        super.drawableHotspotChanged(f, f5);
        Drawable drawable = this.f626a;
        if (drawable != null) {
            drawable.setHotspot(f, f5);
        }
        Drawable drawable2 = this.f630g;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f5);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        super.setChecked(z5);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.f638p;
                if (string == null) {
                    string = getResources().getString(com.kvenjoy.kdraw.R.string.abc_capital_on);
                }
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                new g0.q().d(this, string);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.f639q;
            if (string2 == null) {
                string2 = getResources().getString(com.kvenjoy.kdraw.R.string.abc_capital_off);
            }
            WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
            new g0.q().d(this, string2);
        }
        float f = 0.0f;
        if (getWindowToken() != null) {
            WeakHashMap<View, g0.v> weakHashMap3 = g0.p.f3208a;
            if (isLaidOut()) {
                if (zIsChecked) {
                    f = 1.0f;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, N, f);
                this.L = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                this.L.setAutoCancel(true);
                this.L.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.L;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (zIsChecked) {
            f = 1.0f;
        }
        setThumbPosition(f);
    }
}
