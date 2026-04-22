package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f2207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f2209e;
    public final b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f2210g;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(s1.b.b(context, R.attr.materialCalendarStyle, g.class.getCanonicalName()), v.a.f5202w);
        this.f2205a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.f2210g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.f2206b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.f2207c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListA = s1.c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f2208d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f2209e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        new Paint().setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
