package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.c;
import androidx.appcompat.widget.k0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ActionMenuView extends k0 implements f.b, androidx.appcompat.view.menu.k {
    public final int A;
    public e B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.appcompat.view.menu.f f541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Context f542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f543s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.appcompat.widget.c f544u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j.a f545v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public f.a f546w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f547x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f548y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f549z;

    public interface a {
        boolean a();

        boolean b();
    }

    public static class b implements j.a {
        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            return false;
        }
    }

    public static class c extends k0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f554e;
        public boolean f;

        public c() {
            super(-2, -2);
            this.f550a = false;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f550a = cVar.f550a;
        }
    }

    public class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(androidx.appcompat.view.menu.f fVar) {
            f.a aVar = ActionMenuView.this.f546w;
            if (aVar != null) {
                aVar.b(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            e eVar = ActionMenuView.this.B;
            if (eVar == null) {
                return false;
            }
            Toolbar.f fVar2 = Toolbar.this.H;
            return fVar2 != null ? androidx.appcompat.app.w.this.f286c.onMenuItemSelected(0, menuItem) : false;
        }
    }

    public interface e {
    }

    public ActionMenuView() {
        throw null;
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f549z = (int) (56.0f * f);
        this.A = (int) (f * 4.0f);
        this.f542r = context;
        this.f543s = 0;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void b(androidx.appcompat.view.menu.f fVar) {
        this.f541q = fVar;
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.k0
    /* JADX INFO: renamed from: f */
    public final k0.a generateDefaultLayoutParams() {
        c cVar = new c();
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.k0
    /* JADX INFO: renamed from: g */
    public final k0.a generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        c cVar = new c();
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public int getPopupTheme() {
        return this.f543s;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.k0
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ k0.a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public final boolean k(int i5) {
        boolean zA = false;
        if (i5 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i5 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i5);
        if (i5 < getChildCount() && (childAt instanceof a)) {
            zA = false | ((a) childAt).a();
        }
        return (i5 <= 0 || !(childAt2 instanceof a)) ? zA : zA | ((a) childAt2).b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.c cVar = this.f544u;
        if (cVar != null) {
            cVar.i(false);
            if (this.f544u.g()) {
                this.f544u.d();
                this.f544u.n();
            }
        }
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int width;
        int paddingLeft;
        if (!this.f547x) {
            super.onLayout(z5, i5, i6, i7, i8);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i8 - i6) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i7 - i5;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean zA = g1.a(this);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f550a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i13)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i14, width, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    k(i13);
                    i12++;
                }
            }
        }
        if (childCount == 1 && i11 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i15 = (i10 / 2) - (measuredWidth2 / 2);
            int i16 = i9 - (measuredHeight2 / 2);
            childAt2.layout(i15, i16, measuredWidth2 + i15, measuredHeight2 + i16);
            return;
        }
        int i17 = i12 - (i11 ^ 1);
        int iMax = Math.max(0, i17 > 0 ? paddingRight / i17 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt3 = getChildAt(i18);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f550a) {
                    int i19 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i20 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i19 - measuredWidth3, i20, i19, measuredHeight3 + i20);
                    width2 = i19 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt4 = getChildAt(i21);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f550a) {
                int i22 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i23 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i22, i23, i22 + measuredWidth4, measuredHeight4 + i23);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax + i22;
            }
        }
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.B = eVar;
    }

    public void setOverflowReserved(boolean z5) {
        this.t = z5;
    }

    public void setPopupTheme(int i5) {
        if (this.f543s != i5) {
            this.f543s = i5;
            if (i5 == 0) {
                this.f542r = getContext();
            } else {
                this.f542r = new ContextThemeWrapper(getContext(), i5);
            }
        }
    }

    public static c j(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            c cVar = new c();
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
            return cVar;
        }
        c cVar2 = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar2).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar2).gravity = 16;
        }
        return cVar2;
    }

    @Override // androidx.appcompat.view.menu.f.b
    public final boolean a(androidx.appcompat.view.menu.h hVar) {
        return this.f541q.q(hVar, null, 0);
    }

    public Menu getMenu() {
        if (this.f541q == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
            this.f541q = fVar;
            fVar.f420e = new d();
            androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(context);
            this.f544u = cVar;
            cVar.f732n = true;
            cVar.o = true;
            j.a bVar = this.f545v;
            if (bVar == null) {
                bVar = new b();
            }
            cVar.f = bVar;
            this.f541q.b(cVar, this.f542r);
            androidx.appcompat.widget.c cVar2 = this.f544u;
            cVar2.f370i = this;
            this.f541q = cVar2.f366d;
        }
        return this.f541q;
    }

    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v31 */
    @Override // androidx.appcompat.widget.k0, android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        int i9;
        int i10;
        int i11;
        ?? r42;
        int i12;
        int i13;
        int i14;
        androidx.appcompat.view.menu.f fVar;
        boolean z7 = this.f547x;
        boolean z8 = View.MeasureSpec.getMode(i5) == 1073741824;
        this.f547x = z8;
        if (z7 != z8) {
            this.f548y = 0;
        }
        int size = View.MeasureSpec.getSize(i5);
        if (this.f547x && (fVar = this.f541q) != null && size != this.f548y) {
            this.f548y = size;
            fVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f547x || childCount <= 0) {
            for (int i15 = 0; i15 < childCount; i15++) {
                c cVar = (c) getChildAt(i15).getLayoutParams();
                ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
            }
            super.onMeasure(i5, i6);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i5);
        int size3 = View.MeasureSpec.getSize(i6);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, paddingBottom, -2);
        int i16 = size2 - paddingRight;
        int i17 = this.f549z;
        int i18 = i16 / i17;
        int i19 = i16 % i17;
        if (i18 == 0) {
            setMeasuredDimension(i16, 0);
            return;
        }
        int i20 = (i19 / i18) + i17;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i21 = 0;
        int iMax2 = 0;
        int i22 = 0;
        boolean z9 = false;
        long j5 = 0;
        int i23 = 0;
        while (true) {
            i7 = this.A;
            if (i22 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i22);
            int i24 = size3;
            int i25 = i16;
            if (childAt.getVisibility() == 8) {
                i12 = mode;
                i13 = paddingBottom;
            } else {
                boolean z10 = childAt instanceof ActionMenuItemView;
                int i26 = i21 + 1;
                if (z10) {
                    childAt.setPadding(i7, 0, i7, 0);
                }
                c cVar2 = (c) childAt.getLayoutParams();
                cVar2.f = false;
                cVar2.f552c = 0;
                cVar2.f551b = 0;
                cVar2.f553d = false;
                ((LinearLayout.LayoutParams) cVar2).leftMargin = 0;
                ((LinearLayout.LayoutParams) cVar2).rightMargin = 0;
                cVar2.f554e = z10 && ((ActionMenuItemView) childAt).d();
                int i27 = cVar2.f550a ? 1 : i18;
                c cVar3 = (c) childAt.getLayoutParams();
                i12 = mode;
                i13 = paddingBottom;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z10 ? (ActionMenuItemView) childAt : null;
                boolean z11 = actionMenuItemView != null && actionMenuItemView.d();
                if (i27 <= 0 || (z11 && i27 < 2)) {
                    i14 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i27 * i20, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i14 = measuredWidth / i20;
                    if (measuredWidth % i20 != 0) {
                        i14++;
                    }
                    if (z11 && i14 < 2) {
                        i14 = 2;
                    }
                }
                cVar3.f553d = !cVar3.f550a && z11;
                cVar3.f551b = i14;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i20 * i14, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i14);
                if (cVar2.f553d) {
                    i23++;
                }
                if (cVar2.f550a) {
                    z9 = true;
                }
                i18 -= i14;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i14 == 1) {
                    j5 |= (long) (1 << i22);
                }
                i21 = i26;
            }
            i22++;
            size3 = i24;
            i16 = i25;
            paddingBottom = i13;
            mode = i12;
        }
        int i28 = mode;
        int i29 = i16;
        int i30 = size3;
        boolean z12 = z9 && i21 == 2;
        boolean z13 = false;
        while (i23 > 0 && i18 > 0) {
            int i31 = Integer.MAX_VALUE;
            int i32 = 0;
            int i33 = 0;
            long j6 = 0;
            while (i33 < childCount2) {
                c cVar4 = (c) getChildAt(i33).getLayoutParams();
                boolean z14 = z13;
                if (cVar4.f553d) {
                    int i34 = cVar4.f551b;
                    if (i34 < i31) {
                        j6 = 1 << i33;
                        i31 = i34;
                        i32 = 1;
                    } else if (i34 == i31) {
                        j6 |= 1 << i33;
                        i32++;
                    }
                }
                i33++;
                z13 = z14;
            }
            z5 = z13;
            j5 |= j6;
            if (i32 > i18) {
                break;
            }
            int i35 = i31 + 1;
            int i36 = 0;
            while (i36 < childCount2) {
                View childAt2 = getChildAt(i36);
                c cVar5 = (c) childAt2.getLayoutParams();
                int i37 = iMax;
                int i38 = childMeasureSpec;
                int i39 = childCount2;
                long j7 = 1 << i36;
                if ((j6 & j7) != 0) {
                    if (z12 && cVar5.f554e) {
                        r42 = 1;
                        r42 = 1;
                        if (i18 == 1) {
                            childAt2.setPadding(i7 + i20, 0, i7, 0);
                        }
                    } else {
                        r42 = 1;
                    }
                    cVar5.f551b += r42;
                    cVar5.f = r42;
                    i18--;
                } else if (cVar5.f551b == i35) {
                    j5 |= j7;
                }
                i36++;
                childMeasureSpec = i38;
                iMax = i37;
                childCount2 = i39;
            }
            z13 = true;
        }
        z5 = z13;
        int i40 = iMax;
        int i41 = childMeasureSpec;
        int i42 = childCount2;
        boolean z15 = !z9 && i21 == 1;
        if (i18 <= 0 || j5 == 0 || (i18 >= i21 - 1 && !z15 && iMax2 <= 1)) {
            i8 = i42;
            z6 = z5;
        } else {
            float fBitCount = Long.bitCount(j5);
            if (!z15) {
                if ((j5 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f554e) {
                    fBitCount -= 0.5f;
                }
                int i43 = i42 - 1;
                if ((j5 & ((long) (1 << i43))) != 0 && !((c) getChildAt(i43).getLayoutParams()).f554e) {
                    fBitCount -= 0.5f;
                }
            }
            int i44 = fBitCount > 0.0f ? (int) ((i18 * i20) / fBitCount) : 0;
            boolean z16 = z5;
            i8 = i42;
            for (int i45 = 0; i45 < i8; i45++) {
                if ((j5 & ((long) (1 << i45))) != 0) {
                    View childAt3 = getChildAt(i45);
                    c cVar6 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar6.f552c = i44;
                        cVar6.f = true;
                        if (i45 == 0 && !cVar6.f554e) {
                            ((LinearLayout.LayoutParams) cVar6).leftMargin = (-i44) / 2;
                        }
                    } else if (cVar6.f550a) {
                        cVar6.f552c = i44;
                        cVar6.f = true;
                        ((LinearLayout.LayoutParams) cVar6).rightMargin = (-i44) / 2;
                    } else {
                        if (i45 != 0) {
                            ((LinearLayout.LayoutParams) cVar6).leftMargin = i44 / 2;
                        }
                        if (i45 != i8 - 1) {
                            ((LinearLayout.LayoutParams) cVar6).rightMargin = i44 / 2;
                        }
                    }
                    z16 = true;
                }
            }
            z6 = z16;
        }
        if (z6) {
            int i46 = 0;
            while (i46 < i8) {
                View childAt4 = getChildAt(i46);
                c cVar7 = (c) childAt4.getLayoutParams();
                if (cVar7.f) {
                    i11 = i41;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar7.f551b * i20) + cVar7.f552c, 1073741824), i11);
                } else {
                    i11 = i41;
                }
                i46++;
                i41 = i11;
            }
        }
        if (i28 != 1073741824) {
            i10 = i29;
            i9 = i40;
        } else {
            i9 = i30;
            i10 = i29;
        }
        setMeasuredDimension(i10, i9);
    }

    public void setExpandedActionViewsExclusive(boolean z5) {
        this.f544u.f736s = z5;
    }

    public void setPresenter(androidx.appcompat.widget.c cVar) {
        this.f544u = cVar;
        cVar.f370i = this;
        this.f541q = cVar.f366d;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        androidx.appcompat.widget.c cVar = this.f544u;
        c.d dVar = cVar.f729k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (cVar.f731m) {
            return cVar.f730l;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.c cVar = this.f544u;
        if (cVar != null) {
            cVar.d();
            c.a aVar = cVar.f738v;
            if (aVar != null && aVar.b()) {
                aVar.f472j.dismiss();
            }
        }
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        androidx.appcompat.widget.c cVar = this.f544u;
        c.d dVar = cVar.f729k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            cVar.f731m = true;
            cVar.f730l = drawable;
        }
    }
}
