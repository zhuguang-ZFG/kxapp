package h1;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.g;
import p1.m;
import s1.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f3362g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f3363e;
    public boolean f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f3363e == null) {
            int iE = c.a.E(this, com.kvenjoy.kdraw.R.attr.colorControlActivated);
            int iE2 = c.a.E(this, com.kvenjoy.kdraw.R.attr.colorSurface);
            int iE3 = c.a.E(this, com.kvenjoy.kdraw.R.attr.colorOnSurface);
            this.f3363e = new ColorStateList(f3362g, new int[]{c.a.S(iE2, iE, 1.0f), c.a.S(iE2, iE3, 0.54f), c.a.S(iE2, iE3, 0.38f), c.a.S(iE2, iE3, 0.38f)});
        }
        return this.f3363e;
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f = z5;
        setButtonTintList(z5 ? getMaterialThemeColorsTintList() : null);
    }

    public a(Context context, AttributeSet attributeSet) {
        super(z1.a.a(context, attributeSet, com.kvenjoy.kdraw.R.attr.checkboxStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, com.kvenjoy.kdraw.R.attr.checkboxStyle);
        Context context2 = getContext();
        TypedArray typedArrayD = m.d(context2, attributeSet, v.a.f5204y, com.kvenjoy.kdraw.R.attr.checkboxStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        if (typedArrayD.hasValue(0)) {
            setButtonTintList(c.a(context2, typedArrayD, 0));
        }
        this.f = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }
}
