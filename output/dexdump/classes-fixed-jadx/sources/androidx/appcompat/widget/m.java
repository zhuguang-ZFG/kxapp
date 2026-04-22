package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x0 f851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x0 f852c;

    public m(ImageView imageView) {
        this.f850a = imageView;
    }

    public final void c(int i5) {
        Drawable drawableC;
        ImageView imageView = this.f850a;
        if (i5 != 0) {
            drawableC = d.a.c(imageView.getContext(), i5);
            if (drawableC != null) {
                g0.b(drawableC);
            }
        } else {
            drawableC = null;
        }
        imageView.setImageDrawable(drawableC);
        a();
    }

    public final void a() {
        ImageView imageView = this.f850a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            g0.b(drawable);
        }
        if (drawable != null) {
            int i5 = Build.VERSION.SDK_INT;
            boolean z5 = true;
            if (i5 <= 21 && i5 == 21) {
                if (this.f852c == null) {
                    this.f852c = new x0();
                }
                x0 x0Var = this.f852c;
                x0Var.f944a = null;
                x0Var.f947d = false;
                x0Var.f945b = null;
                x0Var.f946c = false;
                ColorStateList imageTintList = imageView.getImageTintList();
                if (imageTintList != null) {
                    x0Var.f947d = true;
                    x0Var.f944a = imageTintList;
                }
                PorterDuff.Mode imageTintMode = imageView.getImageTintMode();
                if (imageTintMode != null) {
                    x0Var.f946c = true;
                    x0Var.f945b = imageTintMode;
                }
                if (x0Var.f947d || x0Var.f946c) {
                    j.e(drawable, x0Var, imageView.getDrawableState());
                } else {
                    z5 = false;
                }
                if (z5) {
                    return;
                }
            }
            x0 x0Var2 = this.f851b;
            if (x0Var2 != null) {
                j.e(drawable, x0Var2, imageView.getDrawableState());
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i5) {
        Drawable drawable;
        Drawable drawable2;
        int i6;
        ImageView imageView = this.f850a;
        Context context = imageView.getContext();
        int[] iArr = c.a.f;
        z0 z0VarM = z0.m(context, attributeSet, iArr, i5);
        g0.p.m(imageView, imageView.getContext(), iArr, attributeSet, z0VarM.f968b, i5);
        try {
            Drawable drawable3 = imageView.getDrawable();
            if (drawable3 == null && (i6 = z0VarM.i(1, -1)) != -1 && (drawable3 = d.a.c(imageView.getContext(), i6)) != null) {
                imageView.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                g0.b(drawable3);
            }
            if (z0VarM.l(2)) {
                ColorStateList colorStateListB = z0VarM.b(2);
                int i7 = Build.VERSION.SDK_INT;
                imageView.setImageTintList(colorStateListB);
                if (i7 == 21 && (drawable2 = imageView.getDrawable()) != null && imageView.getImageTintList() != null) {
                    if (drawable2.isStateful()) {
                        drawable2.setState(imageView.getDrawableState());
                    }
                    imageView.setImageDrawable(drawable2);
                }
            }
            if (z0VarM.l(3)) {
                PorterDuff.Mode modeD = g0.d(z0VarM.h(3, -1), null);
                int i8 = Build.VERSION.SDK_INT;
                imageView.setImageTintMode(modeD);
                if (i8 == 21 && (drawable = imageView.getDrawable()) != null && imageView.getImageTintList() != null) {
                    if (drawable.isStateful()) {
                        drawable.setState(imageView.getDrawableState());
                    }
                    imageView.setImageDrawable(drawable);
                }
            }
        } finally {
            z0VarM.n();
        }
    }
}
