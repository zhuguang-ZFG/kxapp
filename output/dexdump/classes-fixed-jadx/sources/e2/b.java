package e2;

import b2.u;
import b2.v;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2.f f3044a;

    public static final class a<E> extends u<Collection<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f3045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d2.r<? extends Collection<E>> f3046b;

        public a(b2.i iVar, Type type, u<E> uVar, d2.r<? extends Collection<E>> rVar) {
            this.f3045a = new n(iVar, uVar, type);
            this.f3046b = rVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // b2.u
        public final Object a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            Collection<E> collectionE = this.f3046b.e();
            aVar.a();
            while (aVar.u()) {
                collectionE.add(this.f3045a.a(aVar));
            }
            aVar.h();
            return collectionE;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                bVar.u();
                return;
            }
            bVar.b();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f3045a.b(bVar, it.next());
            }
            bVar.h();
        }
    }

    public b(d2.f fVar) {
        this.f3044a = fVar;
    }

    @Override // b2.v
    public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
        Type type = aVar.f3365b;
        Class<? super T> cls = aVar.f3364a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type typeF = d2.a.f(type, cls, Collection.class);
        if (typeF instanceof WildcardType) {
            typeF = ((WildcardType) typeF).getUpperBounds()[0];
        }
        Class cls2 = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments()[0] : Object.class;
        return new a(iVar, cls2, iVar.f(new h2.a<>(cls2)), this.f3044a.a(aVar));
    }
}
