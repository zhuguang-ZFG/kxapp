package p1;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.kvenjoy.kdraw.R;
import g0.v;
import java.util.WeakHashMap;
import p1.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {
    public float A;
    public float B;
    public int[] C;
    public boolean D;
    public final TextPaint E;
    public final TextPaint F;
    public TimeInterpolator G;
    public TimeInterpolator H;
    public float I;
    public float J;
    public float K;
    public ColorStateList L;
    public float M;
    public StaticLayout N;
    public CharSequence O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f4233e;
    public final RectF f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4239l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4240m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4241n;
    public float o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f4242p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4243q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4244r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Typeface f4245s;
    public Typeface t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f4246u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public s1.a f4247v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f4248w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f4249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4250y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Bitmap f4251z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4234g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4235h = 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4236i = 15.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4237j = 15.0f;
    public final int P = i.f4267m;

    public c(View view) {
        this.f4229a = view;
        TextPaint textPaint = new TextPaint(129);
        this.E = textPaint;
        this.F = new TextPaint(textPaint);
        this.f4233e = new Rect();
        this.f4232d = new Rect();
        this.f = new RectF();
    }

    public static int a(int i5, int i6, float f) {
        float f5 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i6) * f) + (Color.alpha(i5) * f5)), (int) ((Color.red(i6) * f) + (Color.red(i5) * f5)), (int) ((Color.green(i6) * f) + (Color.green(i5) * f5)), (int) ((Color.blue(i6) * f) + (Color.blue(i5) * f5)));
    }

    public static float f(float f, float f5, float f6, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f6 = timeInterpolator.getInterpolation(f6);
        }
        LinearInterpolator linearInterpolator = y0.a.f6057a;
        return androidx.activity.b.g(f5, f, f6, f);
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.C;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        boolean z5;
        Rect rect = this.f4233e;
        if (rect.width() <= 0 || rect.height() <= 0) {
            z5 = false;
        } else {
            Rect rect2 = this.f4232d;
            if (rect2.width() > 0 && rect2.height() > 0) {
                z5 = true;
            }
        }
        this.f4230b = z5;
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f4239l != colorStateList) {
            this.f4239l = colorStateList;
            h();
        }
    }

    public final float b() {
        if (this.f4248w == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.F;
        textPaint.setTextSize(this.f4237j);
        textPaint.setTypeface(this.f4245s);
        textPaint.setLetterSpacing(this.M);
        CharSequence charSequence = this.f4248w;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(CharSequence charSequence) {
        WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
        return (this.f4229a.getLayoutDirection() == 1 ? e0.d.f3031d : e0.d.f3030c).b(charSequence, charSequence.length());
    }

    public final void d(float f) {
        boolean z5;
        float f5;
        StaticLayout staticLayoutA;
        if (this.f4248w == null) {
            return;
        }
        float fWidth = this.f4233e.width();
        float fWidth2 = this.f4232d.width();
        if (Math.abs(f - this.f4237j) < 0.001f) {
            f5 = this.f4237j;
            this.A = 1.0f;
            Typeface typeface = this.f4246u;
            Typeface typeface2 = this.f4245s;
            if (typeface != typeface2) {
                this.f4246u = typeface2;
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            float f6 = this.f4236i;
            Typeface typeface3 = this.f4246u;
            Typeface typeface4 = this.t;
            if (typeface3 != typeface4) {
                this.f4246u = typeface4;
                z5 = true;
            } else {
                z5 = false;
            }
            if (Math.abs(f - f6) < 0.001f) {
                this.A = 1.0f;
            } else {
                this.A = f / this.f4236i;
            }
            float f7 = this.f4237j / this.f4236i;
            fWidth = fWidth2 * f7 > fWidth ? Math.min(fWidth / f7, fWidth2) : fWidth2;
            f5 = f6;
        }
        if (fWidth > 0.0f) {
            z5 = this.B != f5 || this.D || z5;
            this.B = f5;
            this.D = false;
        }
        if (this.f4249x == null || z5) {
            TextPaint textPaint = this.E;
            textPaint.setTextSize(this.B);
            textPaint.setTypeface(this.f4246u);
            textPaint.setLinearText(this.A != 1.0f);
            boolean zC = c(this.f4248w);
            this.f4250y = zC;
            try {
                i iVar = new i(this.f4248w, textPaint, (int) fWidth);
                iVar.f4280l = TextUtils.TruncateAt.END;
                iVar.f4279k = zC;
                iVar.f4274e = Layout.Alignment.ALIGN_NORMAL;
                iVar.f4278j = false;
                iVar.f = 1;
                iVar.f4275g = 0.0f;
                iVar.f4276h = 1.0f;
                iVar.f4277i = this.P;
                staticLayoutA = iVar.a();
            } catch (i.a e5) {
                Log.e("CollapsingTextHelper", e5.getCause().getMessage(), e5);
                staticLayoutA = null;
            }
            staticLayoutA.getClass();
            this.N = staticLayoutA;
            this.f4249x = staticLayoutA.getText();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        float fCenterX;
        StaticLayout staticLayout;
        int i5;
        float fDescent;
        int i6;
        float fCenterX2;
        float f;
        Bitmap bitmap;
        float f5;
        StaticLayout staticLayout2;
        View view = this.f4229a;
        if (view.getHeight() <= 0 || view.getWidth() <= 0) {
            return;
        }
        float f6 = this.B;
        d(this.f4237j);
        CharSequence charSequence = this.f4249x;
        TextPaint textPaint = this.E;
        if (charSequence != null && (staticLayout2 = this.N) != null) {
            this.O = TextUtils.ellipsize(charSequence, textPaint, staticLayout2.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.O;
        float fMeasureText = charSequence2 != null ? textPaint.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f4235h, this.f4250y ? 1 : 0);
        int i7 = absoluteGravity & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        Rect rect = this.f4233e;
        if (i7 != 48) {
            this.f4241n = i7 != 80 ? rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f) : textPaint.ascent() + rect.bottom;
        } else {
            this.f4241n = rect.top;
        }
        int i8 = absoluteGravity & 8388615;
        if (i8 == 1) {
            fCenterX = rect.centerX();
            fMeasureText /= 2.0f;
        } else {
            if (i8 != 5) {
                this.f4242p = rect.left;
                d(this.f4236i);
                float height = this.N == null ? r3.getHeight() : 0.0f;
                CharSequence charSequence3 = this.f4249x;
                float fMeasureText2 = charSequence3 == null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
                staticLayout = this.N;
                if (staticLayout != null) {
                    staticLayout.getLineLeft(0);
                }
                int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f4234g, this.f4250y ? 1 : 0);
                i5 = absoluteGravity2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                Rect rect2 = this.f4232d;
                if (i5 != 48) {
                    fDescent = rect2.top;
                } else {
                    if (i5 != 80) {
                        this.f4240m = rect2.centerY() - (height / 2.0f);
                        i6 = absoluteGravity2 & 8388615;
                        if (i6 == 1) {
                            fCenterX2 = rect2.centerX();
                            fMeasureText2 /= 2.0f;
                        } else {
                            if (i6 != 5) {
                                f = rect2.left;
                                this.o = f;
                                bitmap = this.f4251z;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    this.f4251z = null;
                                }
                                k(f6);
                                float f7 = this.f4231c;
                                RectF rectF = this.f;
                                rectF.left = f(rect2.left, rect.left, f7, this.G);
                                rectF.top = f(this.f4240m, this.f4241n, f7, this.G);
                                rectF.right = f(rect2.right, rect.right, f7, this.G);
                                rectF.bottom = f(rect2.bottom, rect.bottom, f7, this.G);
                                this.f4243q = f(this.o, this.f4242p, f7, this.G);
                                this.f4244r = f(this.f4240m, this.f4241n, f7, this.G);
                                k(f(this.f4236i, this.f4237j, f7, this.H));
                                o0.b bVar = y0.a.f6058b;
                                f(0.0f, 1.0f, 1.0f - f7, bVar);
                                WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
                                view.postInvalidateOnAnimation();
                                f(1.0f, 0.0f, f7, bVar);
                                view.postInvalidateOnAnimation();
                                ColorStateList colorStateList = this.f4239l;
                                ColorStateList colorStateList2 = this.f4238k;
                                textPaint.setColor(colorStateList == colorStateList2 ? a(e(colorStateList2), e(this.f4239l), f7) : e(colorStateList));
                                f5 = this.M;
                                if (f5 != 0.0f) {
                                    f5 = f(0.0f, f5, f7, bVar);
                                }
                                textPaint.setLetterSpacing(f5);
                                textPaint.setShadowLayer(f(0.0f, this.I, f7, null), f(0.0f, this.J, f7, null), f(0.0f, this.K, f7, null), a(e(null), e(this.L), f7));
                                view.postInvalidateOnAnimation();
                            }
                            fCenterX2 = rect2.right;
                        }
                        f = fCenterX2 - fMeasureText2;
                        this.o = f;
                        bitmap = this.f4251z;
                        if (bitmap != null) {
                        }
                        k(f6);
                        float f72 = this.f4231c;
                        RectF rectF2 = this.f;
                        rectF2.left = f(rect2.left, rect.left, f72, this.G);
                        rectF2.top = f(this.f4240m, this.f4241n, f72, this.G);
                        rectF2.right = f(rect2.right, rect.right, f72, this.G);
                        rectF2.bottom = f(rect2.bottom, rect.bottom, f72, this.G);
                        this.f4243q = f(this.o, this.f4242p, f72, this.G);
                        this.f4244r = f(this.f4240m, this.f4241n, f72, this.G);
                        k(f(this.f4236i, this.f4237j, f72, this.H));
                        o0.b bVar2 = y0.a.f6058b;
                        f(0.0f, 1.0f, 1.0f - f72, bVar2);
                        WeakHashMap<View, v> weakHashMap2 = g0.p.f3208a;
                        view.postInvalidateOnAnimation();
                        f(1.0f, 0.0f, f72, bVar2);
                        view.postInvalidateOnAnimation();
                        ColorStateList colorStateList3 = this.f4239l;
                        ColorStateList colorStateList22 = this.f4238k;
                        textPaint.setColor(colorStateList3 == colorStateList22 ? a(e(colorStateList22), e(this.f4239l), f72) : e(colorStateList3));
                        f5 = this.M;
                        if (f5 != 0.0f) {
                        }
                        textPaint.setLetterSpacing(f5);
                        textPaint.setShadowLayer(f(0.0f, this.I, f72, null), f(0.0f, this.J, f72, null), f(0.0f, this.K, f72, null), a(e(null), e(this.L), f72));
                        view.postInvalidateOnAnimation();
                    }
                    fDescent = textPaint.descent() + (rect2.bottom - height);
                }
                this.f4240m = fDescent;
                i6 = absoluteGravity2 & 8388615;
                if (i6 == 1) {
                }
                f = fCenterX2 - fMeasureText2;
                this.o = f;
                bitmap = this.f4251z;
                if (bitmap != null) {
                }
                k(f6);
                float f722 = this.f4231c;
                RectF rectF22 = this.f;
                rectF22.left = f(rect2.left, rect.left, f722, this.G);
                rectF22.top = f(this.f4240m, this.f4241n, f722, this.G);
                rectF22.right = f(rect2.right, rect.right, f722, this.G);
                rectF22.bottom = f(rect2.bottom, rect.bottom, f722, this.G);
                this.f4243q = f(this.o, this.f4242p, f722, this.G);
                this.f4244r = f(this.f4240m, this.f4241n, f722, this.G);
                k(f(this.f4236i, this.f4237j, f722, this.H));
                o0.b bVar22 = y0.a.f6058b;
                f(0.0f, 1.0f, 1.0f - f722, bVar22);
                WeakHashMap<View, v> weakHashMap22 = g0.p.f3208a;
                view.postInvalidateOnAnimation();
                f(1.0f, 0.0f, f722, bVar22);
                view.postInvalidateOnAnimation();
                ColorStateList colorStateList32 = this.f4239l;
                ColorStateList colorStateList222 = this.f4238k;
                textPaint.setColor(colorStateList32 == colorStateList222 ? a(e(colorStateList222), e(this.f4239l), f722) : e(colorStateList32));
                f5 = this.M;
                if (f5 != 0.0f) {
                }
                textPaint.setLetterSpacing(f5);
                textPaint.setShadowLayer(f(0.0f, this.I, f722, null), f(0.0f, this.J, f722, null), f(0.0f, this.K, f722, null), a(e(null), e(this.L), f722));
                view.postInvalidateOnAnimation();
            }
            fCenterX = rect.right;
        }
        this.f4242p = fCenterX - fMeasureText;
        d(this.f4236i);
        if (this.N == null) {
        }
        CharSequence charSequence32 = this.f4249x;
        if (charSequence32 == null) {
        }
        staticLayout = this.N;
        if (staticLayout != null) {
        }
        int absoluteGravity22 = Gravity.getAbsoluteGravity(this.f4234g, this.f4250y ? 1 : 0);
        i5 = absoluteGravity22 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        Rect rect22 = this.f4232d;
        if (i5 != 48) {
        }
        this.f4240m = fDescent;
        i6 = absoluteGravity22 & 8388615;
        if (i6 == 1) {
        }
        f = fCenterX2 - fMeasureText2;
        this.o = f;
        bitmap = this.f4251z;
        if (bitmap != null) {
        }
        k(f6);
        float f7222 = this.f4231c;
        RectF rectF222 = this.f;
        rectF222.left = f(rect22.left, rect.left, f7222, this.G);
        rectF222.top = f(this.f4240m, this.f4241n, f7222, this.G);
        rectF222.right = f(rect22.right, rect.right, f7222, this.G);
        rectF222.bottom = f(rect22.bottom, rect.bottom, f7222, this.G);
        this.f4243q = f(this.o, this.f4242p, f7222, this.G);
        this.f4244r = f(this.f4240m, this.f4241n, f7222, this.G);
        k(f(this.f4236i, this.f4237j, f7222, this.H));
        o0.b bVar222 = y0.a.f6058b;
        f(0.0f, 1.0f, 1.0f - f7222, bVar222);
        WeakHashMap<View, v> weakHashMap222 = g0.p.f3208a;
        view.postInvalidateOnAnimation();
        f(1.0f, 0.0f, f7222, bVar222);
        view.postInvalidateOnAnimation();
        ColorStateList colorStateList322 = this.f4239l;
        ColorStateList colorStateList2222 = this.f4238k;
        textPaint.setColor(colorStateList322 == colorStateList2222 ? a(e(colorStateList2222), e(this.f4239l), f7222) : e(colorStateList322));
        f5 = this.M;
        if (f5 != 0.0f) {
        }
        textPaint.setLetterSpacing(f5);
        textPaint.setShadowLayer(f(0.0f, this.I, f7222, null), f(0.0f, this.J, f7222, null), f(0.0f, this.K, f7222, null), a(e(null), e(this.L), f7222));
        view.postInvalidateOnAnimation();
    }

    public final void j(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f != this.f4231c) {
            this.f4231c = f;
            RectF rectF = this.f;
            float f5 = this.f4232d.left;
            Rect rect = this.f4233e;
            rectF.left = f(f5, rect.left, f, this.G);
            rectF.top = f(this.f4240m, this.f4241n, f, this.G);
            rectF.right = f(r3.right, rect.right, f, this.G);
            rectF.bottom = f(r3.bottom, rect.bottom, f, this.G);
            this.f4243q = f(this.o, this.f4242p, f, this.G);
            this.f4244r = f(this.f4240m, this.f4241n, f, this.G);
            k(f(this.f4236i, this.f4237j, f, this.H));
            o0.b bVar = y0.a.f6058b;
            f(0.0f, 1.0f, 1.0f - f, bVar);
            WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
            View view = this.f4229a;
            view.postInvalidateOnAnimation();
            f(1.0f, 0.0f, f, bVar);
            view.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f4239l;
            ColorStateList colorStateList2 = this.f4238k;
            TextPaint textPaint = this.E;
            textPaint.setColor(colorStateList != colorStateList2 ? a(e(colorStateList2), e(this.f4239l), f) : e(colorStateList));
            float f6 = this.M;
            if (f6 != 0.0f) {
                f6 = f(0.0f, f6, f, bVar);
            }
            textPaint.setLetterSpacing(f6);
            textPaint.setShadowLayer(f(0.0f, this.I, f, null), f(0.0f, this.J, f, null), f(0.0f, this.K, f, null), a(e(null), e(this.L), f));
            view.postInvalidateOnAnimation();
        }
    }

    public final void k(float f) {
        d(f);
        WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
        this.f4229a.postInvalidateOnAnimation();
    }
}
