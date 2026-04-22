package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.WeakHashMap;
import v.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f2356a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Button f2357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2359e;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.I);
        this.f2358d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f2359e = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public Button getActionView() {
        return this.f2357c;
    }

    public TextView getMessageView() {
        return this.f2356a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f2356a = (TextView) findViewById(R.id.snackbar_text);
        this.f2357c = (Button) findViewById(R.id.snackbar_action);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        int i7 = this.f2358d;
        if (i7 > 0 && getMeasuredWidth() > i7) {
            i5 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
            super.onMeasure(i5, i6);
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        boolean z5 = false;
        boolean z6 = this.f2356a.getLayout().getLineCount() > 1;
        if (!z6 || this.f2359e <= 0 || this.f2357c.getMeasuredWidth() <= this.f2359e) {
            if (!z6) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (a(0, dimensionPixelSize, dimensionPixelSize)) {
                z5 = true;
            }
        } else if (a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
        }
        if (z5) {
            super.onMeasure(i5, i6);
        }
    }

    public void setMaxInlineActionWidth(int i5) {
        this.f2359e = i5;
    }

    public final boolean a(int i5, int i6, int i7) {
        boolean z5;
        if (i5 != getOrientation()) {
            setOrientation(i5);
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f2356a.getPaddingTop() == i6 && this.f2356a.getPaddingBottom() == i7) {
            return z5;
        }
        TextView textView = this.f2356a;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i6, textView.getPaddingEnd(), i7);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i6, textView.getPaddingRight(), i7);
        return true;
    }
}
