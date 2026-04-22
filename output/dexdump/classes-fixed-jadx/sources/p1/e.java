package p1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.kvenjoy.kdraw.R;
import g0.v;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class e extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4254a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4257e;

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public e(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f4256d = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, v.a.f5198r, 0, 0);
        this.f4254a = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f4255c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean a() {
        return this.f4256d;
    }

    public int getItemSpacing() {
        return this.f4255c;
    }

    public int getLineSpacing() {
        return this.f4254a;
    }

    public int getRowCount() {
        return this.f4257e;
    }

    public void setItemSpacing(int i5) {
        this.f4255c = i5;
    }

    public void setLineSpacing(int i5) {
        this.f4254a = i5;
    }

    public void setSingleLine(boolean z5) {
        this.f4256d = z5;
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        int i8;
        int size = View.MeasureSpec.getSize(i5);
        int mode = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i6);
        int i9 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i9 - getPaddingRight();
        int i10 = paddingTop;
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i5, i6);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i8 = marginLayoutParams.leftMargin + 0;
                    i7 = marginLayoutParams.rightMargin + 0;
                } else {
                    i7 = 0;
                    i8 = 0;
                }
                if (childAt.getMeasuredWidth() + paddingLeft + i8 > paddingRight && !a()) {
                    paddingLeft = getPaddingLeft();
                    i10 = this.f4254a + paddingTop;
                }
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft + i8;
                int measuredHeight = childAt.getMeasuredHeight() + i10;
                if (measuredWidth > i11) {
                    i11 = measuredWidth;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i8 + i7 + this.f4255c + paddingLeft;
                if (i12 == getChildCount() - 1) {
                    i11 += i7;
                }
                paddingLeft = measuredWidth2;
                paddingTop = measuredHeight;
            }
        }
        int paddingRight2 = getPaddingRight() + i11;
        int paddingBottom = getPaddingBottom() + paddingTop;
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(paddingRight2, size);
        } else if (mode != 1073741824) {
            size = paddingRight2;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingBottom, size2);
        } else if (mode2 != 1073741824) {
            size2 = paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        boolean z6;
        int paddingLeft;
        int paddingRight;
        int marginEnd;
        int marginStart;
        if (getChildCount() == 0) {
            this.f4257e = 0;
            return;
        }
        this.f4257e = 1;
        WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
        if (getLayoutDirection() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            paddingLeft = getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        if (z6) {
            paddingRight = getPaddingLeft();
        } else {
            paddingRight = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int i9 = (i7 - i5) - paddingRight;
        int measuredWidth = paddingLeft;
        int i10 = paddingTop;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(R.id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginStart = marginLayoutParams.getMarginStart();
                    marginEnd = marginLayoutParams.getMarginEnd();
                } else {
                    marginEnd = 0;
                    marginStart = 0;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + measuredWidth + marginStart;
                if (!this.f4256d && measuredWidth2 > i9) {
                    i10 = this.f4254a + paddingTop;
                    this.f4257e++;
                    measuredWidth = paddingLeft;
                }
                childAt.setTag(R.id.row_index_key, Integer.valueOf(this.f4257e - 1));
                int i12 = measuredWidth + marginStart;
                int measuredWidth3 = childAt.getMeasuredWidth() + i12;
                int measuredHeight = childAt.getMeasuredHeight() + i10;
                if (z6) {
                    i12 = i9 - measuredWidth3;
                    measuredWidth3 = (i9 - measuredWidth) - marginStart;
                }
                childAt.layout(i12, i10, measuredWidth3, measuredHeight);
                measuredWidth += childAt.getMeasuredWidth() + marginStart + marginEnd + this.f4255c;
                paddingTop = measuredHeight;
            }
        }
    }
}
