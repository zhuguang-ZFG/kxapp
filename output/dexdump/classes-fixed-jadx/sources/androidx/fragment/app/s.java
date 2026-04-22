package androidx.fragment.app;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n.h<ClassLoader, n.h<String, Class<?>>> f1379a = new n.h<>();

    public static Class<?> a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        n.h<ClassLoader, n.h<String, Class<?>>> hVar = f1379a;
        n.h<String, Class<?>> orDefault = hVar.getOrDefault(classLoader, null);
        if (orDefault == null) {
            orDefault = new n.h<>();
            hVar.put(classLoader, orDefault);
        }
        Class<?> orDefault2 = orDefault.getOrDefault(str, null);
        if (orDefault2 != null) {
            return orDefault2;
        }
        Class<?> cls = Class.forName(str, false, classLoader);
        orDefault.put(str, cls);
        return cls;
    }

    public static Class<? extends Fragment> b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassCastException e5) {
            throw new Fragment.j(androidx.activity.b.l("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e5);
        } catch (ClassNotFoundException e6) {
            throw new Fragment.j(androidx.activity.b.l("Unable to instantiate fragment ", str, ": make sure class name exists"), e6);
        }
    }
}
