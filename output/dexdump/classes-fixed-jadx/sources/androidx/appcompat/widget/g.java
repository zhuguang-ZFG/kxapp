package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class g extends CheckBox {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f783a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f785d;

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        w0.a(context);
        u0.a(getContext(), this);
        i iVar = new i(this);
        this.f783a = iVar;
        iVar.b(attributeSet, i5);
        e eVar = new e(this);
        this.f784c = eVar;
        eVar.d(attributeSet, i5);
        y yVar = new y(this);
        this.f785d = yVar;
        yVar.d(attributeSet, i5);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f784c;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f785d;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        i iVar = this.f783a;
        if (iVar != null) {
            iVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f784c;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f784c;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f784c;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        e eVar = this.f784c;
        if (eVar != null) {
            eVar.f(i5);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i5) {
        setButtonDrawable(d.a.c(getContext(), i5));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f784c;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f784c;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    public ColorStateList getSupportButtonTintList() {
        i iVar = this.f783a;
        if (iVar != null) {
            return iVar.f808b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        i iVar = this.f783a;
        if (iVar != null) {
            return iVar.f809c;
        }
        return null;
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        i iVar = this.f783a;
        if (iVar != null) {
            iVar.f808b = colorStateList;
            iVar.f810d = true;
            iVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        i iVar = this.f783a;
        if (iVar != null) {
            iVar.f809c = mode;
            iVar.f811e = true;
            iVar.a();
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        i iVar = this.f783a;
        if (iVar != null) {
            if (iVar.f) {
                iVar.f = false;
            } else {
                iVar.f = true;
                iVar.a();
            }
        }
    }
}
