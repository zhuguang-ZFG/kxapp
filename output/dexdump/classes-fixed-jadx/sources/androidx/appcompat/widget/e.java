package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f769a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x0 f772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x0 f773e;
    public x0 f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f771c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f770b = j.a();

    public e(View view) {
        this.f769a = view;
    }

    public final ColorStateList b() {
        x0 x0Var = this.f773e;
        if (x0Var != null) {
            return x0Var.f944a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        x0 x0Var = this.f773e;
        if (x0Var != null) {
            return x0Var.f945b;
        }
        return null;
    }

    public final void e() {
        this.f771c = -1;
        g(null);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f772d == null) {
                this.f772d = new x0();
            }
            x0 x0Var = this.f772d;
            x0Var.f944a = colorStateList;
            x0Var.f947d = true;
        } else {
            this.f772d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f773e == null) {
            this.f773e = new x0();
        }
        x0 x0Var = this.f773e;
        x0Var.f944a = colorStateList;
        x0Var.f947d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f773e == null) {
            this.f773e = new x0();
        }
        x0 x0Var = this.f773e;
        x0Var.f945b = mode;
        x0Var.f946c = true;
        a();
    }

    public final void a() {
        View view = this.f769a;
        Drawable background = view.getBackground();
        if (background != null) {
            int i5 = Build.VERSION.SDK_INT;
            boolean z5 = true;
            if (i5 <= 21 ? i5 == 21 : this.f772d != null) {
                if (this.f == null) {
                    this.f = new x0();
                }
                x0 x0Var = this.f;
                x0Var.f944a = null;
                x0Var.f947d = false;
                x0Var.f945b = null;
                x0Var.f946c = false;
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    x0Var.f947d = true;
                    x0Var.f944a = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    x0Var.f946c = true;
                    x0Var.f945b = backgroundTintMode;
                }
                if (x0Var.f947d || x0Var.f946c) {
                    j.e(background, x0Var, view.getDrawableState());
                } else {
                    z5 = false;
                }
                if (z5) {
                    return;
                }
            }
            x0 x0Var2 = this.f773e;
            if (x0Var2 != null) {
                j.e(background, x0Var2, view.getDrawableState());
                return;
            }
            x0 x0Var3 = this.f772d;
            if (x0Var3 != null) {
                j.e(background, x0Var3, view.getDrawableState());
            }
        }
    }

    public final void d(AttributeSet attributeSet, int i5) {
        ColorStateList colorStateListI;
        View view = this.f769a;
        Context context = view.getContext();
        int[] iArr = c.a.f1956z;
        z0 z0VarM = z0.m(context, attributeSet, iArr, i5);
        View view2 = this.f769a;
        g0.p.m(view2, view2.getContext(), iArr, attributeSet, z0VarM.f968b, i5);
        try {
            if (z0VarM.l(0)) {
                this.f771c = z0VarM.i(0, -1);
                j jVar = this.f770b;
                Context context2 = view.getContext();
                int i6 = this.f771c;
                synchronized (jVar) {
                    colorStateListI = jVar.f814a.i(context2, i6);
                }
                if (colorStateListI != null) {
                    g(colorStateListI);
                }
            }
            if (z0VarM.l(1)) {
                ColorStateList colorStateListB = z0VarM.b(1);
                int i7 = Build.VERSION.SDK_INT;
                view.setBackgroundTintList(colorStateListB);
                if (i7 == 21) {
                    Drawable background = view.getBackground();
                    boolean z5 = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
                    if (background != null && z5) {
                        if (background.isStateful()) {
                            background.setState(view.getDrawableState());
                        }
                        view.setBackground(background);
                    }
                }
            }
            if (z0VarM.l(2)) {
                PorterDuff.Mode modeD = g0.d(z0VarM.h(2, -1), null);
                int i8 = Build.VERSION.SDK_INT;
                view.setBackgroundTintMode(modeD);
                if (i8 == 21) {
                    Drawable background2 = view.getBackground();
                    boolean z6 = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
                    if (background2 != null && z6) {
                        if (background2.isStateful()) {
                            background2.setState(view.getDrawableState());
                        }
                        view.setBackground(background2);
                    }
                }
            }
        } finally {
            z0VarM.n();
        }
    }

    public final void f(int i5) {
        ColorStateList colorStateListI;
        this.f771c = i5;
        j jVar = this.f770b;
        if (jVar != null) {
            Context context = this.f769a.getContext();
            synchronized (jVar) {
                colorStateListI = jVar.f814a.i(context, i5);
            }
        } else {
            colorStateListI = null;
        }
        g(colorStateListI);
        a();
    }
}
