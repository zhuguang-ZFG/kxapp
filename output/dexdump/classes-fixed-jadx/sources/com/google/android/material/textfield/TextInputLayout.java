package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.j;
import androidx.appcompat.widget.z0;
import com.google.android.material.internal.CheckableImageButton;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import g0.p;
import g0.v;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import p1.n;
import v1.f;
import v1.i;
import y1.k;
import y1.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class TextInputLayout extends LinearLayout {
    public final a0 A;
    public ColorStateList A0;
    public boolean B;
    public int B0;
    public CharSequence C;
    public int C0;
    public boolean D;
    public int D0;
    public v1.f E;
    public int E0;
    public v1.f F;
    public int F0;
    public final i G;
    public boolean G0;
    public final int H;
    public final p1.c H0;
    public int I;
    public boolean I0;
    public int J;
    public boolean J0;
    public int K;
    public ValueAnimator K0;
    public int L;
    public boolean L0;
    public int M;
    public boolean M0;
    public int N;
    public int O;
    public int P;
    public final Rect Q;
    public final Rect R;
    public final RectF S;
    public Typeface T;
    public final CheckableImageButton U;
    public ColorStateList V;
    public boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f2361a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public PorterDuff.Mode f2362a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f2363b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f2364c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorDrawable f2365c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f2366d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f2367d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f2368e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public View.OnLongClickListener f2369e0;
    public EditText f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final LinkedHashSet<f> f2370f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f2371g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f2372g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2373h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final SparseArray<k> f2374h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2375i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CheckableImageButton f2376i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f2377j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final LinkedHashSet<g> f2378j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2379k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public ColorStateList f2380k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2381l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f2382l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2383m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public PorterDuff.Mode f2384m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a0 f2385n;
    public boolean n0;
    public int o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public ColorDrawable f2386o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2387p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f2388p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f2389q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Drawable f2390q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2391r;
    public View.OnLongClickListener r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a0 f2392s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public View.OnLongClickListener f2393s0;
    public ColorStateList t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final CheckableImageButton f2394t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2395u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ColorStateList f2396u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f2397v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorStateList f2398v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ColorStateList f2399w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ColorStateList f2400w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f2401x;
    public int x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a0 f2402y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f2403y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f2404z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f2405z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.s(!textInputLayout.M0, false);
            if (textInputLayout.f2379k) {
                textInputLayout.n(editable.length());
            }
            if (textInputLayout.f2391r) {
                textInputLayout.t(editable.length());
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.f2376i0.performClick();
            textInputLayout.f2376i0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout.this.f.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.H0.j(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends g0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final TextInputLayout f2410d;

        public e(TextInputLayout textInputLayout) {
            this.f2410d = textInputLayout;
        }

        @Override // g0.a
        public void d(View view, h0.d dVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f3178a;
            AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            TextInputLayout textInputLayout = this.f2410d;
            EditText editText = textInputLayout.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean z5 = !TextUtils.isEmpty(text);
            boolean z6 = !TextUtils.isEmpty(hint);
            boolean z7 = !textInputLayout.G0;
            boolean z8 = !TextUtils.isEmpty(error);
            boolean z9 = z8 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z6 ? hint.toString() : GcodePreprocessorUtils.EMPTY;
            if (z5) {
                dVar.j(text);
            } else if (!TextUtils.isEmpty(string)) {
                dVar.j(string);
                if (z7 && placeholderText != null) {
                    dVar.j(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                dVar.j(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 26) {
                    dVar.i(string);
                } else {
                    if (z5) {
                        string = ((Object) text) + ", " + string;
                    }
                    dVar.j(string);
                }
                boolean z10 = !z5;
                if (i5 >= 26) {
                    accessibilityNodeInfo.setShowingHintText(z10);
                } else {
                    dVar.f(4, z10);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
            if (z9) {
                if (!z8) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfo.setError(error);
            }
            if (editText != null) {
                editText.setLabelFor(R.id.textinput_helper_text);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i5);
    }

    public static class h extends l0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f2411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2412e;
        public CharSequence f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f2413g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f2414h;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new h[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2411d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2412e = parcel.readInt() == 1;
            this.f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2413g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2414h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f2411d) + " hint=" + ((Object) this.f) + " helperText=" + ((Object) this.f2413g) + " placeholderText=" + ((Object) this.f2414h) + "}";
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            TextUtils.writeToParcel(this.f2411d, parcel, i5);
            parcel.writeInt(this.f2412e ? 1 : 0);
            TextUtils.writeToParcel(this.f, parcel, i5);
            TextUtils.writeToParcel(this.f2413g, parcel, i5);
            TextUtils.writeToParcel(this.f2414h, parcel, i5);
        }
    }

    private k getEndIconDelegate() {
        SparseArray<k> sparseArray = this.f2374h0;
        k kVar = sparseArray.get(this.f2372g0);
        return kVar != null ? kVar : sparseArray.get(0);
    }

    public static void j(ViewGroup viewGroup, boolean z5) {
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            childAt.setEnabled(z5);
            if (childAt instanceof ViewGroup) {
                j((ViewGroup) childAt, z5);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i5, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f2361a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        r();
        setEditText((EditText) view);
    }

    public final void c() {
        d(this.f2376i0, this.f2382l0, this.f2380k0, this.n0, this.f2384m0);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i5) {
        EditText editText = this.f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i5);
            return;
        }
        if (this.f2371g != null) {
            boolean z5 = this.D;
            this.D = false;
            CharSequence hint = editText.getHint();
            this.f.setHint(this.f2371g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i5);
                return;
            } finally {
                this.f.setHint(hint);
                this.D = z5;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i5);
        onProvideAutofillVirtualStructure(viewStructure, i5);
        FrameLayout frameLayout = this.f2361a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i6 = 0; i6 < frameLayout.getChildCount(); i6++) {
            View childAt = frameLayout.getChildAt(i6);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i6);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i5);
            if (childAt == this.f) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.M0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.M0 = false;
    }

    public final boolean f() {
        return this.B && !TextUtils.isEmpty(this.C) && (this.E instanceof y1.f);
    }

    public final boolean g() {
        return this.f2368e.getVisibility() == 0 && this.f2376i0.getVisibility() == 0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f;
        if (editText == null) {
            return super.getBaseline();
        }
        return e() + getPaddingTop() + editText.getBaseline();
    }

    public v1.f getBoxBackground() {
        int i5 = this.J;
        if (i5 == 1 || i5 == 2) {
            return this.E;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.P;
    }

    public int getBoxBackgroundMode() {
        return this.J;
    }

    public int getBoxStrokeColor() {
        return this.f2405z0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.A0;
    }

    public int getBoxStrokeWidth() {
        return this.M;
    }

    public int getBoxStrokeWidthFocused() {
        return this.N;
    }

    public int getCounterMaxLength() {
        return this.f2381l;
    }

    public CharSequence getCounterOverflowDescription() {
        a0 a0Var;
        if (this.f2379k && this.f2383m && (a0Var = this.f2385n) != null) {
            return a0Var.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f2397v;
    }

    public ColorStateList getCounterTextColor() {
        return this.f2397v;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f2398v0;
    }

    public EditText getEditText() {
        return this.f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f2376i0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f2376i0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f2372g0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f2376i0;
    }

    public CharSequence getErrorContentDescription() {
        return this.f2377j.f6106m;
    }

    public int getErrorCurrentTextColors() {
        return this.f2377j.g();
    }

    public Drawable getErrorIconDrawable() {
        return this.f2394t0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.f2377j.g();
    }

    public CharSequence getHint() {
        if (this.B) {
            return this.C;
        }
        return null;
    }

    public ColorStateList getHintTextColor() {
        return this.f2400w0;
    }

    public int getMaxWidth() {
        return this.f2375i;
    }

    public int getMinWidth() {
        return this.f2373h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f2376i0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f2376i0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f2391r) {
            return this.f2389q;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f2395u;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.t;
    }

    public CharSequence getPrefixText() {
        return this.f2401x;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f2402y.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f2402y;
    }

    public CharSequence getStartIconContentDescription() {
        return this.U.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.U.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f2404z;
    }

    public ColorStateList getSuffixTextColor() {
        return this.A.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.A;
    }

    public Typeface getTypeface() {
        return this.T;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(TextView textView, int i5) {
        boolean z5 = true;
        try {
            j0.f.e(textView, i5);
            if (Build.VERSION.SDK_INT >= 23) {
                if (textView.getTextColors().getDefaultColor() != -65281) {
                    z5 = false;
                }
            }
        } catch (Exception unused) {
        }
        if (z5) {
            j0.f.e(textView, R.style.TextAppearance_AppCompat_Caption);
            textView.setTextColor(x.a.b(getContext(), R.color.design_error));
        }
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        a0 a0Var = this.f2385n;
        if (a0Var != null) {
            m(a0Var, this.f2383m ? this.o : this.f2387p);
            if (!this.f2383m && (colorStateList2 = this.f2397v) != null) {
                this.f2385n.setTextColor(colorStateList2);
            }
            if (!this.f2383m || (colorStateList = this.f2399w) == null) {
                return;
            }
            this.f2385n.setTextColor(colorStateList);
        }
    }

    public final void q() {
        Drawable background;
        a0 a0Var;
        int currentTextColor;
        EditText editText = this.f;
        if (editText == null || this.J != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (g0.a(background)) {
            background = background.mutate();
        }
        m mVar = this.f2377j;
        if (mVar.e()) {
            currentTextColor = mVar.g();
        } else {
            if (!this.f2383m || (a0Var = this.f2385n) == null) {
                a0.b.a(background);
                this.f.refreshDrawableState();
                return;
            }
            currentTextColor = a0Var.getCurrentTextColor();
        }
        background.setColorFilter(j.c(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public final void r() {
        if (this.J != 1) {
            FrameLayout frameLayout = this.f2361a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iE = e();
            if (iE != layoutParams.topMargin) {
                layoutParams.topMargin = iE;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i5) {
        if (this.P != i5) {
            this.P = i5;
            this.B0 = i5;
            this.D0 = i5;
            this.E0 = i5;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i5) {
        setBoxBackgroundColor(x.a.b(getContext(), i5));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.B0 = defaultColor;
        this.P = defaultColor;
        this.C0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.D0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i5) {
        if (i5 == this.J) {
            return;
        }
        this.J = i5;
        if (this.f != null) {
            h();
        }
    }

    public void setBoxStrokeColor(int i5) {
        if (this.f2405z0 != i5) {
            this.f2405z0 = i5;
            z();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f2405z0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            z();
        } else {
            this.x0 = colorStateList.getDefaultColor();
            this.F0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f2403y0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        }
        this.f2405z0 = defaultColor;
        z();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.A0 != colorStateList) {
            this.A0 = colorStateList;
            z();
        }
    }

    public void setBoxStrokeWidth(int i5) {
        this.M = i5;
        z();
    }

    public void setBoxStrokeWidthFocused(int i5) {
        this.N = i5;
        z();
    }

    public void setBoxStrokeWidthFocusedResource(int i5) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i5));
    }

    public void setBoxStrokeWidthResource(int i5) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i5));
    }

    public void setCounterOverflowTextAppearance(int i5) {
        if (this.o != i5) {
            this.o = i5;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f2399w != colorStateList) {
            this.f2399w = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i5) {
        if (this.f2387p != i5) {
            this.f2387p = i5;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f2397v != colorStateList) {
            this.f2397v = colorStateList;
            o();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        j(this, z5);
        super.setEnabled(z5);
    }

    public void setEndIconActivated(boolean z5) {
        this.f2376i0.setActivated(z5);
    }

    public void setEndIconCheckable(boolean z5) {
        this.f2376i0.setCheckable(z5);
    }

    public void setEndIconContentDescription(int i5) {
        setEndIconContentDescription(i5 != 0 ? getResources().getText(i5) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f2376i0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i5) {
        setEndIconDrawable(i5 != 0 ? d.a.c(getContext(), i5) : null);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f2380k0 != colorStateList) {
            this.f2380k0 = colorStateList;
            this.f2382l0 = true;
            c();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f2384m0 != mode) {
            this.f2384m0 = mode;
            this.n0 = true;
            c();
        }
    }

    public void setEndIconVisible(boolean z5) {
        if (g() != z5) {
            this.f2376i0.setVisibility(z5 ? 0 : 8);
            x();
            p();
        }
    }

    public void setErrorIconDrawable(int i5) {
        setErrorIconDrawable(i5 != 0 ? d.a.c(getContext(), i5) : null);
        k(this.f2394t0, this.f2396u0);
    }

    public void setHint(int i5) {
        setHint(i5 != 0 ? getResources().getText(i5) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.B) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z5) {
        this.J0 = z5;
    }

    public void setHintEnabled(boolean z5) {
        if (z5 != this.B) {
            this.B = z5;
            if (z5) {
                CharSequence hint = this.f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.C)) {
                        setHint(hint);
                    }
                    this.f.setHint((CharSequence) null);
                }
                this.D = true;
            } else {
                this.D = false;
                if (!TextUtils.isEmpty(this.C) && TextUtils.isEmpty(this.f.getHint())) {
                    this.f.setHint(this.C);
                }
                setHintInternal(null);
            }
            if (this.f != null) {
                r();
            }
        }
    }

    public void setMaxWidth(int i5) {
        this.f2375i = i5;
        EditText editText = this.f;
        if (editText == null || i5 == -1) {
            return;
        }
        editText.setMaxWidth(i5);
    }

    public void setMaxWidthResource(int i5) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i5));
    }

    public void setMinWidth(int i5) {
        this.f2373h = i5;
        EditText editText = this.f;
        if (editText == null || i5 == -1) {
            return;
        }
        editText.setMinWidth(i5);
    }

    public void setMinWidthResource(int i5) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i5));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i5) {
        setPasswordVisibilityToggleContentDescription(i5 != 0 ? getResources().getText(i5) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f2376i0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i5) {
        setPasswordVisibilityToggleDrawable(i5 != 0 ? d.a.c(getContext(), i5) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f2376i0.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z5) {
        if (z5 && this.f2372g0 != 1) {
            setEndIconMode(1);
        } else {
            if (z5) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f2380k0 = colorStateList;
        this.f2382l0 = true;
        c();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f2384m0 = mode;
        this.n0 = true;
        c();
    }

    public void setPlaceholderTextAppearance(int i5) {
        this.f2395u = i5;
        a0 a0Var = this.f2392s;
        if (a0Var != null) {
            j0.f.e(a0Var, i5);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.t != colorStateList) {
            this.t = colorStateList;
            a0 a0Var = this.f2392s;
            if (a0Var == null || colorStateList == null) {
                return;
            }
            a0Var.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f2401x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f2402y.setText(charSequence);
        v();
    }

    public void setPrefixTextAppearance(int i5) {
        j0.f.e(this.f2402y, i5);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f2402y.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z5) {
        this.U.setCheckable(z5);
    }

    public void setStartIconContentDescription(int i5) {
        setStartIconContentDescription(i5 != 0 ? getResources().getText(i5) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.U.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i5) {
        setStartIconDrawable(i5 != 0 ? d.a.c(getContext(), i5) : null);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f2404z = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.A.setText(charSequence);
        y();
    }

    public void setSuffixTextAppearance(int i5) {
        j0.f.e(this.A, i5);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.A.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f;
        if (editText != null) {
            p.n(editText, eVar);
        }
    }

    public final void w(boolean z5, boolean z6) {
        int defaultColor = this.A0.getDefaultColor();
        int colorForState = this.A0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.A0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z5) {
            this.O = colorForState2;
        } else if (z6) {
            this.O = colorForState;
        } else {
            this.O = defaultColor;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0522  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInputLayout(Context context, AttributeSet attributeSet) {
        AttributeSet attributeSet2;
        int colorForState;
        super(z1.a.a(context, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout), attributeSet, R.attr.textInputStyle);
        this.f2373h = -1;
        this.f2375i = -1;
        this.f2377j = new m(this);
        this.Q = new Rect();
        this.R = new Rect();
        this.S = new RectF();
        this.f2370f0 = new LinkedHashSet<>();
        this.f2372g0 = 0;
        SparseArray<k> sparseArray = new SparseArray<>();
        this.f2374h0 = sparseArray;
        this.f2378j0 = new LinkedHashSet<>();
        p1.c cVar = new p1.c(this);
        this.H0 = cVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f2361a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f2364c = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f2366d = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f2368e = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        LinearInterpolator linearInterpolator = y0.a.f6057a;
        cVar.H = linearInterpolator;
        cVar.h();
        cVar.G = linearInterpolator;
        cVar.h();
        if (cVar.f4235h != 8388659) {
            cVar.f4235h = 8388659;
            cVar.h();
        }
        int[] iArr = v.a.M;
        p1.m.a(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        p1.m.b(context2, attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout, 20, 18, 33, 38, 42);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        z0 z0Var = new z0(context2, typedArrayObtainStyledAttributes);
        this.B = z0Var.a(41, true);
        setHint(z0Var.k(4));
        this.J0 = z0Var.a(40, true);
        this.I0 = z0Var.a(35, true);
        if (z0Var.l(3)) {
            setMinWidth(z0Var.d(3, -1));
        }
        if (z0Var.l(2)) {
            setMaxWidth(z0Var.d(2, -1));
        }
        v1.a aVar = new v1.a(0);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, v.a.A, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        i iVar = new i(i.a(context2, resourceId, resourceId2, aVar));
        this.G = iVar;
        this.H = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.K = z0Var.c(7, 0);
        this.M = z0Var.d(14, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.N = z0Var.d(15, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.L = this.M;
        float dimension = typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(8, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(9, -1.0f);
        i.a aVar2 = new i.a(iVar);
        if (dimension >= 0.0f) {
            aVar2.f5275e = new v1.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            aVar2.f = new v1.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            aVar2.f5276g = new v1.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            aVar2.f5277h = new v1.a(dimension4);
        }
        this.G = new i(aVar2);
        ColorStateList colorStateListB = s1.c.b(context2, z0Var, 5);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.B0 = defaultColor;
            this.P = defaultColor;
            if (colorStateListB.isStateful()) {
                this.C0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.D0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                colorForState = colorStateListB.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                this.D0 = this.B0;
                ColorStateList colorStateListB2 = d.a.b(context2, R.color.mtrl_filled_background_color);
                this.C0 = colorStateListB2.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListB2.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
            this.E0 = colorForState;
        } else {
            this.P = 0;
            this.B0 = 0;
            this.C0 = 0;
            this.D0 = 0;
            this.E0 = 0;
        }
        if (z0Var.l(1)) {
            ColorStateList colorStateListB3 = z0Var.b(1);
            this.f2400w0 = colorStateListB3;
            this.f2398v0 = colorStateListB3;
        }
        ColorStateList colorStateListB4 = s1.c.b(context2, z0Var, 12);
        this.f2405z0 = typedArrayObtainStyledAttributes.getColor(12, 0);
        this.x0 = x.a.b(context2, R.color.mtrl_textinput_default_box_stroke_color);
        this.F0 = x.a.b(context2, R.color.mtrl_textinput_disabled_color);
        this.f2403y0 = x.a.b(context2, R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB4 != null) {
            setBoxStrokeColorStateList(colorStateListB4);
        }
        if (z0Var.l(13)) {
            setBoxStrokeErrorColor(s1.c.b(context2, z0Var, 13));
        }
        if (z0Var.i(42, -1) != -1) {
            setHintTextAppearance(z0Var.i(42, 0));
        }
        int i5 = z0Var.i(33, 0);
        CharSequence charSequenceK = z0Var.k(28);
        boolean zA = z0Var.a(29, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout2, false);
        this.f2394t0 = checkableImageButton;
        checkableImageButton.setId(R.id.text_input_error_icon);
        checkableImageButton.setVisibility(8);
        if (s1.c.d(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        if (z0Var.l(30)) {
            setErrorIconDrawable(z0Var.e(30));
        }
        if (z0Var.l(31)) {
            setErrorIconTintList(s1.c.b(context2, z0Var, 31));
        }
        if (z0Var.l(32)) {
            setErrorIconTintMode(n.c(z0Var.h(32, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int i6 = z0Var.i(38, 0);
        boolean zA2 = z0Var.a(37, false);
        CharSequence charSequenceK2 = z0Var.k(36);
        int i7 = z0Var.i(50, 0);
        CharSequence charSequenceK3 = z0Var.k(49);
        int i8 = z0Var.i(53, 0);
        CharSequence charSequenceK4 = z0Var.k(52);
        int i9 = z0Var.i(63, 0);
        CharSequence charSequenceK5 = z0Var.k(62);
        boolean zA3 = z0Var.a(16, false);
        setCounterMaxLength(z0Var.h(17, -1));
        this.f2387p = z0Var.i(20, 0);
        this.o = z0Var.i(18, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) linearLayout, false);
        this.U = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (s1.c.d(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginEnd(0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (z0Var.l(59)) {
            setStartIconDrawable(z0Var.e(59));
            if (z0Var.l(58)) {
                setStartIconContentDescription(z0Var.k(58));
            }
            setStartIconCheckable(z0Var.a(57, true));
        }
        if (z0Var.l(60)) {
            setStartIconTintList(s1.c.b(context2, z0Var, 60));
        }
        if (z0Var.l(61)) {
            setStartIconTintMode(n.c(z0Var.h(61, -1), null));
        }
        setBoxBackgroundMode(z0Var.h(6, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.f2376i0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (s1.c.d(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams()).setMarginStart(0);
        }
        sparseArray.append(-1, new y1.e(this));
        sparseArray.append(0, new y1.p(this));
        sparseArray.append(1, new com.google.android.material.textfield.c(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new com.google.android.material.textfield.b(this));
        if (z0Var.l(25)) {
            setEndIconMode(z0Var.h(25, 0));
            if (z0Var.l(24)) {
                setEndIconDrawable(z0Var.e(24));
            }
            if (z0Var.l(23)) {
                setEndIconContentDescription(z0Var.k(23));
            }
            setEndIconCheckable(z0Var.a(22, true));
        } else if (z0Var.l(46)) {
            setEndIconMode(z0Var.a(46, false) ? 1 : 0);
            setEndIconDrawable(z0Var.e(45));
            setEndIconContentDescription(z0Var.k(44));
            if (z0Var.l(47)) {
                setEndIconTintList(s1.c.b(context2, z0Var, 47));
            }
            if (z0Var.l(48)) {
                setEndIconTintMode(n.c(z0Var.h(48, -1), null));
            }
        }
        if (z0Var.l(46)) {
            attributeSet2 = null;
        } else {
            if (z0Var.l(26)) {
                setEndIconTintList(s1.c.b(context2, z0Var, 26));
            }
            if (z0Var.l(27)) {
                attributeSet2 = null;
                setEndIconTintMode(n.c(z0Var.h(27, -1), null));
            }
        }
        a0 a0Var = new a0(context2, attributeSet2);
        this.f2402y = a0Var;
        a0Var.setId(R.id.textinput_prefix_text);
        a0Var.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        a0Var.setAccessibilityLiveRegion(1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(a0Var);
        a0 a0Var2 = new a0(context2, attributeSet2);
        this.A = a0Var2;
        a0Var2.setId(R.id.textinput_suffix_text);
        a0Var2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        a0Var2.setAccessibilityLiveRegion(1);
        linearLayout2.addView(a0Var2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceK2);
        setHelperTextTextAppearance(i6);
        setErrorEnabled(zA);
        setErrorTextAppearance(i5);
        setErrorContentDescription(charSequenceK);
        setCounterTextAppearance(this.f2387p);
        setCounterOverflowTextAppearance(this.o);
        setPlaceholderText(charSequenceK3);
        setPlaceholderTextAppearance(i7);
        setPrefixText(charSequenceK4);
        setPrefixTextAppearance(i8);
        setSuffixText(charSequenceK5);
        setSuffixTextAppearance(i9);
        if (z0Var.l(34)) {
            setErrorTextColor(z0Var.b(34));
        }
        if (z0Var.l(39)) {
            setHelperTextColor(z0Var.b(39));
        }
        if (z0Var.l(43)) {
            setHintTextColor(z0Var.b(43));
        }
        if (z0Var.l(21)) {
            setCounterTextColor(z0Var.b(21));
        }
        if (z0Var.l(19)) {
            setCounterOverflowTextColor(z0Var.b(19));
        }
        if (z0Var.l(51)) {
            setPlaceholderTextColor(z0Var.b(51));
        }
        if (z0Var.l(54)) {
            setPrefixTextColor(z0Var.b(54));
        }
        if (z0Var.l(64)) {
            setSuffixTextColor(z0Var.b(64));
        }
        setCounterEnabled(zA3);
        setEnabled(z0Var.a(0, true));
        z0Var.n();
        setImportantForAccessibility(2);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26 || i10 < 26) {
            return;
        }
        setImportantForAutofill(1);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        CheckableImageButton checkableImageButton = this.f2394t0;
        if (checkableImageButton.getVisibility() == 0) {
            return checkableImageButton;
        }
        if ((this.f2372g0 != 0) && g()) {
            return this.f2376i0;
        }
        return null;
    }

    public static void l(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z5 = onLongClickListener != null;
        boolean z6 = zHasOnClickListeners || z5;
        checkableImageButton.setFocusable(z6);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z5);
        checkableImageButton.setImportantForAccessibility(z6 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        boolean z5;
        boolean z6;
        if (this.f != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f2372g0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f = editText;
        setMinWidth(this.f2373h);
        setMaxWidth(this.f2375i);
        h();
        setTextInputAccessibilityDelegate(new e(this));
        Typeface typeface = this.f.getTypeface();
        p1.c cVar = this.H0;
        s1.a aVar = cVar.f4247v;
        if (aVar != null) {
            aVar.f4798d = true;
        }
        if (cVar.f4245s != typeface) {
            cVar.f4245s = typeface;
            z5 = true;
        } else {
            z5 = false;
        }
        if (cVar.t != typeface) {
            cVar.t = typeface;
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 || z6) {
            cVar.h();
        }
        float textSize = this.f.getTextSize();
        if (cVar.f4236i != textSize) {
            cVar.f4236i = textSize;
            cVar.h();
        }
        int gravity = this.f.getGravity();
        int i5 = (gravity & (-113)) | 48;
        if (cVar.f4235h != i5) {
            cVar.f4235h = i5;
            cVar.h();
        }
        if (cVar.f4234g != gravity) {
            cVar.f4234g = gravity;
            cVar.h();
        }
        this.f.addTextChangedListener(new a());
        if (this.f2398v0 == null) {
            this.f2398v0 = this.f.getHintTextColors();
        }
        if (this.B) {
            if (TextUtils.isEmpty(this.C)) {
                CharSequence hint = this.f.getHint();
                this.f2371g = hint;
                setHint(hint);
                this.f.setHint((CharSequence) null);
            }
            this.D = true;
        }
        if (this.f2385n != null) {
            n(this.f.getText().length());
        }
        q();
        this.f2377j.b();
        this.f2364c.bringToFront();
        this.f2366d.bringToFront();
        this.f2368e.bringToFront();
        this.f2394t0.bringToFront();
        Iterator<f> it = this.f2370f0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        u();
        x();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        s(false, true);
    }

    private void setErrorIconVisible(boolean z5) {
        this.f2394t0.setVisibility(z5 ? 0 : 8);
        this.f2368e.setVisibility(z5 ? 8 : 0);
        x();
        if (this.f2372g0 != 0) {
            return;
        }
        p();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.C)) {
            return;
        }
        this.C = charSequence;
        p1.c cVar = this.H0;
        if (charSequence == null || !TextUtils.equals(cVar.f4248w, charSequence)) {
            cVar.f4248w = charSequence;
            cVar.f4249x = null;
            Bitmap bitmap = cVar.f4251z;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.f4251z = null;
            }
            cVar.h();
        }
        if (this.G0) {
            return;
        }
        i();
    }

    private void setPlaceholderTextEnabled(boolean z5) {
        if (this.f2391r == z5) {
            return;
        }
        if (z5) {
            a0 a0Var = new a0(getContext(), null);
            this.f2392s = a0Var;
            a0Var.setId(R.id.textinput_placeholder);
            a0 a0Var2 = this.f2392s;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            a0Var2.setAccessibilityLiveRegion(1);
            setPlaceholderTextAppearance(this.f2395u);
            setPlaceholderTextColor(this.t);
            a0 a0Var3 = this.f2392s;
            if (a0Var3 != null) {
                this.f2361a.addView(a0Var3);
                this.f2392s.setVisibility(0);
            }
        } else {
            a0 a0Var4 = this.f2392s;
            if (a0Var4 != null) {
                a0Var4.setVisibility(8);
            }
            this.f2392s = null;
        }
        this.f2391r = z5;
    }

    public final void a(float f5) {
        p1.c cVar = this.H0;
        if (cVar.f4231c == f5) {
            return;
        }
        if (this.K0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.K0 = valueAnimator;
            valueAnimator.setInterpolator(y0.a.f6058b);
            this.K0.setDuration(167L);
            this.K0.addUpdateListener(new d());
        }
        this.K0.setFloatValues(cVar.f4231c, f5);
        this.K0.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z5;
        v1.f fVar = this.E;
        if (fVar == null) {
            return;
        }
        fVar.setShapeAppearanceModel(this.G);
        boolean z6 = false;
        if (this.J != 2) {
            z5 = false;
        } else {
            if (this.L > -1 && this.O != 0) {
                z5 = true;
            }
        }
        if (z5) {
            v1.f fVar2 = this.E;
            float f5 = this.L;
            int i5 = this.O;
            fVar2.f5220a.f5249k = f5;
            fVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i5);
            f.b bVar = fVar2.f5220a;
            if (bVar.f5243d != colorStateListValueOf) {
                bVar.f5243d = colorStateListValueOf;
                fVar2.onStateChange(fVar2.getState());
            }
        }
        int iA = this.P;
        if (this.J == 1) {
            TypedValue typedValueA = s1.b.a(getContext(), R.attr.colorSurface);
            iA = z.a.a(this.P, typedValueA != null ? typedValueA.data : 0);
        }
        this.P = iA;
        this.E.j(ColorStateList.valueOf(iA));
        if (this.f2372g0 == 3) {
            this.f.getBackground().invalidateSelf();
        }
        v1.f fVar3 = this.F;
        if (fVar3 != null) {
            if (this.L > -1 && this.O != 0) {
                z6 = true;
            }
            if (z6) {
                fVar3.j(ColorStateList.valueOf(this.O));
            }
            invalidate();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z5;
        ColorStateList colorStateList;
        boolean z6;
        if (this.L0) {
            return;
        }
        this.L0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        p1.c cVar = this.H0;
        if (cVar != null) {
            cVar.C = drawableState;
            ColorStateList colorStateList2 = cVar.f4239l;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.f4238k) != null && colorStateList.isStateful())) {
                cVar.h();
                z6 = true;
            } else {
                z6 = false;
            }
            z5 = z6 | false;
        } else {
            z5 = false;
        }
        if (this.f != null) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            s(isLaidOut() && isEnabled(), false);
        }
        q();
        z();
        if (z5) {
            invalidate();
        }
        this.L0 = false;
    }

    public final int e() {
        float f5;
        if (!this.B) {
            return 0;
        }
        int i5 = this.J;
        p1.c cVar = this.H0;
        if (i5 == 0 || i5 == 1) {
            TextPaint textPaint = cVar.F;
            textPaint.setTextSize(cVar.f4237j);
            textPaint.setTypeface(cVar.f4245s);
            textPaint.setLetterSpacing(cVar.M);
            f5 = -textPaint.ascent();
        } else {
            if (i5 != 2) {
                return 0;
            }
            TextPaint textPaint2 = cVar.F;
            textPaint2.setTextSize(cVar.f4237j);
            textPaint2.setTypeface(cVar.f4245s);
            textPaint2.setLetterSpacing(cVar.M);
            f5 = (-textPaint2.ascent()) / 2.0f;
        }
        return (int) f5;
    }

    public float getBoxCornerRadiusBottomEnd() {
        v1.f fVar = this.E;
        return fVar.f5220a.f5240a.f5266h.a(fVar.g());
    }

    public float getBoxCornerRadiusBottomStart() {
        v1.f fVar = this.E;
        return fVar.f5220a.f5240a.f5265g.a(fVar.g());
    }

    public float getBoxCornerRadiusTopEnd() {
        v1.f fVar = this.E;
        return fVar.f5220a.f5240a.f.a(fVar.g());
    }

    public float getBoxCornerRadiusTopStart() {
        v1.f fVar = this.E;
        return fVar.f5220a.f5240a.f5264e.a(fVar.g());
    }

    public CharSequence getError() {
        m mVar = this.f2377j;
        if (mVar.f6104k) {
            return mVar.f6103j;
        }
        return null;
    }

    public CharSequence getHelperText() {
        m mVar = this.f2377j;
        if (mVar.f6109q) {
            return mVar.f6108p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        a0 a0Var = this.f2377j.f6110r;
        if (a0Var != null) {
            return a0Var.getCurrentTextColor();
        }
        return -1;
    }

    public final float getHintCollapsedTextHeight() {
        p1.c cVar = this.H0;
        TextPaint textPaint = cVar.F;
        textPaint.setTextSize(cVar.f4237j);
        textPaint.setTypeface(cVar.f4245s);
        textPaint.setLetterSpacing(cVar.M);
        return -textPaint.ascent();
    }

    public final int getHintCurrentCollapsedTextColor() {
        p1.c cVar = this.H0;
        return cVar.e(cVar.f4239l);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        EditText editText;
        EditText editText2;
        int paddingStart;
        int dimensionPixelSize;
        int paddingEnd;
        Resources resources;
        int i5;
        Resources resources2;
        int i6;
        int i7 = this.J;
        if (i7 != 0) {
            i iVar = this.G;
            if (i7 == 1) {
                this.E = new v1.f(iVar);
                this.F = new v1.f();
                editText = this.f;
                if (editText == null && this.E != null && editText.getBackground() == null && this.J != 0) {
                    EditText editText3 = this.f;
                    v1.f fVar = this.E;
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    editText3.setBackground(fVar);
                }
                z();
                if (this.J == 1) {
                    if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                        resources2 = getResources();
                        i6 = R.dimen.material_font_2_0_box_collapsed_padding_top;
                    } else if (s1.c.d(getContext())) {
                        resources2 = getResources();
                        i6 = R.dimen.material_font_1_3_box_collapsed_padding_top;
                    }
                    this.K = resources2.getDimensionPixelSize(i6);
                }
                if (this.f != null && this.J == 1) {
                    if (!(getContext().getResources().getConfiguration().fontScale >= 2.0f)) {
                        editText2 = this.f;
                        WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                        paddingStart = editText2.getPaddingStart();
                        dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top);
                        paddingEnd = this.f.getPaddingEnd();
                        resources = getResources();
                        i5 = R.dimen.material_filled_edittext_font_2_0_padding_bottom;
                    } else if (s1.c.d(getContext())) {
                        editText2 = this.f;
                        WeakHashMap<View, v> weakHashMap3 = p.f3208a;
                        paddingStart = editText2.getPaddingStart();
                        dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top);
                        paddingEnd = this.f.getPaddingEnd();
                        resources = getResources();
                        i5 = R.dimen.material_filled_edittext_font_1_3_padding_bottom;
                    }
                    editText2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i5));
                }
                if (this.J == 0) {
                    r();
                    return;
                }
                return;
            }
            if (i7 != 2) {
                throw new IllegalArgumentException(this.J + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.E = (!this.B || (this.E instanceof y1.f)) ? new v1.f(iVar) : new y1.f(iVar);
        } else {
            this.E = null;
        }
        this.F = null;
        editText = this.f;
        if (editText == null && this.E != null && editText.getBackground() == null && this.J != 0) {
        }
        z();
        if (this.J == 1) {
        }
        if (this.f != null) {
            if (!(getContext().getResources().getConfiguration().fontScale >= 2.0f)) {
            }
            editText2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i5));
        }
        if (this.J == 0) {
        }
    }

    public final void n(int i5) {
        boolean z5 = this.f2383m;
        int i6 = this.f2381l;
        String string = null;
        if (i6 == -1) {
            this.f2385n.setText(String.valueOf(i5));
            this.f2385n.setContentDescription(null);
            this.f2383m = false;
        } else {
            this.f2383m = i5 > i6;
            Context context = getContext();
            this.f2385n.setContentDescription(context.getString(this.f2383m ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i5), Integer.valueOf(this.f2381l)));
            if (z5 != this.f2383m) {
                o();
            }
            String str = e0.a.f3013d;
            Locale locale = Locale.getDefault();
            int i7 = e0.e.f3035a;
            e0.a aVar = TextUtils.getLayoutDirectionFromLocale(locale) == 1 ? e0.a.f3015g : e0.a.f;
            a0 a0Var = this.f2385n;
            String string2 = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i5), Integer.valueOf(this.f2381l));
            if (string2 == null) {
                aVar.getClass();
            } else {
                string = aVar.c(string2, aVar.f3018c).toString();
            }
            a0Var.setText(string);
        }
        if (this.f == null || z5 == this.f2383m) {
            return;
        }
        s(false, false);
        z();
        q();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f3800a);
        setError(hVar.f2411d);
        if (hVar.f2412e) {
            this.f2376i0.post(new b());
        }
        setHint(hVar.f);
        setHelperText(hVar.f2413g);
        setPlaceholderText(hVar.f2414h);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p() {
        boolean z5;
        boolean z6;
        ColorDrawable colorDrawable;
        EditText editText;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        if (this.f == null) {
            return false;
        }
        Drawable startIconDrawable = getStartIconDrawable();
        LinearLayout linearLayout = this.f2364c;
        boolean z7 = true;
        if (!(startIconDrawable == null && this.f2401x == null) && linearLayout.getMeasuredWidth() > 0) {
            int measuredWidth = linearLayout.getMeasuredWidth() - this.f.getPaddingLeft();
            if (this.f2365c0 == null || this.f2367d0 != measuredWidth) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f2365c0 = colorDrawable2;
                this.f2367d0 = measuredWidth;
                colorDrawable2.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f.getCompoundDrawablesRelative();
            Drawable drawable4 = compoundDrawablesRelative[0];
            ColorDrawable colorDrawable3 = this.f2365c0;
            if (drawable4 != colorDrawable3) {
                this.f.setCompoundDrawablesRelative(colorDrawable3, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z5 = true;
            }
            z5 = false;
        } else {
            if (this.f2365c0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f.getCompoundDrawablesRelative();
                this.f.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f2365c0 = null;
                z5 = true;
            }
            z5 = false;
        }
        if (this.f2394t0.getVisibility() == 0) {
            z6 = this.f2366d.getMeasuredWidth() > 0;
        } else {
            if ((!(this.f2372g0 != 0) || !g()) && this.f2404z == null) {
            }
        }
        if (z6) {
            int measuredWidth2 = this.A.getMeasuredWidth() - this.f.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative3 = this.f.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable4 = this.f2386o0;
            if (colorDrawable4 == null || this.f2388p0 == measuredWidth2) {
                if (colorDrawable4 == null) {
                    ColorDrawable colorDrawable5 = new ColorDrawable();
                    this.f2386o0 = colorDrawable5;
                    this.f2388p0 = measuredWidth2;
                    colorDrawable5.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable5 = compoundDrawablesRelative3[2];
                colorDrawable = this.f2386o0;
                if (drawable5 != colorDrawable) {
                    this.f2390q0 = drawable5;
                    editText = this.f;
                    drawable = compoundDrawablesRelative3[0];
                    drawable2 = compoundDrawablesRelative3[1];
                    drawable3 = compoundDrawablesRelative3[3];
                } else {
                    z7 = z5;
                }
            } else {
                this.f2388p0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                editText = this.f;
                drawable = compoundDrawablesRelative3[0];
                drawable2 = compoundDrawablesRelative3[1];
                colorDrawable = this.f2386o0;
                drawable3 = compoundDrawablesRelative3[3];
            }
            editText.setCompoundDrawablesRelative(drawable, drawable2, colorDrawable, drawable3);
        } else {
            if (this.f2386o0 == null) {
                return z5;
            }
            Drawable[] compoundDrawablesRelative4 = this.f.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.f2386o0) {
                this.f.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f2390q0, compoundDrawablesRelative4[3]);
            } else {
                z7 = z5;
            }
            this.f2386o0 = null;
        }
        return z7;
    }

    public void setCounterEnabled(boolean z5) {
        if (this.f2379k != z5) {
            m mVar = this.f2377j;
            if (z5) {
                a0 a0Var = new a0(getContext(), null);
                this.f2385n = a0Var;
                a0Var.setId(R.id.textinput_counter);
                Typeface typeface = this.T;
                if (typeface != null) {
                    this.f2385n.setTypeface(typeface);
                }
                this.f2385n.setMaxLines(1);
                mVar.a(this.f2385n, 2);
                ((ViewGroup.MarginLayoutParams) this.f2385n.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f2385n != null) {
                    EditText editText = this.f;
                    n(editText == null ? 0 : editText.getText().length());
                }
            } else {
                mVar.i(this.f2385n, 2);
                this.f2385n = null;
            }
            this.f2379k = z5;
        }
    }

    public void setCounterMaxLength(int i5) {
        if (this.f2381l != i5) {
            if (i5 <= 0) {
                i5 = -1;
            }
            this.f2381l = i5;
            if (!this.f2379k || this.f2385n == null) {
                return;
            }
            EditText editText = this.f;
            n(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f2398v0 = colorStateList;
        this.f2400w0 = colorStateList;
        if (this.f != null) {
            s(false, false);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f2376i0;
        checkableImageButton.setImageDrawable(drawable);
        k(checkableImageButton, this.f2380k0);
    }

    public void setEndIconMode(int i5) {
        int i6 = this.f2372g0;
        this.f2372g0 = i5;
        Iterator<g> it = this.f2378j0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i6);
        }
        setEndIconVisible(i5 != 0);
        if (getEndIconDelegate().b(this.J)) {
            getEndIconDelegate().a();
            c();
        } else {
            throw new IllegalStateException("The current box background mode " + this.J + " is not supported by the end icon mode " + i5);
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.r0;
        CheckableImageButton checkableImageButton = this.f2376i0;
        checkableImageButton.setOnClickListener(onClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.r0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2376i0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setError(CharSequence charSequence) {
        m mVar = this.f2377j;
        if (!mVar.f6104k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            mVar.h();
            return;
        }
        mVar.c();
        mVar.f6103j = charSequence;
        mVar.f6105l.setText(charSequence);
        int i5 = mVar.f6101h;
        if (i5 != 1) {
            mVar.f6102i = 1;
        }
        mVar.k(i5, mVar.j(mVar.f6105l, charSequence), mVar.f6102i);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        m mVar = this.f2377j;
        mVar.f6106m = charSequence;
        a0 a0Var = mVar.f6105l;
        if (a0Var != null) {
            a0Var.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z5) {
        m mVar = this.f2377j;
        if (mVar.f6104k == z5) {
            return;
        }
        mVar.c();
        TextInputLayout textInputLayout = mVar.f6096b;
        if (z5) {
            a0 a0Var = new a0(mVar.f6095a, null);
            mVar.f6105l = a0Var;
            a0Var.setId(R.id.textinput_error);
            mVar.f6105l.setTextAlignment(5);
            Typeface typeface = mVar.f6112u;
            if (typeface != null) {
                mVar.f6105l.setTypeface(typeface);
            }
            int i5 = mVar.f6107n;
            mVar.f6107n = i5;
            a0 a0Var2 = mVar.f6105l;
            if (a0Var2 != null) {
                textInputLayout.m(a0Var2, i5);
            }
            ColorStateList colorStateList = mVar.o;
            mVar.o = colorStateList;
            a0 a0Var3 = mVar.f6105l;
            if (a0Var3 != null && colorStateList != null) {
                a0Var3.setTextColor(colorStateList);
            }
            CharSequence charSequence = mVar.f6106m;
            mVar.f6106m = charSequence;
            a0 a0Var4 = mVar.f6105l;
            if (a0Var4 != null) {
                a0Var4.setContentDescription(charSequence);
            }
            mVar.f6105l.setVisibility(4);
            a0 a0Var5 = mVar.f6105l;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            a0Var5.setAccessibilityLiveRegion(1);
            mVar.a(mVar.f6105l, 0);
        } else {
            mVar.h();
            mVar.i(mVar.f6105l, 0);
            mVar.f6105l = null;
            textInputLayout.q();
            textInputLayout.z();
        }
        mVar.f6104k = z5;
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f2394t0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f2377j.f6104k);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f2393s0;
        CheckableImageButton checkableImageButton = this.f2394t0;
        checkableImageButton.setOnClickListener(onClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2393s0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2394t0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f2396u0 = colorStateList;
        CheckableImageButton checkableImageButton = this.f2394t0;
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = a0.b.g(drawable).mutate();
            drawable.setTintList(colorStateList);
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        CheckableImageButton checkableImageButton = this.f2394t0;
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = a0.b.g(drawable).mutate();
            drawable.setTintMode(mode);
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i5) {
        m mVar = this.f2377j;
        mVar.f6107n = i5;
        a0 a0Var = mVar.f6105l;
        if (a0Var != null) {
            mVar.f6096b.m(a0Var, i5);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        m mVar = this.f2377j;
        mVar.o = colorStateList;
        a0 a0Var = mVar.f6105l;
        if (a0Var == null || colorStateList == null) {
            return;
        }
        a0Var.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z5) {
        if (this.I0 != z5) {
            this.I0 = z5;
            s(false, false);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        m mVar = this.f2377j;
        mVar.t = colorStateList;
        a0 a0Var = mVar.f6110r;
        if (a0Var == null || colorStateList == null) {
            return;
        }
        a0Var.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z5) {
        m mVar = this.f2377j;
        if (mVar.f6109q == z5) {
            return;
        }
        mVar.c();
        if (z5) {
            a0 a0Var = new a0(mVar.f6095a, null);
            mVar.f6110r = a0Var;
            a0Var.setId(R.id.textinput_helper_text);
            mVar.f6110r.setTextAlignment(5);
            Typeface typeface = mVar.f6112u;
            if (typeface != null) {
                mVar.f6110r.setTypeface(typeface);
            }
            mVar.f6110r.setVisibility(4);
            a0 a0Var2 = mVar.f6110r;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            a0Var2.setAccessibilityLiveRegion(1);
            int i5 = mVar.f6111s;
            mVar.f6111s = i5;
            a0 a0Var3 = mVar.f6110r;
            if (a0Var3 != null) {
                j0.f.e(a0Var3, i5);
            }
            ColorStateList colorStateList = mVar.t;
            mVar.t = colorStateList;
            a0 a0Var4 = mVar.f6110r;
            if (a0Var4 != null && colorStateList != null) {
                a0Var4.setTextColor(colorStateList);
            }
            mVar.a(mVar.f6110r, 1);
        } else {
            mVar.c();
            int i6 = mVar.f6101h;
            if (i6 == 2) {
                mVar.f6102i = 0;
            }
            mVar.k(i6, mVar.j(mVar.f6110r, null), mVar.f6102i);
            mVar.i(mVar.f6110r, 1);
            mVar.f6110r = null;
            TextInputLayout textInputLayout = mVar.f6096b;
            textInputLayout.q();
            textInputLayout.z();
        }
        mVar.f6109q = z5;
    }

    public void setHelperTextTextAppearance(int i5) {
        m mVar = this.f2377j;
        mVar.f6111s = i5;
        a0 a0Var = mVar.f6110r;
        if (a0Var != null) {
            j0.f.e(a0Var, i5);
        }
    }

    public void setHintTextAppearance(int i5) {
        p1.c cVar = this.H0;
        View view = cVar.f4229a;
        s1.d dVar = new s1.d(view.getContext(), i5);
        ColorStateList colorStateList = dVar.f4799a;
        if (colorStateList != null) {
            cVar.f4239l = colorStateList;
        }
        float f5 = dVar.f4808k;
        if (f5 != 0.0f) {
            cVar.f4237j = f5;
        }
        ColorStateList colorStateList2 = dVar.f4800b;
        if (colorStateList2 != null) {
            cVar.L = colorStateList2;
        }
        cVar.J = dVar.f;
        cVar.K = dVar.f4804g;
        cVar.I = dVar.f4805h;
        cVar.M = dVar.f4807j;
        s1.a aVar = cVar.f4247v;
        if (aVar != null) {
            aVar.f4798d = true;
        }
        p1.b bVar = new p1.b(cVar);
        dVar.a();
        cVar.f4247v = new s1.a(bVar, dVar.f4811n);
        dVar.c(view.getContext(), cVar.f4247v);
        cVar.h();
        this.f2400w0 = cVar.f4239l;
        if (this.f != null) {
            s(false, false);
            r();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f2400w0 != colorStateList) {
            if (this.f2398v0 == null) {
                this.H0.i(colorStateList);
            }
            this.f2400w0 = colorStateList;
            if (this.f != null) {
                s(false, false);
            }
        }
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f2391r && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f2391r) {
                setPlaceholderTextEnabled(true);
            }
            this.f2389q = charSequence;
        }
        EditText editText = this.f;
        t(editText != null ? editText.getText().length() : 0);
    }

    public void setStartIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.U;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            k(checkableImageButton, this.V);
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f2369e0;
        CheckableImageButton checkableImageButton = this.U;
        checkableImageButton.setOnClickListener(onClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2369e0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.U;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        l(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            this.W = true;
            d(this.U, true, colorStateList, this.f2363b0, this.f2362a0);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f2362a0 != mode) {
            this.f2362a0 = mode;
            this.f2363b0 = true;
            d(this.U, this.W, this.V, true, mode);
        }
    }

    public void setStartIconVisible(boolean z5) {
        CheckableImageButton checkableImageButton = this.U;
        if ((checkableImageButton.getVisibility() == 0) != z5) {
            checkableImageButton.setVisibility(z5 ? 0 : 8);
            u();
            p();
        }
    }

    public void setTypeface(Typeface typeface) {
        boolean z5;
        if (typeface != this.T) {
            this.T = typeface;
            p1.c cVar = this.H0;
            s1.a aVar = cVar.f4247v;
            boolean z6 = true;
            if (aVar != null) {
                aVar.f4798d = true;
            }
            if (cVar.f4245s != typeface) {
                cVar.f4245s = typeface;
                z5 = true;
            } else {
                z5 = false;
            }
            if (cVar.t != typeface) {
                cVar.t = typeface;
            } else {
                z6 = false;
            }
            if (z5 || z6) {
                cVar.h();
            }
            m mVar = this.f2377j;
            if (typeface != mVar.f6112u) {
                mVar.f6112u = typeface;
                a0 a0Var = mVar.f6105l;
                if (a0Var != null) {
                    a0Var.setTypeface(typeface);
                }
                a0 a0Var2 = mVar.f6110r;
                if (a0Var2 != null) {
                    a0Var2.setTypeface(typeface);
                }
            }
            a0 a0Var3 = this.f2385n;
            if (a0Var3 != null) {
                a0Var3.setTypeface(typeface);
            }
        }
    }

    public final void t(int i5) {
        if (i5 != 0 || this.G0) {
            a0 a0Var = this.f2392s;
            if (a0Var == null || !this.f2391r) {
                return;
            }
            a0Var.setText((CharSequence) null);
            this.f2392s.setVisibility(4);
            return;
        }
        a0 a0Var2 = this.f2392s;
        if (a0Var2 == null || !this.f2391r) {
            return;
        }
        a0Var2.setText(this.f2389q);
        this.f2392s.setVisibility(0);
        this.f2392s.bringToFront();
    }

    public final void u() {
        if (this.f == null) {
            return;
        }
        int paddingStart = 0;
        if (!(this.U.getVisibility() == 0)) {
            EditText editText = this.f;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            paddingStart = editText.getPaddingStart();
        }
        a0 a0Var = this.f2402y;
        int compoundPaddingTop = this.f.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = this.f.getCompoundPaddingBottom();
        WeakHashMap<View, v> weakHashMap2 = p.f3208a;
        a0Var.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void v() {
        this.f2402y.setVisibility((this.f2401x == null || this.G0) ? 8 : 0);
        p();
    }

    public final void x() {
        if (this.f == null) {
            return;
        }
        int paddingEnd = 0;
        if (!g()) {
            if (!(this.f2394t0.getVisibility() == 0)) {
                EditText editText = this.f;
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                paddingEnd = editText.getPaddingEnd();
            }
        }
        a0 a0Var = this.A;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = this.f.getPaddingTop();
        int paddingBottom = this.f.getPaddingBottom();
        WeakHashMap<View, v> weakHashMap2 = p.f3208a;
        a0Var.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void y() {
        a0 a0Var = this.A;
        int visibility = a0Var.getVisibility();
        boolean z5 = (this.f2404z == null || this.G0) ? false : true;
        a0Var.setVisibility(z5 ? 0 : 8);
        if (visibility != a0Var.getVisibility()) {
            getEndIconDelegate().c(z5);
        }
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z() {
        int currentTextColor;
        a0 a0Var;
        k endIconDelegate;
        EditText editText;
        EditText editText2;
        if (this.E == null || this.J == 0) {
            return;
        }
        boolean z5 = false;
        boolean z6 = isFocused() || ((editText2 = this.f) != null && editText2.hasFocus());
        boolean z7 = isHovered() || ((editText = this.f) != null && editText.isHovered());
        boolean zIsEnabled = isEnabled();
        m mVar = this.f2377j;
        if (zIsEnabled) {
            if (mVar.e()) {
                if (this.A0 == null) {
                    currentTextColor = mVar.g();
                }
                w(z6, z7);
            } else if (!this.f2383m || (a0Var = this.f2385n) == null) {
                currentTextColor = z6 ? this.f2405z0 : z7 ? this.f2403y0 : this.x0;
            } else {
                if (this.A0 == null) {
                    currentTextColor = a0Var.getCurrentTextColor();
                }
                w(z6, z7);
            }
            if (getErrorIconDrawable() != null && mVar.f6104k && mVar.e()) {
                z5 = true;
            }
            setErrorIconVisible(z5);
            k(this.f2394t0, this.f2396u0);
            k(this.U, this.V);
            ColorStateList colorStateList = this.f2380k0;
            CheckableImageButton checkableImageButton = this.f2376i0;
            k(checkableImageButton, colorStateList);
            endIconDelegate = getEndIconDelegate();
            endIconDelegate.getClass();
            if (endIconDelegate instanceof com.google.android.material.textfield.b) {
                if (!mVar.e() || getEndIconDrawable() == null) {
                    c();
                } else {
                    Drawable drawableMutate = a0.b.g(getEndIconDrawable()).mutate();
                    drawableMutate.setTint(mVar.g());
                    checkableImageButton.setImageDrawable(drawableMutate);
                }
            }
            this.L = (z6 || !isEnabled()) ? this.M : this.N;
            if (this.J == 2 && f() && !this.G0 && this.I != this.L) {
                if (f()) {
                    ((y1.f) this.E).n(0.0f, 0.0f, 0.0f, 0.0f);
                }
                i();
            }
            if (this.J == 1) {
                this.P = !isEnabled() ? this.C0 : (!z7 || z6) ? z6 ? this.D0 : this.B0 : this.E0;
            }
            b();
        }
        currentTextColor = this.F0;
        this.O = currentTextColor;
        if (getErrorIconDrawable() != null) {
            z5 = true;
        }
        setErrorIconVisible(z5);
        k(this.f2394t0, this.f2396u0);
        k(this.U, this.V);
        ColorStateList colorStateList2 = this.f2380k0;
        CheckableImageButton checkableImageButton2 = this.f2376i0;
        k(checkableImageButton2, colorStateList2);
        endIconDelegate = getEndIconDelegate();
        endIconDelegate.getClass();
        if (endIconDelegate instanceof com.google.android.material.textfield.b) {
        }
        this.L = (z6 || !isEnabled()) ? this.M : this.N;
        if (this.J == 2) {
            if (f()) {
            }
            i();
        }
        if (this.J == 1) {
        }
        b();
    }

    public static void d(CheckableImageButton checkableImageButton, boolean z5, ColorStateList colorStateList, boolean z6, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z5 || z6)) {
            drawable = a0.b.g(drawable).mutate();
            if (z5) {
                drawable.setTintList(colorStateList);
            }
            if (z6) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.B) {
            p1.c cVar = this.H0;
            cVar.getClass();
            int iSave = canvas.save();
            if (cVar.f4249x != null && cVar.f4230b) {
                cVar.N.getLineLeft(0);
                cVar.E.setTextSize(cVar.B);
                float f5 = cVar.f4243q;
                float f6 = cVar.f4244r;
                float f7 = cVar.A;
                if (f7 != 1.0f) {
                    canvas.scale(f7, f7, f5, f6);
                }
                canvas.translate(f5, f6);
                cVar.N.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        v1.f fVar = this.F;
        if (fVar != null) {
            Rect bounds = fVar.getBounds();
            bounds.top = bounds.bottom - this.L;
            this.F.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        float f5;
        float fB;
        float f6;
        float fB2;
        if (!f()) {
            return;
        }
        RectF rectF = this.S;
        int width = this.f.getWidth();
        int gravity = this.f.getGravity();
        p1.c cVar = this.H0;
        boolean zC = cVar.c(cVar.f4248w);
        cVar.f4250y = zC;
        Rect rect = cVar.f4233e;
        if (gravity != 17 && (gravity & 7) != 1) {
            if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? zC : !zC) {
                f6 = rect.left;
                rectF.left = f6;
                rectF.top = rect.top;
                if (gravity == 17 && (gravity & 7) != 1) {
                    if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? cVar.f4250y : !cVar.f4250y) {
                        fB2 = cVar.b() + f6;
                    } else {
                        fB2 = rect.right;
                    }
                } else {
                    fB2 = (width / 2.0f) + (cVar.b() / 2.0f);
                }
                rectF.right = fB2;
                TextPaint textPaint = cVar.F;
                textPaint.setTextSize(cVar.f4237j);
                textPaint.setTypeface(cVar.f4245s);
                textPaint.setLetterSpacing(cVar.M);
                textPaint.ascent();
                float f7 = rectF.left;
                float f8 = this.H;
                rectF.left = f7 - f8;
                rectF.right += f8;
                int i5 = this.L;
                this.I = i5;
                rectF.top = 0.0f;
                rectF.bottom = i5;
                rectF.offset(-getPaddingLeft(), 0.0f);
                y1.f fVar = (y1.f) this.E;
                fVar.getClass();
                fVar.n(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f5 = rect.right;
            fB = cVar.b();
        } else {
            f5 = width / 2.0f;
            fB = cVar.b() / 2.0f;
        }
        f6 = f5 - fB;
        rectF.left = f6;
        rectF.top = rect.top;
        if (gravity == 17) {
            fB2 = (width / 2.0f) + (cVar.b() / 2.0f);
        }
        rectF.right = fB2;
        TextPaint textPaint2 = cVar.F;
        textPaint2.setTextSize(cVar.f4237j);
        textPaint2.setTypeface(cVar.f4245s);
        textPaint2.setLetterSpacing(cVar.M);
        textPaint2.ascent();
        float f72 = rectF.left;
        float f82 = this.H;
        rectF.left = f72 - f82;
        rectF.right += f82;
        int i52 = this.L;
        this.I = i52;
        rectF.top = 0.0f;
        rectF.bottom = i52;
        rectF.offset(-getPaddingLeft(), 0.0f);
        y1.f fVar2 = (y1.f) this.E;
        fVar2.getClass();
        fVar2.n(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void k(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int[] drawableState = getDrawableState();
            int[] drawableState2 = checkableImageButton.getDrawableState();
            int length = drawableState.length;
            int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
            System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
            int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
            Drawable drawableMutate = a0.b.g(drawable).mutate();
            drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(drawableMutate);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bf  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        boolean z6;
        int paddingTop;
        int measuredWidth;
        int i9;
        Rect rect;
        boolean z7;
        boolean z8;
        int compoundPaddingTop;
        boolean z9;
        int compoundPaddingBottom;
        super.onLayout(z5, i5, i6, i7, i8);
        EditText editText = this.f;
        if (editText != null) {
            Rect rect2 = this.Q;
            p1.d.a(this, editText, rect2);
            v1.f fVar = this.F;
            if (fVar != null) {
                int i10 = rect2.bottom;
                fVar.setBounds(rect2.left, i10 - this.N, rect2.right, i10);
            }
            if (this.B) {
                float textSize = this.f.getTextSize();
                p1.c cVar = this.H0;
                if (cVar.f4236i != textSize) {
                    cVar.f4236i = textSize;
                    cVar.h();
                }
                int gravity = this.f.getGravity();
                int i11 = (gravity & (-113)) | 48;
                if (cVar.f4235h != i11) {
                    cVar.f4235h = i11;
                    cVar.h();
                }
                if (cVar.f4234g != gravity) {
                    cVar.f4234g = gravity;
                    cVar.h();
                }
                if (this.f != null) {
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    boolean z10 = false;
                    if (getLayoutDirection() == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    int i12 = rect2.bottom;
                    Rect rect3 = this.R;
                    rect3.bottom = i12;
                    int i13 = this.J;
                    a0 a0Var = this.f2402y;
                    if (i13 != 1) {
                        if (i13 != 2) {
                            int compoundPaddingLeft = this.f.getCompoundPaddingLeft() + rect2.left;
                            if (this.f2401x != null && !z6) {
                                compoundPaddingLeft = (compoundPaddingLeft - a0Var.getMeasuredWidth()) + a0Var.getPaddingLeft();
                            }
                            rect3.left = compoundPaddingLeft;
                            paddingTop = getPaddingTop();
                        } else {
                            rect3.left = this.f.getPaddingLeft() + rect2.left;
                            rect3.top = rect2.top - e();
                            measuredWidth = rect2.right - this.f.getPaddingRight();
                            rect3.right = measuredWidth;
                            i9 = rect3.left;
                            int i14 = rect3.top;
                            int i15 = rect3.bottom;
                            rect = cVar.f4233e;
                            if (rect.left != i9 && rect.top == i14 && rect.right == measuredWidth && rect.bottom == i15) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (!z7) {
                                rect.set(i9, i14, measuredWidth, i15);
                                cVar.D = true;
                                cVar.g();
                            }
                            if (this.f == null) {
                                TextPaint textPaint = cVar.F;
                                textPaint.setTextSize(cVar.f4236i);
                                textPaint.setTypeface(cVar.t);
                                textPaint.setLetterSpacing(0.0f);
                                float f5 = -textPaint.ascent();
                                rect3.left = this.f.getCompoundPaddingLeft() + rect2.left;
                                if (this.J == 1 && this.f.getMinLines() <= 1) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    compoundPaddingTop = (int) (rect2.centerY() - (f5 / 2.0f));
                                } else {
                                    compoundPaddingTop = rect2.top + this.f.getCompoundPaddingTop();
                                }
                                rect3.top = compoundPaddingTop;
                                rect3.right = rect2.right - this.f.getCompoundPaddingRight();
                                if (this.J == 1 && this.f.getMinLines() <= 1) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z9) {
                                    compoundPaddingBottom = (int) (rect3.top + f5);
                                } else {
                                    compoundPaddingBottom = rect2.bottom - this.f.getCompoundPaddingBottom();
                                }
                                rect3.bottom = compoundPaddingBottom;
                                int i16 = rect3.left;
                                int i17 = rect3.top;
                                int i18 = rect3.right;
                                Rect rect4 = cVar.f4232d;
                                if (rect4.left == i16 && rect4.top == i17 && rect4.right == i18 && rect4.bottom == compoundPaddingBottom) {
                                    z10 = true;
                                }
                                if (!z10) {
                                    rect4.set(i16, i17, i18, compoundPaddingBottom);
                                    cVar.D = true;
                                    cVar.g();
                                }
                                cVar.h();
                                if (f() && !this.G0) {
                                    i();
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException();
                        }
                    } else {
                        int compoundPaddingLeft2 = this.f.getCompoundPaddingLeft() + rect2.left;
                        if (this.f2401x != null && !z6) {
                            compoundPaddingLeft2 = (compoundPaddingLeft2 - a0Var.getMeasuredWidth()) + a0Var.getPaddingLeft();
                        }
                        rect3.left = compoundPaddingLeft2;
                        paddingTop = rect2.top + this.K;
                    }
                    rect3.top = paddingTop;
                    int compoundPaddingRight = rect2.right - this.f.getCompoundPaddingRight();
                    if (this.f2401x != null && z6) {
                        measuredWidth = (a0Var.getMeasuredWidth() - a0Var.getPaddingRight()) + compoundPaddingRight;
                    } else {
                        measuredWidth = compoundPaddingRight;
                    }
                    rect3.right = measuredWidth;
                    i9 = rect3.left;
                    int i142 = rect3.top;
                    int i152 = rect3.bottom;
                    rect = cVar.f4233e;
                    if (rect.left != i9) {
                        z7 = false;
                    }
                    if (!z7) {
                    }
                    if (this.f == null) {
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        boolean z5;
        EditText editText;
        int iMax;
        super.onMeasure(i5, i6);
        if (this.f != null && this.f.getMeasuredHeight() < (iMax = Math.max(this.f2366d.getMeasuredHeight(), this.f2364c.getMeasuredHeight()))) {
            this.f.setMinimumHeight(iMax);
            z5 = true;
        } else {
            z5 = false;
        }
        boolean zP = p();
        if (z5 || zP) {
            this.f.post(new c());
        }
        if (this.f2392s != null && (editText = this.f) != null) {
            this.f2392s.setGravity(editText.getGravity());
            this.f2392s.setPadding(this.f.getCompoundPaddingLeft(), this.f.getCompoundPaddingTop(), this.f.getCompoundPaddingRight(), this.f.getCompoundPaddingBottom());
        }
        u();
        x();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z5;
        h hVar = new h(super.onSaveInstanceState());
        if (this.f2377j.e()) {
            hVar.f2411d = getError();
        }
        boolean z6 = true;
        if (this.f2372g0 != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 || !this.f2376i0.isChecked()) {
            z6 = false;
        }
        hVar.f2412e = z6;
        hVar.f = getHint();
        hVar.f2413g = getHelperText();
        hVar.f2414h = getPlaceholderText();
        return hVar;
    }

    public final void s(boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        ColorStateList textColors;
        a0 a0Var;
        int colorForState;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f;
        int length = 0;
        if (editText != null && !TextUtils.isEmpty(editText.getText())) {
            z7 = true;
        } else {
            z7 = false;
        }
        EditText editText2 = this.f;
        if (editText2 != null && editText2.hasFocus()) {
            z8 = true;
        } else {
            z8 = false;
        }
        m mVar = this.f2377j;
        boolean zE = mVar.e();
        ColorStateList colorStateList = this.f2398v0;
        p1.c cVar = this.H0;
        if (colorStateList != null) {
            cVar.i(colorStateList);
            ColorStateList colorStateList2 = this.f2398v0;
            if (cVar.f4238k != colorStateList2) {
                cVar.f4238k = colorStateList2;
                cVar.h();
            }
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f2398v0;
            if (colorStateList3 != null) {
                colorForState = colorStateList3.getColorForState(new int[]{-16842910}, this.F0);
            } else {
                colorForState = this.F0;
            }
            cVar.i(ColorStateList.valueOf(colorForState));
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorForState);
            if (cVar.f4238k != colorStateListValueOf) {
                cVar.f4238k = colorStateListValueOf;
                cVar.h();
            }
        } else {
            if (zE) {
                a0 a0Var2 = mVar.f6105l;
                if (a0Var2 != null) {
                    textColors = a0Var2.getTextColors();
                } else {
                    textColors = null;
                }
            } else if (this.f2383m && (a0Var = this.f2385n) != null) {
                textColors = a0Var.getTextColors();
            } else if (z8 && (textColors = this.f2400w0) != null) {
            }
            cVar.i(textColors);
        }
        if (!z7 && this.I0 && (!isEnabled() || !z8)) {
            if (z6 || !this.G0) {
                ValueAnimator valueAnimator = this.K0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.K0.cancel();
                }
                if (z5 && this.J0) {
                    a(0.0f);
                } else {
                    cVar.j(0.0f);
                }
                if (f() && (!((y1.f) this.E).f6081z.isEmpty()) && f()) {
                    ((y1.f) this.E).n(0.0f, 0.0f, 0.0f, 0.0f);
                }
                this.G0 = true;
                a0 a0Var3 = this.f2392s;
                if (a0Var3 != null && this.f2391r) {
                    a0Var3.setText((CharSequence) null);
                    this.f2392s.setVisibility(4);
                }
                v();
                y();
                return;
            }
            return;
        }
        if (z6 || this.G0) {
            ValueAnimator valueAnimator2 = this.K0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.K0.cancel();
            }
            if (z5 && this.J0) {
                a(1.0f);
            } else {
                cVar.j(1.0f);
            }
            this.G0 = false;
            if (f()) {
                i();
            }
            EditText editText3 = this.f;
            if (editText3 != null) {
                length = editText3.getText().length();
            }
            t(length);
            v();
            y();
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        m mVar = this.f2377j;
        if (zIsEmpty) {
            if (mVar.f6109q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!mVar.f6109q) {
            setHelperTextEnabled(true);
        }
        mVar.c();
        mVar.f6108p = charSequence;
        mVar.f6110r.setText(charSequence);
        int i5 = mVar.f6101h;
        if (i5 != 2) {
            mVar.f6102i = 2;
        }
        mVar.k(i5, mVar.j(mVar.f6110r, charSequence), mVar.f6102i);
    }
}
