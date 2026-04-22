package com.google.android.material.chip;

import a0.e;
import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.g;
import com.google.android.material.chip.a;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import d2.w;
import g0.p;
import g0.v;
import h0.d;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import p1.j;
import s1.c;
import v1.i;
import v1.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Chip extends g implements a.InterfaceC0021a, m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Rect f2132u = new Rect();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f2133v = {R.attr.state_selected};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f2134w = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.chip.a f2135e;
    public InsetDrawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f2136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f2137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f2138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2143n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2144p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f2145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f2146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f2147s;
    public final a t;

    public class a extends w {
        public a() {
        }

        @Override // d2.w
        public final void i(int i5) {
        }

        @Override // d2.w
        public final void j(Typeface typeface, boolean z5) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.f2135e;
            chip.setText(aVar.E0 ? aVar.F : chip.getText());
            chip.requestLayout();
            chip.invalidate();
        }
    }

    public class b extends m0.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // m0.a
        public final void l(ArrayList arrayList) {
            boolean z5 = false;
            arrayList.add(0);
            Rect rect = Chip.f2132u;
            Chip chip = Chip.this;
            if (chip.e()) {
                com.google.android.material.chip.a aVar = chip.f2135e;
                if (aVar != null && aVar.L) {
                    z5 = true;
                }
                if (!z5 || chip.f2137h == null) {
                    return;
                }
                arrayList.add(1);
            }
        }

        @Override // m0.a
        public final void r(int i5, boolean z5) {
            if (i5 == 1) {
                Chip chip = Chip.this;
                chip.f2142m = z5;
                chip.refreshDrawableState();
            }
        }

        @Override // m0.a
        public final boolean o(int i5, int i6) {
            boolean z5 = false;
            if (i6 == 16) {
                Chip chip = Chip.this;
                if (i5 == 0) {
                    return chip.performClick();
                }
                if (i5 == 1) {
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.f2137h;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z5 = true;
                    }
                    chip.f2145q.t(1, 1);
                }
            }
            return z5;
        }

        @Override // m0.a
        public final void p(d dVar) {
            Chip chip = Chip.this;
            boolean zF = chip.f();
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
            accessibilityNodeInfo.setCheckable(zF);
            accessibilityNodeInfo.setClickable(chip.isClickable());
            dVar.g((chip.f() || chip.isClickable()) ? chip.f() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
            CharSequence text = chip.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                dVar.j(text);
            } else {
                accessibilityNodeInfo.setContentDescription(text);
            }
        }

        @Override // m0.a
        public final void q(int i5, d dVar) {
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
            CharSequence charSequence = GcodePreprocessorUtils.EMPTY;
            if (i5 != 1) {
                accessibilityNodeInfo.setContentDescription(GcodePreprocessorUtils.EMPTY);
                accessibilityNodeInfo.setBoundsInParent(Chip.f2132u);
                return;
            }
            Chip chip = Chip.this;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                Context context = chip.getContext();
                Object[] objArr = new Object[1];
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                objArr[0] = charSequence;
                accessibilityNodeInfo.setContentDescription(context.getString(com.kvenjoy.kdraw.R.string.mtrl_chip_close_icon_content_description, objArr).trim());
            }
            accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
            dVar.b(d.a.f3348e);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
        }

        public final int v(float f, float f5) {
            Rect rect = Chip.f2132u;
            Chip chip = Chip.this;
            return (chip.e() && chip.getCloseIconTouchBounds().contains(f, f5)) ? 1 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i5 = (int) closeIconTouchBounds.left;
        int i6 = (int) closeIconTouchBounds.top;
        int i7 = (int) closeIconTouchBounds.right;
        int i8 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f2146r;
        rect.set(i5, i6, i7, i8);
        return rect;
    }

    private void setCloseIconHovered(boolean z5) {
        if (this.f2141l != z5) {
            this.f2141l = z5;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z5) {
        if (this.f2140k != z5) {
            this.f2140k = z5;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0021a
    public final void a() {
        d(this.f2144p);
        requestLayout();
        invalidateOutline();
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f;
        return insetDrawable == null ? this.f2135e : insetDrawable;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return Math.max(0.0f, aVar.r());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f2135e;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public final void j() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        s1.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.t);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c.a.m0(this, this.f2135e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i5 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2133v);
        }
        if (f()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2134w);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean zContains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                zContains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(zContains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i5) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public final void onRtlPropertiesChanged(int i5) {
        super.onRtlPropertiesChanged(i5);
        if (this.o != i5) {
            this.o = i5;
            i();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2136g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i5) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2136g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.g, android.view.View
    public void setBackgroundResource(int i5) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.w(z5);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.x(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z5) {
        setCheckedIconVisible(z5);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i5) {
        setCheckedIconVisible(i5);
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.y(colorStateList);
        }
    }

    public void setCheckedIconVisible(boolean z5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.z(z5);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.A(f);
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.B(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z5) {
        setChipIconVisible(z5);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i5) {
        setChipIconVisible(i5);
    }

    public void setChipIconSize(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.C(f);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.D(colorStateList);
        }
    }

    public void setChipIconVisible(boolean z5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.E(z5);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.F(colorStateList);
        }
    }

    public void setChipStrokeWidth(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.G(f);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i5) {
        setText(getResources().getString(i5));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.H(drawable);
        }
        g();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z5) {
        setCloseIconVisible(z5);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i5) {
        setCloseIconVisible(i5);
    }

    public void setCloseIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.I(f);
        }
    }

    public void setCloseIconSize(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.J(f);
        }
    }

    public void setCloseIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.K(f);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.L(colorStateList);
        }
    }

    public void setCloseIconVisible(int i5) {
        setCloseIconVisible(getResources().getBoolean(i5));
    }

    public void setCloseIconVisible(boolean z5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.M(z5);
        }
        g();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        if (i5 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i5, i6, i7, i8);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        if (i5 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i5, i6, i7, i8);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.i(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z5) {
        this.f2143n = z5;
        d(this.f2144p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i5) {
        if (i5 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i5);
        }
    }

    public void setIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.N(f);
        }
    }

    public void setIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.O(f);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i5) {
        if (this.f2135e == null) {
            return;
        }
        super.setLayoutDirection(i5);
    }

    @Override // android.widget.TextView
    public void setLines(int i5) {
        if (i5 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i5);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i5) {
        if (i5 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i5);
    }

    @Override // android.widget.TextView
    public void setMinLines(int i5) {
        if (i5 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i5);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f2138i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f2137h = onClickListener;
        g();
    }

    @Override // v1.m
    public void setShapeAppearanceModel(i iVar) {
        this.f2135e.setShapeAppearanceModel(iVar);
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z5) {
        if (!z5) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z5);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i5) {
        super.setTextAppearance(i5);
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            Context context = aVar.f2165f0;
            aVar.f2171l0.b(new s1.d(context, i5), context);
        }
        j();
    }

    public void setTextAppearanceResource(int i5) {
        setTextAppearance(getContext(), i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Chip(Context context, AttributeSet attributeSet) {
        TextUtils.TruncateAt truncateAt;
        float dimension;
        float dimension2;
        float dimension3;
        float dimension4;
        boolean zHasValue;
        int resourceId;
        super(z1.a.a(context, attributeSet, com.kvenjoy.kdraw.R.attr.chipStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.kvenjoy.kdraw.R.attr.chipStyle);
        this.f2146r = new Rect();
        this.f2147s = new RectF();
        this.t = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        com.google.android.material.chip.a aVar = new com.google.android.material.chip.a(context2, attributeSet);
        Context context3 = aVar.f2165f0;
        int[] iArr = v.a.f5192k;
        TypedArray typedArrayD = p1.m.d(context3, attributeSet, iArr, com.kvenjoy.kdraw.R.attr.chipStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        aVar.G0 = typedArrayD.hasValue(37);
        Context context4 = aVar.f2165f0;
        ColorStateList colorStateListA = c.a(context4, typedArrayD, 24);
        if (aVar.f2181y != colorStateListA) {
            aVar.f2181y = colorStateListA;
            aVar.onStateChange(aVar.getState());
        }
        ColorStateList colorStateListA2 = c.a(context4, typedArrayD, 11);
        if (aVar.f2183z != colorStateListA2) {
            aVar.f2183z = colorStateListA2;
            aVar.onStateChange(aVar.getState());
        }
        float dimension5 = typedArrayD.getDimension(19, 0.0f);
        if (aVar.A != dimension5) {
            aVar.A = dimension5;
            aVar.invalidateSelf();
            aVar.u();
        }
        if (typedArrayD.hasValue(12)) {
            aVar.A(typedArrayD.getDimension(12, 0.0f));
        }
        aVar.F(c.a(context4, typedArrayD, 22));
        aVar.G(typedArrayD.getDimension(23, 0.0f));
        aVar.P(c.a(context4, typedArrayD, 36));
        CharSequence text = typedArrayD.getText(5);
        text = text == null ? GcodePreprocessorUtils.EMPTY : text;
        boolean zEquals = TextUtils.equals(aVar.F, text);
        j jVar = aVar.f2171l0;
        if (!zEquals) {
            aVar.F = text;
            jVar.f4284d = true;
            aVar.invalidateSelf();
            aVar.u();
        }
        s1.d dVar = (!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new s1.d(context4, resourceId);
        dVar.f4808k = typedArrayD.getDimension(1, dVar.f4808k);
        jVar.b(dVar, context4);
        int i5 = typedArrayD.getInt(3, 0);
        if (i5 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i5 != 2) {
                if (i5 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                aVar.E(typedArrayD.getBoolean(18, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    aVar.E(typedArrayD.getBoolean(15, false));
                }
                aVar.B(c.c(context4, typedArrayD, 14));
                if (typedArrayD.hasValue(17)) {
                    aVar.D(c.a(context4, typedArrayD, 17));
                }
                aVar.C(typedArrayD.getDimension(16, -1.0f));
                aVar.M(typedArrayD.getBoolean(31, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    aVar.M(typedArrayD.getBoolean(26, false));
                }
                aVar.H(c.c(context4, typedArrayD, 25));
                aVar.L(c.a(context4, typedArrayD, 30));
                aVar.J(typedArrayD.getDimension(28, 0.0f));
                aVar.w(typedArrayD.getBoolean(6, false));
                aVar.z(typedArrayD.getBoolean(10, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    aVar.z(typedArrayD.getBoolean(8, false));
                }
                aVar.x(c.c(context4, typedArrayD, 7));
                if (typedArrayD.hasValue(9)) {
                    aVar.y(c.a(context4, typedArrayD, 9));
                }
                aVar.V = y0.g.a(context4, typedArrayD, 39);
                aVar.W = y0.g.a(context4, typedArrayD, 33);
                dimension = typedArrayD.getDimension(21, 0.0f);
                if (aVar.X != dimension) {
                    aVar.X = dimension;
                    aVar.invalidateSelf();
                    aVar.u();
                }
                aVar.O(typedArrayD.getDimension(35, 0.0f));
                aVar.N(typedArrayD.getDimension(34, 0.0f));
                dimension2 = typedArrayD.getDimension(41, 0.0f);
                if (aVar.f2160a0 != dimension2) {
                    aVar.f2160a0 = dimension2;
                    aVar.invalidateSelf();
                    aVar.u();
                }
                dimension3 = typedArrayD.getDimension(40, 0.0f);
                if (aVar.f2161b0 != dimension3) {
                    aVar.f2161b0 = dimension3;
                    aVar.invalidateSelf();
                    aVar.u();
                }
                aVar.K(typedArrayD.getDimension(29, 0.0f));
                aVar.I(typedArrayD.getDimension(27, 0.0f));
                dimension4 = typedArrayD.getDimension(13, 0.0f);
                if (aVar.f2164e0 != dimension4) {
                    aVar.f2164e0 = dimension4;
                    aVar.invalidateSelf();
                    aVar.u();
                }
                aVar.F0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
                typedArrayD.recycle();
                TypedArray typedArrayD2 = p1.m.d(context2, attributeSet, iArr, com.kvenjoy.kdraw.R.attr.chipStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                this.f2143n = typedArrayD2.getBoolean(32, false);
                this.f2144p = (int) Math.ceil(typedArrayD2.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
                typedArrayD2.recycle();
                setChipDrawable(aVar);
                aVar.i(getElevation());
                TypedArray typedArrayD3 = p1.m.d(context2, attributeSet, iArr, com.kvenjoy.kdraw.R.attr.chipStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                if (Build.VERSION.SDK_INT < 23) {
                    setTextColor(c.a(context2, typedArrayD3, 2));
                }
                zHasValue = typedArrayD3.hasValue(37);
                typedArrayD3.recycle();
                this.f2145q = new b(this);
                g();
                if (!zHasValue) {
                    setOutlineProvider(new i1.a(this));
                }
                setChecked(this.f2139j);
                setText(aVar.F);
                setEllipsize(aVar.D0);
                j();
                if (!this.f2135e.E0) {
                    setLines(1);
                    setHorizontallyScrolling(true);
                }
                setGravity(8388627);
                i();
                if (this.f2143n) {
                    setMinHeight(this.f2144p);
                }
                this.o = getLayoutDirection();
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        aVar.D0 = truncateAt;
        aVar.E(typedArrayD.getBoolean(18, false));
        if (attributeSet != null) {
            aVar.E(typedArrayD.getBoolean(15, false));
        }
        aVar.B(c.c(context4, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
        }
        aVar.C(typedArrayD.getDimension(16, -1.0f));
        aVar.M(typedArrayD.getBoolean(31, false));
        if (attributeSet != null) {
            aVar.M(typedArrayD.getBoolean(26, false));
        }
        aVar.H(c.c(context4, typedArrayD, 25));
        aVar.L(c.a(context4, typedArrayD, 30));
        aVar.J(typedArrayD.getDimension(28, 0.0f));
        aVar.w(typedArrayD.getBoolean(6, false));
        aVar.z(typedArrayD.getBoolean(10, false));
        if (attributeSet != null) {
            aVar.z(typedArrayD.getBoolean(8, false));
        }
        aVar.x(c.c(context4, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
        }
        aVar.V = y0.g.a(context4, typedArrayD, 39);
        aVar.W = y0.g.a(context4, typedArrayD, 33);
        dimension = typedArrayD.getDimension(21, 0.0f);
        if (aVar.X != dimension) {
        }
        aVar.O(typedArrayD.getDimension(35, 0.0f));
        aVar.N(typedArrayD.getDimension(34, 0.0f));
        dimension2 = typedArrayD.getDimension(41, 0.0f);
        if (aVar.f2160a0 != dimension2) {
        }
        dimension3 = typedArrayD.getDimension(40, 0.0f);
        if (aVar.f2161b0 != dimension3) {
        }
        aVar.K(typedArrayD.getDimension(29, 0.0f));
        aVar.I(typedArrayD.getDimension(27, 0.0f));
        dimension4 = typedArrayD.getDimension(13, 0.0f);
        if (aVar.f2164e0 != dimension4) {
        }
        aVar.F0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayD.recycle();
        TypedArray typedArrayD22 = p1.m.d(context2, attributeSet, iArr, com.kvenjoy.kdraw.R.attr.chipStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        this.f2143n = typedArrayD22.getBoolean(32, false);
        this.f2144p = (int) Math.ceil(typedArrayD22.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayD22.recycle();
        setChipDrawable(aVar);
        aVar.i(getElevation());
        TypedArray typedArrayD32 = p1.m.d(context2, attributeSet, iArr, com.kvenjoy.kdraw.R.attr.chipStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
        }
        zHasValue = typedArrayD32.hasValue(37);
        typedArrayD32.recycle();
        this.f2145q = new b(this);
        g();
        if (!zHasValue) {
        }
        setChecked(this.f2139j);
        setText(aVar.F);
        setEllipsize(aVar.D0);
        j();
        if (!this.f2135e.E0) {
        }
        setGravity(8388627);
        i();
        if (this.f2143n) {
        }
        this.o = getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f2147s;
        rectF.setEmpty();
        if (e() && this.f2137h != null) {
            com.google.android.material.chip.a aVar = this.f2135e;
            Rect bounds = aVar.getBounds();
            rectF.setEmpty();
            if (aVar.S()) {
                float f = aVar.f2164e0 + aVar.f2163d0 + aVar.P + aVar.f2162c0 + aVar.f2161b0;
                if (a0.b.b(aVar) == 0) {
                    float f5 = bounds.right;
                    rectF.right = f5;
                    rectF.left = f5 - f;
                } else {
                    float f6 = bounds.left;
                    rectF.left = f6;
                    rectF.right = f6 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    private s1.d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.f2171l0.f;
        }
        return null;
    }

    public final void d(int i5) {
        this.f2144p = i5;
        if (!this.f2143n) {
            InsetDrawable insetDrawable = this.f;
            if (insetDrawable == null) {
                int[] iArr = t1.a.f4944a;
                h();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = t1.a.f4944a;
                    h();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i5 - ((int) this.f2135e.A));
        int iMax2 = Math.max(0, i5 - this.f2135e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f;
            if (insetDrawable2 == null) {
                int[] iArr3 = t1.a.f4944a;
                h();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = t1.a.f4944a;
                    h();
                    return;
                }
                return;
            }
        }
        int i6 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i7 = iMax > 0 ? iMax / 2 : 0;
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            if (rect.top == i7 && rect.bottom == i7 && rect.left == i6 && rect.right == i6) {
                int[] iArr5 = t1.a.f4944a;
                h();
                return;
            }
        }
        if (getMinHeight() != i5) {
            setMinHeight(i5);
        }
        if (getMinWidth() != i5) {
            setMinWidth(i5);
        }
        this.f = new InsetDrawable((Drawable) this.f2135e, i6, i7, i6, i7);
        int[] iArr6 = t1.a.f4944a;
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        Field declaredField;
        boolean z5;
        boolean z6;
        int action = motionEvent.getAction();
        b bVar = this.f2145q;
        if (action == 10) {
            try {
                declaredField = m0.a.class.getDeclaredField("m");
                declaredField.setAccessible(true);
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e5) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e5);
            }
            if (((Integer) declaredField.get(bVar)).intValue() != Integer.MIN_VALUE) {
                Method declaredMethod = m0.a.class.getDeclaredMethod("u", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(bVar, Integer.MIN_VALUE);
                z5 = true;
            } else {
                z5 = false;
            }
        }
        if (!z5) {
            AccessibilityManager accessibilityManager = bVar.f3839h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action2 = motionEvent.getAction();
                if (action2 == 7 || action2 == 9) {
                    int iV = bVar.v(motionEvent.getX(), motionEvent.getY());
                    bVar.u(iV);
                    if (iV != Integer.MIN_VALUE) {
                        z6 = true;
                    }
                } else {
                    if (action2 == 10 && bVar.f3844m != Integer.MIN_VALUE) {
                        bVar.u(Integer.MIN_VALUE);
                        z6 = true;
                    }
                    z6 = false;
                }
                if (z6) {
                }
            } else {
                z6 = false;
                if (z6 && !super.dispatchHoverEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar = this.f2145q;
        bVar.getClass();
        boolean zM = false;
        int i5 = 0;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i6 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i6 = 33;
                                } else if (keyCode == 21) {
                                    i6 = 17;
                                } else if (keyCode != 22) {
                                    i6 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z5 = false;
                                while (i5 < repeatCount && bVar.m(i6, null)) {
                                    i5++;
                                    z5 = true;
                                }
                                zM = z5;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                int i7 = bVar.f3843l;
                                if (i7 != Integer.MIN_VALUE) {
                                    bVar.o(i7, 16);
                                }
                                zM = true;
                            }
                            break;
                    }
                }
            } else if (keyEvent.hasNoModifiers()) {
                zM = bVar.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zM = bVar.m(1, null);
            }
        }
        if (!zM || bVar.f3843l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public final boolean e() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            Object objB = aVar.M;
            if (objB == null) {
                objB = null;
            } else if (objB instanceof e) {
                objB = ((e) objB).b();
            }
            if (objB != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        com.google.android.material.chip.a aVar = this.f2135e;
        return aVar != null && aVar.R;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.U;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.f2183z;
        }
        return null;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.f2164e0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getChipIcon() {
        Object objB;
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || (objB = aVar.H) == null) {
            return null;
        }
        if (objB instanceof e) {
            objB = ((e) objB).b();
        }
        return objB;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.J;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.I;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.X;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.D;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getCloseIcon() {
        Object objB;
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || (objB = aVar.M) == null) {
            return null;
        }
        if (objB instanceof e) {
            objB = ((e) objB).b();
        }
        return objB;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.f2163d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.f2162c0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.O;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.D0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        b bVar = this.f2145q;
        if (bVar.f3843l == 1 || bVar.f3842k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public y0.g getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.W;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.Y;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.E;
        }
        return null;
    }

    public i getShapeAppearanceModel() {
        return this.f2135e.f5220a.f5240a;
    }

    public y0.g getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.V;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.f2161b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            return aVar.f2160a0;
        }
        return 0.0f;
    }

    public final void h() {
        this.f2136g = new RippleDrawable(t1.a.b(this.f2135e.E), getBackgroundDrawable(), null);
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar.A0) {
            aVar.A0 = false;
            aVar.B0 = null;
            aVar.onStateChange(aVar.getState());
        }
        RippleDrawable rippleDrawable = this.f2136g;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        setBackground(rippleDrawable);
        i();
    }

    public void setCheckableResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.w(aVar.f2165f0.getResources().getBoolean(i5));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null) {
            this.f2139j = z5;
            return;
        }
        if (aVar.R) {
            boolean zIsChecked = isChecked();
            super.setChecked(z5);
            if (zIsChecked == z5 || (onCheckedChangeListener = this.f2138i) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z5);
        }
    }

    public void setCheckedIconResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.x(d.a.c(aVar.f2165f0, i5));
        }
    }

    public void setCheckedIconTintResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.y(d.a.b(aVar.f2165f0, i5));
        }
    }

    public void setCheckedIconVisible(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.z(aVar.f2165f0.getResources().getBoolean(i5));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || aVar.f2183z == colorStateList) {
            return;
        }
        aVar.f2183z = colorStateList;
        aVar.onStateChange(aVar.getState());
    }

    public void setChipBackgroundColorResource(int i5) {
        ColorStateList colorStateListB;
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || aVar.f2183z == (colorStateListB = d.a.b(aVar.f2165f0, i5))) {
            return;
        }
        aVar.f2183z = colorStateListB;
        aVar.onStateChange(aVar.getState());
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.A(aVar.f2165f0.getResources().getDimension(i5));
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f2135e;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.C0 = new WeakReference<>(null);
            }
            this.f2135e = aVar;
            aVar.E0 = false;
            aVar.C0 = new WeakReference<>(this);
            d(this.f2144p);
        }
    }

    public void setChipEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || aVar.f2164e0 == f) {
            return;
        }
        aVar.f2164e0 = f;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setChipEndPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            float dimension = aVar.f2165f0.getResources().getDimension(i5);
            if (aVar.f2164e0 != dimension) {
                aVar.f2164e0 = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    public void setChipIconResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.B(d.a.c(aVar.f2165f0, i5));
        }
    }

    public void setChipIconSizeResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.C(aVar.f2165f0.getResources().getDimension(i5));
        }
    }

    public void setChipIconTintResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.D(d.a.b(aVar.f2165f0, i5));
        }
    }

    public void setChipIconVisible(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.E(aVar.f2165f0.getResources().getBoolean(i5));
        }
    }

    public void setChipMinHeight(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || aVar.A == f) {
            return;
        }
        aVar.A = f;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setChipMinHeightResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            float dimension = aVar.f2165f0.getResources().getDimension(i5);
            if (aVar.A != dimension) {
                aVar.A = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    public void setChipStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || aVar.X == f) {
            return;
        }
        aVar.X = f;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setChipStartPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            float dimension = aVar.f2165f0.getResources().getDimension(i5);
            if (aVar.X != dimension) {
                aVar.X = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    public void setChipStrokeColorResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.F(d.a.b(aVar.f2165f0, i5));
        }
    }

    public void setChipStrokeWidthResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.G(aVar.f2165f0.getResources().getDimension(i5));
        }
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || aVar.Q == charSequence) {
            return;
        }
        String str = e0.a.f3013d;
        Locale locale = Locale.getDefault();
        int i5 = e0.e.f3035a;
        e0.a aVar2 = TextUtils.getLayoutDirectionFromLocale(locale) == 1 ? e0.a.f3015g : e0.a.f;
        aVar.Q = aVar2.c(charSequence, aVar2.f3018c);
        aVar.invalidateSelf();
    }

    public void setCloseIconEndPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.I(aVar.f2165f0.getResources().getDimension(i5));
        }
    }

    public void setCloseIconResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.H(d.a.c(aVar.f2165f0, i5));
        }
        g();
    }

    public void setCloseIconSizeResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.J(aVar.f2165f0.getResources().getDimension(i5));
        }
    }

    public void setCloseIconStartPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.K(aVar.f2165f0.getResources().getDimension(i5));
        }
    }

    public void setCloseIconTintResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.L(d.a.b(aVar.f2165f0, i5));
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f2135e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.D0 = truncateAt;
        }
    }

    public void setHideMotionSpec(y0.g gVar) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.W = gVar;
        }
    }

    public void setHideMotionSpecResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.W = y0.g.b(aVar.f2165f0, i5);
        }
    }

    public void setIconEndPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.N(aVar.f2165f0.getResources().getDimension(i5));
        }
    }

    public void setIconStartPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.O(aVar.f2165f0.getResources().getDimension(i5));
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.P(colorStateList);
        }
        if (this.f2135e.A0) {
            return;
        }
        h();
    }

    public void setRippleColorResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.P(d.a.b(aVar.f2165f0, i5));
            if (this.f2135e.A0) {
                return;
            }
            h();
        }
    }

    public void setShowMotionSpec(y0.g gVar) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.V = gVar;
        }
    }

    public void setShowMotionSpecResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.V = y0.g.b(aVar.f2165f0, i5);
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = GcodePreprocessorUtils.EMPTY;
        }
        super.setText(aVar.E0 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f2135e;
        if (aVar2 == null || TextUtils.equals(aVar2.F, charSequence)) {
            return;
        }
        aVar2.F = charSequence;
        aVar2.f2171l0.f4284d = true;
        aVar2.invalidateSelf();
        aVar2.u();
    }

    public void setTextEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || aVar.f2161b0 == f) {
            return;
        }
        aVar.f2161b0 = f;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setTextEndPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            float dimension = aVar.f2165f0.getResources().getDimension(i5);
            if (aVar.f2161b0 != dimension) {
                aVar.f2161b0 = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    public void setTextStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar == null || aVar.f2160a0 == f) {
            return;
        }
        aVar.f2160a0 = f;
        aVar.invalidateSelf();
        aVar.u();
    }

    public void setTextStartPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            float dimension = aVar.f2165f0.getResources().getDimension(i5);
            if (aVar.f2160a0 != dimension) {
                aVar.f2160a0 = dimension;
                aVar.invalidateSelf();
                aVar.u();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i5;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f2135e;
        boolean zV = false;
        if (aVar != null && com.google.android.material.chip.a.t(aVar.M)) {
            com.google.android.material.chip.a aVar2 = this.f2135e;
            ?? IsEnabled = isEnabled();
            int i6 = IsEnabled;
            if (this.f2142m) {
                i6 = IsEnabled + 1;
            }
            int i7 = i6;
            if (this.f2141l) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (this.f2140k) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (isChecked()) {
                i9 = i8 + 1;
            }
            int[] iArr = new int[i9];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (this.f2142m) {
                iArr[i5] = 16842908;
                i5++;
            }
            if (this.f2141l) {
                iArr[i5] = 16843623;
                i5++;
            }
            if (this.f2140k) {
                iArr[i5] = 16842919;
                i5++;
            }
            if (isChecked()) {
                iArr[i5] = 16842913;
            }
            if (!Arrays.equals(aVar2.f2184z0, iArr)) {
                aVar2.f2184z0 = iArr;
                if (aVar2.S()) {
                    zV = aVar2.v(aVar2.getState(), iArr);
                }
            }
        }
        if (zV) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        b bVar;
        boolean z5;
        if (e()) {
            com.google.android.material.chip.a aVar = this.f2135e;
            if (aVar != null && aVar.L) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && this.f2137h != null) {
                bVar = this.f2145q;
            }
        } else {
            bVar = null;
        }
        p.n(this, bVar);
    }

    public final void i() {
        com.google.android.material.chip.a aVar;
        if (!TextUtils.isEmpty(getText()) && (aVar = this.f2135e) != null) {
            int iQ = (int) (aVar.q() + aVar.f2164e0 + aVar.f2161b0);
            com.google.android.material.chip.a aVar2 = this.f2135e;
            int iP = (int) (aVar2.p() + aVar2.X + aVar2.f2160a0);
            if (this.f != null) {
                Rect rect = new Rect();
                this.f.getPadding(rect);
                iP += rect.left;
                iQ += rect.right;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            setPaddingRelative(iP, paddingTop, iQ, paddingBottom);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z5, int i5, Rect rect) {
        super.onFocusChanged(z5, i5, rect);
        b bVar = this.f2145q;
        int i6 = bVar.f3843l;
        if (i6 != Integer.MIN_VALUE) {
            bVar.j(i6);
        }
        if (z5) {
            bVar.m(i5, rect);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        int i5;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!f() && !isClickable()) {
            str = "android.view.View";
        } else if (f()) {
            str = "android.widget.CompoundButton";
        } else {
            str = "android.widget.Button";
        }
        accessibilityNodeInfo.setClassName(str);
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            int iIntValue = -1;
            if (chipGroup.f4256d) {
                i5 = 0;
                for (int i6 = 0; i6 < chipGroup.getChildCount(); i6++) {
                    if (chipGroup.getChildAt(i6) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i6)) == this) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                i5 = -1;
            } else {
                i5 = -1;
            }
            Object tag = getTag(com.kvenjoy.kdraw.R.id.row_index_key);
            if (tag instanceof Integer) {
                iIntValue = ((Integer) tag).intValue();
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) d.b.a(iIntValue, 1, i5, 1, isChecked()).f3359a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L25;
     */
    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f2140k) {
                        if (!zContains) {
                            setCloseIconPressed(false);
                        }
                        z5 = true;
                    }
                }
                z5 = false;
            } else {
                if (this.f2140k) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f2137h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.f2145q.t(1, 1);
                    z5 = true;
                }
                setCloseIconPressed(false);
            }
            z5 = false;
            setCloseIconPressed(false);
        } else {
            if (zContains) {
                setCloseIconPressed(true);
                z5 = true;
            }
            z5 = false;
        }
        if (z5 || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i5) {
        super.setMaxWidth(i5);
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.F0 = i5;
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            Context context2 = aVar.f2165f0;
            aVar.f2171l0.b(new s1.d(context2, i5), context2);
        }
        j();
    }

    public void setTextAppearance(s1.d dVar) {
        com.google.android.material.chip.a aVar = this.f2135e;
        if (aVar != null) {
            aVar.f2171l0.b(dVar, aVar.f2165f0);
        }
        j();
    }
}
