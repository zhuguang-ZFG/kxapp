package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.a0;
import s1.b;
import v.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class MaterialTextView extends a0 {
    public static int e(Context context, TypedArray typedArray, int... iArr) {
        int dimensionPixelSize = -1;
        for (int i5 = 0; i5 < iArr.length && dimensionPixelSize < 0; i5++) {
            int i6 = iArr[i5];
            TypedValue typedValue = new TypedValue();
            if (typedArray.getValue(i6, typedValue) && typedValue.type == 2) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
                int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                typedArrayObtainStyledAttributes.recycle();
                dimensionPixelSize = dimensionPixelSize2;
            } else {
                dimensionPixelSize = typedArray.getDimensionPixelSize(i6, -1);
            }
        }
        return dimensionPixelSize;
    }

    public final void d(int i5, Resources.Theme theme) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i5, a.B);
        int iE = e(getContext(), typedArrayObtainStyledAttributes, 1, 2);
        typedArrayObtainStyledAttributes.recycle();
        if (iE >= 0) {
            setLineHeight(iE);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        boolean z5;
        super(z1.a.a(context, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
        Context context2 = getContext();
        TypedValue typedValueA = b.a(context2, com.kvenjoy.kdraw.R.attr.textAppearanceLineHeightEnabled);
        if (typedValueA != null && typedValueA.type == 18 && typedValueA.data == 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = a.C;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int iE = e(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (!(iE != -1)) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    d(resourceId, theme);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.a0, android.widget.TextView
    public final void setTextAppearance(Context context, int i5) {
        boolean z5;
        super.setTextAppearance(context, i5);
        TypedValue typedValueA = b.a(context, com.kvenjoy.kdraw.R.attr.textAppearanceLineHeightEnabled);
        if (typedValueA != null && typedValueA.type == 18 && typedValueA.data == 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            d(i5, context.getTheme());
        }
    }
}
