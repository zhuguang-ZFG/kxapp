package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import v1.i;
import v1.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class d {
    public static final o0.a E = y0.a.f6059c;
    public static final int[] F = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] G = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] I = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_enabled};
    public static final int[] K = new int[0];
    public o1.c D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f2314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v1.f f2315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f2316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o1.a f2317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f2318e;
    public boolean f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2322j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2323k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public y0.g f2324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public y0.g f2325m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Animator f2326n;
    public y0.g o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public y0.g f2327p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f2328q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2330s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f2331u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f2332v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList<e> f2333w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FloatingActionButton f2334x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u1.b f2335y;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2319g = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f2329r = 1.0f;
    public int t = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f2336z = new Rect();
    public final RectF A = new RectF();
    public final RectF B = new RectF();
    public final Matrix C = new Matrix();

    public class a extends y0.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            d.this.f2329r = f;
            float[] fArr = this.f6066a;
            matrix.getValues(fArr);
            float[] fArr2 = this.f6067b;
            matrix2.getValues(fArr2);
            for (int i5 = 0; i5 < 9; i5++) {
                float f5 = fArr2[i5];
                float f6 = fArr[i5];
                fArr2[i5] = androidx.activity.b.g(f5, f6, f, f6);
            }
            Matrix matrix3 = this.f6068c;
            matrix3.setValues(fArr2);
            return matrix3;
        }
    }

    public class b extends h {
        public b(o1.d dVar) {
            super(dVar);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            return 0.0f;
        }
    }

    public class c extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f2338e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(o1.d dVar) {
            super(dVar);
            this.f2338e = dVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            d dVar = this.f2338e;
            return dVar.f2320h + dVar.f2321i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    public class C0023d extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f2339e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0023d(o1.d dVar) {
            super(dVar);
            this.f2339e = dVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            d dVar = this.f2339e;
            return dVar.f2320h + dVar.f2322j;
        }
    }

    public interface e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f2340e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(o1.d dVar) {
            super(dVar);
            this.f2340e = dVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            return this.f2340e.f2320h;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d f2344d;

        public h(o1.d dVar) {
            this.f2344d = dVar;
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f = (int) this.f2343c;
            v1.f fVar = this.f2344d.f2315b;
            if (fVar != null) {
                fVar.i(f);
            }
            this.f2341a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            boolean z5 = this.f2341a;
            d dVar = this.f2344d;
            if (!z5) {
                v1.f fVar = dVar.f2315b;
                this.f2342b = fVar == null ? 0.0f : fVar.f5220a.f5252n;
                this.f2343c = a();
                this.f2341a = true;
            }
            float f = this.f2342b;
            float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f2343c - f)) + f);
            v1.f fVar2 = dVar.f2315b;
            if (fVar2 != null) {
                fVar2.i(animatedFraction);
            }
        }
    }

    public d(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        this.f2334x = floatingActionButton;
        this.f2335y = bVar;
        p1.h hVar = new p1.h();
        o1.d dVar = (o1.d) this;
        hVar.a(F, c(new C0023d(dVar)));
        hVar.a(G, c(new c(dVar)));
        hVar.a(H, c(new c(dVar)));
        hVar.a(I, c(new c(dVar)));
        hVar.a(J, c(new g(dVar)));
        hVar.a(K, c(new b(dVar)));
        this.f2328q = floatingActionButton.getRotation();
    }

    public static ValueAnimator c(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(E);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f5, Matrix matrix) {
        matrix.reset();
        if (this.f2334x.getDrawable() == null || this.f2330s == 0) {
            return;
        }
        RectF rectF = this.A;
        RectF rectF2 = this.B;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        float f6 = this.f2330s;
        rectF2.set(0.0f, 0.0f, f6, f6);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f7 = this.f2330s / 2.0f;
        matrix.postScale(f5, f5, f7, f7);
    }

    public float d() {
        throw null;
    }

    public void e(Rect rect) {
        int sizeDimension = this.f ? (this.f2323k - this.f2334x.getSizeDimension()) / 2 : 0;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(this.f2319g ? d() + this.f2322j : 0.0f));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(r1 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i5) {
        throw null;
    }

    public void g() {
        throw null;
    }

    public void h() {
        throw null;
    }

    public void i(int[] iArr) {
        throw null;
    }

    public void j(float f5, float f6, float f7) {
        throw null;
    }

    public final void k() {
        ArrayList<e> arrayList = this.f2333w;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public boolean n() {
        throw null;
    }

    public void o() {
        throw null;
    }

    public final AnimatorSet b(y0.g gVar, float f5, float f6, float f7) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f5};
        FloatingActionButton floatingActionButton = this.f2334x;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        gVar.d("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f6);
        gVar.d("scale").a(objectAnimatorOfFloat2);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 == 26) {
            objectAnimatorOfFloat2.setEvaluator(new o1.b());
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f6);
        gVar.d("scale").a(objectAnimatorOfFloat3);
        if (i5 == 26) {
            objectAnimatorOfFloat3.setEvaluator(new o1.b());
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.C;
        a(f7, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new y0.e(), new a(), new Matrix(matrix));
        gVar.d("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        c.a.d0(animatorSet, arrayList);
        return animatorSet;
    }

    public void l(ColorStateList colorStateList) {
        Drawable drawable = this.f2316c;
        if (drawable != null) {
            drawable.setTintList(t1.a.b(colorStateList));
        }
    }

    public final void m(i iVar) {
        this.f2314a = iVar;
        v1.f fVar = this.f2315b;
        if (fVar != null) {
            fVar.setShapeAppearanceModel(iVar);
        }
        Object obj = this.f2316c;
        if (obj instanceof m) {
            ((m) obj).setShapeAppearanceModel(iVar);
        }
        o1.a aVar = this.f2317d;
        if (aVar != null) {
            aVar.o = iVar;
            aVar.invalidateSelf();
        }
    }

    public final void p() {
        Rect rect = this.f2336z;
        e(rect);
        if (this.f2318e == null) {
            throw new NullPointerException("Didn't initialize content background");
        }
        Drawable insetDrawable = n() ? new InsetDrawable((Drawable) this.f2318e, rect.left, rect.top, rect.right, rect.bottom) : this.f2318e;
        FloatingActionButton.b bVar = (FloatingActionButton.b) this.f2335y;
        bVar.a(insetDrawable);
        int i5 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        floatingActionButton.f2298m.set(i5, i6, i7, i8);
        int i9 = floatingActionButton.f2295j;
        floatingActionButton.setPadding(i5 + i9, i6 + i9, i7 + i9, i8 + i9);
    }
}
