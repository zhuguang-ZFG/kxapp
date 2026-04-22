package g2;

import b2.n;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Class f3257d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Field f3259c;

    @Override // g2.b
    public final void a(AccessibleObject accessibleObject) {
        Field field;
        boolean z5 = false;
        Object obj = this.f3258b;
        if (obj != null && (field = this.f3259c) != null) {
            try {
                f3257d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(obj, accessibleObject, Long.valueOf(((Long) f3257d.getMethod("objectFieldOffset", Field.class).invoke(obj, field)).longValue()), Boolean.TRUE);
                z5 = true;
            } catch (Exception unused) {
            }
        }
        if (z5) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e5) {
            throw new n("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e5);
        }
    }

    public c() {
        Object obj;
        Field declaredField = null;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f3257d = cls;
            Field declaredField2 = cls.getDeclaredField("theUnsafe");
            declaredField2.setAccessible(true);
            obj = declaredField2.get(null);
        } catch (Exception unused) {
            obj = null;
        }
        this.f3258b = obj;
        try {
            declaredField = AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused2) {
        }
        this.f3259c = declaredField;
    }
}
