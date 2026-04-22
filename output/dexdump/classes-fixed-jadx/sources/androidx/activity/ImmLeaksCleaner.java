package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.f;
import androidx.lifecycle.h;
import androidx.lifecycle.j;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
final class ImmLeaksCleaner implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f92b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f93c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f94d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f95e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f96a;

    public ImmLeaksCleaner(Activity activity) {
        this.f96a = activity;
    }

    @Override // androidx.lifecycle.h
    public final void a(j jVar, f.b bVar) {
        if (bVar != f.b.ON_DESTROY) {
            return;
        }
        if (f92b == 0) {
            try {
                f92b = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f94d = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f95e = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f93c = declaredField3;
                declaredField3.setAccessible(true);
                f92b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f92b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f96a.getSystemService("input_method");
            try {
                Object obj = f93c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f94d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f95e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (ClassCastException unused3) {
                    } catch (IllegalAccessException unused4) {
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
