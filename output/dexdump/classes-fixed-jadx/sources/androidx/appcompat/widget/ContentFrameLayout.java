package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TypedValue f579a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TypedValue f581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f582e;
    public TypedValue f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TypedValue f583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f585i;

    public interface a {
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f584h = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f == null) {
            this.f = new TypedValue();
        }
        return this.f;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f583g == null) {
            this.f583g = new TypedValue();
        }
        return this.f583g;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f581d == null) {
            this.f581d = new TypedValue();
        }
        return this.f581d;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f582e == null) {
            this.f582e = new TypedValue();
        }
        return this.f582e;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f579a == null) {
            this.f579a = new TypedValue();
        }
        return this.f579a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f580c == null) {
            this.f580c = new TypedValue();
        }
        return this.f580c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f585i;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i5, int i6) {
        int iMakeMeasureSpec;
        boolean z5;
        int iMakeMeasureSpec2;
        int i7;
        int i8;
        float fraction;
        int i9;
        int i10;
        float fraction2;
        int i11;
        int i12;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z6 = true;
        boolean z7 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        Rect rect = this.f584h;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i5;
            z5 = false;
        } else {
            TypedValue typedValue = z7 ? this.f582e : this.f581d;
            if (typedValue != null && (i11 = typedValue.type) != 0) {
                if (i11 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else if (i11 == 6) {
                    int i13 = displayMetrics.widthPixels;
                    fraction3 = typedValue.getFraction(i13, i13);
                } else {
                    i12 = 0;
                    if (i12 <= 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i12 - (rect.left + rect.right), View.MeasureSpec.getSize(i5)), 1073741824);
                        z5 = true;
                    }
                }
                i12 = (int) fraction3;
                if (i12 <= 0) {
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i6;
        } else {
            TypedValue typedValue2 = z7 ? this.f : this.f583g;
            if (typedValue2 != null && (i9 = typedValue2.type) != 0) {
                if (i9 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else if (i9 == 6) {
                    int i14 = displayMetrics.heightPixels;
                    fraction2 = typedValue2.getFraction(i14, i14);
                } else {
                    i10 = 0;
                    if (i10 <= 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i10 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i6)), 1073741824);
                    }
                }
                i10 = (int) fraction2;
                if (i10 <= 0) {
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z5 || mode != Integer.MIN_VALUE) {
            z6 = false;
        } else {
            TypedValue typedValue3 = z7 ? this.f580c : this.f579a;
            if (typedValue3 != null && (i7 = typedValue3.type) != 0) {
                if (i7 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else if (i7 == 6) {
                    int i15 = displayMetrics.widthPixels;
                    fraction = typedValue3.getFraction(i15, i15);
                } else {
                    i8 = 0;
                    if (i8 > 0) {
                        i8 -= rect.left + rect.right;
                    }
                    if (measuredWidth >= i8) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                    }
                }
                i8 = (int) fraction;
                if (i8 > 0) {
                }
                if (measuredWidth >= i8) {
                }
            }
        }
        if (z6) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(a aVar) {
        this.f585i = aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f585i;
        if (aVar != null) {
            androidx.appcompat.app.l lVar = ((androidx.appcompat.app.n) aVar).f261a;
            e0 e0Var = lVar.f218l;
            if (e0Var != null) {
                e0Var.l();
            }
            if (lVar.f222q != null) {
                lVar.f.getDecorView().removeCallbacks(lVar.f223r);
                if (lVar.f222q.isShowing()) {
                    try {
                        lVar.f222q.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                lVar.f222q = null;
            }
            g0.v vVar = lVar.f224s;
            if (vVar != null) {
                vVar.b();
            }
            androidx.appcompat.view.menu.f fVar = lVar.N(0).f251h;
            if (fVar != null) {
                fVar.c(true);
            }
        }
    }
}
