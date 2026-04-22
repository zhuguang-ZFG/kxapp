package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import e0.b;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a0 extends TextView implements j0.h, j0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f693a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f696e;
    public Future<e0.b> f;

    public a0() {
        throw null;
    }

    public a0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        w0.a(context);
        this.f696e = false;
        u0.a(getContext(), this);
        e eVar = new e(this);
        this.f693a = eVar;
        eVar.d(attributeSet, i5);
        y yVar = new y(this);
        this.f694c = yVar;
        yVar.d(attributeSet, i5);
        yVar.b();
        this.f695d = new x(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f693a;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f693a;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f693a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        x xVar;
        return (Build.VERSION.SDK_INT >= 28 || (xVar = this.f695d) == null) ? super.getTextClassifier() : xVar.h();
    }

    public b.a getTextMetricsParamsCompat() {
        return j0.f.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f694c.getClass();
        y.f(this, inputConnectionOnCreateInputConnection, editorInfo);
        c.a.b0(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i5, int i6, int i7, int i8) {
        if (j0.b.f3474b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i5, i6, i7, i8);
            return;
        }
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.g(i5, i6, i7, i8);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i5) {
        if (j0.b.f3474b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i5);
            return;
        }
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.h(iArr, i5);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i5) {
        if (j0.b.f3474b) {
            super.setAutoSizeTextTypeWithDefaults(i5);
            return;
        }
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.i(i5);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f693a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        e eVar = this.f693a;
        if (eVar != null) {
            eVar.f(i5);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i5 != 0 ? d.a.c(context, i5) : null, i6 != 0 ? d.a.c(context, i6) : null, i7 != 0 ? d.a.c(context, i7) : null, i8 != 0 ? d.a.c(context, i8) : null);
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i5 != 0 ? d.a.c(context, i5) : null, i6 != 0 ? d.a.c(context, i6) : null, i7 != 0 ? d.a.c(context, i7) : null, i8 != 0 ? d.a.c(context, i8) : null);
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.f.f(callback, this));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i5) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i5);
        } else {
            j0.f.b(this, i5);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i5) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i5);
        } else {
            j0.f.c(this, i5);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i5) {
        c.a.q(i5);
        if (i5 != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i5 - r0, 1.0f);
        }
    }

    public void setPrecomputedText(e0.b bVar) {
        j0.f.d(this, bVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f693a;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f693a;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.e(context, i5);
        }
    }

    public void setTextFuture(Future<e0.b> future) {
        this.f = future;
        if (future != null) {
            requestLayout();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (j0.b.f3474b) {
            return super.getAutoSizeMaxTextSize();
        }
        y yVar = this.f694c;
        if (yVar != null) {
            return Math.round(yVar.f955i.f706e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (j0.b.f3474b) {
            return super.getAutoSizeMinTextSize();
        }
        y yVar = this.f694c;
        if (yVar != null) {
            return Math.round(yVar.f955i.f705d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (j0.b.f3474b) {
            return super.getAutoSizeStepGranularity();
        }
        y yVar = this.f694c;
        if (yVar != null) {
            return Math.round(yVar.f955i.f704c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (j0.b.f3474b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        y yVar = this.f694c;
        return yVar != null ? yVar.f955i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (j0.b.f3474b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        y yVar = this.f694c;
        if (yVar != null) {
            return yVar.f955i.f702a;
        }
        return 0;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        x0 x0Var = this.f694c.f954h;
        if (x0Var != null) {
            return x0Var.f944a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        x0 x0Var = this.f694c.f954h;
        if (x0Var != null) {
            return x0Var.f945b;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future<e0.b> future = this.f;
        if (future != null) {
            try {
                this.f = null;
                j0.f.d(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i5, int i6) {
        Future<e0.b> future = this.f;
        if (future != null) {
            try {
                this.f = null;
                j0.f.d(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i5, i6);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // j0.h
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        y yVar = this.f694c;
        if (yVar.f954h == null) {
            yVar.f954h = new x0();
        }
        x0 x0Var = yVar.f954h;
        x0Var.f944a = colorStateList;
        x0Var.f947d = colorStateList != null;
        yVar.f949b = x0Var;
        yVar.f950c = x0Var;
        yVar.f951d = x0Var;
        yVar.f952e = x0Var;
        yVar.f = x0Var;
        yVar.f953g = x0Var;
        yVar.b();
    }

    @Override // j0.h
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        y yVar = this.f694c;
        if (yVar.f954h == null) {
            yVar.f954h = new x0();
        }
        x0 x0Var = yVar.f954h;
        x0Var.f945b = mode;
        x0Var.f946c = mode != null;
        yVar.f949b = x0Var;
        yVar.f950c = x0Var;
        yVar.f951d = x0Var;
        yVar.f952e = x0Var;
        yVar.f = x0Var;
        yVar.f953g = x0Var;
        yVar.b();
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        x xVar;
        if (Build.VERSION.SDK_INT >= 28 || (xVar = this.f695d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            xVar.f943b = textClassifier;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setTextMetricsParamsCompat(b.a aVar) {
        int i5;
        int i6 = Build.VERSION.SDK_INT;
        TextDirectionHeuristic textDirectionHeuristic = aVar.f3025b;
        if (textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_RTL && textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            i5 = textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR ? 2 : textDirectionHeuristic == TextDirectionHeuristics.LTR ? 3 : textDirectionHeuristic == TextDirectionHeuristics.RTL ? 4 : textDirectionHeuristic == TextDirectionHeuristics.LOCALE ? 5 : textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR ? 6 : textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL ? 7 : 1;
        }
        setTextDirection(i5);
        TextPaint textPaint = aVar.f3024a;
        if (i6 >= 23) {
            getPaint().set(textPaint);
            setBreakStrategy(aVar.f3026c);
            setHyphenationFrequency(aVar.f3027d);
        } else {
            float textScaleX = textPaint.getTextScaleX();
            getPaint().set(textPaint);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i5, float f) {
        boolean z5 = j0.b.f3474b;
        if (z5) {
            super.setTextSize(i5, f);
            return;
        }
        y yVar = this.f694c;
        if (yVar == null || z5) {
            return;
        }
        b0 b0Var = yVar.f955i;
        if (b0Var.i() && b0Var.f702a != 0) {
            return;
        }
        b0Var.f(f, i5);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i5) {
        Typeface typefaceCreate;
        if (this.f696e) {
            return;
        }
        if (typeface == null || i5 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            z.k kVar = z.d.f6176a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i5);
        }
        this.f696e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i5);
        } finally {
            this.f696e = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        y yVar = this.f694c;
        if (yVar != null && !j0.b.f3474b) {
            yVar.f955i.a();
        }
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        boolean z5;
        super.onTextChanged(charSequence, i5, i6, i7);
        y yVar = this.f694c;
        if (yVar != null && !j0.b.f3474b) {
            b0 b0Var = yVar.f955i;
            if (b0Var.i() && b0Var.f702a != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                b0Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.b();
        }
    }
}
