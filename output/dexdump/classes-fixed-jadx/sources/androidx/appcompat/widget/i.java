package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompoundButton f807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f808b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f809c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f810d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f811e = false;
    public boolean f;

    public i(CompoundButton compoundButton) {
        this.f807a = compoundButton;
    }

    public final void a() {
        Drawable buttonDrawable;
        int i5 = Build.VERSION.SDK_INT;
        CompoundButton compoundButton = this.f807a;
        if (i5 >= 23) {
            buttonDrawable = compoundButton.getButtonDrawable();
        } else {
            if (!j0.c.f3476b) {
                try {
                    Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                    j0.c.f3475a = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e5) {
                    Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e5);
                }
                j0.c.f3476b = true;
            }
            Field field = j0.c.f3475a;
            if (field != null) {
                try {
                    buttonDrawable = (Drawable) field.get(compoundButton);
                } catch (IllegalAccessException e6) {
                    Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e6);
                    j0.c.f3475a = null;
                    buttonDrawable = null;
                }
            } else {
                buttonDrawable = null;
            }
        }
        if (buttonDrawable != null) {
            if (this.f810d || this.f811e) {
                Drawable drawableMutate = a0.b.g(buttonDrawable).mutate();
                if (this.f810d) {
                    drawableMutate.setTintList(this.f808b);
                }
                if (this.f811e) {
                    drawableMutate.setTintMode(this.f809c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i5) {
        int i6;
        int i7;
        CompoundButton compoundButton = this.f807a;
        Context context = compoundButton.getContext();
        int[] iArr = c.a.f1944l;
        z0 z0VarM = z0.m(context, attributeSet, iArr, i5);
        g0.p.m(compoundButton, compoundButton.getContext(), iArr, attributeSet, z0VarM.f968b, i5);
        boolean z5 = true;
        try {
            if (!z0VarM.l(1) || (i7 = z0VarM.i(1, 0)) == 0) {
                z5 = false;
            } else {
                try {
                    compoundButton.setButtonDrawable(d.a.c(compoundButton.getContext(), i7));
                } catch (Resources.NotFoundException unused) {
                    z5 = false;
                }
            }
            if (!z5 && z0VarM.l(0) && (i6 = z0VarM.i(0, 0)) != 0) {
                compoundButton.setButtonDrawable(d.a.c(compoundButton.getContext(), i6));
            }
            if (z0VarM.l(2)) {
                compoundButton.setButtonTintList(z0VarM.b(2));
            }
            if (z0VarM.l(3)) {
                compoundButton.setButtonTintMode(g0.d(z0VarM.h(3, -1), null));
            }
        } finally {
            z0VarM.n();
        }
    }
}
