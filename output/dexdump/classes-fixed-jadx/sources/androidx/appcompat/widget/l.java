package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class l extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f847a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f848c;

    public l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        w0.a(context);
        u0.a(getContext(), this);
        e eVar = new e(this);
        this.f847a = eVar;
        eVar.d(attributeSet, i5);
        m mVar = new m(this);
        this.f848c = mVar;
        mVar.b(attributeSet, i5);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f847a;
        if (eVar != null) {
            eVar.a();
        }
        m mVar = this.f848c;
        if (mVar != null) {
            mVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f847a;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f847a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        x0 x0Var;
        m mVar = this.f848c;
        if (mVar == null || (x0Var = mVar.f851b) == null) {
            return null;
        }
        return x0Var.f944a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        x0 x0Var;
        m mVar = this.f848c;
        if (mVar == null || (x0Var = mVar.f851b) == null) {
            return null;
        }
        return x0Var.f945b;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f847a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        e eVar = this.f847a;
        if (eVar != null) {
            eVar.f(i5);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m mVar = this.f848c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m mVar = this.f848c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i5) {
        this.f848c.c(i5);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m mVar = this.f848c;
        if (mVar != null) {
            mVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f847a;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f847a;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return ((this.f848c.f850a.getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        m mVar = this.f848c;
        if (mVar != null) {
            if (mVar.f851b == null) {
                mVar.f851b = new x0();
            }
            x0 x0Var = mVar.f851b;
            x0Var.f944a = colorStateList;
            x0Var.f947d = true;
            mVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        m mVar = this.f848c;
        if (mVar != null) {
            if (mVar.f851b == null) {
                mVar.f851b = new x0();
            }
            x0 x0Var = mVar.f851b;
            x0Var.f945b = mode;
            x0Var.f946c = true;
            mVar.a();
        }
    }
}
