package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class f extends Button implements j0.b, j0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f780a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f781c;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        w0.a(context);
        u0.a(getContext(), this);
        e eVar = new e(this);
        this.f780a = eVar;
        eVar.d(attributeSet, i5);
        y yVar = new y(this);
        this.f781c = yVar;
        yVar.d(attributeSet, i5);
        yVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f780a;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f781c;
        if (yVar != null) {
            yVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f780a;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f780a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i5, int i6, int i7, int i8) {
        if (j0.b.f3474b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i5, i6, i7, i8);
            return;
        }
        y yVar = this.f781c;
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
        y yVar = this.f781c;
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
        y yVar = this.f781c;
        if (yVar != null) {
            yVar.i(i5);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f780a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        e eVar = this.f780a;
        if (eVar != null) {
            eVar.f(i5);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.f.f(callback, this));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f780a;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f780a;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        y yVar = this.f781c;
        if (yVar != null) {
            yVar.e(context, i5);
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (j0.b.f3474b) {
            return super.getAutoSizeMaxTextSize();
        }
        y yVar = this.f781c;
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
        y yVar = this.f781c;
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
        y yVar = this.f781c;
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
        y yVar = this.f781c;
        return yVar != null ? yVar.f955i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (j0.b.f3474b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        y yVar = this.f781c;
        if (yVar != null) {
            return yVar.f955i.f702a;
        }
        return 0;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        x0 x0Var = this.f781c.f954h;
        if (x0Var != null) {
            return x0Var.f944a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        x0 x0Var = this.f781c.f954h;
        if (x0Var != null) {
            return x0Var.f945b;
        }
        return null;
    }

    public void setSupportAllCaps(boolean z5) {
        y yVar = this.f781c;
        if (yVar != null) {
            yVar.f948a.setAllCaps(z5);
        }
    }

    @Override // j0.h
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        y yVar = this.f781c;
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
        y yVar = this.f781c;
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
    public final void setTextSize(int i5, float f) {
        boolean z5 = j0.b.f3474b;
        if (z5) {
            super.setTextSize(i5, f);
            return;
        }
        y yVar = this.f781c;
        if (yVar == null || z5) {
            return;
        }
        b0 b0Var = yVar.f955i;
        if (b0Var.i() && b0Var.f702a != 0) {
            return;
        }
        b0Var.f(f, i5);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        y yVar = this.f781c;
        if (yVar != null && !j0.b.f3474b) {
            yVar.f955i.a();
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        boolean z5;
        super.onTextChanged(charSequence, i5, i6, i7);
        y yVar = this.f781c;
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
}
