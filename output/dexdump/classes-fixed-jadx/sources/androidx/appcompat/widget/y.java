package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import y.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x0 f949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x0 f950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x0 f951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x0 f952e;
    public x0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x0 f953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x0 f954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f956j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f957k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f958l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f959m;

    public class a extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f962c;

        public a(int i5, int i6, WeakReference weakReference) {
            this.f960a = i5;
            this.f961b = i6;
            this.f962c = weakReference;
        }

        @Override // y.g.a
        public final void c(int i5) {
        }

        @Override // y.g.a
        public final void d(Typeface typeface) {
            int i5;
            if (Build.VERSION.SDK_INT >= 28 && (i5 = this.f960a) != -1) {
                typeface = Typeface.create(typeface, i5, (this.f961b & 2) != 0);
            }
            y yVar = y.this;
            if (yVar.f959m) {
                yVar.f958l = typeface;
                TextView textView = (TextView) this.f962c.get();
                if (textView != null) {
                    WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                    if (textView.isAttachedToWindow()) {
                        textView.post(new z(textView, typeface, yVar.f956j));
                    } else {
                        textView.setTypeface(typeface, yVar.f956j);
                    }
                }
            }
        }
    }

    public y(TextView textView) {
        this.f948a = textView;
        this.f955i = new b0(textView);
    }

    public static x0 c(Context context, j jVar, int i5) {
        ColorStateList colorStateListI;
        synchronized (jVar) {
            colorStateListI = jVar.f814a.i(context, i5);
        }
        if (colorStateListI == null) {
            return null;
        }
        x0 x0Var = new x0();
        x0Var.f947d = true;
        x0Var.f944a = colorStateListI;
        return x0Var;
    }

    public final void a(Drawable drawable, x0 x0Var) {
        if (drawable == null || x0Var == null) {
            return;
        }
        j.e(drawable, x0Var, this.f948a.getDrawableState());
    }

    public final void b() {
        x0 x0Var = this.f949b;
        TextView textView = this.f948a;
        if (x0Var != null || this.f950c != null || this.f951d != null || this.f952e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f949b);
            a(compoundDrawables[1], this.f950c);
            a(compoundDrawables[2], this.f951d);
            a(compoundDrawables[3], this.f952e);
        }
        if (this.f == null && this.f953g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.f953g);
    }

    public final void j(Context context, z0 z0Var) {
        String strJ;
        Typeface typefaceCreate;
        Typeface typeface;
        this.f956j = z0Var.h(2, this.f956j);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            int iH = z0Var.h(11, -1);
            this.f957k = iH;
            if (iH != -1) {
                this.f956j = (this.f956j & 2) | 0;
            }
        }
        if (!z0Var.l(10) && !z0Var.l(12)) {
            if (z0Var.l(1)) {
                this.f959m = false;
                int iH2 = z0Var.h(1, 1);
                if (iH2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iH2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iH2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f958l = typeface;
                return;
            }
            return;
        }
        this.f958l = null;
        int i6 = z0Var.l(12) ? 12 : 10;
        int i7 = this.f957k;
        int i8 = this.f956j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceG = z0Var.g(i6, this.f956j, new a(i7, i8, new WeakReference(this.f948a)));
                if (typefaceG != null) {
                    if (i5 >= 28 && this.f957k != -1) {
                        typefaceG = Typeface.create(Typeface.create(typefaceG, 0), this.f957k, (this.f956j & 2) != 0);
                    }
                    this.f958l = typefaceG;
                }
                this.f959m = this.f958l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f958l != null || (strJ = z0Var.j(i6)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f957k == -1) {
            typefaceCreate = Typeface.create(strJ, this.f956j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strJ, 0), this.f957k, (this.f956j & 2) != 0);
        }
        this.f958l = typefaceCreate;
    }

    public static void f(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i5 >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        text.getClass();
        if (i5 >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        int i6 = editorInfo.initialSelStart;
        int i7 = editorInfo.initialSelEnd;
        int i8 = i6 > i7 ? i7 + 0 : i6 + 0;
        int i9 = i6 > i7 ? i6 - 0 : i7 + 0;
        int length = text.length();
        if (i8 >= 0 && i9 <= length) {
            int i10 = editorInfo.inputType & 4095;
            if (!(i10 == 129 || i10 == 225 || i10 == 18)) {
                if (length <= 2048) {
                    i0.b.a(editorInfo, text, i8, i9);
                    return;
                }
                int i11 = i9 - i8;
                int i12 = i11 > 1024 ? 0 : i11;
                int i13 = 2048 - i12;
                int iMin = Math.min(text.length() - i9, i13 - Math.min(i8, (int) (((double) i13) * 0.8d)));
                int iMin2 = Math.min(i8, i13 - iMin);
                int i14 = i8 - iMin2;
                if (Character.isLowSurrogate(text.charAt(i14))) {
                    i14++;
                    iMin2--;
                }
                if (Character.isHighSurrogate(text.charAt((i9 + iMin) - 1))) {
                    iMin--;
                }
                CharSequence charSequenceConcat = i12 != i11 ? TextUtils.concat(text.subSequence(i14, i14 + iMin2), text.subSequence(i9, iMin + i9)) : text.subSequence(i14, iMin2 + i12 + iMin + i14);
                int i15 = iMin2 + 0;
                i0.b.a(editorInfo, charSequenceConcat, i15, i12 + i15);
                return;
            }
        }
        i0.b.a(editorInfo, null, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0114  */
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(AttributeSet attributeSet, int i5) {
        boolean zA;
        boolean z5;
        ColorStateList colorStateListB;
        ColorStateList colorStateListB2;
        ColorStateList colorStateListB3;
        String strJ;
        String strJ2;
        Paint.FontMetricsInt fontMetricsInt;
        int i6;
        int resourceId;
        int i7;
        int i8;
        int i9;
        TextView textView = this.f948a;
        Context context = textView.getContext();
        j jVarA = j.a();
        int[] iArr = c.a.f1938h;
        z0 z0VarM = z0.m(context, attributeSet, iArr, i5);
        g0.p.m(textView, textView.getContext(), iArr, attributeSet, z0VarM.f968b, i5);
        int i10 = z0VarM.i(0, -1);
        if (z0VarM.l(3)) {
            this.f949b = c(context, jVarA, z0VarM.i(3, 0));
        }
        if (z0VarM.l(1)) {
            this.f950c = c(context, jVarA, z0VarM.i(1, 0));
        }
        if (z0VarM.l(4)) {
            this.f951d = c(context, jVarA, z0VarM.i(4, 0));
        }
        if (z0VarM.l(2)) {
            this.f952e = c(context, jVarA, z0VarM.i(2, 0));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (z0VarM.l(5)) {
            this.f = c(context, jVarA, z0VarM.i(5, 0));
        }
        if (z0VarM.l(6)) {
            this.f953g = c(context, jVarA, z0VarM.i(6, 0));
        }
        z0VarM.n();
        boolean z6 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = c.a.f1953w;
        if (i10 != -1) {
            z0 z0Var = new z0(context, context.obtainStyledAttributes(i10, iArr2));
            if (z6 || !z0Var.l(14)) {
                zA = false;
                z5 = false;
            } else {
                zA = z0Var.a(14, false);
                z5 = true;
            }
            j(context, z0Var);
            if (i11 < 23) {
                colorStateListB = z0Var.l(3) ? z0Var.b(3) : null;
                if (z0Var.l(4)) {
                    colorStateListB2 = z0Var.b(4);
                    i9 = 5;
                } else {
                    i9 = 5;
                    colorStateListB2 = null;
                }
                if (z0Var.l(i9)) {
                    colorStateListB3 = z0Var.b(i9);
                    i7 = 15;
                }
                if (z0Var.l(i7)) {
                    i8 = 26;
                    strJ = null;
                } else {
                    strJ = z0Var.j(i7);
                    i8 = 26;
                }
                strJ2 = (i11 >= i8 || !z0Var.l(13)) ? null : z0Var.j(13);
                z0Var.n();
            } else {
                colorStateListB = null;
                colorStateListB2 = null;
            }
            i7 = 15;
            colorStateListB3 = null;
            if (z0Var.l(i7)) {
            }
            if (i11 >= i8) {
                z0Var.n();
            }
        } else {
            zA = false;
            z5 = false;
            colorStateListB = null;
            colorStateListB2 = null;
            colorStateListB3 = null;
            strJ = null;
            strJ2 = null;
        }
        z0 z0Var2 = new z0(context, context.obtainStyledAttributes(attributeSet, iArr2, i5, 0));
        if (!z6 && z0Var2.l(14)) {
            zA = z0Var2.a(14, false);
            z5 = true;
        }
        if (i11 < 23) {
            if (z0Var2.l(3)) {
                colorStateListB = z0Var2.b(3);
            }
            if (z0Var2.l(4)) {
                colorStateListB2 = z0Var2.b(4);
            }
            if (z0Var2.l(5)) {
                colorStateListB3 = z0Var2.b(5);
            }
        }
        ColorStateList colorStateList = colorStateListB;
        ColorStateList colorStateList2 = colorStateListB2;
        ColorStateList colorStateList3 = colorStateListB3;
        if (z0Var2.l(15)) {
            strJ = z0Var2.j(15);
        }
        String str = strJ;
        if (i11 >= 26 && z0Var2.l(13)) {
            strJ2 = z0Var2.j(13);
        }
        String str2 = strJ2;
        if (i11 >= 28 && z0Var2.l(0) && z0Var2.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, z0Var2);
        z0Var2.n();
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            textView.setHintTextColor(colorStateList2);
        }
        if (colorStateList3 != null) {
            textView.setLinkTextColor(colorStateList3);
        }
        if (!z6 && z5) {
            textView.setAllCaps(zA);
        }
        Typeface typeface = this.f958l;
        if (typeface != null) {
            if (this.f957k == -1) {
                textView.setTypeface(typeface, this.f956j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str2 != null) {
            textView.setFontVariationSettings(str2);
        }
        if (str != null) {
            if (i11 >= 24) {
                textView.setTextLocales(LocaleList.forLanguageTags(str));
            } else {
                textView.setTextLocale(Locale.forLanguageTag(str.substring(0, str.indexOf(44))));
            }
        }
        int[] iArr3 = c.a.f1940i;
        b0 b0Var = this.f955i;
        Context context2 = b0Var.f710j;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr3, i5, 0);
        TextView textView2 = b0Var.f709i;
        g0.p.m(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes, i5);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            b0Var.f702a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i12 = 0; i12 < length; i12++) {
                    iArr4[i12] = typedArrayObtainTypedArray.getDimensionPixelSize(i12, -1);
                }
                b0Var.f = b0.b(iArr4);
                b0Var.h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!b0Var.i()) {
            b0Var.f702a = 0;
        } else if (b0Var.f702a == 1) {
            if (!b0Var.f707g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i6 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i6 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i6, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                b0Var.j(dimension2, dimension3, dimension);
            }
            b0Var.g();
        }
        if (j0.b.f3474b && b0Var.f702a != 0) {
            int[] iArr5 = b0Var.f;
            if (iArr5.length > 0) {
                if (textView.getAutoSizeStepGranularity() != -1.0f) {
                    textView.setAutoSizeTextTypeUniformWithConfiguration(Math.round(b0Var.f705d), Math.round(b0Var.f706e), Math.round(b0Var.f704c), 0);
                } else {
                    textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr5, 0);
                }
            }
        }
        z0 z0Var3 = new z0(context, context.obtainStyledAttributes(attributeSet, iArr3));
        int i13 = z0Var3.i(8, -1);
        Drawable drawableB = i13 != -1 ? jVarA.b(context, i13) : null;
        int i14 = z0Var3.i(13, -1);
        Drawable drawableB2 = i14 != -1 ? jVarA.b(context, i14) : null;
        int i15 = z0Var3.i(9, -1);
        Drawable drawableB3 = i15 != -1 ? jVarA.b(context, i15) : null;
        int i16 = z0Var3.i(6, -1);
        Drawable drawableB4 = i16 != -1 ? jVarA.b(context, i16) : null;
        int i17 = z0Var3.i(10, -1);
        Drawable drawableB5 = i17 != -1 ? jVarA.b(context, i17) : null;
        int i18 = z0Var3.i(7, -1);
        Drawable drawableB6 = i18 != -1 ? jVarA.b(context, i18) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable2 = compoundDrawablesRelative2[2];
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (z0Var3.l(11)) {
            ColorStateList colorStateListB4 = z0Var3.b(11);
            if (Build.VERSION.SDK_INT >= 24) {
                textView.setCompoundDrawableTintList(colorStateListB4);
            } else if (textView instanceof j0.h) {
                ((j0.h) textView).setSupportCompoundDrawablesTintList(colorStateListB4);
            }
        }
        if (z0Var3.l(12)) {
            fontMetricsInt = null;
            PorterDuff.Mode modeD = g0.d(z0Var3.h(12, -1), null);
            if (Build.VERSION.SDK_INT >= 24) {
                textView.setCompoundDrawableTintMode(modeD);
            } else if (textView instanceof j0.h) {
                ((j0.h) textView).setSupportCompoundDrawablesTintMode(modeD);
            }
        } else {
            fontMetricsInt = null;
        }
        int iD = z0Var3.d(14, -1);
        int iD2 = z0Var3.d(17, -1);
        int iD3 = z0Var3.d(18, -1);
        z0Var3.n();
        if (iD != -1) {
            j0.f.b(textView, iD);
        }
        if (iD2 != -1) {
            j0.f.c(textView, iD2);
        }
        if (iD3 != -1) {
            c.a.q(iD3);
            if (iD3 != textView.getPaint().getFontMetricsInt(fontMetricsInt)) {
                textView.setLineSpacing(iD3 - r1, 1.0f);
            }
        }
    }

    public final void e(Context context, int i5) {
        String strJ;
        ColorStateList colorStateListB;
        ColorStateList colorStateListB2;
        ColorStateList colorStateListB3;
        z0 z0Var = new z0(context, context.obtainStyledAttributes(i5, c.a.f1953w));
        boolean zL = z0Var.l(14);
        TextView textView = this.f948a;
        if (zL) {
            textView.setAllCaps(z0Var.a(14, false));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 23) {
            if (z0Var.l(3) && (colorStateListB3 = z0Var.b(3)) != null) {
                textView.setTextColor(colorStateListB3);
            }
            if (z0Var.l(5) && (colorStateListB2 = z0Var.b(5)) != null) {
                textView.setLinkTextColor(colorStateListB2);
            }
            if (z0Var.l(4) && (colorStateListB = z0Var.b(4)) != null) {
                textView.setHintTextColor(colorStateListB);
            }
        }
        if (z0Var.l(0) && z0Var.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, z0Var);
        if (i6 >= 26 && z0Var.l(13) && (strJ = z0Var.j(13)) != null) {
            textView.setFontVariationSettings(strJ);
        }
        z0Var.n();
        Typeface typeface = this.f958l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f956j);
        }
    }

    public final void g(int i5, int i6, int i7, int i8) {
        b0 b0Var = this.f955i;
        if (b0Var.i()) {
            DisplayMetrics displayMetrics = b0Var.f710j.getResources().getDisplayMetrics();
            b0Var.j(TypedValue.applyDimension(i8, i5, displayMetrics), TypedValue.applyDimension(i8, i6, displayMetrics), TypedValue.applyDimension(i8, i7, displayMetrics));
            if (b0Var.g()) {
                b0Var.a();
            }
        }
    }

    public final void h(int[] iArr, int i5) {
        b0 b0Var = this.f955i;
        if (b0Var.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i5 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = b0Var.f710j.getResources().getDisplayMetrics();
                    for (int i6 = 0; i6 < length; i6++) {
                        iArrCopyOf[i6] = Math.round(TypedValue.applyDimension(i5, iArr[i6], displayMetrics));
                    }
                }
                b0Var.f = b0.b(iArrCopyOf);
                if (!b0Var.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                b0Var.f707g = false;
            }
            if (b0Var.g()) {
                b0Var.a();
            }
        }
    }

    public final void i(int i5) {
        b0 b0Var = this.f955i;
        if (b0Var.i()) {
            if (i5 == 0) {
                b0Var.f702a = 0;
                b0Var.f705d = -1.0f;
                b0Var.f706e = -1.0f;
                b0Var.f704c = -1.0f;
                b0Var.f = new int[0];
                b0Var.f703b = false;
                return;
            }
            if (i5 != 1) {
                throw new IllegalArgumentException(androidx.activity.b.i("Unknown auto-size text type: ", i5));
            }
            DisplayMetrics displayMetrics = b0Var.f710j.getResources().getDisplayMetrics();
            b0Var.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (b0Var.g()) {
                b0Var.a();
            }
        }
    }
}
