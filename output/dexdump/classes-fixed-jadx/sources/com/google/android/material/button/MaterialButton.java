package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.f;
import g0.p;
import g0.v;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p1.n;
import v1.i;
import v1.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class MaterialButton extends f implements Checkable, m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f2099q = {R.attr.state_checkable};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f2100r = {R.attr.state_checked};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f1.a f2101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet<a> f2102e;
    public b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f2103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f2104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f2105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2108l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2109m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2110n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2111p;

    public interface a {
        void a(MaterialButton materialButton, boolean z5);
    }

    public interface b {
    }

    public static class c extends l0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2112d;

        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new c[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            parcel.writeInt(this.f2112d ? 1 : 0);
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.f2112d = parcel.readInt() == 1;
        }
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public Drawable getIcon() {
        return this.f2105i;
    }

    public int getIconGravity() {
        return this.f2111p;
    }

    public int getIconPadding() {
        return this.f2109m;
    }

    public int getIconSize() {
        return this.f2106j;
    }

    public ColorStateList getIconTint() {
        return this.f2104h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f2103g;
    }

    public int getInsetBottom() {
        return this.f2101d.f;
    }

    public int getInsetTop() {
        return this.f2101d.f3150e;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f2110n;
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f2112d = this.f2110n;
        return cVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        d(i5, i6);
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        super.onTextChanged(charSequence, i5, i6, i7);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundResource(int i5) {
        setBackgroundDrawable(i5 != 0 ? d.a.c(getContext(), i5) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        f1.a aVar = this.f2101d;
        if ((aVar != null && aVar.f3160q) && isEnabled() && this.f2110n != z5) {
            this.f2110n = z5;
            refreshDrawableState();
            if (this.o) {
                return;
            }
            this.o = true;
            Iterator<a> it = this.f2102e.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.f2110n);
            }
            this.o = false;
        }
    }

    public void setCornerRadiusResource(int i5) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i5));
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f2105i != drawable) {
            this.f2105i = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i5) {
        if (this.f2111p != i5) {
            this.f2111p = i5;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i5) {
        if (this.f2109m != i5) {
            this.f2109m = i5;
            setCompoundDrawablePadding(i5);
        }
    }

    public void setIconResource(int i5) {
        setIcon(i5 != 0 ? d.a.c(getContext(), i5) : null);
    }

    public void setIconSize(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f2106j != i5) {
            this.f2106j = i5;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f2104h != colorStateList) {
            this.f2104h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f2103g != mode) {
            this.f2103g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i5) {
        setIconTint(d.a.b(getContext(), i5));
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f = bVar;
    }

    public void setRippleColorResource(int i5) {
        if (a()) {
            setRippleColor(d.a.b(getContext(), i5));
        }
    }

    @Override // v1.m
    public void setShapeAppearanceModel(i iVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f2101d.c(iVar);
    }

    public void setStrokeColorResource(int i5) {
        if (a()) {
            setStrokeColor(d.a.b(getContext(), i5));
        }
    }

    public void setStrokeWidthResource(int i5) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i5));
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f2110n);
    }

    private String getA11yClassName() {
        f1.a aVar = this.f2101d;
        return (aVar != null && aVar.f3160q ? CompoundButton.class : Button.class).getName();
    }

    public final boolean a() {
        f1.a aVar = this.f2101d;
        return (aVar == null || aVar.o) ? false : true;
    }

    public final void b() {
        int i5 = this.f2111p;
        if (i5 == 1 || i5 == 2) {
            setCompoundDrawablesRelative(this.f2105i, null, null, null);
            return;
        }
        if (i5 == 3 || i5 == 4) {
            setCompoundDrawablesRelative(null, null, this.f2105i, null);
            return;
        }
        if (i5 == 16 || i5 == 32) {
            setCompoundDrawablesRelative(null, this.f2105i, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(boolean z5) {
        Drawable drawable = this.f2105i;
        if (drawable != null) {
            Drawable drawableMutate = a0.b.g(drawable).mutate();
            this.f2105i = drawableMutate;
            drawableMutate.setTintList(this.f2104h);
            PorterDuff.Mode mode = this.f2103g;
            if (mode != null) {
                this.f2105i.setTintMode(mode);
            }
            int intrinsicWidth = this.f2106j;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f2105i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f2106j;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f2105i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f2105i;
            int i5 = this.f2107k;
            int i6 = this.f2108l;
            drawable2.setBounds(i5, i6, intrinsicWidth + i5, intrinsicHeight + i6);
        }
        if (z5) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z6 = false;
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i7 = this.f2111p;
        if (!(i7 == 1 || i7 == 2) || drawable3 == this.f2105i) {
            if (!(i7 == 3 || i7 == 4) || drawable5 == this.f2105i) {
                if ((i7 == 16 || i7 == 32) && drawable4 != this.f2105i) {
                    z6 = true;
                }
            }
        }
        if (z6) {
            b();
        }
    }

    public final void d(int i5, int i6) {
        if (this.f2105i == null || getLayout() == null) {
            return;
        }
        int i7 = this.f2111p;
        if (!(i7 == 1 || i7 == 2)) {
            if (!(i7 == 3 || i7 == 4)) {
                if (i7 != 16 && i7 != 32) {
                    z = false;
                }
                if (z) {
                    this.f2107k = 0;
                    if (i7 == 16) {
                        this.f2108l = 0;
                        c(false);
                        return;
                    }
                    int intrinsicHeight = this.f2106j;
                    if (intrinsicHeight == 0) {
                        intrinsicHeight = this.f2105i.getIntrinsicHeight();
                    }
                    int textHeight = (((((i6 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f2109m) - getPaddingBottom()) / 2;
                    if (this.f2108l != textHeight) {
                        this.f2108l = textHeight;
                        c(false);
                    }
                    return;
                }
                return;
            }
        }
        this.f2108l = 0;
        if (i7 == 1 || i7 == 3) {
            this.f2107k = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.f2106j;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f2105i.getIntrinsicWidth();
        }
        int textWidth = i5 - getTextWidth();
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        int paddingEnd = ((((textWidth - getPaddingEnd()) - intrinsicWidth) - this.f2109m) - getPaddingStart()) / 2;
        if ((getLayoutDirection() == 1) != (this.f2111p == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f2107k != paddingEnd) {
            this.f2107k = paddingEnd;
            c(false);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i5 + 2);
        f1.a aVar = this.f2101d;
        if (aVar != null && aVar.f3160q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2099q);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2100r);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f3800a);
        setChecked(cVar.f2112d);
    }

    public void setInsetBottom(int i5) {
        f1.a aVar = this.f2101d;
        aVar.d(aVar.f3150e, i5);
    }

    public void setInsetTop(int i5) {
        f1.a aVar = this.f2101d;
        aVar.d(i5, aVar.f);
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        b bVar = this.f;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z5);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(z1.a.a(context, attributeSet, com.kvenjoy.kdraw.R.attr.materialButtonStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Button), attributeSet, com.kvenjoy.kdraw.R.attr.materialButtonStyle);
        this.f2102e = new LinkedHashSet<>();
        this.f2110n = false;
        this.o = false;
        Context context2 = getContext();
        TypedArray typedArrayD = p1.m.d(context2, attributeSet, v.a.f5200u, com.kvenjoy.kdraw.R.attr.materialButtonStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f2109m = typedArrayD.getDimensionPixelSize(12, 0);
        this.f2103g = n.c(typedArrayD.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.f2104h = s1.c.a(getContext(), typedArrayD, 14);
        this.f2105i = s1.c.c(getContext(), typedArrayD, 10);
        this.f2111p = typedArrayD.getInteger(11, 1);
        this.f2106j = typedArrayD.getDimensionPixelSize(13, 0);
        v1.a aVar = new v1.a(0);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, v.a.A, com.kvenjoy.kdraw.R.attr.materialButtonStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Button);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        f1.a aVar2 = new f1.a(this, new i(i.a(context2, resourceId, resourceId2, aVar)));
        this.f2101d = aVar2;
        aVar2.f3148c = typedArrayD.getDimensionPixelOffset(1, 0);
        aVar2.f3149d = typedArrayD.getDimensionPixelOffset(2, 0);
        aVar2.f3150e = typedArrayD.getDimensionPixelOffset(3, 0);
        aVar2.f = typedArrayD.getDimensionPixelOffset(4, 0);
        if (typedArrayD.hasValue(8)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(8, -1);
            aVar2.f3151g = dimensionPixelSize;
            aVar2.c(aVar2.f3147b.d(dimensionPixelSize));
            aVar2.f3159p = true;
        }
        aVar2.f3152h = typedArrayD.getDimensionPixelSize(20, 0);
        aVar2.f3153i = n.c(typedArrayD.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        aVar2.f3154j = s1.c.a(getContext(), typedArrayD, 6);
        aVar2.f3155k = s1.c.a(getContext(), typedArrayD, 19);
        aVar2.f3156l = s1.c.a(getContext(), typedArrayD, 16);
        aVar2.f3160q = typedArrayD.getBoolean(5, false);
        aVar2.f3162s = typedArrayD.getDimensionPixelSize(9, 0);
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(0)) {
            aVar2.o = true;
            setSupportBackgroundTintList(aVar2.f3154j);
            setSupportBackgroundTintMode(aVar2.f3153i);
        } else {
            aVar2.e();
        }
        setPaddingRelative(paddingStart + aVar2.f3148c, paddingTop + aVar2.f3150e, paddingEnd + aVar2.f3149d, paddingBottom + aVar2.f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f2109m);
        c(this.f2105i != null);
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f2101d.f3151g;
        }
        return 0;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f2101d.f3156l;
        }
        return null;
    }

    public i getShapeAppearanceModel() {
        if (a()) {
            return this.f2101d.f3147b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f2101d.f3155k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f2101d.f3152h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.f
    public ColorStateList getSupportBackgroundTintList() {
        if (a()) {
            return this.f2101d.f3154j;
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (a()) {
            return this.f2101d.f3153i;
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            c.a.m0(this, this.f2101d.b(false));
        }
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z5;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        f1.a aVar = this.f2101d;
        if (aVar != null && aVar.f3160q) {
            z5 = true;
        } else {
            z5 = false;
        }
        accessibilityNodeInfo.setCheckable(z5);
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        f1.a aVar;
        super.onLayout(z5, i5, i6, i7, i8);
        if (Build.VERSION.SDK_INT == 21 && (aVar = this.f2101d) != null) {
            int i9 = i8 - i6;
            int i10 = i7 - i5;
            v1.f fVar = aVar.f3157m;
            if (fVar != null) {
                fVar.setBounds(aVar.f3148c, aVar.f3150e, i10 - aVar.f3149d, i9 - aVar.f);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i5) {
        if (a()) {
            f1.a aVar = this.f2101d;
            if (aVar.b(false) != null) {
                aVar.b(false).setTint(i5);
                return;
            }
            return;
        }
        super.setBackgroundColor(i5);
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (a()) {
            if (drawable != getBackground()) {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                f1.a aVar = this.f2101d;
                aVar.o = true;
                ColorStateList colorStateList = aVar.f3154j;
                MaterialButton materialButton = aVar.f3146a;
                materialButton.setSupportBackgroundTintList(colorStateList);
                materialButton.setSupportBackgroundTintMode(aVar.f3153i);
            } else {
                getBackground().setState(drawable.getState());
                return;
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setCheckable(boolean z5) {
        if (a()) {
            this.f2101d.f3160q = z5;
        }
    }

    public void setCornerRadius(int i5) {
        if (a()) {
            f1.a aVar = this.f2101d;
            if (!aVar.f3159p || aVar.f3151g != i5) {
                aVar.f3151g = i5;
                aVar.f3159p = true;
                aVar.c(aVar.f3147b.d(i5));
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (a()) {
            this.f2101d.b(false).i(f);
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            f1.a aVar = this.f2101d;
            if (aVar.f3156l != colorStateList) {
                aVar.f3156l = colorStateList;
                MaterialButton materialButton = aVar.f3146a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(t1.a.b(colorStateList));
                }
            }
        }
    }

    public void setShouldDrawSurfaceColorStroke(boolean z5) {
        if (a()) {
            f1.a aVar = this.f2101d;
            aVar.f3158n = z5;
            aVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            f1.a aVar = this.f2101d;
            if (aVar.f3155k != colorStateList) {
                aVar.f3155k = colorStateList;
                aVar.f();
            }
        }
    }

    public void setStrokeWidth(int i5) {
        if (a()) {
            f1.a aVar = this.f2101d;
            if (aVar.f3152h != i5) {
                aVar.f3152h = i5;
                aVar.f();
            }
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (a()) {
            f1.a aVar = this.f2101d;
            if (aVar.f3154j != colorStateList) {
                aVar.f3154j = colorStateList;
                if (aVar.b(false) != null) {
                    aVar.b(false).setTintList(aVar.f3154j);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintList(colorStateList);
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (a()) {
            f1.a aVar = this.f2101d;
            if (aVar.f3153i != mode) {
                aVar.f3153i = mode;
                if (aVar.b(false) != null && aVar.f3153i != null) {
                    aVar.b(false).setTintMode(aVar.f3153i);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintMode(mode);
    }
}
