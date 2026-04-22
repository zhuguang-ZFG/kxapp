package e2;

import b2.u;
import b2.v;
import d2.w;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2.f f3058a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3059c = false;

    public final class a<K, V> extends u<Map<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f3060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n f3061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d2.r<? extends Map<K, V>> f3062c;

        public a(b2.i iVar, Type type, u<K> uVar, Type type2, u<V> uVar2, d2.r<? extends Map<K, V>> rVar) {
            this.f3060a = new n(iVar, uVar, type);
            this.f3061b = new n(iVar, uVar2, type2);
            this.f3062c = rVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // b2.u
        public final Object a(i2.a aVar) throws IOException {
            int iY = aVar.Y();
            if (iY == 9) {
                aVar.K();
                return null;
            }
            Map<K, V> mapE = this.f3062c.e();
            n nVar = this.f3061b;
            n nVar2 = this.f3060a;
            if (iY == 1) {
                aVar.a();
                while (aVar.u()) {
                    aVar.a();
                    Object objA = nVar2.a(aVar);
                    if (mapE.put(objA, nVar.a(aVar)) != null) {
                        throw new b2.s("duplicate key: " + objA);
                    }
                    aVar.h();
                }
                aVar.h();
            } else {
                aVar.b();
                while (aVar.u()) {
                    w.f2957a.k(aVar);
                    Object objA2 = nVar2.a(aVar);
                    if (mapE.put(objA2, nVar.a(aVar)) != null) {
                        throw new b2.s("duplicate key: " + objA2);
                    }
                }
                aVar.k();
            }
            return mapE;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Object obj) throws IOException {
            String strC;
            Map map = (Map) obj;
            if (map == null) {
                bVar.u();
                return;
            }
            boolean z5 = g.this.f3059c;
            n nVar = this.f3061b;
            if (z5) {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i5 = 0;
                boolean z6 = false;
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    K key = entry.getKey();
                    n nVar2 = this.f3060a;
                    nVar2.getClass();
                    try {
                        f fVar = new f();
                        nVar2.b(fVar, key);
                        ArrayList arrayList3 = fVar.f3055l;
                        if (!arrayList3.isEmpty()) {
                            throw new IllegalStateException("Expected one JSON element but was " + arrayList3);
                        }
                        b2.m mVar = fVar.f3057n;
                        arrayList.add(mVar);
                        arrayList2.add(entry.getValue());
                        mVar.getClass();
                        z6 |= (mVar instanceof b2.k) || (mVar instanceof b2.p);
                    } catch (IOException e5) {
                        throw new b2.n(e5);
                    }
                }
                if (z6) {
                    bVar.b();
                    int size = arrayList.size();
                    while (i5 < size) {
                        bVar.b();
                        o.A.b(bVar, (b2.m) arrayList.get(i5));
                        nVar.b(bVar, arrayList2.get(i5));
                        bVar.h();
                        i5++;
                    }
                    bVar.h();
                    return;
                }
                bVar.d();
                int size2 = arrayList.size();
                while (i5 < size2) {
                    b2.m mVar2 = (b2.m) arrayList.get(i5);
                    mVar2.getClass();
                    boolean z7 = mVar2 instanceof b2.q;
                    if (z7) {
                        if (!z7) {
                            throw new IllegalStateException("Not a JSON Primitive: " + mVar2);
                        }
                        b2.q qVar = (b2.q) mVar2;
                        Serializable serializable = qVar.f1916a;
                        if (serializable instanceof Number) {
                            strC = String.valueOf(qVar.b());
                        } else if (serializable instanceof Boolean) {
                            strC = Boolean.toString(qVar.a());
                        } else {
                            if (!(serializable instanceof String)) {
                                throw new AssertionError();
                            }
                            strC = qVar.c();
                        }
                    } else {
                        if (!(mVar2 instanceof b2.o)) {
                            throw new AssertionError();
                        }
                        strC = "null";
                    }
                    bVar.o(strC);
                    nVar.b(bVar, arrayList2.get(i5));
                    i5++;
                }
            } else {
                bVar.d();
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    bVar.o(String.valueOf(entry2.getKey()));
                    nVar.b(bVar, entry2.getValue());
                }
            }
            bVar.k();
        }
    }

    public g(d2.f fVar) {
        this.f3058a = fVar;
    }

    @Override // b2.v
    public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
        Type[] actualTypeArguments;
        Type type = aVar.f3365b;
        if (!Map.class.isAssignableFrom(aVar.f3364a)) {
            return null;
        }
        Class<?> clsE = d2.a.e(type);
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            Type typeF = d2.a.f(type, clsE, Map.class);
            actualTypeArguments = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new a(iVar, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? o.f3094c : iVar.f(new h2.a<>(type2)), actualTypeArguments[1], iVar.f(new h2.a<>(actualTypeArguments[1])), this.f3058a.a(aVar));
    }
}
