package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.c;
import com.kvenjoy.kdraw.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f506k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f507l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f508m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f509n;
    public LinearLayout o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f513s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f514u;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h.a f515a;

        public a(h.a aVar) {
            this.f515a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f515a.c();
        }
    }

    public final void g() {
        if (this.o == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.o = linearLayout;
            this.f510p = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f511q = (TextView) this.o.findViewById(R.id.action_bar_subtitle);
            int i5 = this.f512r;
            if (i5 != 0) {
                this.f510p.setTextAppearance(getContext(), i5);
            }
            int i6 = this.f513s;
            if (i6 != 0) {
                this.f511q.setTextAppearance(getContext(), i6);
            }
        }
        this.f510p.setText(this.f505j);
        this.f511q.setText(this.f506k);
        boolean z5 = !TextUtils.isEmpty(this.f505j);
        boolean z6 = !TextUtils.isEmpty(this.f506k);
        int i7 = 0;
        this.f511q.setVisibility(z6 ? 0 : 8);
        LinearLayout linearLayout2 = this.o;
        if (!z5 && !z6) {
            i7 = 8;
        }
        linearLayout2.setVisibility(i7);
        if (this.o.getParent() == null) {
            addView(this.o);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f506k;
    }

    public CharSequence getTitle() {
        return this.f505j;
    }

    public final void h() {
        removeAllViews();
        this.f509n = null;
        this.f685d = null;
        this.f686e = null;
        View view = this.f508m;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f505j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        boolean zA = g1.a(this);
        int paddingRight = zA ? (i7 - i5) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
        View view = this.f507l;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f507l.getLayoutParams();
            int i9 = zA ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i10 = zA ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i11 = zA ? paddingRight - i9 : paddingRight + i9;
            int iD = androidx.appcompat.widget.a.d(this.f507l, i11, paddingTop, paddingTop2, zA) + i11;
            paddingRight = zA ? iD - i10 : iD + i10;
        }
        LinearLayout linearLayout = this.o;
        if (linearLayout != null && this.f509n == null && linearLayout.getVisibility() != 8) {
            paddingRight += androidx.appcompat.widget.a.d(this.o, paddingRight, paddingTop, paddingTop2, zA);
        }
        View view2 = this.f509n;
        if (view2 != null) {
            androidx.appcompat.widget.a.d(view2, paddingRight, paddingTop, paddingTop2, zA);
        }
        int paddingLeft = zA ? getPaddingLeft() : (i7 - i5) - getPaddingRight();
        ActionMenuView actionMenuView = this.f685d;
        if (actionMenuView != null) {
            androidx.appcompat.widget.a.d(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zA);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        if (View.MeasureSpec.getMode(i5) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i6) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i5);
        int size2 = this.f;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i6);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f507l;
        if (view != null) {
            int iC = androidx.appcompat.widget.a.c(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f507l.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f685d;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = androidx.appcompat.widget.a.c(this.f685d, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.o;
        if (linearLayout != null && this.f509n == null) {
            if (this.t) {
                this.o.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.o.getMeasuredWidth();
                boolean z5 = measuredWidth <= paddingLeft;
                if (z5) {
                    paddingLeft -= measuredWidth;
                }
                this.o.setVisibility(z5 ? 0 : 8);
            } else {
                paddingLeft = androidx.appcompat.widget.a.c(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f509n;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i7 = layoutParams.width;
            int i8 = i7 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i7 >= 0) {
                paddingLeft = Math.min(i7, paddingLeft);
            }
            int i9 = layoutParams.height;
            int i10 = i9 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i9 >= 0) {
                iMin = Math.min(i9, iMin);
            }
            this.f509n.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i8), View.MeasureSpec.makeMeasureSpec(iMin, i10));
        }
        if (this.f <= 0) {
            int childCount = getChildCount();
            size2 = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                int measuredHeight = getChildAt(i11).getMeasuredHeight() + paddingBottom;
                if (measuredHeight > size2) {
                    size2 = measuredHeight;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i5) {
        this.f = i5;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f509n;
        if (view2 != null) {
            removeView(view2);
        }
        this.f509n = view;
        if (view != null && (linearLayout = this.o) != null) {
            removeView(linearLayout);
            this.o = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f506k = charSequence;
        g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f505j = charSequence;
        g();
    }

    public void setTitleOptional(boolean z5) {
        if (z5 != this.t) {
            requestLayout();
        }
        this.t = z5;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i5) {
        super.setVisibility(i5);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(h.a aVar) {
        View viewInflate;
        c cVar;
        androidx.appcompat.view.menu.k kVar;
        androidx.appcompat.view.menu.k kVar2;
        View view = this.f507l;
        if (view != null) {
            if (view.getParent() == null) {
                viewInflate = this.f507l;
            }
            View viewFindViewById = this.f507l.findViewById(R.id.action_mode_close_button);
            this.f508m = viewFindViewById;
            viewFindViewById.setOnClickListener(new a(aVar));
            androidx.appcompat.view.menu.f fVarE = aVar.e();
            cVar = this.f686e;
            if (cVar != null) {
                cVar.d();
                c.a aVar2 = cVar.f738v;
                if (aVar2 != null && aVar2.b()) {
                    aVar2.f472j.dismiss();
                }
            }
            c cVar2 = new c(getContext());
            this.f686e = cVar2;
            cVar2.f732n = true;
            cVar2.o = true;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            fVarE.b(this.f686e, this.f684c);
            c cVar3 = this.f686e;
            kVar = cVar3.f370i;
            if (kVar == null) {
                androidx.appcompat.view.menu.k kVar3 = (androidx.appcompat.view.menu.k) cVar3.f367e.inflate(cVar3.f368g, (ViewGroup) this, false);
                cVar3.f370i = kVar3;
                kVar3.b(cVar3.f366d);
                cVar3.i(true);
            }
            kVar2 = cVar3.f370i;
            if (kVar != kVar2) {
                ((ActionMenuView) kVar2).setPresenter(cVar3);
            }
            ActionMenuView actionMenuView = (ActionMenuView) kVar2;
            this.f685d = actionMenuView;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            actionMenuView.setBackground(null);
            addView(this.f685d, layoutParams);
        }
        viewInflate = LayoutInflater.from(getContext()).inflate(this.f514u, (ViewGroup) this, false);
        this.f507l = viewInflate;
        addView(viewInflate);
        View viewFindViewById2 = this.f507l.findViewById(R.id.action_mode_close_button);
        this.f508m = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new a(aVar));
        androidx.appcompat.view.menu.f fVarE2 = aVar.e();
        cVar = this.f686e;
        if (cVar != null) {
        }
        c cVar22 = new c(getContext());
        this.f686e = cVar22;
        cVar22.f732n = true;
        cVar22.o = true;
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        fVarE2.b(this.f686e, this.f684c);
        c cVar32 = this.f686e;
        kVar = cVar32.f370i;
        if (kVar == null) {
        }
        kVar2 = cVar32.f370i;
        if (kVar != kVar2) {
        }
        ActionMenuView actionMenuView2 = (ActionMenuView) kVar2;
        this.f685d = actionMenuView2;
        WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
        actionMenuView2.setBackground(null);
        addView(this.f685d, layoutParams2);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f1931d, R.attr.actionModeStyle, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawable = d.a.c(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        }
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        setBackground(drawable);
        this.f512r = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f513s = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f514u = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f686e;
        if (cVar != null) {
            cVar.d();
            c.a aVar = this.f686e.f738v;
            if (aVar != null && aVar.b()) {
                aVar.f472j.dismiss();
            }
        }
    }
}
