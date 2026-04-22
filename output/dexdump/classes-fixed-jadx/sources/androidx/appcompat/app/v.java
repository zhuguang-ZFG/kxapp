package androidx.appcompat.app;

import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class<?> f279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f281e;
    public static boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f283h;

    public static void a(Object obj) {
        LongSparseArray longSparseArray;
        if (!f280d) {
            try {
                f279c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e5) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e5);
            }
            f280d = true;
        }
        Class<?> cls = f279c;
        if (cls == null) {
            return;
        }
        if (!f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f281e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e6);
            }
            f = true;
        }
        Field field = f281e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e7) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e7);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
