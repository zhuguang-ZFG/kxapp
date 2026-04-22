package d2;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f2932i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator<? super K> f2933a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e<K, V> f2934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2936e;
    public final e<K, V> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q<K, V>.b f2937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q<K, V>.c f2938h;

    public class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public final int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public class b extends AbstractSet<Map.Entry<K, V>> {

        public class a extends q<K, V>.d<Map.Entry<K, V>> {
            public a(b bVar) {
                super();
            }

            @Override // java.util.Iterator
            public final Object next() {
                return a();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            q.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && q.this.b((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            q qVar;
            e<K, V> eVarB;
            if (!(obj instanceof Map.Entry) || (eVarB = (qVar = q.this).b((Map.Entry) obj)) == null) {
                return false;
            }
            qVar.d(eVarB, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return q.this.f2935d;
        }
    }

    public final class c extends AbstractSet<K> {

        public class a extends q<K, V>.d<K> {
            public a(c cVar) {
                super();
            }

            @Override // java.util.Iterator
            public final K next() {
                return a().f2949g;
            }
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            q.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return q.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return q.this.f2935d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            e<K, V> eVarA;
            q qVar = q.this;
            qVar.getClass();
            if (obj != null) {
                try {
                    eVarA = qVar.a(obj, false);
                } catch (ClassCastException unused) {
                    eVarA = null;
                }
            } else {
                eVarA = null;
            }
            if (eVarA != null) {
                qVar.d(eVarA, true);
            }
            return eVarA != null;
        }
    }

    public abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e<K, V> f2941a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e<K, V> f2942c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2943d;

        public d() {
            this.f2941a = q.this.f.f2948e;
            this.f2943d = q.this.f2936e;
        }

        public final e<K, V> a() {
            e<K, V> eVar = this.f2941a;
            q qVar = q.this;
            if (eVar == qVar.f) {
                throw new NoSuchElementException();
            }
            if (qVar.f2936e != this.f2943d) {
                throw new ConcurrentModificationException();
            }
            this.f2941a = eVar.f2948e;
            this.f2942c = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2941a != q.this.f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f2942c;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            q qVar = q.this;
            qVar.d(eVar, true);
            this.f2942c = null;
            this.f2943d = qVar.f2936e;
        }
    }

    public static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e<K, V> f2945a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e<K, V> f2946c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e<K, V> f2947d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public e<K, V> f2948e;
        public e<K, V> f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final K f2949g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public V f2950h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2951i;

        public e() {
            this.f2949g = null;
            this.f = this;
            this.f2948e = this;
        }

        public e(e<K, V> eVar, K k5, e<K, V> eVar2, e<K, V> eVar3) {
            this.f2945a = eVar;
            this.f2949g = k5;
            this.f2951i = 1;
            this.f2948e = eVar2;
            this.f = eVar3;
            eVar3.f2948e = this;
            eVar2.f = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k5 = this.f2949g;
            if (k5 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k5.equals(entry.getKey())) {
                return false;
            }
            V v5 = this.f2950h;
            Object value = entry.getValue();
            if (v5 == null) {
                if (value != null) {
                    return false;
                }
            } else if (!v5.equals(value)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f2949g;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f2950h;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k5 = this.f2949g;
            int iHashCode = k5 == null ? 0 : k5.hashCode();
            V v5 = this.f2950h;
            return (v5 != null ? v5.hashCode() : 0) ^ iHashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v5) {
            V v6 = this.f2950h;
            this.f2950h = v5;
            return v6;
        }

        public final String toString() {
            return this.f2949g + "=" + this.f2950h;
        }
    }

    public final e<K, V> a(K k5, boolean z5) {
        int iCompareTo;
        e<K, V> eVar;
        e<K, V> eVar2 = this.f2934c;
        a aVar = f2932i;
        Comparator<? super K> comparator = this.f2933a;
        if (eVar2 != null) {
            Comparable comparable = comparator == aVar ? (Comparable) k5 : null;
            while (true) {
                K k6 = eVar2.f2949g;
                iCompareTo = comparable != null ? comparable.compareTo(k6) : comparator.compare(k5, k6);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f2946c : eVar2.f2947d;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z5) {
            return null;
        }
        e<K, V> eVar4 = this.f;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k5, eVar4, eVar4.f);
            if (iCompareTo < 0) {
                eVar2.f2946c = eVar;
            } else {
                eVar2.f2947d = eVar;
            }
            c(eVar2, true);
        } else {
            if (comparator == aVar && !(k5 instanceof Comparable)) {
                throw new ClassCastException(k5.getClass().getName().concat(" is not Comparable"));
            }
            eVar = new e<>(eVar2, k5, eVar4, eVar4.f);
            this.f2934c = eVar;
        }
        this.f2935d++;
        this.f2936e++;
        return eVar;
    }

    public final void c(e<K, V> eVar, boolean z5) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f2946c;
            e<K, V> eVar3 = eVar.f2947d;
            int i5 = eVar2 != null ? eVar2.f2951i : 0;
            int i6 = eVar3 != null ? eVar3.f2951i : 0;
            int i7 = i5 - i6;
            if (i7 == -2) {
                e<K, V> eVar4 = eVar3.f2946c;
                e<K, V> eVar5 = eVar3.f2947d;
                int i8 = (eVar4 != null ? eVar4.f2951i : 0) - (eVar5 != null ? eVar5.f2951i : 0);
                if (i8 != -1 && (i8 != 0 || z5)) {
                    g(eVar3);
                }
                f(eVar);
                if (z5) {
                    return;
                }
            } else if (i7 == 2) {
                e<K, V> eVar6 = eVar2.f2946c;
                e<K, V> eVar7 = eVar2.f2947d;
                int i9 = (eVar6 != null ? eVar6.f2951i : 0) - (eVar7 != null ? eVar7.f2951i : 0);
                if (i9 != 1 && (i9 != 0 || z5)) {
                    f(eVar2);
                }
                g(eVar);
                if (z5) {
                    return;
                }
            } else if (i7 == 0) {
                eVar.f2951i = i5 + 1;
                if (z5) {
                    return;
                }
            } else {
                eVar.f2951i = Math.max(i5, i6) + 1;
                if (!z5) {
                    return;
                }
            }
            eVar = eVar.f2945a;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f2934c = null;
        this.f2935d = 0;
        this.f2936e++;
        e<K, V> eVar = this.f;
        eVar.f = eVar;
        eVar.f2948e = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        e<K, V> eVarA;
        if (obj != 0) {
            try {
                eVarA = a(obj, false);
            } catch (ClassCastException unused) {
                eVarA = null;
            }
        } else {
            eVarA = null;
        }
        return eVarA != null;
    }

    public final void e(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f2945a;
        eVar.f2945a = null;
        if (eVar2 != null) {
            eVar2.f2945a = eVar3;
        }
        if (eVar3 == null) {
            this.f2934c = eVar2;
        } else if (eVar3.f2946c == eVar) {
            eVar3.f2946c = eVar2;
        } else {
            eVar3.f2947d = eVar2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        q<K, V>.b bVar = this.f2937g;
        if (bVar != null) {
            return bVar;
        }
        q<K, V>.b bVar2 = new b();
        this.f2937g = bVar2;
        return bVar2;
    }

    public final void f(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f2946c;
        e<K, V> eVar3 = eVar.f2947d;
        e<K, V> eVar4 = eVar3.f2946c;
        e<K, V> eVar5 = eVar3.f2947d;
        eVar.f2947d = eVar4;
        if (eVar4 != null) {
            eVar4.f2945a = eVar;
        }
        e(eVar, eVar3);
        eVar3.f2946c = eVar;
        eVar.f2945a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f2951i : 0, eVar4 != null ? eVar4.f2951i : 0) + 1;
        eVar.f2951i = iMax;
        eVar3.f2951i = Math.max(iMax, eVar5 != null ? eVar5.f2951i : 0) + 1;
    }

    public final void g(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f2946c;
        e<K, V> eVar3 = eVar.f2947d;
        e<K, V> eVar4 = eVar2.f2946c;
        e<K, V> eVar5 = eVar2.f2947d;
        eVar.f2946c = eVar5;
        if (eVar5 != null) {
            eVar5.f2945a = eVar;
        }
        e(eVar, eVar2);
        eVar2.f2947d = eVar;
        eVar.f2945a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f2951i : 0, eVar5 != null ? eVar5.f2951i : 0) + 1;
        eVar.f2951i = iMax;
        eVar2.f2951i = Math.max(iMax, eVar4 != null ? eVar4.f2951i : 0) + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        e<K, V> eVarA;
        if (obj != 0) {
            try {
                eVarA = a(obj, false);
            } catch (ClassCastException unused) {
                eVarA = null;
            }
        } else {
            eVarA = null;
        }
        if (eVarA != null) {
            return eVarA.f2950h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        q<K, V>.c cVar = this.f2938h;
        if (cVar != null) {
            return cVar;
        }
        q<K, V>.c cVar2 = new c();
        this.f2938h = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k5, V v5) {
        if (k5 == null) {
            throw new NullPointerException("key == null");
        }
        e<K, V> eVarA = a(k5, true);
        V v6 = eVarA.f2950h;
        eVarA.f2950h = v5;
        return v6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        e<K, V> eVarA;
        if (obj != 0) {
            try {
                eVarA = a(obj, false);
            } catch (ClassCastException unused) {
                eVarA = null;
            }
        } else {
            eVarA = null;
        }
        if (eVarA != null) {
            d(eVarA, true);
        }
        if (eVarA != null) {
            return eVarA.f2950h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f2935d;
    }

    public q() {
        a aVar = f2932i;
        this.f2935d = 0;
        this.f2936e = 0;
        this.f = new e<>();
        this.f2933a = aVar;
    }

    public final void d(e<K, V> eVar, boolean z5) {
        e<K, V> eVar2;
        e<K, V> eVar3;
        int i5;
        if (z5) {
            e<K, V> eVar4 = eVar.f;
            eVar4.f2948e = eVar.f2948e;
            eVar.f2948e.f = eVar4;
        }
        e<K, V> eVar5 = eVar.f2946c;
        e<K, V> eVar6 = eVar.f2947d;
        e<K, V> eVar7 = eVar.f2945a;
        int i6 = 0;
        if (eVar5 == null || eVar6 == null) {
            if (eVar5 != null) {
                e(eVar, eVar5);
                eVar.f2946c = null;
            } else if (eVar6 != null) {
                e(eVar, eVar6);
                eVar.f2947d = null;
            } else {
                e(eVar, null);
            }
            c(eVar7, false);
            this.f2935d--;
            this.f2936e++;
            return;
        }
        if (eVar5.f2951i > eVar6.f2951i) {
            do {
                eVar3 = eVar5;
                eVar5 = eVar5.f2947d;
            } while (eVar5 != null);
        } else {
            do {
                eVar2 = eVar6;
                eVar6 = eVar6.f2946c;
            } while (eVar6 != null);
            eVar3 = eVar2;
        }
        d(eVar3, false);
        e<K, V> eVar8 = eVar.f2946c;
        if (eVar8 != null) {
            i5 = eVar8.f2951i;
            eVar3.f2946c = eVar8;
            eVar8.f2945a = eVar3;
            eVar.f2946c = null;
        } else {
            i5 = 0;
        }
        e<K, V> eVar9 = eVar.f2947d;
        if (eVar9 != null) {
            i6 = eVar9.f2951i;
            eVar3.f2947d = eVar9;
            eVar9.f2945a = eVar3;
            eVar.f2947d = null;
        }
        eVar3.f2951i = Math.max(i5, i6) + 1;
        e(eVar, eVar3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e<K, V> b(Map.Entry<?, ?> entry) {
        e<K, V> eVarA;
        boolean z5;
        Object key = entry.getKey();
        boolean z6 = false;
        if (key != null) {
            try {
                eVarA = a(key, false);
            } catch (ClassCastException unused) {
                eVarA = null;
            }
        } else {
            eVarA = null;
        }
        if (eVarA != null) {
            V v5 = eVarA.f2950h;
            Object value = entry.getValue();
            if (v5 != value && (v5 == null || !v5.equals(value))) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                z6 = true;
            }
        }
        if (!z6) {
            return null;
        }
        return eVarA;
    }
}
