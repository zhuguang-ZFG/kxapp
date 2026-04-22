package f1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.WeakHashMap;
import v1.f;
import v1.i;
import v1.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f3146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f3147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3150e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f3153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f3154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f3155k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f3156l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f3157m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3158n = false;
    public boolean o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3159p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3160q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RippleDrawable f3161r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3162s;

    public a(MaterialButton materialButton, i iVar) {
        this.f3146a = materialButton;
        this.f3147b = iVar;
    }

    public final m a() {
        RippleDrawable rippleDrawable = this.f3161r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (m) (this.f3161r.getNumberOfLayers() > 2 ? this.f3161r.getDrawable(2) : this.f3161r.getDrawable(1));
    }

    public final f b(boolean z5) {
        RippleDrawable rippleDrawable = this.f3161r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (f) ((LayerDrawable) ((InsetDrawable) this.f3161r.getDrawable(0)).getDrawable()).getDrawable(!z5 ? 1 : 0);
    }

    public final void f() {
        f fVarB = b(false);
        f fVarB2 = b(true);
        if (fVarB != null) {
            float f = this.f3152h;
            ColorStateList colorStateList = this.f3155k;
            fVarB.f5220a.f5249k = f;
            fVarB.invalidateSelf();
            f.b bVar = fVarB.f5220a;
            if (bVar.f5243d != colorStateList) {
                bVar.f5243d = colorStateList;
                fVarB.onStateChange(fVarB.getState());
            }
            if (fVarB2 != null) {
                float f5 = this.f3152h;
                int iE = this.f3158n ? c.a.E(this.f3146a, R.attr.colorSurface) : 0;
                fVarB2.f5220a.f5249k = f5;
                fVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iE);
                f.b bVar2 = fVarB2.f5220a;
                if (bVar2.f5243d != colorStateListValueOf) {
                    bVar2.f5243d = colorStateListValueOf;
                    fVarB2.onStateChange(fVarB2.getState());
                }
            }
        }
    }

    public final void c(i iVar) {
        this.f3147b = iVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(iVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(iVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(iVar);
        }
    }

    public final void d(int i5, int i6) {
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        MaterialButton materialButton = this.f3146a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i7 = this.f3150e;
        int i8 = this.f;
        this.f = i6;
        this.f3150e = i5;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i5) - i7, paddingEnd, (paddingBottom + i6) - i8);
    }

    public final void e() {
        f fVar = new f(this.f3147b);
        MaterialButton materialButton = this.f3146a;
        fVar.h(materialButton.getContext());
        fVar.setTintList(this.f3154j);
        PorterDuff.Mode mode = this.f3153i;
        if (mode != null) {
            fVar.setTintMode(mode);
        }
        float f = this.f3152h;
        ColorStateList colorStateList = this.f3155k;
        fVar.f5220a.f5249k = f;
        fVar.invalidateSelf();
        f.b bVar = fVar.f5220a;
        if (bVar.f5243d != colorStateList) {
            bVar.f5243d = colorStateList;
            fVar.onStateChange(fVar.getState());
        }
        f fVar2 = new f(this.f3147b);
        fVar2.setTint(0);
        float f5 = this.f3152h;
        int iE = this.f3158n ? c.a.E(materialButton, R.attr.colorSurface) : 0;
        fVar2.f5220a.f5249k = f5;
        fVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iE);
        f.b bVar2 = fVar2.f5220a;
        if (bVar2.f5243d != colorStateListValueOf) {
            bVar2.f5243d = colorStateListValueOf;
            fVar2.onStateChange(fVar2.getState());
        }
        f fVar3 = new f(this.f3147b);
        this.f3157m = fVar3;
        fVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(t1.a.b(this.f3156l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{fVar2, fVar}), this.f3148c, this.f3150e, this.f3149d, this.f), this.f3157m);
        this.f3161r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        f fVarB = b(false);
        if (fVarB != null) {
            fVarB.i(this.f3162s);
        }
    }
}
