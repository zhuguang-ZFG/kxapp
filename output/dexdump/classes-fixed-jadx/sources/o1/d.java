package o1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;
import v1.f;
import v1.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends com.google.android.material.floatingactionbutton.d {

    public static class a extends f {
        public a(i iVar) {
            super(iVar);
        }

        @Override // v1.f, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    public d(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final float d() {
        return this.f2334x.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void g() {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void h() {
        p();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void i(int[] iArr) {
        float f;
        if (Build.VERSION.SDK_INT == 21) {
            FloatingActionButton floatingActionButton = this.f2334x;
            if (floatingActionButton.isEnabled()) {
                floatingActionButton.setElevation(this.f2320h);
                if (floatingActionButton.isPressed()) {
                    f = this.f2322j;
                } else if (floatingActionButton.isFocused() || floatingActionButton.isHovered()) {
                    f = this.f2321i;
                }
                floatingActionButton.setTranslationZ(f);
                return;
            }
            floatingActionButton.setElevation(0.0f);
            floatingActionButton.setTranslationZ(0.0f);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.material.floatingactionbutton.d
    public final void j(float f, float f5, float f6) {
        int i5 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.f2334x;
        if (i5 == 21) {
            floatingActionButton.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.F, q(f, f6));
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.G, q(f, f5));
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.H, q(f, f5));
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.I, q(f, f5));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L));
            if (i5 >= 22 && i5 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.d.E);
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.J, animatorSet);
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.K, q(0.0f, 0.0f));
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (n()) {
            p();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void l(ColorStateList colorStateList) {
        Drawable drawable = this.f2316c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(t1.a.b(colorStateList));
        } else {
            super.l(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void o() {
    }

    public final AnimatorSet q(float f, float f5) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.f2334x;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f5).setDuration(100L));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.d.E);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void e(Rect rect) {
        if (FloatingActionButton.this.f2297l) {
            super.e(rect);
            return;
        }
        boolean z5 = this.f;
        FloatingActionButton floatingActionButton = this.f2334x;
        int sizeDimension = !z5 || floatingActionButton.getSizeDimension() >= this.f2323k ? 0 : (this.f2323k - floatingActionButton.getSizeDimension()) / 2;
        rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final boolean n() {
        if (FloatingActionButton.this.f2297l) {
            return true;
        }
        return !(!this.f || this.f2334x.getSizeDimension() >= this.f2323k);
    }

    public final f r() {
        i iVar = this.f2314a;
        iVar.getClass();
        return new a(iVar);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i5) {
        Drawable layerDrawable;
        f fVarR = r();
        this.f2315b = fVarR;
        fVarR.setTintList(colorStateList);
        if (mode != null) {
            this.f2315b.setTintMode(mode);
        }
        f fVar = this.f2315b;
        FloatingActionButton floatingActionButton = this.f2334x;
        fVar.h(floatingActionButton.getContext());
        if (i5 > 0) {
            Context context = floatingActionButton.getContext();
            i iVar = this.f2314a;
            iVar.getClass();
            o1.a aVar = new o1.a(iVar);
            int iB = x.a.b(context, R.color.design_fab_stroke_top_outer_color);
            int iB2 = x.a.b(context, R.color.design_fab_stroke_top_inner_color);
            int iB3 = x.a.b(context, R.color.design_fab_stroke_end_inner_color);
            int iB4 = x.a.b(context, R.color.design_fab_stroke_end_outer_color);
            aVar.f4087i = iB;
            aVar.f4088j = iB2;
            aVar.f4089k = iB3;
            aVar.f4090l = iB4;
            float f = i5;
            if (aVar.f4086h != f) {
                aVar.f4086h = f;
                aVar.f4081b.setStrokeWidth(f * 1.3333f);
                aVar.f4092n = true;
                aVar.invalidateSelf();
            }
            if (colorStateList != null) {
                aVar.f4091m = colorStateList.getColorForState(aVar.getState(), aVar.f4091m);
            }
            aVar.f4093p = colorStateList;
            aVar.f4092n = true;
            aVar.invalidateSelf();
            this.f2317d = aVar;
            o1.a aVar2 = this.f2317d;
            aVar2.getClass();
            f fVar2 = this.f2315b;
            fVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{aVar2, fVar2});
        } else {
            this.f2317d = null;
            layerDrawable = this.f2315b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(t1.a.b(colorStateList2), layerDrawable, null);
        this.f2316c = rippleDrawable;
        this.f2318e = rippleDrawable;
    }
}
