package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SwitchCompat;
import g0.p;
import g0.v;
import java.util.WeakHashMap;
import m1.a;
import p1.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SwitchMaterial extends SwitchCompat {
    public static final int[][] T = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final a P;
    public ColorStateList Q;
    public ColorStateList R;
    public boolean S;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        super(z1.a.a(context, attributeSet, com.kvenjoy.kdraw.R.attr.switchStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet, 0);
        Context context2 = getContext();
        this.P = new a(context2);
        TypedArray typedArrayD = m.d(context2, attributeSet, v.a.J, com.kvenjoy.kdraw.R.attr.switchStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        this.S = typedArrayD.getBoolean(0, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.R == null) {
            int iE = c.a.E(this, com.kvenjoy.kdraw.R.attr.colorSurface);
            int iE2 = c.a.E(this, com.kvenjoy.kdraw.R.attr.colorControlActivated);
            int iE3 = c.a.E(this, com.kvenjoy.kdraw.R.attr.colorOnSurface);
            this.R = new ColorStateList(T, new int[]{c.a.S(iE, iE2, 0.54f), c.a.S(iE, iE3, 0.32f), c.a.S(iE, iE2, 0.12f), c.a.S(iE, iE3, 0.12f)});
        }
        return this.R;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.S && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.S && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        ColorStateList materialThemeColorsTrackTintList;
        this.S = z5;
        if (z5) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            materialThemeColorsTrackTintList = getMaterialThemeColorsTrackTintList();
        } else {
            materialThemeColorsTrackTintList = null;
            setThumbTintList(null);
        }
        setTrackTintList(materialThemeColorsTrackTintList);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.Q == null) {
            int iE = c.a.E(this, com.kvenjoy.kdraw.R.attr.colorSurface);
            int iE2 = c.a.E(this, com.kvenjoy.kdraw.R.attr.colorControlActivated);
            float dimension = getResources().getDimension(com.kvenjoy.kdraw.R.dimen.mtrl_switch_thumb_elevation);
            a aVar = this.P;
            if (aVar.f3870a) {
                float elevation = 0.0f;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    elevation += ((View) parent).getElevation();
                }
                dimension += elevation;
            }
            int iA = aVar.a(dimension, iE);
            this.Q = new ColorStateList(T, new int[]{c.a.S(iE, iE2, 1.0f), iA, c.a.S(iE, iE2, 0.38f), iA});
        }
        return this.Q;
    }
}
