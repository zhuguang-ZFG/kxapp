package w1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.WeakHashMap;
import p1.n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class c extends FrameLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f5806g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5807a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f5810e;
    public PorterDuff.Mode f;

    public static class a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        Drawable drawableG;
        super(z1.a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, v.a.I);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            setElevation(dimensionPixelSize);
        }
        this.f5807a = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f5808c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(s1.c.a(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(n.c(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f5809d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f5806g);
        setFocusable(true);
        if (getBackground() == null) {
            float dimension = getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(c.a.S(c.a.E(this, R.attr.colorSurface), c.a.E(this, R.attr.colorOnSurface), getBackgroundOverlayColorAlpha()));
            if (this.f5810e != null) {
                drawableG = a0.b.g(gradientDrawable);
                drawableG.setTintList(this.f5810e);
            } else {
                drawableG = a0.b.g(gradientDrawable);
            }
            WeakHashMap<View, v> weakHashMap2 = p.f3208a;
            setBackground(drawableG);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f5809d;
    }

    public int getAnimationMode() {
        return this.f5807a;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f5808c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
    }

    public void setAnimationMode(int i5) {
        this.f5807a = i5;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setOnAttachStateChangeListener(w1.a aVar) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f5806g);
        super.setOnClickListener(onClickListener);
    }

    public void setOnLayoutChangeListener(b bVar) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f5810e != null) {
            drawable = a0.b.g(drawable.mutate());
            drawable.setTintList(this.f5810e);
            drawable.setTintMode(this.f);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f5810e = colorStateList;
        if (getBackground() != null) {
            Drawable drawableG = a0.b.g(getBackground().mutate());
            drawableG.setTintList(colorStateList);
            drawableG.setTintMode(this.f);
            if (drawableG != getBackground()) {
                super.setBackgroundDrawable(drawableG);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f = mode;
        if (getBackground() != null) {
            Drawable drawableG = a0.b.g(getBackground().mutate());
            drawableG.setTintMode(mode);
            if (drawableG != getBackground()) {
                super.setBackgroundDrawable(drawableG);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        requestApplyInsets();
    }
}
