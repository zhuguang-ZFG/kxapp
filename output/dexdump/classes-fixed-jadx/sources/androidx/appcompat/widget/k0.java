package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.kvenjoy.kdraw.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class k0 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f834a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f837e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f843l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f844m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f845n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f846p;

    public static class a extends LinearLayout.LayoutParams {
        public a(int i5, int i6) {
            super(i5, i6);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public k0(Context context) {
        this(context, null);
    }

    public k0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final void d(Canvas canvas, int i5) {
        this.f843l.setBounds(getPaddingLeft() + this.f846p, i5, (getWidth() - getPaddingRight()) - this.f846p, this.f845n + i5);
        this.f843l.draw(canvas);
    }

    public final void e(Canvas canvas, int i5) {
        this.f843l.setBounds(i5, getPaddingTop() + this.f846p, this.f844m + i5, (getHeight() - getPaddingBottom()) - this.f846p);
        this.f843l.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i5 = this.f837e;
        if (i5 == 0) {
            return new a(-2, -2);
        }
        if (i5 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i5;
        if (this.f835c < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i6 = this.f835c;
        if (childCount <= i6) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i6);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f835c == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f836d;
        if (this.f837e == 1 && (i5 = this.f & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 48) {
            if (i5 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f838g) / 2;
            } else if (i5 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f838g;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f835c;
    }

    public Drawable getDividerDrawable() {
        return this.f843l;
    }

    public int getDividerPadding() {
        return this.f846p;
    }

    public int getDividerWidth() {
        return this.f844m;
    }

    public int getGravity() {
        return this.f;
    }

    public int getOrientation() {
        return this.f837e;
    }

    public int getShowDividers() {
        return this.o;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f839h;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public final boolean i(int i5) {
        if (i5 == 0) {
            return (this.o & 1) != 0;
        }
        if (i5 == getChildCount()) {
            return (this.o & 4) != 0;
        }
        if ((this.o & 2) == 0) {
            return false;
        }
        for (int i6 = i5 - 1; i6 >= 0; i6--) {
            if (getChildAt(i6).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    public void setBaselineAligned(boolean z5) {
        this.f834a = z5;
    }

    public void setBaselineAlignedChildIndex(int i5) {
        if (i5 >= 0 && i5 < getChildCount()) {
            this.f835c = i5;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f843l) {
            return;
        }
        this.f843l = drawable;
        if (drawable != null) {
            this.f844m = drawable.getIntrinsicWidth();
            this.f845n = drawable.getIntrinsicHeight();
        } else {
            this.f844m = 0;
            this.f845n = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i5) {
        this.f846p = i5;
    }

    public void setGravity(int i5) {
        if (this.f != i5) {
            if ((8388615 & i5) == 0) {
                i5 |= 8388611;
            }
            if ((i5 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i5 |= 48;
            }
            this.f = i5;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i5) {
        int i6 = i5 & 8388615;
        int i7 = this.f;
        if ((8388615 & i7) != i6) {
            this.f = i6 | ((-8388616) & i7);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z5) {
        this.f840i = z5;
    }

    public void setOrientation(int i5) {
        if (this.f837e != i5) {
            this.f837e = i5;
            requestLayout();
        }
    }

    public void setShowDividers(int i5) {
        if (i5 != this.o) {
            requestLayout();
        }
        this.o = i5;
    }

    public void setVerticalGravity(int i5) {
        int i6 = i5 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i7 = this.f;
        if ((i7 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != i6) {
            this.f = i6 | (i7 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f839h = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        if (this.f843l == null) {
            return;
        }
        int i5 = 0;
        if (this.f837e == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i5 < virtualChildCount) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8 && i(i5)) {
                    d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin) - this.f845n);
                }
                i5++;
            }
            if (i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                d(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f845n : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((a) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = g1.a(this);
        while (i5 < virtualChildCount2) {
            View childAt3 = getChildAt(i5);
            if (childAt3 != null && childAt3.getVisibility() != 8 && i(i5)) {
                a aVar = (a) childAt3.getLayoutParams();
                e(canvas, zA ? childAt3.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f844m);
            }
            i5++;
        }
        if (i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                a aVar2 = (a) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft();
                    paddingRight = ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    right = (left - paddingRight) - this.f844m;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.f844m;
            }
            e(canvas, right);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int measuredHeight;
        int i16;
        int i17;
        int i18 = 8;
        int i19 = 5;
        if (this.f837e == 1) {
            int paddingLeft = getPaddingLeft();
            int i20 = i7 - i5;
            int paddingRight = i20 - getPaddingRight();
            int paddingRight2 = (i20 - paddingLeft) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i21 = this.f;
            int i22 = i21 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            int i23 = 8388615 & i21;
            int paddingTop = i22 != 16 ? i22 != 80 ? getPaddingTop() : ((getPaddingTop() + i8) - i6) - this.f838g : getPaddingTop() + (((i8 - i6) - this.f838g) / 2);
            int i24 = 0;
            while (i24 < virtualChildCount) {
                View childAt = getChildAt(i24);
                if (childAt == null) {
                    paddingTop += 0;
                } else if (childAt.getVisibility() != i18) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    a aVar = (a) childAt.getLayoutParams();
                    int i25 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i25 < 0) {
                        i25 = i23;
                    }
                    WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i25, getLayoutDirection()) & 7;
                    if (absoluteGravity == 1) {
                        i16 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                    } else if (absoluteGravity != i19) {
                        i17 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        if (i(i24)) {
                            paddingTop += this.f845n;
                        }
                        int i26 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        int i27 = i26 + 0;
                        childAt.layout(i17, i27, measuredWidth + i17, measuredHeight2 + i27);
                        i24 += 0;
                        paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0 + i26;
                    } else {
                        i16 = paddingRight - measuredWidth;
                    }
                    i17 = i16 - ((LinearLayout.LayoutParams) aVar).rightMargin;
                    if (i(i24)) {
                    }
                    int i262 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    int i272 = i262 + 0;
                    childAt.layout(i17, i272, measuredWidth + i17, measuredHeight2 + i272);
                    i24 += 0;
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0 + i262;
                }
                i24++;
                i18 = 8;
                i19 = 5;
            }
            return;
        }
        boolean zA = g1.a(this);
        int paddingTop2 = getPaddingTop();
        int i28 = i8 - i6;
        int paddingBottom = i28 - getPaddingBottom();
        int paddingBottom2 = (i28 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i29 = this.f;
        int i30 = 8388615 & i29;
        int i31 = i29 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        boolean z6 = this.f834a;
        int[] iArr = this.f841j;
        int[] iArr2 = this.f842k;
        WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i30, getLayoutDirection());
        int paddingLeft2 = absoluteGravity2 != 1 ? absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i7) - i5) - this.f838g : getPaddingLeft() + (((i7 - i5) - this.f838g) / 2);
        if (zA) {
            i9 = virtualChildCount2 - 1;
            i10 = -1;
        } else {
            i9 = 0;
            i10 = 1;
        }
        int i32 = paddingLeft2;
        int i33 = 0;
        while (i33 < virtualChildCount2) {
            int i34 = (i10 * i33) + i9;
            View childAt2 = getChildAt(i34);
            if (childAt2 == null) {
                i32 += 0;
            } else {
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    a aVar2 = (a) childAt2.getLayoutParams();
                    i11 = i9;
                    if (z6) {
                        i12 = virtualChildCount2;
                        int baseline = ((LinearLayout.LayoutParams) aVar2).height != -1 ? childAt2.getBaseline() : -1;
                        i13 = ((LinearLayout.LayoutParams) aVar2).gravity;
                        if (i13 < 0) {
                            i13 = i31;
                        }
                        i14 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                        i15 = i31;
                        if (i14 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) aVar2).topMargin) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                        } else if (i14 == 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) aVar2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i14 != 80) {
                            measuredHeight = paddingTop2;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (i(i34)) {
                            i32 += this.f844m;
                        }
                        int i35 = i32 + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                        int i36 = i35 + 0;
                        childAt2.layout(i36, measuredHeight, measuredWidth2 + i36, measuredHeight3 + measuredHeight);
                        i32 = measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + i35;
                        i33 += 0;
                    } else {
                        i12 = virtualChildCount2;
                    }
                    i13 = ((LinearLayout.LayoutParams) aVar2).gravity;
                    if (i13 < 0) {
                    }
                    i14 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    i15 = i31;
                    if (i14 != 16) {
                    }
                    if (i(i34)) {
                    }
                    int i352 = i32 + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    int i362 = i352 + 0;
                    childAt2.layout(i362, measuredHeight, measuredWidth2 + i362, measuredHeight3 + measuredHeight);
                    i32 = measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + i352;
                    i33 += 0;
                }
                i33++;
                i9 = i11;
                virtualChildCount2 = i12;
                i31 = i15;
            }
            i11 = i9;
            i12 = virtualChildCount2;
            i15 = i31;
            i33++;
            i9 = i11;
            virtualChildCount2 = i12;
            i31 = i15;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:439:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i5, int i6) {
        char c6;
        int i7;
        int iMax;
        int i8;
        float f;
        int i9;
        int iCombineMeasuredStates;
        int i10;
        int i11;
        int i12;
        char c7;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        float f5;
        int i18;
        int baseline;
        int i19;
        int i20;
        int i21;
        float f6;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z5;
        boolean z6;
        a aVar;
        boolean z7;
        int i27;
        boolean z8;
        int iCombineMeasuredStates2;
        int i28;
        int baseline2;
        int i29;
        int i30;
        int i31;
        int i32;
        boolean z9;
        int measuredHeight;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        a aVar2;
        boolean z10;
        int i38;
        boolean z11;
        int iCombineMeasuredStates3;
        int i39 = -2;
        int i40 = Integer.MIN_VALUE;
        int i41 = 8;
        float f7 = 0.0f;
        int i42 = 1073741824;
        int i43 = 0;
        if (this.f837e == 1) {
            this.f838g = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i5);
            int mode2 = View.MeasureSpec.getMode(i6);
            int i44 = this.f835c;
            boolean z12 = this.f840i;
            int i45 = 0;
            int iMax2 = 0;
            int i46 = 0;
            int iMax3 = 0;
            int iMax4 = 0;
            int i47 = 0;
            float f8 = 0.0f;
            boolean z13 = false;
            boolean z14 = true;
            boolean z15 = false;
            while (i45 < virtualChildCount) {
                View childAt = getChildAt(i45);
                if (childAt == null) {
                    this.f838g += i43;
                } else if (childAt.getVisibility() == i41) {
                    i45 += 0;
                } else {
                    if (i(i45)) {
                        this.f838g += this.f845n;
                    }
                    a aVar3 = (a) childAt.getLayoutParams();
                    float f9 = ((LinearLayout.LayoutParams) aVar3).weight;
                    f8 += f9;
                    if (mode2 == i42 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f9 > f7) {
                        int i48 = this.f838g;
                        this.f838g = Math.max(i48, ((LinearLayout.LayoutParams) aVar3).topMargin + i48 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        i34 = i44;
                        i35 = mode2;
                        i36 = mode;
                        i37 = virtualChildCount;
                        aVar2 = aVar3;
                        z10 = true;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f9 <= f7) {
                            i33 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = i39;
                            i33 = 0;
                        }
                        int i49 = f8 == f7 ? this.f838g : 0;
                        i34 = i44;
                        i35 = mode2;
                        i36 = mode;
                        i37 = virtualChildCount;
                        aVar2 = aVar3;
                        measureChildWithMargins(childAt, i5, 0, i6, i49);
                        if (i33 != i40) {
                            ((LinearLayout.LayoutParams) aVar2).height = i33;
                        }
                        int measuredHeight2 = childAt.getMeasuredHeight();
                        int i50 = this.f838g;
                        this.f838g = Math.max(i50, i50 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + 0);
                        int i51 = iMax3;
                        if (z12) {
                            iMax3 = Math.max(measuredHeight2, i51);
                        }
                        z10 = z13;
                    }
                    if (i34 >= 0 && i34 == i45 + 1) {
                        this.f836d = this.f838g;
                    }
                    if (i45 < i34 && ((LinearLayout.LayoutParams) aVar2).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    i38 = i36;
                    if (i38 == 1073741824 || ((LinearLayout.LayoutParams) aVar2).width != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z15 = true;
                    }
                    int i52 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                    int measuredWidth = childAt.getMeasuredWidth() + i52;
                    int iMax5 = Math.max(i47, measuredWidth);
                    iCombineMeasuredStates3 = View.combineMeasuredStates(i46, childAt.getMeasuredState());
                    boolean z16 = z14 && ((LinearLayout.LayoutParams) aVar2).width == -1;
                    if (((LinearLayout.LayoutParams) aVar2).weight > 0.0f) {
                        if (!z11) {
                            i52 = measuredWidth;
                        }
                        iMax4 = Math.max(iMax4, i52);
                    } else {
                        int i53 = iMax4;
                        if (!z11) {
                            i52 = measuredWidth;
                        }
                        iMax2 = Math.max(iMax2, i52);
                        iMax4 = i53;
                    }
                    i45 += 0;
                    i47 = iMax5;
                    z13 = z10;
                    z14 = z16;
                    i45++;
                    mode = i38;
                    i44 = i34;
                    i46 = iCombineMeasuredStates3;
                    mode2 = i35;
                    virtualChildCount = i37;
                    i43 = 0;
                    i39 = -2;
                    i40 = Integer.MIN_VALUE;
                    i41 = 8;
                    f7 = 0.0f;
                    i42 = 1073741824;
                }
                i34 = i44;
                i35 = mode2;
                i38 = mode;
                i37 = virtualChildCount;
                iCombineMeasuredStates3 = i46;
                i45++;
                mode = i38;
                i44 = i34;
                i46 = iCombineMeasuredStates3;
                mode2 = i35;
                virtualChildCount = i37;
                i43 = 0;
                i39 = -2;
                i40 = Integer.MIN_VALUE;
                i41 = 8;
                f7 = 0.0f;
                i42 = 1073741824;
            }
            int i54 = mode2;
            int i55 = mode;
            int i56 = virtualChildCount;
            int iMax6 = iMax2;
            int iCombineMeasuredStates4 = i46;
            int i57 = iMax3;
            int i58 = iMax4;
            int i59 = i47;
            if (this.f838g > 0 && i(i56)) {
                this.f838g += this.f845n;
            }
            int i60 = i54;
            if (z12 && (i60 == Integer.MIN_VALUE || i60 == 0)) {
                int i61 = 0;
                this.f838g = 0;
                int i62 = 0;
                while (i62 < i56) {
                    View childAt2 = getChildAt(i62);
                    if (childAt2 == null) {
                        this.f838g += i61;
                    } else if (childAt2.getVisibility() == 8) {
                        i62 += 0;
                    } else {
                        a aVar4 = (a) childAt2.getLayoutParams();
                        int i63 = this.f838g;
                        this.f838g = Math.max(i63, i63 + i57 + ((LinearLayout.LayoutParams) aVar4).topMargin + ((LinearLayout.LayoutParams) aVar4).bottomMargin + 0);
                    }
                    i62++;
                    i61 = 0;
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f838g;
            this.f838g = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i6, 0);
            int i64 = (16777215 & iResolveSizeAndState) - this.f838g;
            if (z13 || (i64 != 0 && f8 > 0.0f)) {
                float f10 = this.f839h;
                if (f10 > 0.0f) {
                    f8 = f10;
                }
                this.f838g = 0;
                int i65 = 0;
                while (i65 < i56) {
                    View childAt3 = getChildAt(i65);
                    if (childAt3.getVisibility() == 8) {
                        i30 = i60;
                    } else {
                        a aVar5 = (a) childAt3.getLayoutParams();
                        float f11 = ((LinearLayout.LayoutParams) aVar5).weight;
                        if (f11 > 0.0f) {
                            int i66 = (int) ((i64 * f11) / f8);
                            f8 -= f11;
                            int i67 = i64 - i66;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) aVar5).leftMargin + ((LinearLayout.LayoutParams) aVar5).rightMargin, ((LinearLayout.LayoutParams) aVar5).width);
                            if (((LinearLayout.LayoutParams) aVar5).height == 0 && i60 == 1073741824) {
                                if (i66 > 0) {
                                    measuredHeight = i66;
                                }
                                childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
                                iCombineMeasuredStates4 = View.combineMeasuredStates(iCombineMeasuredStates4, childAt3.getMeasuredState() & (-256));
                                i64 = i67;
                            } else {
                                measuredHeight = childAt3.getMeasuredHeight() + i66;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
                                iCombineMeasuredStates4 = View.combineMeasuredStates(iCombineMeasuredStates4, childAt3.getMeasuredState() & (-256));
                                i64 = i67;
                            }
                        }
                        int i68 = ((LinearLayout.LayoutParams) aVar5).leftMargin + ((LinearLayout.LayoutParams) aVar5).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i68;
                        int iMax7 = Math.max(i59, measuredWidth2);
                        i30 = i60;
                        if (i55 != 1073741824) {
                            i31 = iMax7;
                            i32 = -1;
                            z9 = ((LinearLayout.LayoutParams) aVar5).width == -1;
                            if (!z9) {
                                i68 = measuredWidth2;
                            }
                            int iMax8 = Math.max(iMax6, i68);
                            boolean z17 = !z14 && ((LinearLayout.LayoutParams) aVar5).width == i32;
                            int i69 = this.f838g;
                            this.f838g = Math.max(i69, childAt3.getMeasuredHeight() + i69 + ((LinearLayout.LayoutParams) aVar5).topMargin + ((LinearLayout.LayoutParams) aVar5).bottomMargin + 0);
                            z14 = z17;
                            i59 = i31;
                            iMax6 = iMax8;
                        } else {
                            i31 = iMax7;
                            i32 = -1;
                        }
                        if (!z9) {
                        }
                        int iMax82 = Math.max(iMax6, i68);
                        if (z14) {
                            int i692 = this.f838g;
                            this.f838g = Math.max(i692, childAt3.getMeasuredHeight() + i692 + ((LinearLayout.LayoutParams) aVar5).topMargin + ((LinearLayout.LayoutParams) aVar5).bottomMargin + 0);
                            z14 = z17;
                            i59 = i31;
                            iMax6 = iMax82;
                        }
                    }
                    i65++;
                    i60 = i30;
                }
                this.f838g = getPaddingBottom() + getPaddingTop() + this.f838g;
            } else {
                iMax6 = Math.max(iMax6, i58);
                if (z12 && i60 != 1073741824) {
                    for (int i70 = 0; i70 < i56; i70++) {
                        View childAt4 = getChildAt(i70);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i57, 1073741824));
                        }
                    }
                }
            }
            int i71 = i59;
            if (z14 || i55 == 1073741824) {
                iMax6 = i71;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax6, getSuggestedMinimumWidth()), i5, iCombineMeasuredStates4), iResolveSizeAndState);
            if (z15) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i72 = 0; i72 < i56; i72++) {
                    View childAt5 = getChildAt(i72);
                    if (childAt5.getVisibility() != 8) {
                        a aVar6 = (a) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) aVar6).width == -1) {
                            int i73 = ((LinearLayout.LayoutParams) aVar6).height;
                            ((LinearLayout.LayoutParams) aVar6).height = childAt5.getMeasuredHeight();
                            measureChildWithMargins(childAt5, iMakeMeasureSpec, 0, i6, 0);
                            ((LinearLayout.LayoutParams) aVar6).height = i73;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.f838g = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i5);
        int mode4 = View.MeasureSpec.getMode(i6);
        if (this.f841j == null || this.f842k == null) {
            this.f841j = new int[4];
            this.f842k = new int[4];
        }
        int[] iArr = this.f841j;
        int[] iArr2 = this.f842k;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z18 = this.f834a;
        boolean z19 = this.f840i;
        boolean z20 = mode3 == 1073741824;
        int i74 = 0;
        float f12 = 0.0f;
        int iMax9 = 0;
        int i75 = 0;
        int iMax10 = 0;
        int iMax11 = 0;
        boolean z21 = true;
        boolean z22 = false;
        boolean z23 = false;
        int i76 = 0;
        while (i75 < virtualChildCount2) {
            View childAt6 = getChildAt(i75);
            if (childAt6 == null) {
                this.f838g += 0;
                i20 = i74;
                i21 = iMax9;
            } else {
                i20 = i74;
                i21 = iMax9;
                if (childAt6.getVisibility() == 8) {
                    i75 += 0;
                } else {
                    if (i(i75)) {
                        this.f838g += this.f844m;
                    }
                    a aVar7 = (a) childAt6.getLayoutParams();
                    float f13 = ((LinearLayout.LayoutParams) aVar7).weight;
                    float f14 = f12 + f13;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) aVar7).width == 0 && f13 > 0.0f) {
                        if (z20) {
                            i29 = i75;
                            this.f838g = ((LinearLayout.LayoutParams) aVar7).leftMargin + ((LinearLayout.LayoutParams) aVar7).rightMargin + this.f838g;
                        } else {
                            i29 = i75;
                            int i77 = this.f838g;
                            this.f838g = Math.max(i77, ((LinearLayout.LayoutParams) aVar7).leftMargin + i77 + ((LinearLayout.LayoutParams) aVar7).rightMargin);
                        }
                        if (z18) {
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                            aVar = aVar7;
                            i23 = i20;
                            i24 = i21;
                            i26 = i29;
                            z5 = z19;
                            z6 = z18;
                        } else {
                            aVar = aVar7;
                            i23 = i20;
                            i24 = i21;
                            i26 = i29;
                            i27 = 1073741824;
                            z5 = z19;
                            z6 = z18;
                            z7 = true;
                            if (mode4 == i27 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                                z8 = true;
                                z23 = true;
                            } else {
                                z8 = false;
                            }
                            int i78 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            int measuredHeight3 = childAt6.getMeasuredHeight() + i78;
                            iCombineMeasuredStates2 = View.combineMeasuredStates(i23, childAt6.getMeasuredState());
                            if (z6 || (baseline2 = childAt6.getBaseline()) == -1) {
                                i28 = iCombineMeasuredStates2;
                            } else {
                                int i79 = ((LinearLayout.LayoutParams) aVar).gravity;
                                if (i79 < 0) {
                                    i79 = this.f;
                                }
                                int i80 = (((i79 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & (-2)) >> 1;
                                i28 = iCombineMeasuredStates2;
                                iArr[i80] = Math.max(iArr[i80], baseline2);
                                iArr2[i80] = Math.max(iArr2[i80], measuredHeight3 - baseline2);
                            }
                            int iMax12 = Math.max(i76, measuredHeight3);
                            boolean z24 = !z21 && ((LinearLayout.LayoutParams) aVar).height == -1;
                            if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                                if (z8) {
                                    measuredHeight3 = i78;
                                }
                                iMax9 = Math.max(i24, measuredHeight3);
                            } else {
                                int i81 = i24;
                                if (z8) {
                                    measuredHeight3 = i78;
                                }
                                iMax11 = Math.max(iMax11, measuredHeight3);
                                iMax9 = i81;
                            }
                            i76 = iMax12;
                            z21 = z24;
                            z22 = z7;
                            i74 = i28;
                            i75 = i26 + 0;
                            f12 = f14;
                            i75++;
                            z19 = z5;
                            z18 = z6;
                        }
                    } else {
                        int i82 = i75;
                        if (((LinearLayout.LayoutParams) aVar7).width == 0) {
                            f6 = 0.0f;
                            if (f13 > 0.0f) {
                                ((LinearLayout.LayoutParams) aVar7).width = -2;
                                i22 = 0;
                            }
                            i23 = i20;
                            i24 = i21;
                            i25 = i22;
                            i26 = i82;
                            z5 = z19;
                            z6 = z18;
                            measureChildWithMargins(childAt6, i5, f14 != f6 ? this.f838g : 0, i6, 0);
                            if (i25 == Integer.MIN_VALUE) {
                                aVar = aVar7;
                                ((LinearLayout.LayoutParams) aVar).width = i25;
                            } else {
                                aVar = aVar7;
                            }
                            int measuredWidth3 = childAt6.getMeasuredWidth();
                            if (z20) {
                                int i83 = this.f838g;
                                this.f838g = Math.max(i83, i83 + measuredWidth3 + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + 0);
                            } else {
                                this.f838g = ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) aVar).rightMargin + 0 + this.f838g;
                            }
                            if (z5) {
                                iMax10 = Math.max(measuredWidth3, iMax10);
                            }
                        } else {
                            f6 = 0.0f;
                        }
                        i22 = Integer.MIN_VALUE;
                        i23 = i20;
                        i24 = i21;
                        i25 = i22;
                        i26 = i82;
                        z5 = z19;
                        z6 = z18;
                        measureChildWithMargins(childAt6, i5, f14 != f6 ? this.f838g : 0, i6, 0);
                        if (i25 == Integer.MIN_VALUE) {
                        }
                        int measuredWidth32 = childAt6.getMeasuredWidth();
                        if (z20) {
                        }
                        if (z5) {
                        }
                    }
                    z7 = z22;
                    i27 = 1073741824;
                    if (mode4 == i27) {
                        z8 = false;
                        int i782 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        int measuredHeight32 = childAt6.getMeasuredHeight() + i782;
                        iCombineMeasuredStates2 = View.combineMeasuredStates(i23, childAt6.getMeasuredState());
                        if (z6) {
                            i28 = iCombineMeasuredStates2;
                            int iMax122 = Math.max(i76, measuredHeight32);
                            if (z21) {
                                if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                                }
                                i76 = iMax122;
                                z21 = z24;
                                z22 = z7;
                                i74 = i28;
                                i75 = i26 + 0;
                                f12 = f14;
                            }
                        }
                    }
                    i75++;
                    z19 = z5;
                    z18 = z6;
                }
            }
            z6 = z18;
            i74 = i20;
            iMax9 = i21;
            z5 = z19;
            i75++;
            z19 = z5;
            z18 = z6;
        }
        int i84 = iMax9;
        boolean z25 = z19;
        boolean z26 = z18;
        int i85 = i76;
        if (this.f838g > 0 && i(virtualChildCount2)) {
            this.f838g += this.f844m;
        }
        int i86 = iArr[1];
        int i87 = i74;
        if (i86 == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c6 = 3;
            if (iArr[3] == -1) {
                iMax = i85;
                i7 = mode4;
            }
            if (z25 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                int i88 = 0;
                this.f838g = 0;
                i19 = 0;
                while (i19 < virtualChildCount2) {
                    View childAt7 = getChildAt(i19);
                    if (childAt7 == null) {
                        this.f838g += i88;
                    } else if (childAt7.getVisibility() == 8) {
                        i19 += 0;
                    } else {
                        a aVar8 = (a) childAt7.getLayoutParams();
                        if (z20) {
                            this.f838g = ((LinearLayout.LayoutParams) aVar8).leftMargin + iMax10 + ((LinearLayout.LayoutParams) aVar8).rightMargin + 0 + this.f838g;
                        } else {
                            int i89 = this.f838g;
                            this.f838g = Math.max(i89, i89 + iMax10 + ((LinearLayout.LayoutParams) aVar8).leftMargin + ((LinearLayout.LayoutParams) aVar8).rightMargin + 0);
                        }
                    }
                    i19++;
                    i88 = 0;
                }
            }
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.f838g;
            this.f838g = paddingRight;
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i5, 0);
            i8 = (16777215 & iResolveSizeAndState2) - this.f838g;
            if (!z22 || (i8 != 0 && f12 > 0.0f)) {
                f = this.f839h;
                if (f > 0.0f) {
                    f12 = f;
                }
                iArr[3] = -1;
                iArr[2] = -1;
                iArr[1] = -1;
                iArr[0] = -1;
                iArr2[3] = -1;
                iArr2[2] = -1;
                iArr2[1] = -1;
                iArr2[0] = -1;
                this.f838g = 0;
                int i90 = i8;
                int iMax13 = -1;
                i9 = 0;
                float f15 = f12;
                iCombineMeasuredStates = i87;
                while (i9 < virtualChildCount2) {
                    View childAt8 = getChildAt(i9);
                    if (childAt8 == null || childAt8.getVisibility() == 8) {
                        i14 = i90;
                        i15 = i7;
                    } else {
                        a aVar9 = (a) childAt8.getLayoutParams();
                        float f16 = ((LinearLayout.LayoutParams) aVar9).weight;
                        if (f16 > 0.0f) {
                            int measuredWidth4 = (int) ((i90 * f16) / f15);
                            float f17 = f15 - f16;
                            int i91 = i90 - measuredWidth4;
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) aVar9).topMargin + ((LinearLayout.LayoutParams) aVar9).bottomMargin, ((LinearLayout.LayoutParams) aVar9).height);
                            if (((LinearLayout.LayoutParams) aVar9).width != 0 || mode3 != 1073741824 ? (measuredWidth4 = measuredWidth4 + childAt8.getMeasuredWidth()) < 0 : measuredWidth4 <= 0) {
                                measuredWidth4 = 0;
                            }
                            childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, 1073741824), childMeasureSpec2);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt8.getMeasuredState() & (-16777216));
                            f15 = f17;
                            i16 = i91;
                        } else {
                            i16 = i90;
                        }
                        if (z20) {
                            i17 = iCombineMeasuredStates;
                            this.f838g = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar9).leftMargin + ((LinearLayout.LayoutParams) aVar9).rightMargin + 0 + this.f838g;
                            f5 = f15;
                        } else {
                            i17 = iCombineMeasuredStates;
                            int i92 = this.f838g;
                            f5 = f15;
                            this.f838g = Math.max(i92, childAt8.getMeasuredWidth() + i92 + ((LinearLayout.LayoutParams) aVar9).leftMargin + ((LinearLayout.LayoutParams) aVar9).rightMargin + 0);
                        }
                        i15 = i7;
                        boolean z27 = i15 != 1073741824 && ((LinearLayout.LayoutParams) aVar9).height == -1;
                        int i93 = i16;
                        int i94 = ((LinearLayout.LayoutParams) aVar9).topMargin + ((LinearLayout.LayoutParams) aVar9).bottomMargin;
                        int measuredHeight4 = childAt8.getMeasuredHeight() + i94;
                        iMax13 = Math.max(iMax13, measuredHeight4);
                        if (!z27) {
                            i94 = measuredHeight4;
                        }
                        int iMax14 = Math.max(iMax11, i94);
                        if (z21) {
                            i18 = -1;
                            boolean z28 = ((LinearLayout.LayoutParams) aVar9).height == -1;
                            if (!z26 && (baseline = childAt8.getBaseline()) != i18) {
                                int i95 = ((LinearLayout.LayoutParams) aVar9).gravity;
                                if (i95 < 0) {
                                    i95 = this.f;
                                }
                                int i96 = (((i95 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) >> 4) & (-2)) >> 1;
                                iArr[i96] = Math.max(iArr[i96], baseline);
                                iArr2[i96] = Math.max(iArr2[i96], measuredHeight4 - baseline);
                            }
                            iMax11 = iMax14;
                            z21 = z28;
                            i14 = i93;
                            iCombineMeasuredStates = i17;
                            f15 = f5;
                        } else {
                            i18 = -1;
                        }
                        if (!z26) {
                            iMax11 = iMax14;
                            z21 = z28;
                            i14 = i93;
                            iCombineMeasuredStates = i17;
                            f15 = f5;
                        }
                    }
                    i9++;
                    i90 = i14;
                    i7 = i15;
                }
                i10 = i6;
                i11 = i7;
                this.f838g = getPaddingRight() + getPaddingLeft() + this.f838g;
                i12 = iArr[1];
                if (i12 != -1 && iArr[0] == -1 && iArr[2] == -1) {
                    c7 = 3;
                    if (iArr[3] == -1) {
                        iMax = iMax13;
                    }
                } else {
                    c7 = 3;
                }
                i13 = 0;
                iMax = Math.max(iMax13, Math.max(iArr2[c7], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c7], Math.max(iArr[0], Math.max(i12, iArr[2]))));
                if (z21 || i11 == 1073741824) {
                    iMax11 = iMax;
                }
                setMeasuredDimension(iResolveSizeAndState2 | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax11, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates << 16));
                if (z23) {
                    int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                    while (i13 < virtualChildCount2) {
                        View childAt9 = getChildAt(i13);
                        if (childAt9.getVisibility() != 8) {
                            a aVar10 = (a) childAt9.getLayoutParams();
                            if (((LinearLayout.LayoutParams) aVar10).height == -1) {
                                int i97 = ((LinearLayout.LayoutParams) aVar10).width;
                                ((LinearLayout.LayoutParams) aVar10).width = childAt9.getMeasuredWidth();
                                measureChildWithMargins(childAt9, i5, 0, iMakeMeasureSpec3, 0);
                                ((LinearLayout.LayoutParams) aVar10).width = i97;
                            }
                        }
                        i13++;
                    }
                    return;
                }
                return;
            }
            int iMax15 = Math.max(iMax11, i84);
            if (z25 && mode3 != 1073741824) {
                for (int i98 = 0; i98 < virtualChildCount2; i98++) {
                    View childAt10 = getChildAt(i98);
                    if (childAt10 != null && childAt10.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt10.getLayoutParams())).weight > 0.0f) {
                        childAt10.measure(View.MeasureSpec.makeMeasureSpec(iMax10, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt10.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i10 = i6;
            iMax11 = iMax15;
            iCombineMeasuredStates = i87;
            i11 = i7;
            i13 = 0;
            if (z21) {
                iMax11 = iMax;
            }
            setMeasuredDimension(iResolveSizeAndState2 | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax11, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates << 16));
            if (z23) {
            }
        } else {
            c6 = 3;
        }
        i7 = mode4;
        iMax = Math.max(i85, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c6], Math.max(iArr[0], Math.max(i86, iArr[2]))));
        if (z25) {
            int i882 = 0;
            this.f838g = 0;
            i19 = 0;
            while (i19 < virtualChildCount2) {
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.f838g;
        this.f838g = paddingRight2;
        int iResolveSizeAndState22 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i5, 0);
        i8 = (16777215 & iResolveSizeAndState22) - this.f838g;
        if (z22) {
            f = this.f839h;
            if (f > 0.0f) {
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.f838g = 0;
            int i902 = i8;
            int iMax132 = -1;
            i9 = 0;
            float f152 = f12;
            iCombineMeasuredStates = i87;
            while (i9 < virtualChildCount2) {
            }
            i10 = i6;
            i11 = i7;
            this.f838g = getPaddingRight() + getPaddingLeft() + this.f838g;
            i12 = iArr[1];
            if (i12 != -1) {
                c7 = 3;
                i13 = 0;
                iMax = Math.max(iMax132, Math.max(iArr2[c7], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c7], Math.max(iArr[0], Math.max(i12, iArr[2]))));
            }
        }
        if (z21) {
        }
        setMeasuredDimension(iResolveSizeAndState22 | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax11, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates << 16));
        if (z23) {
        }
    }

    public k0(Context context, AttributeSet attributeSet, int i5) {
        Drawable drawable;
        int resourceId;
        super(context, attributeSet, i5);
        this.f834a = true;
        this.f835c = -1;
        this.f836d = 0;
        this.f = 8388659;
        int[] iArr = c.a.f1945m;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i5, 0);
        g0.p.m(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i5);
        int i6 = typedArrayObtainStyledAttributes.getInt(1, -1);
        if (i6 >= 0) {
            setOrientation(i6);
        }
        int i7 = typedArrayObtainStyledAttributes.getInt(0, -1);
        if (i7 >= 0) {
            setGravity(i7);
        }
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        if (!z5) {
            setBaselineAligned(z5);
        }
        this.f839h = typedArrayObtainStyledAttributes.getFloat(4, -1.0f);
        this.f835c = typedArrayObtainStyledAttributes.getInt(3, -1);
        this.f840i = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (typedArrayObtainStyledAttributes.hasValue(5) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0)) != 0) {
            drawable = d.a.c(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(5);
        }
        setDividerDrawable(drawable);
        this.o = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.f846p = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
