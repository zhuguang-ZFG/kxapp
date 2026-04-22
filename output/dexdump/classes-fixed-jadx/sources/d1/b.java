package d1;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.f;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.WeakHashMap;
import q1.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends c {
    public final int A;
    public boolean B;
    public final int[] C;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f2899w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f2900x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f2901y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f2902z;

    public b(Context context) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f2899w = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
        this.f2900x = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
        this.f2901y = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
        this.f2902z = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
        this.A = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_height);
        this.C = new int[5];
    }

    @Override // q1.c
    public final a d(Context context) {
        return new a(context);
    }

    public void setItemHorizontalTranslationEnabled(boolean z5) {
        this.B = z5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int childCount = getChildCount();
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        int measuredWidth = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                if (getLayoutDirection() == 1) {
                    int i12 = i9 - measuredWidth;
                    childAt.layout(i12 - childAt.getMeasuredWidth(), 0, i12, i10);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i10);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        boolean z5;
        int i7;
        int i8;
        f menu = getMenu();
        int size = View.MeasureSpec.getSize(i5);
        int size2 = menu.l().size();
        int childCount = getChildCount();
        int i9 = this.A;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        int labelVisibilityMode = getLabelVisibilityMode();
        int i10 = 1;
        if (labelVisibilityMode != -1 ? labelVisibilityMode == 0 : size2 > 3) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i11 = this.f2901y;
        int[] iArr = this.C;
        if (z5 && this.B) {
            View childAt = getChildAt(getSelectedItemPosition());
            int visibility = childAt.getVisibility();
            int iMax = this.f2902z;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            if (childAt.getVisibility() != 8) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            int i12 = size2 - i7;
            int iMin = Math.min(size - (this.f2900x * i12), Math.min(iMax, i11));
            int i13 = size - iMin;
            if (i12 != 0) {
                i10 = i12;
            }
            int iMin2 = Math.min(i13 / i10, this.f2899w);
            int i14 = i13 - (i12 * iMin2);
            for (int i15 = 0; i15 < childCount; i15++) {
                if (getChildAt(i15).getVisibility() != 8) {
                    if (i15 == getSelectedItemPosition()) {
                        i8 = iMin;
                    } else {
                        i8 = iMin2;
                    }
                    iArr[i15] = i8;
                    if (i14 > 0) {
                        iArr[i15] = i8 + 1;
                        i14--;
                    }
                } else {
                    iArr[i15] = 0;
                }
            }
        } else {
            if (size2 != 0) {
                i10 = size2;
            }
            int iMin3 = Math.min(size / i10, i11);
            int i16 = size - (size2 * iMin3);
            for (int i17 = 0; i17 < childCount; i17++) {
                if (getChildAt(i17).getVisibility() != 8) {
                    iArr[i17] = iMin3;
                    if (i16 > 0) {
                        iArr[i17] = iMin3 + 1;
                        i16--;
                    }
                } else {
                    iArr[i17] = 0;
                }
            }
        }
        int measuredWidth = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(iArr[i18], 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), 0), View.resolveSizeAndState(i9, iMakeMeasureSpec, 0));
    }
}
