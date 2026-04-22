package n;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class g<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g<K, V>.b f3909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g<K, V>.c f3910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g<K, V>.e f3911c;

    public final class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3912a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3914d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3915e = false;

        public a(int i5) {
            this.f3912a = i5;
            this.f3913c = g.this.d();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3914d < this.f3913c;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) g.this.b(this.f3914d, this.f3912a);
            this.f3914d++;
            this.f3915e = true;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f3915e) {
                throw new IllegalStateException();
            }
            int i5 = this.f3914d - 1;
            this.f3914d = i5;
            this.f3913c--;
            this.f3915e = false;
            g.this.h(i5);
        }
    }

    public final class b implements Set<Map.Entry<K, V>> {
        public b() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            g gVar = g.this;
            int iD = gVar.d();
            for (Map.Entry<K, V> entry : collection) {
                gVar.g(entry.getKey(), entry.getValue());
            }
            return iD != gVar.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return g.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            g gVar = g.this;
            int iHashCode = 0;
            for (int iD = gVar.d() - 1; iD >= 0; iD--) {
                Object objB = gVar.b(iD, 0);
                Object objB2 = gVar.b(iD, 1);
                iHashCode += (objB == null ? 0 : objB.hashCode()) ^ (objB2 == null ? 0 : objB2.hashCode());
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            g gVar = g.this;
            int iE = gVar.e(key);
            if (iE < 0) {
                return false;
            }
            Object objB = gVar.b(iE, 1);
            Object value = entry.getValue();
            return objB == value || (objB != null && objB.equals(value));
        }
    }

    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(K k5) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            return g.this.e(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return g.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            g gVar = g.this;
            int iHashCode = 0;
            for (int iD = gVar.d() - 1; iD >= 0; iD--) {
                Object objB = gVar.b(iD, 0);
                iHashCode += objB == null ? 0 : objB.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            g gVar = g.this;
            int iE = gVar.e(obj);
            if (iE < 0) {
                return false;
            }
            gVar.h(iE);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            return g.k(g.this.c(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            g gVar = g.this;
            int iD = gVar.d();
            Object[] objArr = new Object[iD];
            for (int i5 = 0; i5 < iD; i5++) {
                objArr[i5] = gVar.b(i5, 0);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) g.this.l(0, tArr);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Map<K, V> mapC = g.this.c();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!mapC.containsKey(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            Map<K, V> mapC = g.this.c();
            int size = mapC.size();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                mapC.remove(it.next());
            }
            return size != mapC.size();
        }
    }

    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3918a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3920d = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3919c = -1;

        public d() {
            this.f3918a = g.this.d() - 1;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            if (!this.f3920d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (K) g.this.b(this.f3919c, 0);
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            if (!this.f3920d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (V) g.this.b(this.f3919c, 1);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3919c < this.f3918a;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            if (!this.f3920d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            int i5 = this.f3919c;
            g gVar = g.this;
            Object objB = gVar.b(i5, 0);
            Object objB2 = gVar.b(this.f3919c, 1);
            return (objB == null ? 0 : objB.hashCode()) ^ (objB2 != null ? objB2.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f3919c++;
            this.f3920d = true;
            return this;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f3920d) {
                throw new IllegalStateException();
            }
            g.this.h(this.f3919c);
            this.f3919c--;
            this.f3918a--;
            this.f3920d = false;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v5) {
            if (this.f3920d) {
                return (V) g.this.i(this.f3919c, v5);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!this.f3920d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i5 = this.f3919c;
            g gVar = g.this;
            Object objB = gVar.b(i5, 0);
            if (!(key == objB || (key != null && key.equals(objB)))) {
                return false;
            }
            Object value = entry.getValue();
            Object objB2 = gVar.b(this.f3919c, 1);
            return value == objB2 || (value != null && value.equals(objB2));
        }
    }

    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public final boolean add(V v5) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final void clear() {
            g.this.a();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            return g.this.f(obj) >= 0;
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return g.this.d() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            g gVar = g.this;
            int iF = gVar.f(obj);
            if (iF < 0) {
                return false;
            }
            gVar.h(iF);
            return true;
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            g gVar = g.this;
            int iD = gVar.d();
            int i5 = 0;
            boolean z5 = false;
            while (i5 < iD) {
                if (collection.contains(gVar.b(i5, 1))) {
                    gVar.h(i5);
                    i5--;
                    iD--;
                    z5 = true;
                }
                i5++;
            }
            return z5;
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            g gVar = g.this;
            int iD = gVar.d();
            int i5 = 0;
            boolean z5 = false;
            while (i5 < iD) {
                if (!collection.contains(gVar.b(i5, 1))) {
                    gVar.h(i5);
                    i5--;
                    iD--;
                    z5 = true;
                }
                i5++;
            }
            return z5;
        }

        @Override // java.util.Collection
        public final int size() {
            return g.this.d();
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            g gVar = g.this;
            int iD = gVar.d();
            Object[] objArr = new Object[iD];
            for (int i5 = 0; i5 < iD; i5++) {
                objArr[i5] = gVar.b(i5, 1);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) g.this.l(1, tArr);
        }
    }

    public static <T> boolean j(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <K, V> boolean k(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public abstract void a();

    public abstract Object b(int i5, int i6);

    public abstract Map<K, V> c();

    public abstract int d();

    public abstract int e(Object obj);

    public abstract int f(Object obj);

    public abstract void g(K k5, V v5);

    public abstract void h(int i5);

    public abstract V i(int i5, V v5);

    public final Object[] l(int i5, Object[] objArr) {
        int iD = d();
        if (objArr.length < iD) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iD);
        }
        for (int i6 = 0; i6 < iD; i6++) {
            objArr[i6] = b(i6, i5);
        }
        if (objArr.length > iD) {
            objArr[iD] = null;
        }
        return objArr;
    }
}
