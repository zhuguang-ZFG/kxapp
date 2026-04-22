package a0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f2a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f3b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f4c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f5d;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        Drawable drawableB;
        int i5 = Build.VERSION.SDK_INT;
        drawable.clearColorFilter();
        if (i5 >= 23) {
            return;
        }
        if (drawable instanceof InsetDrawable) {
            drawableB = ((InsetDrawable) drawable).getDrawable();
        } else {
            if (!(drawable instanceof e)) {
                if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
                    return;
                }
                int childCount = drawableContainerState.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    Drawable child = drawableContainerState.getChild(i6);
                    if (child != null) {
                        a(child);
                    }
                }
                return;
            }
            drawableB = ((e) drawable).b();
        }
        a(drawableB);
    }

    public static int b(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return drawable.getLayoutDirection();
        }
        if (!f5d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                f4c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e5) {
                Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e5);
            }
            f5d = true;
        }
        Method method = f4c;
        if (method != null) {
            try {
                return ((Integer) method.invoke(drawable, new Object[0])).intValue();
            } catch (Exception e6) {
                Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e6);
                f4c = null;
            }
        }
        return 0;
    }

    public static boolean c(Drawable drawable, int i5) {
        if (Build.VERSION.SDK_INT >= 23) {
            return drawable.setLayoutDirection(i5);
        }
        if (!f3b) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f2a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e5) {
                Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e5);
            }
            f3b = true;
        }
        Method method = f2a;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i5));
                return true;
            } catch (Exception e6) {
                Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e6);
                f2a = null;
            }
        }
        return false;
    }

    public static void d(Drawable drawable, int i5) {
        drawable.setTint(i5);
    }

    public static void e(Drawable drawable, ColorStateList colorStateList) {
        drawable.setTintList(colorStateList);
    }

    public static void f(Drawable drawable, PorterDuff.Mode mode) {
        drawable.setTintMode(mode);
    }

    public static Drawable g(Drawable drawable) {
        return (Build.VERSION.SDK_INT < 23 && !(drawable instanceof d)) ? new g(drawable) : drawable;
    }
}
