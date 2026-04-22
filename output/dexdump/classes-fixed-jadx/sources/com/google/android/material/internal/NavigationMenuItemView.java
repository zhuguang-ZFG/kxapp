package com.google.android.material.internal;

import a0.b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.k0;
import g0.p;
import g0.v;
import h0.d;
import java.util.WeakHashMap;
import p1.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NavigationMenuItemView extends f implements k.a {
    public static final int[] G = {R.attr.state_checked};
    public FrameLayout A;
    public h B;
    public ColorStateList C;
    public boolean D;
    public Drawable E;
    public final a F;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2350w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2351x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2352y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CheckedTextView f2353z;

    public class a extends g0.a {
        public a() {
        }

        @Override // g0.a
        public final void d(View view, d dVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f3178a;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCheckable(NavigationMenuItemView.this.f2352y);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, 0);
        a aVar = new a();
        this.F = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.kvenjoy.kdraw.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.kvenjoy.kdraw.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.kvenjoy.kdraw.R.id.design_menu_item_text);
        this.f2353z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        p.n(checkedTextView, aVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.A == null) {
                this.A = (FrameLayout) ((ViewStub) findViewById(com.kvenjoy.kdraw.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.A.removeAllViews();
            this.A.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i5 + 1);
        h hVar = this.B;
        if (hVar != null && hVar.isCheckable() && this.B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z5) {
        refreshDrawableState();
        if (this.f2352y != z5) {
            this.f2352y = z5;
            this.F.h(this.f2353z, 2048);
        }
    }

    public void setChecked(boolean z5) {
        refreshDrawableState();
        this.f2353z.setChecked(z5);
    }

    public void setHorizontalPadding(int i5) {
        setPadding(i5, 0, i5, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = b.g(drawable).mutate();
                drawable.setTintList(this.C);
            }
            int i5 = this.f2350w;
            drawable.setBounds(0, 0, i5, i5);
        } else if (this.f2351x) {
            if (this.E == null) {
                Drawable drawable2 = getResources().getDrawable(com.kvenjoy.kdraw.R.drawable.navigation_empty_icon, getContext().getTheme());
                this.E = drawable2;
                if (drawable2 != null) {
                    int i6 = this.f2350w;
                    drawable2.setBounds(0, 0, i6, i6);
                }
            }
            drawable = this.E;
        }
        this.f2353z.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i5) {
        this.f2353z.setCompoundDrawablePadding(i5);
    }

    public void setIconSize(int i5) {
        this.f2350w = i5;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.C = colorStateList;
        this.D = colorStateList != null;
        h hVar = this.B;
        if (hVar != null) {
            setIcon(hVar.getIcon());
        }
    }

    public void setMaxLines(int i5) {
        this.f2353z.setMaxLines(i5);
    }

    public void setNeedsEmptyIcon(boolean z5) {
        this.f2351x = z5;
    }

    public void setTextAppearance(int i5) {
        j0.f.e(this.f2353z, i5);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f2353z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f2353z.setText(charSequence);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(h hVar) {
        k0.a aVar;
        int i5;
        StateListDrawable stateListDrawable;
        this.B = hVar;
        int i6 = hVar.f440a;
        if (i6 > 0) {
            setId(i6);
        }
        setVisibility(hVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.kvenjoy.kdraw.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            setBackground(stateListDrawable);
        }
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setTitle(hVar.f444e);
        setIcon(hVar.getIcon());
        setActionView(hVar.getActionView());
        setContentDescription(hVar.f454q);
        c1.a(hVar.f455r, this);
        h hVar2 = this.B;
        boolean z5 = hVar2.f444e == null && hVar2.getIcon() == null && this.B.getActionView() != null;
        CheckedTextView checkedTextView = this.f2353z;
        if (z5) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.A;
            if (frameLayout == null) {
                return;
            }
            aVar = (k0.a) frameLayout.getLayoutParams();
            i5 = -1;
        } else {
            checkedTextView.setVisibility(0);
            FrameLayout frameLayout2 = this.A;
            if (frameLayout2 == null) {
                return;
            }
            aVar = (k0.a) frameLayout2.getLayoutParams();
            i5 = -2;
        }
        ((LinearLayout.LayoutParams) aVar).width = i5;
        this.A.setLayoutParams(aVar);
    }
}
