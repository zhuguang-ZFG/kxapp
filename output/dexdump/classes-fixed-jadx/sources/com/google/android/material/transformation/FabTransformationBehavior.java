package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import j1.d;
import java.util.ArrayList;
import java.util.WeakHashMap;
import y0.g;
import y0.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f2489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f2490e;
    public final int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2492h;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f2493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f2494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f2495c;

        public a(boolean z5, View view, View view2) {
            this.f2493a = z5;
            this.f2494b = view;
            this.f2495c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f2493a) {
                return;
            }
            this.f2494b.setVisibility(4);
            View view = this.f2495c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.f2493a) {
                this.f2494b.setVisibility(0);
                View view = this.f2495c;
                view.setAlpha(0.0f);
                view.setVisibility(4);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f2496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public v.a f2497b;
    }

    public FabTransformationBehavior() {
        this.f2488c = new Rect();
        this.f2489d = new RectF();
        this.f2490e = new RectF();
        this.f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2488c = new Rect();
        this.f2489d = new RectF();
        this.f2490e = new RectF();
        this.f = new int[2];
    }

    public static Pair u(float f, float f5, boolean z5, b bVar) {
        h hVarD;
        g gVar;
        String str;
        if (f == 0.0f || f5 == 0.0f) {
            hVarD = bVar.f2496a.d("translationXLinear");
            gVar = bVar.f2496a;
            str = "translationYLinear";
        } else if ((!z5 || f5 >= 0.0f) && (z5 || f5 <= 0.0f)) {
            hVarD = bVar.f2496a.d("translationXCurveDownwards");
            gVar = bVar.f2496a;
            str = "translationYCurveDownwards";
        } else {
            hVarD = bVar.f2496a.d("translationXCurveUpwards");
            gVar = bVar.f2496a;
            str = "translationYCurveUpwards";
        }
        return new Pair(hVarD, gVar.d(str));
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean b(View view, View view2) {
        int expandedComponentIdHint;
        if (view.getVisibility() != 8) {
            return (view2 instanceof FloatingActionButton) && ((expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint()) == 0 || expandedComponentIdHint == view.getId());
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        if (fVar.f1145h == 0) {
            fVar.f1145h = 80;
        }
    }

    public final void y(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b z(Context context, boolean z5);

    public static float x(b bVar, h hVar, float f) {
        long j5 = hVar.f6071a;
        h hVarD = bVar.f2496a.d("expansion");
        float interpolation = hVar.b().getInterpolation((((hVarD.f6071a + hVarD.f6072b) + 17) - j5) / hVar.f6072b);
        LinearInterpolator linearInterpolator = y0.a.f6057a;
        return androidx.activity.b.g(0.0f, f, interpolation, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a7  */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet t(View view, View view2, boolean z5, boolean z6) {
        ObjectAnimator objectAnimatorOfFloat;
        ArrayList arrayList;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        float f;
        ArrayList arrayList2;
        boolean z7;
        ArrayList arrayList3;
        b bVar;
        AnimatorSet animatorSetA;
        ArrayList arrayList4;
        boolean z8;
        ObjectAnimator objectAnimatorOfInt;
        b bVar2;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt2;
        b bVarZ = z(view2.getContext(), z5);
        if (z5) {
            this.f2491g = view.getTranslationX();
            this.f2492h = view.getTranslationY();
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        float elevation = view2.getElevation() - view.getElevation();
        if (z5) {
            if (!z6) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        bVarZ.f2496a.d("elevation").a(objectAnimatorOfFloat);
        arrayList5.add(objectAnimatorOfFloat);
        RectF rectF = this.f2489d;
        float fV = v(view, view2, bVarZ.f2497b);
        float fW = w(view, view2, bVarZ.f2497b);
        Pair pairU = u(fV, fW, z5, bVarZ);
        h hVar = (h) pairU.first;
        h hVar2 = (h) pairU.second;
        RectF rectF2 = this.f2490e;
        Rect rect = this.f2488c;
        if (z5) {
            if (!z6) {
                view2.setTranslationX(-fV);
                view2.setTranslationY(-fW);
            }
            arrayList = arrayList6;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fX = x(bVarZ, hVar, -fV);
            float fX2 = x(bVarZ, hVar2, -fW);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            y(view2, rectF2);
            rectF2.offset(fX, fX2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            arrayList = arrayList6;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fV);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fW);
        }
        hVar.a(objectAnimatorOfFloat2);
        hVar2.a(objectAnimatorOfFloat3);
        arrayList5.add(objectAnimatorOfFloat2);
        arrayList5.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fV2 = v(view, view2, bVarZ.f2497b);
        float fW2 = w(view, view2, bVarZ.f2497b);
        Pair pairU2 = u(fV2, fW2, z5, bVarZ);
        h hVar3 = (h) pairU2.first;
        h hVar4 = (h) pairU2.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        fArr[0] = z5 ? fV2 : this.f2491g;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        fArr2[0] = z5 ? fW2 : this.f2492h;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        hVar3.a(objectAnimatorOfFloat7);
        hVar4.a(objectAnimatorOfFloat8);
        arrayList5.add(objectAnimatorOfFloat7);
        arrayList5.add(objectAnimatorOfFloat8);
        boolean z9 = view2 instanceof d;
        if (z9 && (view instanceof ImageView)) {
            d dVar = (d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z5) {
                    if (!z6) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, y0.d.f6064a, 0);
                    f = fWidth;
                } else {
                    f = fWidth;
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, y0.d.f6064a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new com.google.android.material.transformation.a(view2));
                bVarZ.f2496a.d("iconFade").a(objectAnimatorOfInt2);
                arrayList5.add(objectAnimatorOfInt2);
                com.google.android.material.transformation.b bVar3 = new com.google.android.material.transformation.b(dVar, drawable);
                arrayList2 = arrayList;
                arrayList2.add(bVar3);
            }
        } else {
            f = fWidth;
            arrayList2 = arrayList;
        }
        if (z9) {
            d dVar2 = (d) view2;
            v.a aVar = bVarZ.f2497b;
            y(view, rectF);
            rectF.offset(this.f2491g, this.f2492h);
            y(view2, rectF2);
            rectF2.offset(-v(view, view2, aVar), 0.0f);
            float fCenterX = rectF.centerX() - rectF2.left;
            v.a aVar2 = bVarZ.f2497b;
            y(view, rectF);
            rectF.offset(this.f2491g, this.f2492h);
            y(view2, rectF2);
            rectF2.offset(0.0f, -w(view, view2, aVar2));
            float fCenterY = rectF.centerY() - rectF2.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (floatingActionButton.isLaidOut()) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.l(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            h hVarD = bVarZ.f2496a.d("expansion");
            if (z5) {
                if (!z6) {
                    dVar2.setRevealInfo(new d.C0049d(fCenterX, fCenterY, fWidth2));
                }
                if (z6) {
                    fWidth2 = dVar2.getRevealInfo().f3494c;
                }
                double d5 = 0.0f - fCenterX;
                double d6 = 0.0f - fCenterY;
                z7 = z9;
                arrayList3 = arrayList2;
                float fHypot = (float) Math.hypot(d5, d6);
                double d7 = f - fCenterX;
                float fHypot2 = (float) Math.hypot(d7, d6);
                double d8 = fHeight - fCenterY;
                float fHypot3 = (float) Math.hypot(d7, d8);
                float fHypot4 = (float) Math.hypot(d5, d8);
                if (fHypot <= fHypot2 || fHypot <= fHypot3 || fHypot <= fHypot4) {
                    fHypot = (fHypot2 <= fHypot3 || fHypot2 <= fHypot4) ? fHypot3 > fHypot4 ? fHypot3 : fHypot4 : fHypot2;
                }
                animatorSetA = j1.b.a(dVar2, fCenterX, fCenterY, fHypot);
                animatorSetA.addListener(new c(dVar2));
                long j5 = hVarD.f6071a;
                int i5 = (int) fCenterX;
                int i6 = (int) fCenterY;
                if (j5 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i5, i6, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j5);
                    arrayList5.add(animatorCreateCircularReveal);
                }
                bVar = bVarZ;
            } else {
                z7 = z9;
                arrayList3 = arrayList2;
                float f5 = dVar2.getRevealInfo().f3494c;
                AnimatorSet animatorSetA2 = j1.b.a(dVar2, fCenterX, fCenterY, fWidth2);
                long j6 = hVarD.f6071a;
                int i7 = (int) fCenterX;
                int i8 = (int) fCenterY;
                if (j6 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i7, i8, f5, f5);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j6);
                    arrayList5.add(animatorCreateCircularReveal2);
                }
                b bVar4 = bVarZ;
                n.h<String, h> hVar5 = bVar4.f2496a.f6069a;
                int i9 = hVar5.f3928d;
                long jMax = 0;
                int i10 = 0;
                while (i10 < i9) {
                    h hVarJ = hVar5.j(i10);
                    jMax = Math.max(jMax, hVarJ.f6071a + hVarJ.f6072b);
                    i10++;
                    hVar5 = hVar5;
                    i9 = i9;
                    animatorSetA2 = animatorSetA2;
                    bVar4 = bVar4;
                }
                bVar = bVar4;
                AnimatorSet animatorSet = animatorSetA2;
                long j7 = hVarD.f6071a + hVarD.f6072b;
                if (j7 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i7, i8, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j7);
                    animatorCreateCircularReveal3.setDuration(jMax - j7);
                    arrayList5.add(animatorCreateCircularReveal3);
                }
                animatorSetA = animatorSet;
            }
            hVarD.a(animatorSetA);
            arrayList5.add(animatorSetA);
            arrayList4 = arrayList3;
            arrayList4.add(new j1.a(dVar2));
        } else {
            bVar = bVarZ;
            z7 = z9;
            arrayList4 = arrayList2;
        }
        if (z7) {
            d dVar3 = (d) view2;
            WeakHashMap<View, v> weakHashMap2 = p.f3208a;
            ColorStateList backgroundTintList = view.getBackgroundTintList();
            int colorForState = backgroundTintList != null ? backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor()) : 0;
            int i11 = 16777215 & colorForState;
            z8 = z5;
            if (z8) {
                if (!z6) {
                    dVar3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar3, d.c.f3491a, i11);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar3, d.c.f3491a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(y0.b.f6062a);
            bVar2 = bVar;
            bVar2.f2496a.d("color").a(objectAnimatorOfInt);
            arrayList5.add(objectAnimatorOfInt);
        } else {
            z8 = z5;
            bVar2 = bVar;
        }
        boolean z10 = view2 instanceof ViewGroup;
        if (z10) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                }
                if (viewGroup != null) {
                }
            } else if ((view2 instanceof a2.c) || (view2 instanceof a2.b)) {
                viewFindViewById = ((ViewGroup) view2).getChildAt(0);
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
                if (viewGroup != null) {
                    if (z8) {
                        if (!z6) {
                            y0.c.f6063a.set(viewGroup, Float.valueOf(0.0f));
                        }
                        objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, y0.c.f6063a, 1.0f);
                    } else {
                        objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, y0.c.f6063a, 0.0f);
                    }
                    bVar2.f2496a.d("contentFade").a(objectAnimatorOfFloat4);
                    arrayList5.add(objectAnimatorOfFloat4);
                }
            } else {
                if (z10) {
                    viewGroup = (ViewGroup) view2;
                }
                if (viewGroup != null) {
                }
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        c.a.d0(animatorSet2, arrayList5);
        animatorSet2.addListener(new a(z8, view2, view));
        int size = arrayList4.size();
        for (int i12 = 0; i12 < size; i12++) {
            animatorSet2.addListener((Animator.AnimatorListener) arrayList4.get(i12));
        }
        return animatorSet2;
    }

    public final float v(View view, View view2, v.a aVar) {
        RectF rectF = this.f2489d;
        RectF rectF2 = this.f2490e;
        y(view, rectF);
        rectF.offset(this.f2491g, this.f2492h);
        y(view2, rectF2);
        aVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float w(View view, View view2, v.a aVar) {
        RectF rectF = this.f2489d;
        RectF rectF2 = this.f2490e;
        y(view, rectF);
        rectF.offset(this.f2491g, this.f2492h);
        y(view2, rectF2);
        aVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }
}
