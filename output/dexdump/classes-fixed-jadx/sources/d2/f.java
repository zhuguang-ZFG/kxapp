package d2;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Type, b2.j<?>> f2914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g2.b f2915b = g2.b.f3256a;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b2.j f2916a;

        public a(b2.j jVar, Type type) {
            this.f2916a = jVar;
        }

        @Override // d2.r
        public final T e() {
            return (T) this.f2916a.a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b2.j f2917a;

        public b(b2.j jVar, Type type) {
            this.f2917a = jVar;
        }

        @Override // d2.r
        public final T e() {
            return (T) this.f2917a.a();
        }
    }

    public final String toString() {
        return this.f2914a.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> r<T> a(h2.a<T> aVar) {
        g gVar;
        Type type = aVar.f3365b;
        Map<Type, b2.j<?>> map = this.f2914a;
        b2.j<?> jVar = map.get(type);
        if (jVar != null) {
            return new a(jVar, type);
        }
        Class<? super T> cls = aVar.f3364a;
        b2.j<?> jVar2 = map.get(cls);
        if (jVar2 != null) {
            return new b(jVar2, type);
        }
        r<T> cVar = null;
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f2915b.a(declaredConstructor);
            }
            gVar = new g(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            gVar = null;
        }
        if (gVar != null) {
            return gVar;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            cVar = SortedSet.class.isAssignableFrom(cls) ? new h() : EnumSet.class.isAssignableFrom(cls) ? new i(type) : Set.class.isAssignableFrom(cls) ? new j() : Queue.class.isAssignableFrom(cls) ? new k() : new l();
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                cVar = new m();
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                cVar = new c.a();
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                cVar = new d2.b();
            } else if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                type2.getClass();
                Type typeA = d2.a.a(type2);
                Class<?> clsE = d2.a.e(typeA);
                typeA.hashCode();
                cVar = !String.class.isAssignableFrom(clsE) ? new c() : new d();
            }
        }
        return cVar != null ? cVar : new e(cls, type);
    }

    public f(Map<Type, b2.j<?>> map) {
        this.f2914a = map;
    }
}
