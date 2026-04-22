package h2;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? super T> f3364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f3365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3366c;

    public a() {
        Type genericSuperclass = a.class.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type typeA = d2.a.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.f3365b = typeA;
        this.f3364a = (Class<? super T>) d2.a.e(typeA);
        this.f3366c = typeA.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (d2.a.c(this.f3365b, ((a) obj).f3365b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3366c;
    }

    public final String toString() {
        return d2.a.h(this.f3365b);
    }

    public a(Type type) {
        type.getClass();
        Type typeA = d2.a.a(type);
        this.f3365b = typeA;
        this.f3364a = (Class<? super T>) d2.a.e(typeA);
        this.f3366c = typeA.hashCode();
    }
}
