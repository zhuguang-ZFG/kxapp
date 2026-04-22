package s1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import d2.w;
import y.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f4800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4803e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4806i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4810m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f4811n;

    public class a extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w f4812a;

        public a(w wVar) {
            this.f4812a = wVar;
        }

        @Override // y.g.a
        public final void c(int i5) {
            d.this.f4810m = true;
            this.f4812a.i(i5);
        }

        @Override // y.g.a
        public final void d(Typeface typeface) {
            d dVar = d.this;
            dVar.f4811n = Typeface.create(typeface, dVar.f4802d);
            dVar.f4810m = true;
            this.f4812a.j(dVar.f4811n, false);
        }
    }

    public final void a() {
        String str;
        Typeface typeface = this.f4811n;
        int i5 = this.f4802d;
        if (typeface == null && (str = this.f4801c) != null) {
            this.f4811n = Typeface.create(str, i5);
        }
        if (this.f4811n == null) {
            int i6 = this.f4803e;
            this.f4811n = i6 != 1 ? i6 != 2 ? i6 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f4811n = Typeface.create(this.f4811n, i5);
        }
    }

    public final void e(Context context, TextPaint textPaint, w wVar) {
        f(context, textPaint, wVar);
        ColorStateList colorStateList = this.f4799a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f4800b;
        textPaint.setShadowLayer(this.f4805h, this.f, this.f4804g, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void g(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i5 = (~typeface.getStyle()) & this.f4802d;
        textPaint.setFakeBoldText((i5 & 1) != 0);
        textPaint.setTextSkewX((i5 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f4808k);
        if (this.f4806i) {
            textPaint.setLetterSpacing(this.f4807j);
        }
    }

    public final Typeface b(Context context) {
        if (this.f4810m) {
            return this.f4811n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = context.isRestricted() ? null : g.a(context, this.f4809l, new TypedValue(), 0, null, false, false);
                this.f4811n = typefaceA;
                if (typefaceA != null) {
                    this.f4811n = Typeface.create(typefaceA, this.f4802d);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e5) {
                Log.d("TextAppearance", "Error loading font " + this.f4801c, e5);
            }
        }
        a();
        this.f4810m = true;
        return this.f4811n;
    }

    public final boolean d(Context context) {
        int i5 = this.f4809l;
        return ((i5 == 0 || context.isRestricted()) ? null : g.a(context, i5, new TypedValue(), 0, null, false, true)) != null;
    }

    public d(Context context, int i5) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i5, v.a.K);
        this.f4808k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f4799a = c.a(context, typedArrayObtainStyledAttributes, 3);
        c.a(context, typedArrayObtainStyledAttributes, 4);
        c.a(context, typedArrayObtainStyledAttributes, 5);
        this.f4802d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f4803e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i6 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f4809l = typedArrayObtainStyledAttributes.getResourceId(i6, 0);
        this.f4801c = typedArrayObtainStyledAttributes.getString(i6);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f4800b = c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f4804g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f4805h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i5, v.a.B);
        this.f4806i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f4807j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void c(Context context, w wVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i5 = this.f4809l;
        if (i5 == 0) {
            this.f4810m = true;
        }
        if (this.f4810m) {
            wVar.j(this.f4811n, true);
            return;
        }
        try {
            a aVar = new a(wVar);
            if (context.isRestricted()) {
                aVar.a(-4);
            } else {
                g.a(context, i5, new TypedValue(), 0, aVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f4810m = true;
            wVar.i(1);
        } catch (Exception e5) {
            Log.d("TextAppearance", "Error loading font " + this.f4801c, e5);
            this.f4810m = true;
            wVar.i(-3);
        }
    }

    public final void f(Context context, TextPaint textPaint, w wVar) {
        if (d(context)) {
            g(textPaint, b(context));
            return;
        }
        a();
        g(textPaint, this.f4811n);
        c(context, new e(this, textPaint, wVar));
    }
}
