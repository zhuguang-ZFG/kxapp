package v1;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;
import v1.i;
import v1.j;
import v1.l;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class f extends Drawable implements a0.d, m {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Paint f5219x = new Paint(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f5220a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l.f[] f5221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l.f[] f5222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitSet f5223e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f5224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f5225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f5226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f5227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f5228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f5229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Region f5230m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i f5231n;
    public final Paint o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f5232p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final u1.a f5233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f5234r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final j f5235s;
    public PorterDuffColorFilter t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PorterDuffColorFilter f5236u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f5237v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f5238w;

    public class a {
        public a() {
        }
    }

    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f5240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m1.a f5241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f5242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f5243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ColorStateList f5244e;
        public ColorStateList f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public PorterDuff.Mode f5245g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Rect f5246h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f5247i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f5248j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f5249k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f5250l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f5251m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f5252n;
        public final float o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f5253p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f5254q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f5255r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f5256s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final Paint.Style f5257u;

        public b(b bVar) {
            this.f5242c = null;
            this.f5243d = null;
            this.f5244e = null;
            this.f = null;
            this.f5245g = PorterDuff.Mode.SRC_IN;
            this.f5246h = null;
            this.f5247i = 1.0f;
            this.f5248j = 1.0f;
            this.f5250l = 255;
            this.f5251m = 0.0f;
            this.f5252n = 0.0f;
            this.o = 0.0f;
            this.f5253p = 0;
            this.f5254q = 0;
            this.f5255r = 0;
            this.f5256s = 0;
            this.t = false;
            this.f5257u = Paint.Style.FILL_AND_STROKE;
            this.f5240a = bVar.f5240a;
            this.f5241b = bVar.f5241b;
            this.f5249k = bVar.f5249k;
            this.f5242c = bVar.f5242c;
            this.f5243d = bVar.f5243d;
            this.f5245g = bVar.f5245g;
            this.f = bVar.f;
            this.f5250l = bVar.f5250l;
            this.f5247i = bVar.f5247i;
            this.f5255r = bVar.f5255r;
            this.f5253p = bVar.f5253p;
            this.t = bVar.t;
            this.f5248j = bVar.f5248j;
            this.f5251m = bVar.f5251m;
            this.f5252n = bVar.f5252n;
            this.o = bVar.o;
            this.f5254q = bVar.f5254q;
            this.f5256s = bVar.f5256s;
            this.f5244e = bVar.f5244e;
            this.f5257u = bVar.f5257u;
            if (bVar.f5246h != null) {
                this.f5246h = new Rect(bVar.f5246h);
            }
        }

        public b(i iVar) {
            this.f5242c = null;
            this.f5243d = null;
            this.f5244e = null;
            this.f = null;
            this.f5245g = PorterDuff.Mode.SRC_IN;
            this.f5246h = null;
            this.f5247i = 1.0f;
            this.f5248j = 1.0f;
            this.f5250l = 255;
            this.f5251m = 0.0f;
            this.f5252n = 0.0f;
            this.o = 0.0f;
            this.f5253p = 0;
            this.f5254q = 0;
            this.f5255r = 0;
            this.f5256s = 0;
            this.t = false;
            this.f5257u = Paint.Style.FILL_AND_STROKE;
            this.f5240a = iVar;
            this.f5241b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            f fVar = new f(this);
            fVar.f = true;
            return fVar;
        }
    }

    public f() {
        this(new i());
    }

    public f(Context context, AttributeSet attributeSet, int i5, int i6) {
        v1.a aVar = new v1.a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.A, i5, i6);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this(new i(i.a(context, resourceId, resourceId2, aVar)));
    }

    public f(i iVar) {
        this(new b(iVar));
    }

    public final void f(Canvas canvas, Paint paint, Path path, i iVar, RectF rectF) {
        if (!iVar.c(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = iVar.f.a(rectF) * this.f5220a.f5248j;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public final RectF g() {
        RectF rectF = this.f5227j;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f5220a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f5220a.f5246h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f5229l;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.f5225h;
        b(rectFG, path);
        Region region2 = this.f5230m;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final void h(Context context) {
        this.f5220a.f5241b = new m1.a(context);
        m();
    }

    public final void i(float f) {
        b bVar = this.f5220a;
        if (bVar.f5252n != f) {
            bVar.f5252n = f;
            m();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f5220a.f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f5220a.f5244e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f5220a.f5243d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f5220a.f5242c) != null && colorStateList4.isStateful())));
    }

    public final void j(ColorStateList colorStateList) {
        b bVar = this.f5220a;
        if (bVar.f5242c != colorStateList) {
            bVar.f5242c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean k(int[] iArr) {
        boolean z5;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f5220a.f5242c == null || color2 == (colorForState2 = this.f5220a.f5242c.getColorForState(iArr, (color2 = (paint2 = this.o).getColor())))) {
            z5 = false;
        } else {
            paint2.setColor(colorForState2);
            z5 = true;
        }
        if (this.f5220a.f5243d == null || color == (colorForState = this.f5220a.f5243d.getColorForState(iArr, (color = (paint = this.f5232p).getColor())))) {
            return z5;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f5220a = new b(this.f5220a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, p1.j.b
    public boolean onStateChange(int[] iArr) {
        boolean z5 = k(iArr) || l();
        if (z5) {
            invalidateSelf();
        }
        return z5;
    }

    @Override // v1.m
    public final void setShapeAppearanceModel(i iVar) {
        this.f5220a.f5240a = iVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i5) {
        setTintList(ColorStateList.valueOf(i5));
    }

    public final void b(RectF rectF, Path path) {
        j jVar = this.f5235s;
        b bVar = this.f5220a;
        jVar.a(bVar.f5240a, bVar.f5248j, rectF, this.f5234r, path);
        if (this.f5220a.f5247i != 1.0f) {
            Matrix matrix = this.f5224g;
            matrix.reset();
            float f = this.f5220a.f5247i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f5237v, true);
    }

    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z5) {
        int color;
        int iD;
        if (colorStateList == null || mode == null) {
            return (!z5 || (iD = d((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z5) {
            colorForState = d(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public final int d(int i5) {
        b bVar = this.f5220a;
        float f = bVar.f5252n + bVar.o + bVar.f5251m;
        m1.a aVar = bVar.f5241b;
        return aVar != null ? aVar.a(f, i5) : i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x012d  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        boolean z5;
        RectF rectF;
        Path path;
        Paint paint = this.o;
        paint.setColorFilter(this.t);
        int alpha = paint.getAlpha();
        int i5 = this.f5220a.f5250l;
        paint.setAlpha(((i5 + (i5 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f5232p;
        paint2.setColorFilter(this.f5236u);
        paint2.setStrokeWidth(this.f5220a.f5249k);
        int alpha2 = paint2.getAlpha();
        int i6 = this.f5220a.f5250l;
        paint2.setAlpha(((i6 + (i6 >>> 7)) * alpha2) >>> 8);
        boolean z6 = this.f;
        Path path2 = this.f5226i;
        Path path3 = this.f5225h;
        RectF rectF2 = this.f5228k;
        if (z6) {
            Paint.Style style = this.f5220a.f5257u;
            float f = -((style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && (paint2.getStrokeWidth() > 0.0f ? 1 : (paint2.getStrokeWidth() == 0.0f ? 0 : -1)) > 0 ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            i iVar = this.f5220a.f5240a;
            iVar.getClass();
            i.a aVar = new i.a(iVar);
            c bVar = iVar.f5264e;
            if (!(bVar instanceof g)) {
                bVar = new v1.b(f, bVar);
            }
            aVar.f5275e = bVar;
            c bVar2 = iVar.f;
            if (!(bVar2 instanceof g)) {
                bVar2 = new v1.b(f, bVar2);
            }
            aVar.f = bVar2;
            c bVar3 = iVar.f5266h;
            if (!(bVar3 instanceof g)) {
                bVar3 = new v1.b(f, bVar3);
            }
            aVar.f5277h = bVar3;
            c bVar4 = iVar.f5265g;
            if (!(bVar4 instanceof g)) {
                bVar4 = new v1.b(f, bVar4);
            }
            aVar.f5276g = bVar4;
            i iVar2 = new i(aVar);
            this.f5231n = iVar2;
            float f5 = this.f5220a.f5248j;
            rectF2.set(g());
            Paint.Style style2 = this.f5220a.f5257u;
            float strokeWidth = (style2 == Paint.Style.FILL_AND_STROKE || style2 == Paint.Style.STROKE) && (paint2.getStrokeWidth() > 0.0f ? 1 : (paint2.getStrokeWidth() == 0.0f ? 0 : -1)) > 0 ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF2.inset(strokeWidth, strokeWidth);
            this.f5235s.a(iVar2, f5, rectF2, null, path2);
            b(g(), path3);
            this.f = false;
        }
        b bVar5 = this.f5220a;
        int i7 = bVar5.f5253p;
        if (i7 == 1 || bVar5.f5254q <= 0) {
            z5 = false;
        } else {
            if (i7 != 2) {
                if ((bVar5.f5240a.c(g()) || path3.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true) {
                }
            }
            z5 = true;
        }
        if (z5) {
            canvas.save();
            int iSin = (int) (Math.sin(Math.toRadians(r0.f5256s)) * ((double) this.f5220a.f5255r));
            b bVar6 = this.f5220a;
            canvas.translate(iSin, (int) (Math.cos(Math.toRadians(bVar6.f5256s)) * ((double) bVar6.f5255r)));
            if (this.f5238w) {
                RectF rectF3 = this.f5237v;
                int iWidth = (int) (rectF3.width() - getBounds().width());
                int iHeight = (int) (rectF3.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f5220a.f5254q * 2) + ((int) rectF3.width()) + iWidth, (this.f5220a.f5254q * 2) + ((int) rectF3.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f6 = (getBounds().left - this.f5220a.f5254q) - iWidth;
                float f7 = (getBounds().top - this.f5220a.f5254q) - iHeight;
                canvas2.translate(-f6, -f7);
                e(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f6, f7, (Paint) null);
                bitmapCreateBitmap.recycle();
            } else {
                e(canvas);
            }
            canvas.restore();
        }
        b bVar7 = this.f5220a;
        Paint.Style style3 = bVar7.f5257u;
        if (style3 == Paint.Style.FILL_AND_STROKE || style3 == Paint.Style.FILL) {
            rectF = rectF2;
            path = path2;
            f(canvas, paint, path3, bVar7.f5240a, g());
        } else {
            rectF = rectF2;
            path = path2;
        }
        Paint.Style style4 = this.f5220a.f5257u;
        if ((style4 == Paint.Style.FILL_AND_STROKE || style4 == Paint.Style.STROKE) && paint2.getStrokeWidth() > 0.0f) {
            i iVar3 = this.f5231n;
            rectF.set(g());
            Paint.Style style5 = this.f5220a.f5257u;
            float strokeWidth2 = (style5 == Paint.Style.FILL_AND_STROKE || style5 == Paint.Style.STROKE) && (paint2.getStrokeWidth() > 0.0f ? 1 : (paint2.getStrokeWidth() == 0.0f ? 0 : -1)) > 0 ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth2, strokeWidth2);
            f(canvas, paint2, path, iVar3, rectF);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        if (this.f5223e.cardinality() > 0) {
            Log.w("f", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i5 = this.f5220a.f5255r;
        Path path = this.f5225h;
        u1.a aVar = this.f5233q;
        if (i5 != 0) {
            canvas.drawPath(path, aVar.f5106a);
        }
        for (int i6 = 0; i6 < 4; i6++) {
            l.f fVar = this.f5221c[i6];
            int i7 = this.f5220a.f5254q;
            Matrix matrix = l.f.f5316a;
            fVar.a(matrix, aVar, i7, canvas);
            this.f5222d[i6].a(matrix, aVar, this.f5220a.f5254q, canvas);
        }
        if (this.f5238w) {
            int iSin = (int) (Math.sin(Math.toRadians(r0.f5256s)) * ((double) this.f5220a.f5255r));
            int iCos = (int) (Math.cos(Math.toRadians(r2.f5256s)) * ((double) this.f5220a.f5255r));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, f5219x);
            canvas.translate(iSin, iCos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.f5220a;
        if (bVar.f5253p == 2) {
            return;
        }
        if (bVar.f5240a.c(g())) {
            outline.setRoundRect(getBounds(), this.f5220a.f5240a.f5264e.a(g()) * this.f5220a.f5248j);
            return;
        }
        RectF rectFG = g();
        Path path = this.f5225h;
        b(rectFG, path);
        if (path.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public final boolean l() {
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f5236u;
        b bVar = this.f5220a;
        this.t = c(bVar.f, bVar.f5245g, this.o, true);
        b bVar2 = this.f5220a;
        this.f5236u = c(bVar2.f5244e, bVar2.f5245g, this.f5232p, false);
        b bVar3 = this.f5220a;
        if (bVar3.t) {
            this.f5233q.a(bVar3.f.getColorForState(getState(), 0));
        }
        return (Objects.equals(porterDuffColorFilter, this.t) && Objects.equals(porterDuffColorFilter2, this.f5236u)) ? false : true;
    }

    public final void m() {
        b bVar = this.f5220a;
        float f = bVar.f5252n + bVar.o;
        bVar.f5254q = (int) Math.ceil(0.75f * f);
        this.f5220a.f5255r = (int) Math.ceil(f * 0.25f);
        l();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        b bVar = this.f5220a;
        if (bVar.f5250l != i5) {
            bVar.f5250l = i5;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5220a.getClass();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f5220a.f = colorStateList;
        l();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f5220a;
        if (bVar.f5245g != mode) {
            bVar.f5245g = mode;
            l();
            super.invalidateSelf();
        }
    }

    public f(b bVar) {
        j jVar;
        this.f5221c = new l.f[4];
        this.f5222d = new l.f[4];
        this.f5223e = new BitSet(8);
        this.f5224g = new Matrix();
        this.f5225h = new Path();
        this.f5226i = new Path();
        this.f5227j = new RectF();
        this.f5228k = new RectF();
        this.f5229l = new Region();
        this.f5230m = new Region();
        Paint paint = new Paint(1);
        this.o = paint;
        Paint paint2 = new Paint(1);
        this.f5232p = paint2;
        this.f5233q = new u1.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            jVar = j.a.f5293a;
        } else {
            jVar = new j();
        }
        this.f5235s = jVar;
        this.f5237v = new RectF();
        this.f5238w = true;
        this.f5220a = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f5219x;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        l();
        k(getState());
        this.f5234r = new a();
    }
}
