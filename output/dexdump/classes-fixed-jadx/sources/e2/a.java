package e2;

import b2.u;
import b2.v;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a<E> extends u<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0038a f3041c = new C0038a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<E> f3042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f3043b;

    /* JADX INFO: renamed from: e2.a$a, reason: collision with other inner class name */
    public class C0038a implements v {
        @Override // b2.v
        public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
            Type type = aVar.f3365b;
            boolean z5 = type instanceof GenericArrayType;
            if (!z5 && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z5 ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new a(iVar, iVar.f(new h2.a<>(genericComponentType)), d2.a.e(genericComponentType));
        }
    }

    public a(b2.i iVar, u<E> uVar, Class<E> cls) {
        this.f3043b = new n(iVar, uVar, cls);
        this.f3042a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b2.u
    public final Object a(i2.a aVar) {
        if (aVar.Y() == 9) {
            aVar.K();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.u()) {
            arrayList.add(this.f3043b.a(aVar));
        }
        aVar.h();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f3042a, size);
        for (int i5 = 0; i5 < size; i5++) {
            Array.set(objNewInstance, i5, arrayList.get(i5));
        }
        return objNewInstance;
    }

    @Override // b2.u
    public final void b(i2.b bVar, Object obj) throws IOException {
        if (obj == null) {
            bVar.u();
            return;
        }
        bVar.b();
        int length = Array.getLength(obj);
        for (int i5 = 0; i5 < length; i5++) {
            this.f3043b.b(bVar, Array.get(obj, i5));
        }
        bVar.h();
    }
}
