package o1;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import v1.i;
import v1.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4081b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4091m;
    public i o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f4093p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f4080a = j.a.f5293a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f4082c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4083d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f4084e = new RectF();
    public final RectF f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0057a f4085g = new C0057a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4092n = true;

    /* JADX INFO: renamed from: o1.a$a, reason: collision with other inner class name */
    public class C0057a extends Drawable.ConstantState {
        public C0057a() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return a.this;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f4085g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f4086h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f4093p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f4092n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f4093p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f4091m)) != this.f4091m) {
            this.f4092n = true;
            this.f4091m = colorForState;
        }
        if (this.f4092n) {
            invalidateSelf();
        }
        return this.f4092n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        this.f4081b.setAlpha(i5);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f4081b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z5 = this.f4092n;
        Paint paint = this.f4081b;
        Rect rect = this.f4083d;
        if (z5) {
            copyBounds(rect);
            float fHeight = this.f4086h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{z.a.a(this.f4087i, this.f4091m), z.a.a(this.f4088j, this.f4091m), z.a.a(z.a.c(this.f4088j, 0), this.f4091m), z.a.a(z.a.c(this.f4090l, 0), this.f4091m), z.a.a(this.f4090l, this.f4091m), z.a.a(this.f4089k, this.f4091m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f4092n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f4084e;
        rectF.set(rect);
        v1.c cVar = this.o.f5264e;
        RectF rectF2 = this.f;
        rectF2.set(getBounds());
        float fMin = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        i iVar = this.o;
        rectF2.set(getBounds());
        if (iVar.c(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        i iVar = this.o;
        RectF rectF = this.f;
        rectF.set(getBounds());
        if (iVar.c(rectF)) {
            v1.c cVar = this.o.f5264e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f4083d;
        copyBounds(rect);
        RectF rectF2 = this.f4084e;
        rectF2.set(rect);
        i iVar2 = this.o;
        Path path = this.f4082c;
        this.f4080a.a(iVar2, 1.0f, rectF2, null, path);
        if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        i iVar = this.o;
        RectF rectF = this.f;
        rectF.set(getBounds());
        if (!iVar.c(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f4086h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    public a(i iVar) {
        this.o = iVar;
        Paint paint = new Paint(1);
        this.f4081b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }
}
