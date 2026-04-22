package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.TextView;
import java.util.WeakHashMap;
import v1.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f2200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f2201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f2202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2203e;
    public final v1.i f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i5, v1.i iVar, Rect rect) {
        c.a.q(rect.left);
        c.a.q(rect.top);
        c.a.q(rect.right);
        c.a.q(rect.bottom);
        this.f2199a = rect;
        this.f2200b = colorStateList2;
        this.f2201c = colorStateList;
        this.f2202d = colorStateList3;
        this.f2203e = i5;
        this.f = iVar;
    }

    public static b a(Context context, int i5) {
        if (!(i5 != 0)) {
            throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i5, v.a.f5203x);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListA = s1.c.a(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListA2 = s1.c.a(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListA3 = s1.c.a(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        v1.i iVarA = v1.i.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new v1.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, iVarA, rect);
    }

    public final void b(TextView textView) {
        v1.f fVar = new v1.f();
        v1.f fVar2 = new v1.f();
        v1.i iVar = this.f;
        fVar.setShapeAppearanceModel(iVar);
        fVar2.setShapeAppearanceModel(iVar);
        fVar.j(this.f2201c);
        fVar.f5220a.f5249k = this.f2203e;
        fVar.invalidateSelf();
        f.b bVar = fVar.f5220a;
        ColorStateList colorStateList = bVar.f5243d;
        ColorStateList colorStateList2 = this.f2202d;
        if (colorStateList != colorStateList2) {
            bVar.f5243d = colorStateList2;
            fVar.onStateChange(fVar.getState());
        }
        ColorStateList colorStateList3 = this.f2200b;
        textView.setTextColor(colorStateList3);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList3.withAlpha(30), fVar, fVar2);
        Rect rect = this.f2199a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        textView.setBackground(insetDrawable);
    }
}
