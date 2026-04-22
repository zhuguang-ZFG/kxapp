package androidx.lifecycle;

import androidx.lifecycle.f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f1463c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1464a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1465b = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f1466a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<C0011b, f.b> f1467b;

        public a(HashMap map) {
            this.f1467b = map;
            for (Map.Entry entry : map.entrySet()) {
                f.b bVar = (f.b) entry.getValue();
                List arrayList = (List) this.f1466a.get(bVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f1466a.put(bVar, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        public static void a(List<C0011b> list, j jVar, f.b bVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    C0011b c0011b = list.get(size);
                    c0011b.getClass();
                    try {
                        int i5 = c0011b.f1468a;
                        Method method = c0011b.f1469b;
                        if (i5 == 0) {
                            method.invoke(obj, new Object[0]);
                        } else if (i5 == 1) {
                            method.invoke(obj, jVar);
                        } else if (i5 == 2) {
                            method.invoke(obj, jVar, bVar);
                        }
                    } catch (IllegalAccessException e5) {
                        throw new RuntimeException(e5);
                    } catch (InvocationTargetException e6) {
                        throw new RuntimeException("Failed to call observer method", e6.getCause());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    public static final class C0011b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f1469b;

        public C0011b(int i5, Method method) {
            this.f1468a = i5;
            this.f1469b = method;
            method.setAccessible(true);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0011b)) {
                return false;
            }
            C0011b c0011b = (C0011b) obj;
            return this.f1468a == c0011b.f1468a && this.f1469b.getName().equals(c0011b.f1469b.getName());
        }

        public final int hashCode() {
            return this.f1469b.getName().hashCode() + (this.f1468a * 31);
        }
    }

    public static void c(HashMap map, C0011b c0011b, f.b bVar, Class cls) {
        f.b bVar2 = (f.b) map.get(c0011b);
        if (bVar2 == null || bVar == bVar2) {
            if (bVar2 == null) {
                map.put(c0011b, bVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0011b.f1469b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + bVar2 + ", new value " + bVar);
    }

    public final a b(Class<?> cls) {
        a aVar = (a) this.f1464a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    public final a a(Class<?> cls, Method[] methodArr) {
        int i5;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null) {
            map.putAll(b(superclass).f1467b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0011b, f.b> entry : b(cls2).f1467b.entrySet()) {
                c(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e5) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e5);
            }
        }
        boolean z5 = false;
        for (Method method : methodArr) {
            q qVar = (q) method.getAnnotation(q.class);
            if (qVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (parameterTypes[0].isAssignableFrom(j.class)) {
                        i5 = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i5 = 0;
                }
                f.b bVarValue = qVar.value();
                if (parameterTypes.length > 1) {
                    if (parameterTypes[1].isAssignableFrom(f.b.class)) {
                        if (bVarValue == f.b.ON_ANY) {
                            i5 = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    c(map, new C0011b(i5, method), bVarValue, cls);
                    z5 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(map);
        this.f1464a.put(cls, aVar);
        this.f1465b.put(cls, Boolean.valueOf(z5));
        return aVar;
    }
}
