package r2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a<T> implements Iterable<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4738c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0065a f4740e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4739d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f4737a = (T[]) new Object[16];

    /* JADX INFO: renamed from: r2.a$a, reason: collision with other inner class name */
    public static class C0065a<T> implements Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T> f4741a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f4742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f4743d;

        public C0065a(a<T> aVar) {
            this.f4741a = aVar;
        }

        @Override // java.lang.Iterable
        public final Iterator<T> iterator() {
            if (this.f4742c == null) {
                a<T> aVar = this.f4741a;
                this.f4742c = new b(aVar, true);
                this.f4743d = new b(aVar, true);
            }
            b bVar = this.f4742c;
            if (!bVar.f4747e) {
                bVar.f4746d = 0;
                bVar.f4747e = true;
                this.f4743d.f4747e = false;
                return bVar;
            }
            b bVar2 = this.f4743d;
            bVar2.f4746d = 0;
            bVar2.f4747e = true;
            bVar.f4747e = false;
            return bVar2;
        }
    }

    public static class b<T> implements Iterator<T>, Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T> f4744a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4747e = true;

        public b(a<T> aVar, boolean z5) {
            this.f4744a = aVar;
            this.f4745c = z5;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f4747e) {
                return this.f4746d < this.f4744a.f4738c;
            }
            throw new RuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public final Iterator<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public final T next() {
            int i5 = this.f4746d;
            a<T> aVar = this.f4744a;
            if (i5 >= aVar.f4738c) {
                throw new NoSuchElementException(String.valueOf(this.f4746d));
            }
            if (!this.f4747e) {
                throw new RuntimeException("#iterator() cannot be used nested.");
            }
            T[] tArr = aVar.f4737a;
            this.f4746d = i5 + 1;
            return tArr[i5];
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f4745c) {
                throw new RuntimeException("Remove not allowed.");
            }
            int i5 = this.f4746d - 1;
            this.f4746d = i5;
            a<T> aVar = this.f4744a;
            int i6 = aVar.f4738c;
            if (i5 >= i6) {
                throw new IndexOutOfBoundsException("index can't be >= size: " + i5 + " >= " + aVar.f4738c);
            }
            T[] tArr = aVar.f4737a;
            T t = tArr[i5];
            int i7 = i6 - 1;
            aVar.f4738c = i7;
            if (aVar.f4739d) {
                System.arraycopy(tArr, i5 + 1, tArr, i5, i7 - i5);
            } else {
                tArr[i5] = tArr[i7];
            }
            tArr[aVar.f4738c] = null;
        }
    }

    public final boolean equals(Object obj) {
        int i5;
        if (obj == this) {
            return true;
        }
        if (!this.f4739d || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!aVar.f4739d || (i5 = this.f4738c) != aVar.f4738c) {
            return false;
        }
        T[] tArr = this.f4737a;
        T[] tArr2 = aVar.f4737a;
        for (int i6 = 0; i6 < i5; i6++) {
            T t = tArr[i6];
            T t5 = tArr2[i6];
            if (t == null) {
                if (t5 != null) {
                    return false;
                }
            } else {
                if (!t.equals(t5)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final T get(int i5) {
        if (i5 < this.f4738c) {
            return this.f4737a[i5];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i5 + " >= " + this.f4738c);
    }

    public final int hashCode() {
        if (!this.f4739d) {
            return super.hashCode();
        }
        T[] tArr = this.f4737a;
        int i5 = this.f4738c;
        int iHashCode = 1;
        for (int i6 = 0; i6 < i5; i6++) {
            iHashCode *= 31;
            T t = tArr[i6];
            if (t != null) {
                iHashCode = t.hashCode() + iHashCode;
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        if (this.f4740e == null) {
            this.f4740e = new C0065a(this);
        }
        return this.f4740e.iterator();
    }

    public final String toString() {
        if (this.f4738c == 0) {
            return "[]";
        }
        T[] tArr = this.f4737a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append(tArr[0]);
        for (int i5 = 1; i5 < this.f4738c; i5++) {
            sb.append(", ");
            sb.append(tArr[i5]);
        }
        sb.append(']');
        return sb.toString();
    }
}
