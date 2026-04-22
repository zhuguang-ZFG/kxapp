package k;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c<K, V> f3531a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c<K, V> f3532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap<f<K, V>, Boolean> f3533d = new WeakHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3534e = 0;

    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // k.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f3538e;
        }

        @Override // k.b.e
        public final c<K, V> d(c<K, V> cVar) {
            return cVar.f3537d;
        }
    }

    /* JADX INFO: renamed from: k.b$b, reason: collision with other inner class name */
    public static class C0050b<K, V> extends e<K, V> {
        public C0050b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // k.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f3537d;
        }

        @Override // k.b.e
        public final c<K, V> d(c<K, V> cVar) {
            return cVar.f3538e;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f3535a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V f3536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f3537d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c<K, V> f3538e;

        public c(K k5, V v5) {
            this.f3535a = k5;
            this.f3536c = v5;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f3535a.equals(cVar.f3535a) && this.f3536c.equals(cVar.f3536c);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f3535a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f3536c;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f3535a.hashCode() ^ this.f3536c.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v5) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f3535a + "=" + this.f3536c;
        }
    }

    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f3539a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3540c = true;

        public d() {
        }

        @Override // k.b.f
        public final void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f3539a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f3538e;
                this.f3539a = cVar3;
                this.f3540c = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f3540c) {
                return b.this.f3531a != null;
            }
            c<K, V> cVar = this.f3539a;
            return (cVar == null || cVar.f3537d == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar;
            if (this.f3540c) {
                this.f3540c = false;
                cVar = b.this.f3531a;
            } else {
                c<K, V> cVar2 = this.f3539a;
                cVar = cVar2 != null ? cVar2.f3537d : null;
            }
            this.f3539a = cVar;
            return cVar;
        }
    }

    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f3542a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<K, V> f3543c;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f3542a = cVar2;
            this.f3543c = cVar;
        }

        public abstract c<K, V> c(c<K, V> cVar);

        public abstract c<K, V> d(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3543c != null;
        }

        @Override // k.b.f
        public final void a(c<K, V> cVar) {
            c<K, V> cVarD = null;
            if (this.f3542a == cVar && cVar == this.f3543c) {
                this.f3543c = null;
                this.f3542a = null;
            }
            c<K, V> cVar2 = this.f3542a;
            if (cVar2 == cVar) {
                this.f3542a = c(cVar2);
            }
            c<K, V> cVar3 = this.f3543c;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f3542a;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarD = d(cVar3);
                }
                this.f3543c = cVarD;
            }
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar = this.f3543c;
            c<K, V> cVar2 = this.f3542a;
            this.f3543c = (cVar == cVar2 || cVar2 == null) ? null : d(cVar);
            return cVar;
        }
    }

    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public c<K, V> a(K k5) {
        c<K, V> cVar = this.f3531a;
        while (cVar != null && !cVar.f3535a.equals(k5)) {
            cVar = cVar.f3537d;
        }
        return cVar;
    }

    public V b(K k5) {
        c<K, V> cVarA = a(k5);
        if (cVarA == null) {
            return null;
        }
        this.f3534e--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f3533d;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarA);
            }
        }
        c<K, V> cVar = cVarA.f3538e;
        c<K, V> cVar2 = cVarA.f3537d;
        if (cVar != null) {
            cVar.f3537d = cVar2;
        } else {
            this.f3531a = cVar2;
        }
        c<K, V> cVar3 = cVarA.f3537d;
        if (cVar3 != null) {
            cVar3.f3538e = cVar;
        } else {
            this.f3532c = cVar;
        }
        cVarA.f3537d = null;
        cVarA.f3538e = null;
        return cVarA.f3536c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((k.b.e) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f3534e != bVar.f3534e) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                break;
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f3531a, this.f3532c);
        this.f3533d.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
