package n;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import n.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d<E> implements Collection<E>, Set<E> {
    public static final int[] f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object[] f3891g = new Object[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Object[] f3892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f3893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Object[] f3894j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f3895k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3896a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f3897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f3899e;

    public d() {
        this(0);
    }

    public d(int i5) {
        if (i5 == 0) {
            this.f3896a = f;
            this.f3897c = f3891g;
        } else {
            a(i5);
        }
        this.f3898d = 0;
    }

    public static void b(int[] iArr, Object[] objArr, int i5) {
        if (iArr.length == 8) {
            synchronized (d.class) {
                if (f3895k < 10) {
                    objArr[0] = f3894j;
                    objArr[1] = iArr;
                    for (int i6 = i5 - 1; i6 >= 2; i6--) {
                        objArr[i6] = null;
                    }
                    f3894j = objArr;
                    f3895k++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (d.class) {
                if (f3893i < 10) {
                    objArr[0] = f3892h;
                    objArr[1] = iArr;
                    for (int i7 = i5 - 1; i7 >= 2; i7--) {
                        objArr[i7] = null;
                    }
                    f3892h = objArr;
                    f3893i++;
                }
            }
        }
    }

    public final void a(int i5) {
        if (i5 == 8) {
            synchronized (d.class) {
                Object[] objArr = f3894j;
                if (objArr != null) {
                    this.f3897c = objArr;
                    f3894j = (Object[]) objArr[0];
                    this.f3896a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3895k--;
                    return;
                }
            }
        } else if (i5 == 4) {
            synchronized (d.class) {
                Object[] objArr2 = f3892h;
                if (objArr2 != null) {
                    this.f3897c = objArr2;
                    f3892h = (Object[]) objArr2[0];
                    this.f3896a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3893i--;
                    return;
                }
            }
        }
        this.f3896a = new int[i5];
        this.f3897c = new Object[i5];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E e5) {
        int i5;
        int iC;
        if (e5 == null) {
            iC = d();
            i5 = 0;
        } else {
            int iHashCode = e5.hashCode();
            i5 = iHashCode;
            iC = c(iHashCode, e5);
        }
        if (iC >= 0) {
            return false;
        }
        int i6 = ~iC;
        int i7 = this.f3898d;
        int[] iArr = this.f3896a;
        if (i7 >= iArr.length) {
            int i8 = 8;
            if (i7 >= 8) {
                i8 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i8 = 4;
            }
            Object[] objArr = this.f3897c;
            a(i8);
            int[] iArr2 = this.f3896a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f3897c, 0, objArr.length);
            }
            b(iArr, objArr, this.f3898d);
        }
        int i9 = this.f3898d;
        if (i6 < i9) {
            int[] iArr3 = this.f3896a;
            int i10 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i10, i9 - i6);
            Object[] objArr2 = this.f3897c;
            System.arraycopy(objArr2, i6, objArr2, i10, this.f3898d - i6);
        }
        this.f3896a[i6] = i5;
        this.f3897c[i6] = e5;
        this.f3898d++;
        return true;
    }

    public final int c(int i5, Object obj) {
        int i6 = this.f3898d;
        if (i6 == 0) {
            return -1;
        }
        int iK = c.a.k(i6, i5, this.f3896a);
        if (iK < 0 || obj.equals(this.f3897c[iK])) {
            return iK;
        }
        int i7 = iK + 1;
        while (i7 < i6 && this.f3896a[i7] == i5) {
            if (obj.equals(this.f3897c[i7])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iK - 1; i8 >= 0 && this.f3896a[i8] == i5; i8--) {
            if (obj.equals(this.f3897c[i8])) {
                return i8;
            }
        }
        return ~i7;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i5 = this.f3898d;
        if (i5 != 0) {
            b(this.f3896a, this.f3897c, i5);
            this.f3896a = f;
            this.f3897c = f3891g;
            this.f3898d = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d() {
        int i5 = this.f3898d;
        if (i5 == 0) {
            return -1;
        }
        int iK = c.a.k(i5, 0, this.f3896a);
        if (iK < 0 || this.f3897c[iK] == null) {
            return iK;
        }
        int i6 = iK + 1;
        while (i6 < i5 && this.f3896a[i6] == 0) {
            if (this.f3897c[i6] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = iK - 1; i7 >= 0 && this.f3896a[i7] == 0; i7--) {
            if (this.f3897c[i7] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final void e(int i5) {
        Object[] objArr = this.f3897c;
        Object obj = objArr[i5];
        int i6 = this.f3898d;
        if (i6 <= 1) {
            b(this.f3896a, objArr, i6);
            this.f3896a = f;
            this.f3897c = f3891g;
            this.f3898d = 0;
            return;
        }
        int[] iArr = this.f3896a;
        if (iArr.length <= 8 || i6 >= iArr.length / 3) {
            int i7 = i6 - 1;
            this.f3898d = i7;
            if (i5 < i7) {
                int i8 = i5 + 1;
                System.arraycopy(iArr, i8, iArr, i5, i7 - i5);
                Object[] objArr2 = this.f3897c;
                System.arraycopy(objArr2, i8, objArr2, i5, this.f3898d - i5);
            }
            this.f3897c[this.f3898d] = null;
            return;
        }
        a(i6 > 8 ? i6 + (i6 >> 1) : 8);
        this.f3898d--;
        if (i5 > 0) {
            System.arraycopy(iArr, 0, this.f3896a, 0, i5);
            System.arraycopy(objArr, 0, this.f3897c, 0, i5);
        }
        int i9 = this.f3898d;
        if (i5 < i9) {
            int i10 = i5 + 1;
            System.arraycopy(iArr, i10, this.f3896a, i5, i9 - i5);
            System.arraycopy(objArr, i10, this.f3897c, i5, this.f3898d - i5);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f3898d != set.size()) {
                return false;
            }
            for (int i5 = 0; i5 < this.f3898d; i5++) {
                try {
                    if (!set.contains(this.f3897c[i5])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f3896a;
        int i5 = this.f3898d;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += iArr[i7];
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d() : c(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f3898d <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> collection) {
        boolean z5 = false;
        for (int i5 = this.f3898d - 1; i5 >= 0; i5--) {
            if (!collection.contains(this.f3897c[i5])) {
                e(i5);
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f3898d;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i5 = this.f3898d;
        Object[] objArr = new Object[i5];
        System.arraycopy(this.f3897c, 0, objArr, 0, i5);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f3898d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f3898d));
        }
        System.arraycopy(this.f3897c, 0, tArr, 0, this.f3898d);
        int length = tArr.length;
        int i5 = this.f3898d;
        if (length > i5) {
            tArr[i5] = null;
        }
        return tArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f3898d;
        int[] iArr = this.f3896a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f3897c;
            a(size);
            int i5 = this.f3898d;
            if (i5 > 0) {
                System.arraycopy(iArr, 0, this.f3896a, 0, i5);
                System.arraycopy(objArr, 0, this.f3897c, 0, this.f3898d);
            }
            b(iArr, objArr, this.f3898d);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        if (this.f3899e == null) {
            this.f3899e = new c(this);
        }
        c cVar = this.f3899e;
        if (cVar.f3910b == null) {
            cVar.f3910b = new g.c();
        }
        return (Iterator<E>) cVar.f3910b.iterator();
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3898d * 14);
        sb.append('{');
        for (int i5 = 0; i5 < this.f3898d; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object obj = this.f3897c[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
