package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.kvenjoy.kdraw.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f577a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f578c;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f578c = -1;
        int[] iArr = c.a.f1943k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        g0.p.m(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0);
        this.f577a = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setStacked(boolean z5) {
        setOrientation(z5 ? 1 : 0);
        setGravity(z5 ? 8388613 : 80);
        View viewFindViewById = findViewById(R.id.spacer);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z5 ? 8 : 4);
        }
        for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
            bringChildToFront(getChildAt(childCount));
        }
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        return Math.max(0, super.getMinimumHeight());
    }

    public void setAllowStacking(boolean z5) {
        if (this.f577a != z5) {
            this.f577a = z5;
            if (!z5 && getOrientation() == 1) {
                setStacked(false);
            }
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        boolean z5;
        int iMakeMeasureSpec;
        boolean z6;
        int i7;
        int paddingBottom;
        boolean z7;
        boolean z8;
        boolean z9;
        int size = View.MeasureSpec.getSize(i5);
        int i8 = 0;
        if (this.f577a) {
            if (size > this.f578c) {
                if (getOrientation() == 1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    setStacked(false);
                }
            }
            this.f578c = size;
        }
        if (getOrientation() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 && View.MeasureSpec.getMode(i5) == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z6 = true;
        } else {
            iMakeMeasureSpec = i5;
            z6 = false;
        }
        super.onMeasure(iMakeMeasureSpec, i6);
        if (this.f577a) {
            if (getOrientation() == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (!z7) {
                if ((getMeasuredWidthAndState() & (-16777216)) == 16777216) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    setStacked(true);
                    z6 = true;
                }
            }
        }
        if (z6) {
            super.onMeasure(i5, i6);
        }
        int childCount = getChildCount();
        int i9 = 0;
        while (true) {
            i7 = -1;
            if (i9 < childCount) {
                if (getChildAt(i9).getVisibility() == 0) {
                    break;
                } else {
                    i9++;
                }
            } else {
                i9 = -1;
                break;
            }
        }
        if (i9 >= 0) {
            View childAt = getChildAt(i9);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin + 0;
            if (getOrientation() == 1) {
                i8 = 1;
            }
            if (i8 != 0) {
                int i10 = i9 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i10 >= childCount2) {
                        break;
                    }
                    if (getChildAt(i10).getVisibility() == 0) {
                        i7 = i10;
                        break;
                    }
                    i10++;
                }
                if (i7 >= 0) {
                    paddingBottom = getChildAt(i7).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                } else {
                    i8 = measuredHeight;
                }
            } else {
                paddingBottom = getPaddingBottom();
            }
            i8 = paddingBottom + measuredHeight;
        }
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        if (getMinimumHeight() != i8) {
            setMinimumHeight(i8);
        }
    }
}
