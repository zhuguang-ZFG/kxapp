package u0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.kvenjoy.kdraw.fileBrowser.FileBrowserDialog;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import y.i;
import z.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends u0.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f5044k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f5045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuffColorFilter f5046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorFilter f5047e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f5049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f5050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f5051j;

    public static class a extends e {
        public a() {
        }

        public a(a aVar) {
            super(aVar);
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public y.b f5052e;
        public float f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public y.b f5053g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f5054h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f5055i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f5056j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f5057k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f5058l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Paint.Cap f5059m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Paint.Join f5060n;
        public float o;

        public b() {
            this.f = 0.0f;
            this.f5054h = 1.0f;
            this.f5055i = 1.0f;
            this.f5056j = 0.0f;
            this.f5057k = 1.0f;
            this.f5058l = 0.0f;
            this.f5059m = Paint.Cap.BUTT;
            this.f5060n = Paint.Join.MITER;
            this.o = 4.0f;
        }

        public b(b bVar) {
            super(bVar);
            this.f = 0.0f;
            this.f5054h = 1.0f;
            this.f5055i = 1.0f;
            this.f5056j = 0.0f;
            this.f5057k = 1.0f;
            this.f5058l = 0.0f;
            this.f5059m = Paint.Cap.BUTT;
            this.f5060n = Paint.Join.MITER;
            this.o = 4.0f;
            this.f5052e = bVar.f5052e;
            this.f = bVar.f;
            this.f5054h = bVar.f5054h;
            this.f5053g = bVar.f5053g;
            this.f5074c = bVar.f5074c;
            this.f5055i = bVar.f5055i;
            this.f5056j = bVar.f5056j;
            this.f5057k = bVar.f5057k;
            this.f5058l = bVar.f5058l;
            this.f5059m = bVar.f5059m;
            this.f5060n = bVar.f5060n;
            this.o = bVar.o;
        }

        @Override // u0.f.d
        public final boolean a() {
            return this.f5053g.b() || this.f5052e.b();
        }

        public float getFillAlpha() {
            return this.f5055i;
        }

        public float getStrokeAlpha() {
            return this.f5054h;
        }

        public float getStrokeWidth() {
            return this.f;
        }

        public float getTrimPathEnd() {
            return this.f5057k;
        }

        public float getTrimPathOffset() {
            return this.f5058l;
        }

        public float getTrimPathStart() {
            return this.f5056j;
        }

        public void setFillAlpha(float f) {
            this.f5055i = f;
        }

        public void setStrokeAlpha(float f) {
            this.f5054h = f;
        }

        public void setStrokeWidth(float f) {
            this.f = f;
        }

        public void setTrimPathEnd(float f) {
            this.f5057k = f;
        }

        public void setTrimPathOffset(float f) {
            this.f5058l = f;
        }

        public void setTrimPathStart(float f) {
            this.f5056j = f;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
        @Override // u0.f.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean b(int[] iArr) {
            boolean z5;
            y.b bVar = this.f5053g;
            boolean z6 = true;
            if (bVar.b()) {
                ColorStateList colorStateList = bVar.f6036b;
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (colorForState != bVar.f6037c) {
                    bVar.f6037c = colorForState;
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            y.b bVar2 = this.f5052e;
            if (bVar2.b()) {
                ColorStateList colorStateList2 = bVar2.f6036b;
                int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                if (colorForState2 != bVar2.f6037c) {
                    bVar2.f6037c = colorForState2;
                } else {
                    z6 = false;
                }
            }
            return z6 | z5;
        }

        public int getFillColor() {
            return this.f5053g.f6037c;
        }

        public int getStrokeColor() {
            return this.f5052e.f6037c;
        }

        public void setFillColor(int i5) {
            this.f5053g.f6037c = i5;
        }

        public void setStrokeColor(int i5) {
            this.f5052e.f6037c = i5;
        }
    }

    public static abstract class d {
        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    public static abstract class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c.a[] f5072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f5075d;

        public e() {
            this.f5072a = null;
            this.f5074c = 0;
        }

        public c.a[] getPathData() {
            return this.f5072a;
        }

        public String getPathName() {
            return this.f5073b;
        }

        public void setPathData(c.a[] aVarArr) {
            if (!z.c.a(this.f5072a, aVarArr)) {
                this.f5072a = z.c.e(aVarArr);
                return;
            }
            c.a[] aVarArr2 = this.f5072a;
            for (int i5 = 0; i5 < aVarArr.length; i5++) {
                aVarArr2[i5].f6174a = aVarArr[i5].f6174a;
                int i6 = 0;
                while (true) {
                    float[] fArr = aVarArr[i5].f6175b;
                    if (i6 < fArr.length) {
                        aVarArr2[i5].f6175b[i6] = fArr[i6];
                        i6++;
                    }
                }
            }
        }

        public e(e eVar) {
            this.f5072a = null;
            this.f5074c = 0;
            this.f5073b = eVar.f5073b;
            this.f5075d = eVar.f5075d;
            this.f5072a = z.c.e(eVar.f5072a);
        }
    }

    /* JADX INFO: renamed from: u0.f$f, reason: collision with other inner class name */
    public static class C0072f {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Matrix f5076p = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f5077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f5078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f5079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f5080d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f5081e;
        public PathMeasure f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final c f5082g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f5083h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f5084i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f5085j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f5086k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f5087l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f5088m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Boolean f5089n;
        public final n.b<String, Object> o;

        public C0072f() {
            this.f5079c = new Matrix();
            this.f5083h = 0.0f;
            this.f5084i = 0.0f;
            this.f5085j = 0.0f;
            this.f5086k = 0.0f;
            this.f5087l = 255;
            this.f5088m = null;
            this.f5089n = null;
            this.o = new n.b<>();
            this.f5082g = new c();
            this.f5077a = new Path();
            this.f5078b = new Path();
        }

        public C0072f(C0072f c0072f) {
            this.f5079c = new Matrix();
            this.f5083h = 0.0f;
            this.f5084i = 0.0f;
            this.f5085j = 0.0f;
            this.f5086k = 0.0f;
            this.f5087l = 255;
            this.f5088m = null;
            this.f5089n = null;
            n.b<String, Object> bVar = new n.b<>();
            this.o = bVar;
            this.f5082g = new c(c0072f.f5082g, bVar);
            this.f5077a = new Path(c0072f.f5077a);
            this.f5078b = new Path(c0072f.f5078b);
            this.f5083h = c0072f.f5083h;
            this.f5084i = c0072f.f5084i;
            this.f5085j = c0072f.f5085j;
            this.f5086k = c0072f.f5086k;
            this.f5087l = c0072f.f5087l;
            this.f5088m = c0072f.f5088m;
            String str = c0072f.f5088m;
            if (str != null) {
                bVar.put(str, this);
            }
            this.f5089n = c0072f.f5089n;
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f5087l;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i5) {
            this.f5087l = i5;
        }

        public final void a(c cVar, Matrix matrix, Canvas canvas, int i5, int i6) {
            int i7;
            float f;
            boolean z5;
            cVar.f5061a.set(matrix);
            Matrix matrix2 = cVar.f5061a;
            matrix2.preConcat(cVar.f5069j);
            canvas.save();
            char c6 = 0;
            int i8 = 0;
            while (true) {
                ArrayList<d> arrayList = cVar.f5062b;
                if (i8 >= arrayList.size()) {
                    canvas.restore();
                    return;
                }
                d dVar = arrayList.get(i8);
                if (dVar instanceof c) {
                    a((c) dVar, matrix2, canvas, i5, i6);
                } else {
                    if (dVar instanceof e) {
                        e eVar = (e) dVar;
                        float f5 = i5 / this.f5085j;
                        float f6 = i6 / this.f5086k;
                        float fMin = Math.min(f5, f6);
                        Matrix matrix3 = this.f5079c;
                        matrix3.set(matrix2);
                        matrix3.postScale(f5, f6);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix2.mapVectors(fArr);
                        float fHypot = (float) Math.hypot(fArr[c6], fArr[1]);
                        i7 = i8;
                        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f7 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                        float fMax = Math.max(fHypot, fHypot2);
                        float fAbs = fMax > 0.0f ? Math.abs(f7) / fMax : 0.0f;
                        if (fAbs != 0.0f) {
                            eVar.getClass();
                            Path path = this.f5077a;
                            path.reset();
                            c.a[] aVarArr = eVar.f5072a;
                            if (aVarArr != null) {
                                c.a.b(aVarArr, path);
                            }
                            Path path2 = this.f5078b;
                            path2.reset();
                            if (eVar instanceof a) {
                                path2.setFillType(eVar.f5074c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                path2.addPath(path, matrix3);
                                canvas.clipPath(path2);
                            } else {
                                b bVar = (b) eVar;
                                float f8 = bVar.f5056j;
                                if (f8 != 0.0f || bVar.f5057k != 1.0f) {
                                    float f9 = bVar.f5058l;
                                    float f10 = (f8 + f9) % 1.0f;
                                    float f11 = (bVar.f5057k + f9) % 1.0f;
                                    if (this.f == null) {
                                        this.f = new PathMeasure();
                                    }
                                    this.f.setPath(path, false);
                                    float length = this.f.getLength();
                                    float f12 = f10 * length;
                                    float f13 = f11 * length;
                                    path.reset();
                                    if (f12 > f13) {
                                        this.f.getSegment(f12, length, path, true);
                                        f = 0.0f;
                                        this.f.getSegment(0.0f, f13, path, true);
                                    } else {
                                        f = 0.0f;
                                        this.f.getSegment(f12, f13, path, true);
                                    }
                                    path.rLineTo(f, f);
                                }
                                path2.addPath(path, matrix3);
                                y.b bVar2 = bVar.f5053g;
                                if ((bVar2.f6035a != null) || bVar2.f6037c != 0) {
                                    if (this.f5081e == null) {
                                        Paint paint = new Paint(1);
                                        this.f5081e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    }
                                    Paint paint2 = this.f5081e;
                                    Shader shader = bVar2.f6035a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix3);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(bVar.f5055i * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        int i9 = bVar2.f6037c;
                                        float f14 = bVar.f5055i;
                                        PorterDuff.Mode mode = f.f5044k;
                                        paint2.setColor((i9 & 16777215) | (((int) (Color.alpha(i9) * f14)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    path2.setFillType(bVar.f5074c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(path2, paint2);
                                }
                                y.b bVar3 = bVar.f5052e;
                                if ((bVar3.f6035a != null) || bVar3.f6037c != 0) {
                                    if (this.f5080d == null) {
                                        z5 = true;
                                        Paint paint3 = new Paint(1);
                                        this.f5080d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    } else {
                                        z5 = true;
                                    }
                                    Paint paint4 = this.f5080d;
                                    Paint.Join join = bVar.f5060n;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = bVar.f5059m;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(bVar.o);
                                    Shader shader2 = bVar3.f6035a;
                                    if (shader2 == null) {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        shader2.setLocalMatrix(matrix3);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(bVar.f5054h * 255.0f));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(255);
                                        int i10 = bVar3.f6037c;
                                        float f15 = bVar.f5054h;
                                        PorterDuff.Mode mode2 = f.f5044k;
                                        paint4.setColor((i10 & 16777215) | (((int) (Color.alpha(i10) * f15)) << 24));
                                    }
                                    paint4.setColorFilter(null);
                                    paint4.setStrokeWidth(bVar.f * fAbs * fMin);
                                    canvas.drawPath(path2, paint4);
                                }
                            }
                        }
                    }
                    i8 = i7 + 1;
                    c6 = 0;
                }
                i7 = i8;
                i8 = i7 + 1;
                c6 = 0;
            }
        }
    }

    public static class g extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C0072f f5091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f5092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f5093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f5094e;
        public Bitmap f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f5095g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f5096h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f5097i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f5098j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f5099k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Paint f5100l;

        public g() {
            this.f5092c = null;
            this.f5093d = f.f5044k;
            this.f5091b = new C0072f();
        }

        public g(g gVar) {
            this.f5092c = null;
            this.f5093d = f.f5044k;
            if (gVar != null) {
                this.f5090a = gVar.f5090a;
                C0072f c0072f = new C0072f(gVar.f5091b);
                this.f5091b = c0072f;
                if (gVar.f5091b.f5081e != null) {
                    c0072f.f5081e = new Paint(gVar.f5091b.f5081e);
                }
                if (gVar.f5091b.f5080d != null) {
                    this.f5091b.f5080d = new Paint(gVar.f5091b.f5080d);
                }
                this.f5092c = gVar.f5092c;
                this.f5093d = gVar.f5093d;
                this.f5094e = gVar.f5094e;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5090a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new f(this);
        }
    }

    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f5101a;

        public h(Drawable.ConstantState constantState) {
            this.f5101a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f5101a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5101a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            f fVar = new f();
            fVar.f5043a = (VectorDrawable) this.f5101a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f5043a = (VectorDrawable) this.f5101a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f5043a = (VectorDrawable) this.f5101a.newDrawable(resources, theme);
            return fVar;
        }
    }

    public f() {
        this.f5048g = true;
        this.f5049h = new float[9];
        this.f5050i = new Matrix();
        this.f5051j = new Rect();
        this.f5045c = new g();
    }

    public f(g gVar) {
        this.f5048g = true;
        this.f5049h = new float[9];
        this.f5050i = new Matrix();
        this.f5051j = new Rect();
        this.f5045c = gVar;
        this.f5046d = a(gVar.f5092c, gVar.f5093d);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5045c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f5043a != null && Build.VERSION.SDK_INT >= 24) {
            return new h(this.f5043a.getConstantState());
        }
        this.f5045c.f5090a = getChangingConfigurations();
        return this.f5045c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f5045c.f5091b.f5084i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f5045c.f5091b.f5083h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        ColorStateList colorStateListA;
        C0072f c0072f;
        int i5;
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        g gVar = this.f5045c;
        gVar.f5091b = new C0072f();
        TypedArray typedArrayF = i.f(resources, theme, attributeSet, u0.a.f5022a);
        g gVar2 = this.f5045c;
        C0072f c0072f2 = gVar2.f5091b;
        int iC = i.c(typedArrayF, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (iC == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (iC != 5) {
            if (iC != 9) {
                switch (iC) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        gVar2.f5093d = mode;
        int i6 = 1;
        if (i.e(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i7 = typedValue.type;
            if (i7 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i7 < 28 || i7 > 31) {
                Resources resources2 = typedArrayF.getResources();
                try {
                    colorStateListA = y.a.a(resources2, resources2.getXml(typedArrayF.getResourceId(1, 0)), theme);
                } catch (Exception e5) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e5);
                    colorStateListA = null;
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        } else {
            colorStateListA = null;
        }
        if (colorStateListA != null) {
            gVar2.f5092c = colorStateListA;
        }
        boolean z5 = gVar2.f5094e;
        if (i.e(xmlPullParser, "autoMirrored")) {
            z5 = typedArrayF.getBoolean(5, z5);
        }
        gVar2.f5094e = z5;
        c0072f2.f5085j = i.b(typedArrayF, xmlPullParser, "viewportWidth", 7, c0072f2.f5085j);
        float fB = i.b(typedArrayF, xmlPullParser, "viewportHeight", 8, c0072f2.f5086k);
        c0072f2.f5086k = fB;
        if (c0072f2.f5085j <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fB <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0072f2.f5083h = typedArrayF.getDimension(3, c0072f2.f5083h);
        float dimension = typedArrayF.getDimension(2, c0072f2.f5084i);
        c0072f2.f5084i = dimension;
        if (c0072f2.f5083h <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c0072f2.setAlpha(i.b(typedArrayF, xmlPullParser, "alpha", 4, c0072f2.getAlpha()));
        String string = typedArrayF.getString(0);
        if (string != null) {
            c0072f2.f5088m = string;
            c0072f2.o.put(string, c0072f2);
        }
        typedArrayF.recycle();
        gVar.f5090a = getChangingConfigurations();
        gVar.f5099k = true;
        g gVar3 = this.f5045c;
        C0072f c0072f3 = gVar3.f5091b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0072f3.f5082g);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z6 = true;
        for (int i8 = 3; eventType != i6 && (xmlPullParser.getDepth() >= depth || eventType != i8); i8 = 3) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                c cVar = (c) arrayDeque.peek();
                boolean zEquals = FileBrowserDialog.EXTRA_PATH.equals(name);
                i5 = depth;
                n.b<String, Object> bVar = c0072f3.o;
                if (zEquals) {
                    b bVar2 = new b();
                    TypedArray typedArrayF2 = i.f(resources, theme, attributeSet, u0.a.f5024c);
                    if (i.e(xmlPullParser, "pathData")) {
                        String string2 = typedArrayF2.getString(0);
                        if (string2 != null) {
                            bVar2.f5073b = string2;
                        }
                        String string3 = typedArrayF2.getString(2);
                        if (string3 != null) {
                            bVar2.f5072a = z.c.c(string3);
                        }
                        bVar2.f5053g = i.a(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                        c0072f = c0072f3;
                        bVar2.f5055i = i.b(typedArrayF2, xmlPullParser, "fillAlpha", 12, bVar2.f5055i);
                        int iC2 = i.c(typedArrayF2, xmlPullParser, "strokeLineCap", 8, -1);
                        Paint.Cap cap = bVar2.f5059m;
                        if (iC2 == 0) {
                            cap = Paint.Cap.BUTT;
                        } else if (iC2 == 1) {
                            cap = Paint.Cap.ROUND;
                        } else if (iC2 == 2) {
                            cap = Paint.Cap.SQUARE;
                        }
                        bVar2.f5059m = cap;
                        int iC3 = i.c(typedArrayF2, xmlPullParser, "strokeLineJoin", 9, -1);
                        Paint.Join join = bVar2.f5060n;
                        if (iC3 == 0) {
                            join = Paint.Join.MITER;
                        } else if (iC3 == 1) {
                            join = Paint.Join.ROUND;
                        } else if (iC3 == 2) {
                            join = Paint.Join.BEVEL;
                        }
                        bVar2.f5060n = join;
                        bVar2.o = i.b(typedArrayF2, xmlPullParser, "strokeMiterLimit", 10, bVar2.o);
                        bVar2.f5052e = i.a(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                        bVar2.f5054h = i.b(typedArrayF2, xmlPullParser, "strokeAlpha", 11, bVar2.f5054h);
                        bVar2.f = i.b(typedArrayF2, xmlPullParser, "strokeWidth", 4, bVar2.f);
                        bVar2.f5057k = i.b(typedArrayF2, xmlPullParser, "trimPathEnd", 6, bVar2.f5057k);
                        bVar2.f5058l = i.b(typedArrayF2, xmlPullParser, "trimPathOffset", 7, bVar2.f5058l);
                        bVar2.f5056j = i.b(typedArrayF2, xmlPullParser, "trimPathStart", 5, bVar2.f5056j);
                        bVar2.f5074c = i.c(typedArrayF2, xmlPullParser, "fillType", 13, bVar2.f5074c);
                    } else {
                        c0072f = c0072f3;
                    }
                    typedArrayF2.recycle();
                    cVar.f5062b.add(bVar2);
                    if (bVar2.getPathName() != null) {
                        bVar.put(bVar2.getPathName(), bVar2);
                    }
                    gVar3.f5090a |= bVar2.f5075d;
                    z6 = false;
                } else {
                    c0072f = c0072f3;
                    if ("clip-path".equals(name)) {
                        a aVar = new a();
                        if (i.e(xmlPullParser, "pathData")) {
                            TypedArray typedArrayF3 = i.f(resources, theme, attributeSet, u0.a.f5025d);
                            String string4 = typedArrayF3.getString(0);
                            if (string4 != null) {
                                aVar.f5073b = string4;
                            }
                            String string5 = typedArrayF3.getString(1);
                            if (string5 != null) {
                                aVar.f5072a = z.c.c(string5);
                            }
                            aVar.f5074c = i.c(typedArrayF3, xmlPullParser, "fillType", 2, 0);
                            typedArrayF3.recycle();
                        }
                        cVar.f5062b.add(aVar);
                        if (aVar.getPathName() != null) {
                            bVar.put(aVar.getPathName(), aVar);
                        }
                        gVar3.f5090a = aVar.f5075d | gVar3.f5090a;
                    } else if ("group".equals(name)) {
                        c cVar2 = new c();
                        TypedArray typedArrayF4 = i.f(resources, theme, attributeSet, u0.a.f5023b);
                        cVar2.f5063c = i.b(typedArrayF4, xmlPullParser, "rotation", 5, cVar2.f5063c);
                        cVar2.f5064d = typedArrayF4.getFloat(1, cVar2.f5064d);
                        cVar2.f5065e = typedArrayF4.getFloat(2, cVar2.f5065e);
                        cVar2.f = i.b(typedArrayF4, xmlPullParser, "scaleX", 3, cVar2.f);
                        cVar2.f5066g = i.b(typedArrayF4, xmlPullParser, "scaleY", 4, cVar2.f5066g);
                        cVar2.f5067h = i.b(typedArrayF4, xmlPullParser, "translateX", 6, cVar2.f5067h);
                        cVar2.f5068i = i.b(typedArrayF4, xmlPullParser, "translateY", 7, cVar2.f5068i);
                        String string6 = typedArrayF4.getString(0);
                        if (string6 != null) {
                            cVar2.f5071l = string6;
                        }
                        cVar2.c();
                        typedArrayF4.recycle();
                        cVar.f5062b.add(cVar2);
                        arrayDeque.push(cVar2);
                        if (cVar2.getGroupName() != null) {
                            bVar.put(cVar2.getGroupName(), cVar2);
                        }
                        gVar3.f5090a = cVar2.f5070k | gVar3.f5090a;
                    }
                }
            } else {
                c0072f = c0072f3;
                i5 = depth;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            depth = i5;
            c0072f3 = c0072f;
            i6 = 1;
        }
        if (z6) {
            throw new XmlPullParserException("no path defined");
        }
        this.f5046d = a(gVar.f5092c, gVar.f5093d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            this.f5045c = new g(this.f5045c);
            this.f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j5) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j5);
        } else {
            super.scheduleSelf(runnable, j5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setAlpha(i5);
        } else if (this.f5045c.f5091b.getRootAlpha() != i5) {
            this.f5045c.f5091b.setRootAlpha(i5);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5047e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i5) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            a0.b.d(drawable, i5);
        } else {
            setTintList(ColorStateList.valueOf(i5));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.setVisible(z5, z6) : super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public static class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f5061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<d> f5062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f5064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f5065e;
        public float f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f5066g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f5067h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f5068i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Matrix f5069j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f5070k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f5071l;

        public c() {
            this.f5061a = new Matrix();
            this.f5062b = new ArrayList<>();
            this.f5063c = 0.0f;
            this.f5064d = 0.0f;
            this.f5065e = 0.0f;
            this.f = 1.0f;
            this.f5066g = 1.0f;
            this.f5067h = 0.0f;
            this.f5068i = 0.0f;
            this.f5069j = new Matrix();
            this.f5071l = null;
        }

        @Override // u0.f.d
        public final boolean a() {
            int i5 = 0;
            while (true) {
                ArrayList<d> arrayList = this.f5062b;
                if (i5 >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i5).a()) {
                    return true;
                }
                i5++;
            }
        }

        @Override // u0.f.d
        public final boolean b(int[] iArr) {
            int i5 = 0;
            boolean zB = false;
            while (true) {
                ArrayList<d> arrayList = this.f5062b;
                if (i5 >= arrayList.size()) {
                    return zB;
                }
                zB |= arrayList.get(i5).b(iArr);
                i5++;
            }
        }

        public final void c() {
            Matrix matrix = this.f5069j;
            matrix.reset();
            matrix.postTranslate(-this.f5064d, -this.f5065e);
            matrix.postScale(this.f, this.f5066g);
            matrix.postRotate(this.f5063c, 0.0f, 0.0f);
            matrix.postTranslate(this.f5067h + this.f5064d, this.f5068i + this.f5065e);
        }

        public String getGroupName() {
            return this.f5071l;
        }

        public Matrix getLocalMatrix() {
            return this.f5069j;
        }

        public float getPivotX() {
            return this.f5064d;
        }

        public float getPivotY() {
            return this.f5065e;
        }

        public float getRotation() {
            return this.f5063c;
        }

        public float getScaleX() {
            return this.f;
        }

        public float getScaleY() {
            return this.f5066g;
        }

        public float getTranslateX() {
            return this.f5067h;
        }

        public float getTranslateY() {
            return this.f5068i;
        }

        public void setPivotX(float f) {
            if (f != this.f5064d) {
                this.f5064d = f;
                c();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f5065e) {
                this.f5065e = f;
                c();
            }
        }

        public void setRotation(float f) {
            if (f != this.f5063c) {
                this.f5063c = f;
                c();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f) {
                this.f = f;
                c();
            }
        }

        public void setScaleY(float f) {
            if (f != this.f5066g) {
                this.f5066g = f;
                c();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.f5067h) {
                this.f5067h = f;
                c();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.f5068i) {
                this.f5068i = f;
                c();
            }
        }

        public c(c cVar, n.b<String, Object> bVar) {
            e aVar;
            this.f5061a = new Matrix();
            this.f5062b = new ArrayList<>();
            this.f5063c = 0.0f;
            this.f5064d = 0.0f;
            this.f5065e = 0.0f;
            this.f = 1.0f;
            this.f5066g = 1.0f;
            this.f5067h = 0.0f;
            this.f5068i = 0.0f;
            Matrix matrix = new Matrix();
            this.f5069j = matrix;
            this.f5071l = null;
            this.f5063c = cVar.f5063c;
            this.f5064d = cVar.f5064d;
            this.f5065e = cVar.f5065e;
            this.f = cVar.f;
            this.f5066g = cVar.f5066g;
            this.f5067h = cVar.f5067h;
            this.f5068i = cVar.f5068i;
            String str = cVar.f5071l;
            this.f5071l = str;
            this.f5070k = cVar.f5070k;
            if (str != null) {
                bVar.put(str, this);
            }
            matrix.set(cVar.f5069j);
            ArrayList<d> arrayList = cVar.f5062b;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                d dVar = arrayList.get(i5);
                if (dVar instanceof c) {
                    this.f5062b.add(new c((c) dVar, bVar));
                } else {
                    if (dVar instanceof b) {
                        aVar = new b((b) dVar);
                    } else {
                        if (!(dVar instanceof a)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        aVar = new a((a) dVar);
                    }
                    this.f5062b.add(aVar);
                    String str2 = aVar.f5073b;
                    if (str2 != null) {
                        bVar.put(str2, aVar);
                    }
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f5043a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f5051j;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f5047e;
        if (colorFilter == null) {
            colorFilter = this.f5046d;
        }
        Matrix matrix = this.f5050i;
        canvas.getMatrix(matrix);
        float[] fArr = this.f5049h;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && a0.b.b(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        g gVar = this.f5045c;
        Bitmap bitmap = gVar.f;
        if (bitmap == null) {
            gVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            gVar.f5099k = true;
        } else {
            if (!(iMin == bitmap.getWidth() && iMin2 == gVar.f.getHeight())) {
            }
        }
        if (this.f5048g) {
            g gVar2 = this.f5045c;
            if (!(!gVar2.f5099k && gVar2.f5095g == gVar2.f5092c && gVar2.f5096h == gVar2.f5093d && gVar2.f5098j == gVar2.f5094e && gVar2.f5097i == gVar2.f5091b.getRootAlpha())) {
                g gVar3 = this.f5045c;
                gVar3.f.eraseColor(0);
                Canvas canvas2 = new Canvas(gVar3.f);
                C0072f c0072f = gVar3.f5091b;
                c0072f.a(c0072f.f5082g, C0072f.f5076p, canvas2, iMin, iMin2);
                g gVar4 = this.f5045c;
                gVar4.f5095g = gVar4.f5092c;
                gVar4.f5096h = gVar4.f5093d;
                gVar4.f5097i = gVar4.f5091b.getRootAlpha();
                gVar4.f5098j = gVar4.f5094e;
                gVar4.f5099k = false;
            }
        } else {
            g gVar5 = this.f5045c;
            gVar5.f.eraseColor(0);
            Canvas canvas3 = new Canvas(gVar5.f);
            C0072f c0072f2 = gVar5.f5091b;
            c0072f2.a(c0072f2.f5082g, C0072f.f5076p, canvas3, iMin, iMin2);
        }
        g gVar6 = this.f5045c;
        if ((gVar6.f5091b.getRootAlpha() < 255) || colorFilter != null) {
            if (gVar6.f5100l == null) {
                Paint paint2 = new Paint();
                gVar6.f5100l = paint2;
                paint2.setFilterBitmap(true);
            }
            gVar6.f5100l.setAlpha(gVar6.f5091b.getRootAlpha());
            gVar6.f5100l.setColorFilter(colorFilter);
            paint = gVar6.f5100l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(gVar6.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getAlpha() : this.f5045c.f5091b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.getColorFilter() : this.f5047e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f5043a;
        return drawable != null ? drawable.isAutoMirrored() : this.f5045c.f5094e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            g gVar = this.f5045c;
            if (gVar != null) {
                C0072f c0072f = gVar.f5091b;
                if (c0072f.f5089n == null) {
                    c0072f.f5089n = Boolean.valueOf(c0072f.f5082g.a());
                }
                if (c0072f.f5089n.booleanValue() || ((colorStateList = this.f5045c.f5092c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z5;
        PorterDuff.Mode mode;
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        g gVar = this.f5045c;
        ColorStateList colorStateList = gVar.f5092c;
        if (colorStateList == null || (mode = gVar.f5093d) == null) {
            z5 = false;
        } else {
            this.f5046d = a(colorStateList, mode);
            invalidateSelf();
            z5 = true;
        }
        C0072f c0072f = gVar.f5091b;
        if (c0072f.f5089n == null) {
            c0072f.f5089n = Boolean.valueOf(c0072f.f5082g.a());
        }
        if (c0072f.f5089n.booleanValue()) {
            boolean zB = gVar.f5091b.f5082g.b(iArr);
            gVar.f5099k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z5;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setAutoMirrored(z5);
        } else {
            this.f5045c.f5094e = z5;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        g gVar = this.f5045c;
        if (gVar.f5092c != colorStateList) {
            gVar.f5092c = colorStateList;
            this.f5046d = a(colorStateList, gVar.f5093d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5043a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        g gVar = this.f5045c;
        if (gVar.f5093d != mode) {
            gVar.f5093d = mode;
            this.f5046d = a(gVar.f5092c, mode);
            invalidateSelf();
        }
    }
}
