package d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.p0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"RestrictedAPI"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f2851a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<Context, SparseArray<C0032a>> f2852b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2853c = new Object();

    /* JADX INFO: renamed from: d.a$a, reason: collision with other inner class name */
    public static class C0032a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ColorStateList f2854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f2855b;

        public C0032a(ColorStateList colorStateList, Configuration configuration) {
            this.f2854a = colorStateList;
            this.f2855b = configuration;
        }
    }

    public static void a(Context context, int i5, ColorStateList colorStateList) {
        synchronized (f2853c) {
            WeakHashMap<Context, SparseArray<C0032a>> weakHashMap = f2852b;
            SparseArray<C0032a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i5, new C0032a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    public static Drawable c(Context context, int i5) {
        return p0.d().f(context, i5);
    }

    public static ColorStateList b(Context context, int i5) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        C0032a c0032a;
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i5);
        }
        synchronized (f2853c) {
            SparseArray<C0032a> sparseArray = f2852b.get(context);
            colorStateListA = null;
            if (sparseArray == null || sparseArray.size() <= 0 || (c0032a = sparseArray.get(i5)) == null) {
                colorStateList = null;
            } else if (c0032a.f2855b.equals(context.getResources().getConfiguration())) {
                colorStateList = c0032a.f2854a;
            } else {
                sparseArray.remove(i5);
                colorStateList = null;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = f2851a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i5, typedValue, true);
        int i6 = typedValue.type;
        if (!(i6 >= 28 && i6 <= 31)) {
            Resources resources2 = context.getResources();
            try {
                colorStateListA = y.a.a(resources2, resources2.getXml(i5), context.getTheme());
            } catch (Exception e5) {
                Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e5);
            }
        }
        if (colorStateListA != null) {
            a(context, i5, colorStateListA);
            return colorStateListA;
        }
        Object obj = x.a.f5997a;
        return Build.VERSION.SDK_INT >= 23 ? context.getColorStateList(i5) : context.getResources().getColorStateList(i5);
    }
}
