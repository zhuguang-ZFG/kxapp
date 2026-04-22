package v1;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f5296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f5297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f5298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f5299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f5300e;

    @Deprecated
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f5301g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f5302h = new ArrayList();

    public static class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f5303b;

        public a(c cVar) {
            this.f5303b = cVar;
        }

        @Override // v1.l.f
        public final void a(Matrix matrix, u1.a aVar, int i5, Canvas canvas) {
            c cVar = this.f5303b;
            float f = cVar.f;
            float f5 = cVar.f5312g;
            RectF rectF = new RectF(cVar.f5308b, cVar.f5309c, cVar.f5310d, cVar.f5311e);
            aVar.getClass();
            boolean z5 = f5 < 0.0f;
            Path path = aVar.f5111g;
            int[] iArr = u1.a.f5104k;
            if (z5) {
                iArr[0] = 0;
                iArr[1] = aVar.f;
                iArr[2] = aVar.f5110e;
                iArr[3] = aVar.f5109d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f, f5);
                path.close();
                float f6 = -i5;
                rectF.inset(f6, f6);
                iArr[0] = 0;
                iArr[1] = aVar.f5109d;
                iArr[2] = aVar.f5110e;
                iArr[3] = aVar.f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f7 = 1.0f - (i5 / fWidth);
            float[] fArr = u1.a.f5105l;
            fArr[1] = f7;
            fArr[2] = ((1.0f - f7) / 2.0f) + f7;
            RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
            Paint paint = aVar.f5107b;
            paint.setShader(radialGradient);
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z5) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f5112h);
            }
            canvas.drawArc(rectF, f, f5, true, paint);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f5304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f5305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f5306d;

        public b(d dVar, float f, float f5) {
            this.f5304b = dVar;
            this.f5305c = f;
            this.f5306d = f5;
        }

        @Override // v1.l.f
        public final void a(Matrix matrix, u1.a aVar, int i5, Canvas canvas) {
            d dVar = this.f5304b;
            float f = dVar.f5314c;
            float f5 = this.f5306d;
            float f6 = dVar.f5313b;
            float f7 = this.f5305c;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f5, f6 - f7), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(f7, f5);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i5;
            rectF.offset(0.0f, -i5);
            int[] iArr = u1.a.f5102i;
            iArr[0] = aVar.f;
            iArr[1] = aVar.f5110e;
            iArr[2] = aVar.f5109d;
            Paint paint = aVar.f5108c;
            float f8 = rectF.left;
            paint.setShader(new LinearGradient(f8, rectF.top, f8, rectF.bottom, iArr, u1.a.f5103j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        public final float b() {
            d dVar = this.f5304b;
            return (float) Math.toDegrees(Math.atan((dVar.f5314c - this.f5306d) / (dVar.f5313b - this.f5305c)));
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f5307h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f5308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f5309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f5310d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f5311e;

        @Deprecated
        public float f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f5312g;

        @Override // v1.l.e
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f5315a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f5307h;
            rectF.set(this.f5308b, this.f5309c, this.f5310d, this.f5311e);
            path.arcTo(rectF, this.f, this.f5312g, false);
            path.transform(matrix);
        }

        public c(float f, float f5, float f6, float f7) {
            this.f5308b = f;
            this.f5309c = f5;
            this.f5310d = f6;
            this.f5311e = f7;
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f5313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5314c;

        @Override // v1.l.e
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f5315a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f5313b, this.f5314c);
            path.transform(matrix);
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f5315a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Matrix f5316a = new Matrix();

        public abstract void a(Matrix matrix, u1.a aVar, int i5, Canvas canvas);
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f5301g;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((e) arrayList.get(i5)).a(matrix, path);
        }
    }

    public final void e(float f5, float f6, float f7) {
        this.f5296a = 0.0f;
        this.f5297b = f5;
        this.f5298c = 0.0f;
        this.f5299d = f5;
        this.f5300e = f6;
        this.f = (f6 + f7) % 360.0f;
        this.f5301g.clear();
        this.f5302h.clear();
    }

    public final void a(float f5, float f6, float f7, float f8, float f9, float f10) {
        c cVar = new c(f5, f6, f7, f8);
        cVar.f = f9;
        cVar.f5312g = f10;
        this.f5301g.add(cVar);
        a aVar = new a(cVar);
        float f11 = f9 + f10;
        boolean z5 = f10 < 0.0f;
        if (z5) {
            f9 = (f9 + 180.0f) % 360.0f;
        }
        float f12 = z5 ? (180.0f + f11) % 360.0f : f11;
        b(f9);
        this.f5302h.add(aVar);
        this.f5300e = f12;
        double d5 = f11;
        this.f5298c = (((f7 - f5) / 2.0f) * ((float) Math.cos(Math.toRadians(d5)))) + ((f5 + f7) * 0.5f);
        this.f5299d = (((f8 - f6) / 2.0f) * ((float) Math.sin(Math.toRadians(d5)))) + ((f6 + f8) * 0.5f);
    }

    public final void b(float f5) {
        float f6 = this.f5300e;
        if (f6 == f5) {
            return;
        }
        float f7 = ((f5 - f6) + 360.0f) % 360.0f;
        if (f7 > 180.0f) {
            return;
        }
        float f8 = this.f5298c;
        float f9 = this.f5299d;
        c cVar = new c(f8, f9, f8, f9);
        cVar.f = this.f5300e;
        cVar.f5312g = f7;
        this.f5302h.add(new a(cVar));
        this.f5300e = f5;
    }

    public final void d(float f5, float f6) {
        d dVar = new d();
        dVar.f5313b = f5;
        dVar.f5314c = f6;
        this.f5301g.add(dVar);
        b bVar = new b(dVar, this.f5298c, this.f5299d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.f5302h.add(bVar);
        this.f5300e = fB2;
        this.f5298c = f5;
        this.f5299d = f6;
    }

    public l() {
        e(0.0f, 270.0f, 0.0f);
    }
}
