package d2;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements r<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f2911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f2912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Type f2913c;

    @Override // d2.r
    public final Object e() {
        try {
            return this.f2911a.g(this.f2912b);
        } catch (Exception e5) {
            throw new RuntimeException("Unable to invoke no-args constructor for " + this.f2913c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e5);
        }
    }

    public e(Class cls, Type type) {
        w vVar;
        this.f2912b = cls;
        this.f2913c = type;
        try {
            Class<?> cls2 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls2.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            vVar = new s(declaredField.get(null), cls2.getMethod("allocateInstance", Class.class));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    vVar = new t(iIntValue, declaredMethod2);
                } catch (Exception unused2) {
                    vVar = new v();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                vVar = new u(declaredMethod3);
            }
        }
        this.f2911a = vVar;
    }
}
