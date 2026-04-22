package com.google.android.material.chip;

import a0.b;
import a0.e;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p1.j;
import s1.d;
import v1.f;
import y0.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends f implements Drawable.Callback, j.b {
    public static final int[] H0 = {R.attr.state_enabled};
    public static final ShapeDrawable I0 = new ShapeDrawable(new OvalShape());
    public float A;
    public boolean A0;
    public float B;
    public ColorStateList B0;
    public ColorStateList C;
    public WeakReference<InterfaceC0021a> C0;
    public float D;
    public TextUtils.TruncateAt D0;
    public ColorStateList E;
    public boolean E0;
    public CharSequence F;
    public int F0;
    public boolean G;
    public boolean G0;
    public Drawable H;
    public ColorStateList I;
    public float J;
    public boolean K;
    public boolean L;
    public Drawable M;
    public RippleDrawable N;
    public ColorStateList O;
    public float P;
    public SpannableStringBuilder Q;
    public boolean R;
    public boolean S;
    public Drawable T;
    public ColorStateList U;
    public g V;
    public g W;
    public float X;
    public float Y;
    public float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f2160a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f2161b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f2162c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f2163d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f2164e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Context f2165f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Paint f2166g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Paint.FontMetrics f2167h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final RectF f2168i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final PointF f2169j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Path f2170k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final j f2171l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f2172m0;
    public int n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f2173o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f2174p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f2175q0;
    public int r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f2176s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f2177t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f2178u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorFilter f2179v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public PorterDuffColorFilter f2180w0;
    public ColorStateList x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f2181y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public PorterDuff.Mode f2182y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f2183z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int[] f2184z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0021a {
        void a();
    }

    public static void T(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean s(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean t(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void C(float f) {
        if (this.J != f) {
            float fP = p();
            this.J = f;
            float fP2 = p();
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void D(ColorStateList colorStateList) {
        this.K = true;
        if (this.I != colorStateList) {
            this.I = colorStateList;
            if (R()) {
                this.H.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void E(boolean z5) {
        if (this.G != z5) {
            boolean zR = R();
            this.G = z5;
            boolean zR2 = R();
            if (zR != zR2) {
                if (zR2) {
                    n(this.H);
                } else {
                    T(this.H);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public final void I(float f) {
        if (this.f2163d0 != f) {
            this.f2163d0 = f;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void J(float f) {
        if (this.P != f) {
            this.P = f;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void K(float f) {
        if (this.f2162c0 != f) {
            this.f2162c0 = f;
            invalidateSelf();
            if (S()) {
                u();
            }
        }
    }

    public final void M(boolean z5) {
        if (this.L != z5) {
            boolean zS = S();
            this.L = z5;
            boolean zS2 = S();
            if (zS != zS2) {
                if (zS2) {
                    n(this.M);
                } else {
                    T(this.M);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public final void N(float f) {
        if (this.Z != f) {
            float fP = p();
            this.Z = f;
            float fP2 = p();
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void O(float f) {
        if (this.Y != f) {
            float fP = p();
            this.Y = f;
            float fP2 = p();
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final boolean Q() {
        return this.S && this.T != null && this.f2176s0;
    }

    public final boolean R() {
        return this.G && this.H != null;
    }

    public final boolean S() {
        return this.L && this.M != null;
    }

    @Override // p1.j.b
    public final void a() {
        u();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f2178u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f2179v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.A;
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i5) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i5);
        if (R()) {
            zOnLayoutDirectionChanged |= b.c(this.H, i5);
        }
        if (Q()) {
            zOnLayoutDirectionChanged |= b.c(this.T, i5);
        }
        if (S()) {
            zOnLayoutDirectionChanged |= b.c(this.M, i5);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i5) {
        boolean zOnLevelChange = super.onLevelChange(i5);
        if (R()) {
            zOnLevelChange |= this.H.setLevel(i5);
        }
        if (Q()) {
            zOnLevelChange |= this.T.setLevel(i5);
        }
        if (S()) {
            zOnLevelChange |= this.M.setLevel(i5);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    public final float q() {
        if (S()) {
            return this.f2162c0 + this.P + this.f2163d0;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j5);
        }
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        if (this.f2178u0 != i5) {
            this.f2178u0 = i5;
            invalidateSelf();
        }
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f2179v0 != colorFilter) {
            this.f2179v0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.x0 != colorStateList) {
            this.x0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        if (R()) {
            visible |= this.H.setVisible(z5, z6);
        }
        if (Q()) {
            visible |= this.T.setVisible(z5, z6);
        }
        if (S()) {
            visible |= this.M.setVisible(z5, z6);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u() {
        InterfaceC0021a interfaceC0021a = this.C0.get();
        if (interfaceC0021a != null) {
            interfaceC0021a.a();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void w(boolean z5) {
        if (this.R != z5) {
            this.R = z5;
            float fP = p();
            if (!z5 && this.f2176s0) {
                this.f2176s0 = false;
            }
            float fP2 = p();
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void x(Drawable drawable) {
        if (this.T != drawable) {
            float fP = p();
            this.T = drawable;
            float fP2 = p();
            T(this.T);
            n(this.T);
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void z(boolean z5) {
        if (this.S != z5) {
            boolean zQ = Q();
            this.S = z5;
            boolean zQ2 = Q();
            if (zQ != zQ2) {
                if (zQ2) {
                    n(this.T);
                } else {
                    T(this.T);
                }
                invalidateSelf();
                u();
            }
        }
    }

    @Deprecated
    public final void A(float f) {
        if (this.B != f) {
            this.B = f;
            setShapeAppearanceModel(this.f5220a.f5240a.d(f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void B(Drawable drawable) {
        ?? B;
        Object obj = this.H;
        if (obj != null) {
            boolean z5 = obj instanceof e;
            B = obj;
            if (z5) {
                B = ((e) obj).b();
            }
        } else {
            B = 0;
        }
        if (B != drawable) {
            float fP = p();
            this.H = drawable != null ? b.g(drawable).mutate() : null;
            float fP2 = p();
            T(B);
            if (R()) {
                n(this.H);
            }
            invalidateSelf();
            if (fP != fP2) {
                u();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (this.G0) {
                f.b bVar = this.f5220a;
                if (bVar.f5243d != colorStateList) {
                    bVar.f5243d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void G(float f) {
        if (this.D != f) {
            this.D = f;
            this.f2166g0.setStrokeWidth(f);
            if (this.G0) {
                this.f5220a.f5249k = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void H(Drawable drawable) {
        ?? B;
        Object obj = this.M;
        if (obj != null) {
            boolean z5 = obj instanceof e;
            B = obj;
            if (z5) {
                B = ((e) obj).b();
            }
        } else {
            B = 0;
        }
        if (B != drawable) {
            float fQ = q();
            this.M = drawable != null ? b.g(drawable).mutate() : null;
            int[] iArr = t1.a.f4944a;
            this.N = new RippleDrawable(t1.a.b(this.E), this.M, I0);
            float fQ2 = q();
            T(B);
            if (S()) {
                n(this.M);
            }
            invalidateSelf();
            if (fQ != fQ2) {
                u();
            }
        }
    }

    public final void L(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            if (S()) {
                this.M.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void P(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            this.B0 = this.A0 ? t1.a.b(colorStateList) : null;
            onStateChange(getState());
        }
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i5;
        int iSaveLayerAlpha;
        int i6;
        RectF rectF;
        int i7;
        int i8;
        int iSave;
        float f;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i5 = this.f2178u0) == 0) {
            return;
        }
        if (i5 < 255) {
            float f5 = bounds.left;
            float f6 = bounds.top;
            float f7 = bounds.right;
            float f8 = bounds.bottom;
            iSaveLayerAlpha = Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f5, f6, f7, f8, i5) : canvas.saveLayerAlpha(f5, f6, f7, f8, i5, 31);
        } else {
            iSaveLayerAlpha = 0;
        }
        boolean z5 = this.G0;
        Paint paint = this.f2166g0;
        RectF rectF2 = this.f2168i0;
        if (!z5) {
            paint.setColor(this.f2172m0);
            paint.setStyle(Paint.Style.FILL);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, r(), r(), paint);
        }
        if (!this.G0) {
            paint.setColor(this.n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f2179v0;
            if (colorFilter == null) {
                colorFilter = this.f2180w0;
            }
            paint.setColorFilter(colorFilter);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, r(), r(), paint);
        }
        if (this.G0) {
            super.draw(canvas);
        }
        if (this.D > 0.0f && !this.G0) {
            paint.setColor(this.f2174p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.G0) {
                ColorFilter colorFilter2 = this.f2179v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f2180w0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f9 = bounds.left;
            float f10 = this.D / 2.0f;
            rectF2.set(f9 + f10, bounds.top + f10, bounds.right - f10, bounds.bottom - f10);
            float f11 = this.B - (this.D / 2.0f);
            canvas.drawRoundRect(rectF2, f11, f11, paint);
        }
        paint.setColor(this.f2175q0);
        paint.setStyle(Paint.Style.FILL);
        rectF2.set(bounds);
        if (this.G0) {
            RectF rectF3 = new RectF(bounds);
            Path path = this.f2170k0;
            v1.j jVar = this.f5235s;
            f.b bVar = this.f5220a;
            jVar.a(bVar.f5240a, bVar.f5248j, rectF3, this.f5234r, path);
            i6 = 0;
            f(canvas, paint, path, this.f5220a.f5240a, g());
        } else {
            canvas.drawRoundRect(rectF2, r(), r(), paint);
            i6 = 0;
        }
        if (R()) {
            o(bounds, rectF2);
            float f12 = rectF2.left;
            float f13 = rectF2.top;
            canvas.translate(f12, f13);
            this.H.setBounds(i6, i6, (int) rectF2.width(), (int) rectF2.height());
            this.H.draw(canvas);
            canvas.translate(-f12, -f13);
        }
        if (Q()) {
            o(bounds, rectF2);
            float f14 = rectF2.left;
            float f15 = rectF2.top;
            canvas.translate(f14, f15);
            this.T.setBounds(i6, i6, (int) rectF2.width(), (int) rectF2.height());
            this.T.draw(canvas);
            canvas.translate(-f14, -f15);
        }
        if (!this.E0 || this.F == null) {
            rectF = rectF2;
            i7 = iSaveLayerAlpha;
            i8 = 255;
        } else {
            PointF pointF = this.f2169j0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.F;
            j jVar2 = this.f2171l0;
            if (charSequence != null) {
                float fP = p() + this.X + this.f2160a0;
                if (b.b(this) == 0) {
                    pointF.x = bounds.left + fP;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fP;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = jVar2.f4281a;
                Paint.FontMetrics fontMetrics = this.f2167h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF2.setEmpty();
            if (this.F != null) {
                float fP2 = p() + this.X + this.f2160a0;
                float fQ = q() + this.f2164e0 + this.f2161b0;
                if (b.b(this) == 0) {
                    rectF2.left = bounds.left + fP2;
                    f = bounds.right - fQ;
                } else {
                    rectF2.left = bounds.left + fQ;
                    f = bounds.right - fP2;
                }
                rectF2.right = f;
                rectF2.top = bounds.top;
                rectF2.bottom = bounds.bottom;
            }
            d dVar = jVar2.f;
            TextPaint textPaint2 = jVar2.f4281a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                jVar2.f.e(this.f2165f0, textPaint2, jVar2.f4282b);
            }
            textPaint2.setTextAlign(align);
            boolean z6 = Math.round(jVar2.a(this.F.toString())) > Math.round(rectF2.width());
            if (z6) {
                iSave = canvas.save();
                canvas.clipRect(rectF2);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.F;
            if (z6 && this.D0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF2.width(), this.D0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f16 = pointF.x;
            float f17 = pointF.y;
            i8 = 255;
            rectF = rectF2;
            i7 = iSaveLayerAlpha;
            canvas.drawText(charSequence2, 0, length, f16, f17, textPaint2);
            if (z6) {
                canvas.restoreToCount(iSave);
            }
        }
        if (S()) {
            rectF.setEmpty();
            if (S()) {
                float f18 = this.f2164e0 + this.f2163d0;
                if (b.b(this) == 0) {
                    float f19 = bounds.right - f18;
                    rectF.right = f19;
                    rectF.left = f19 - this.P;
                } else {
                    float f20 = bounds.left + f18;
                    rectF.left = f20;
                    rectF.right = f20 + this.P;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f21 = this.P;
                float f22 = fExactCenterY - (f21 / 2.0f);
                rectF.top = f22;
                rectF.bottom = f22 + f21;
            }
            float f23 = rectF.left;
            float f24 = rectF.top;
            canvas.translate(f23, f24);
            this.M.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            int[] iArr = t1.a.f4944a;
            this.N.setBounds(this.M.getBounds());
            this.N.jumpToCurrentState();
            this.N.draw(canvas);
            canvas.translate(-f23, -f24);
        }
        if (this.f2178u0 < i8) {
            canvas.restoreToCount(i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(q() + this.f2171l0.a(this.F.toString()) + p() + this.X + this.f2160a0 + this.f2161b0 + this.f2164e0), this.F0);
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        if (this.G0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.A, this.B);
        } else {
            outline.setRoundRect(bounds, this.B);
        }
        outline.setAlpha(this.f2178u0 / 255.0f);
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (s(this.f2181y) || s(this.f2183z) || s(this.C)) {
            return true;
        }
        if (this.A0 && s(this.B0)) {
            return true;
        }
        d dVar = this.f2171l0.f;
        if ((dVar == null || (colorStateList = dVar.f4799a) == null || !colorStateList.isStateful()) ? false : true) {
            return true;
        }
        return (this.S && this.T != null && this.R) || t(this.H) || t(this.T) || s(this.x0);
    }

    public final void n(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        b.c(drawable, b.b(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.M) {
            if (drawable.isStateful()) {
                drawable.setState(this.f2184z0);
            }
            drawable.setTintList(this.O);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.H;
        if (drawable == drawable2 && this.K) {
            drawable2.setTintList(this.I);
        }
    }

    @Override // v1.f, android.graphics.drawable.Drawable, p1.j.b
    public final boolean onStateChange(int[] iArr) {
        if (this.G0) {
            super.onStateChange(iArr);
        }
        return v(iArr, this.f2184z0);
    }

    public final float r() {
        return this.G0 ? this.f5220a.f5240a.f5264e.a(g()) : this.B;
    }

    @Override // v1.f, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f2182y0 != mode) {
            this.f2182y0 = mode;
            ColorStateList colorStateList = this.x0;
            this.f2180w0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    public final void y(ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            if (this.S && this.T != null && this.R) {
                this.T.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.kvenjoy.kdraw.R.attr.chipStyle, com.kvenjoy.kdraw.R.style.Widget_MaterialComponents_Chip_Action);
        this.B = -1.0f;
        this.f2166g0 = new Paint(1);
        this.f2167h0 = new Paint.FontMetrics();
        this.f2168i0 = new RectF();
        this.f2169j0 = new PointF();
        this.f2170k0 = new Path();
        this.f2178u0 = 255;
        this.f2182y0 = PorterDuff.Mode.SRC_IN;
        this.C0 = new WeakReference<>(null);
        h(context);
        this.f2165f0 = context;
        j jVar = new j(this);
        this.f2171l0 = jVar;
        this.F = GcodePreprocessorUtils.EMPTY;
        jVar.f4281a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = H0;
        setState(iArr);
        if (!Arrays.equals(this.f2184z0, iArr)) {
            this.f2184z0 = iArr;
            if (S()) {
                v(getState(), iArr);
            }
        }
        this.E0 = true;
        int[] iArr2 = t1.a.f4944a;
        I0.setTint(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c A[PHI: r1
  0x007c: PHI (r1v10 float) = (r1v9 float), (r1v9 float), (r1v19 float) binds: [B:23:0x0051, B:24:0x0053, B:26:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(Rect rect, RectF rectF) {
        Drawable drawable;
        Drawable drawable2;
        float intrinsicHeight;
        rectF.setEmpty();
        if (R() || Q()) {
            float f = this.X + this.Y;
            if (this.f2176s0) {
                drawable = this.T;
            } else {
                drawable = this.H;
            }
            float intrinsicWidth = this.J;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (b.b(this) == 0) {
                float f5 = rect.left + f;
                rectF.left = f5;
                rectF.right = f5 + intrinsicWidth;
            } else {
                float f6 = rect.right - f;
                rectF.right = f6;
                rectF.left = f6 - intrinsicWidth;
            }
            if (this.f2176s0) {
                drawable2 = this.T;
            } else {
                drawable2 = this.H;
            }
            float fCeil = this.J;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f2165f0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    intrinsicHeight = drawable2.getIntrinsicHeight();
                }
            } else {
                intrinsicHeight = fCeil;
            }
            float fExactCenterY = rect.exactCenterY() - (intrinsicHeight / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + intrinsicHeight;
        }
    }

    public final float p() {
        Drawable drawable;
        if (!R() && !Q()) {
            return 0.0f;
        }
        float f = this.Y;
        if (this.f2176s0) {
            drawable = this.T;
        } else {
            drawable = this.H;
        }
        float intrinsicWidth = this.J;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.Z;
    }

    public final boolean v(int[] iArr, int[] iArr2) {
        int colorForState;
        int colorForState2;
        boolean z5;
        boolean z6;
        int colorForState3;
        int colorForState4;
        int colorForState5;
        boolean z7;
        boolean z8;
        boolean z9;
        int colorForState6;
        PorterDuffColorFilter porterDuffColorFilter;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f2181y;
        if (colorStateList2 != null) {
            colorForState = colorStateList2.getColorForState(iArr, this.f2172m0);
        } else {
            colorForState = 0;
        }
        int iD = d(colorForState);
        boolean state = true;
        if (this.f2172m0 != iD) {
            this.f2172m0 = iD;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f2183z;
        if (colorStateList3 != null) {
            colorForState2 = colorStateList3.getColorForState(iArr, this.n0);
        } else {
            colorForState2 = 0;
        }
        int iD2 = d(colorForState2);
        if (this.n0 != iD2) {
            this.n0 = iD2;
            zOnStateChange = true;
        }
        int iA = z.a.a(iD2, iD);
        if (this.f2173o0 != iA) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f5220a.f5242c == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 | z6) {
            this.f2173o0 = iA;
            j(ColorStateList.valueOf(iA));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.C;
        if (colorStateList4 != null) {
            colorForState3 = colorStateList4.getColorForState(iArr, this.f2174p0);
        } else {
            colorForState3 = 0;
        }
        if (this.f2174p0 != colorForState3) {
            this.f2174p0 = colorForState3;
            zOnStateChange = true;
        }
        if (this.B0 != null && t1.a.c(iArr)) {
            colorForState4 = this.B0.getColorForState(iArr, this.f2175q0);
        } else {
            colorForState4 = 0;
        }
        if (this.f2175q0 != colorForState4) {
            this.f2175q0 = colorForState4;
            if (this.A0) {
                zOnStateChange = true;
            }
        }
        d dVar = this.f2171l0.f;
        if (dVar != null && (colorStateList = dVar.f4799a) != null) {
            colorForState5 = colorStateList.getColorForState(iArr, this.r0);
        } else {
            colorForState5 = 0;
        }
        if (this.r0 != colorForState5) {
            this.r0 = colorForState5;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            for (int i5 : state2) {
                if (i5 == 16842912) {
                    z7 = true;
                    break;
                }
            }
            z7 = false;
        } else {
            z7 = false;
        }
        if (z7 && this.R) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (this.f2176s0 != z8 && this.T != null) {
            float fP = p();
            this.f2176s0 = z8;
            if (fP != p()) {
                zOnStateChange = true;
                z9 = true;
            } else {
                zOnStateChange = true;
                z9 = false;
            }
        } else {
            z9 = false;
        }
        ColorStateList colorStateList5 = this.x0;
        if (colorStateList5 != null) {
            colorForState6 = colorStateList5.getColorForState(iArr, this.f2177t0);
        } else {
            colorForState6 = 0;
        }
        if (this.f2177t0 != colorForState6) {
            this.f2177t0 = colorForState6;
            ColorStateList colorStateList6 = this.x0;
            PorterDuff.Mode mode = this.f2182y0;
            if (colorStateList6 != null && mode != null) {
                porterDuffColorFilter = new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
            } else {
                porterDuffColorFilter = null;
            }
            this.f2180w0 = porterDuffColorFilter;
        } else {
            state = zOnStateChange;
        }
        if (t(this.H)) {
            state |= this.H.setState(iArr);
        }
        if (t(this.T)) {
            state |= this.T.setState(iArr);
        }
        if (t(this.M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.M.setState(iArr3);
        }
        int[] iArr4 = t1.a.f4944a;
        if (t(this.N)) {
            state |= this.N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z9) {
            u();
        }
        return state;
    }
}
