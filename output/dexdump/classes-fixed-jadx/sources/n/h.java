package n;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class h<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Object[] f3923e;
    public static int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object[] f3924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f3925h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3926a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f3927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3928d;

    public h() {
        this.f3926a = c.a.G;
        this.f3927c = c.a.H;
        this.f3928d = 0;
    }

    public h(int i5) {
        if (i5 == 0) {
            this.f3926a = c.a.G;
            this.f3927c = c.a.H;
        } else {
            a(i5);
        }
        this.f3928d = 0;
    }

    private void a(int i5) {
        if (i5 == 8) {
            synchronized (h.class) {
                Object[] objArr = f3924g;
                if (objArr != null) {
                    this.f3927c = objArr;
                    f3924g = (Object[]) objArr[0];
                    this.f3926a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3925h--;
                    return;
                }
            }
        } else if (i5 == 4) {
            synchronized (h.class) {
                Object[] objArr2 = f3923e;
                if (objArr2 != null) {
                    this.f3927c = objArr2;
                    f3923e = (Object[]) objArr2[0];
                    this.f3926a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f--;
                    return;
                }
            }
        }
        this.f3926a = new int[i5];
        this.f3927c = new Object[i5 << 1];
    }

    public static void c(int[] iArr, Object[] objArr, int i5) {
        if (iArr.length == 8) {
            synchronized (h.class) {
                if (f3925h < 10) {
                    objArr[0] = f3924g;
                    objArr[1] = iArr;
                    for (int i6 = (i5 << 1) - 1; i6 >= 2; i6--) {
                        objArr[i6] = null;
                    }
                    f3924g = objArr;
                    f3925h++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (h.class) {
                if (f < 10) {
                    objArr[0] = f3923e;
                    objArr[1] = iArr;
                    for (int i7 = (i5 << 1) - 1; i7 >= 2; i7--) {
                        objArr[i7] = null;
                    }
                    f3923e = objArr;
                    f++;
                }
            }
        }
    }

    public final void b(int i5) {
        int i6 = this.f3928d;
        int[] iArr = this.f3926a;
        if (iArr.length < i5) {
            Object[] objArr = this.f3927c;
            a(i5);
            if (this.f3928d > 0) {
                System.arraycopy(iArr, 0, this.f3926a, 0, i6);
                System.arraycopy(objArr, 0, this.f3927c, 0, i6 << 1);
            }
            c(iArr, objArr, i6);
        }
        if (this.f3928d != i6) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        int i5 = this.f3928d;
        if (i5 > 0) {
            int[] iArr = this.f3926a;
            Object[] objArr = this.f3927c;
            this.f3926a = c.a.G;
            this.f3927c = c.a.H;
            this.f3928d = 0;
            c(iArr, objArr, i5);
        }
        if (this.f3928d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f3928d != hVar.f3928d) {
                return false;
            }
            for (int i5 = 0; i5 < this.f3928d; i5++) {
                try {
                    K kH = h(i5);
                    V vJ = j(i5);
                    Object orDefault = hVar.getOrDefault(kH, null);
                    if (vJ == null) {
                        if (orDefault != null || !hVar.containsKey(kH)) {
                            return false;
                        }
                    } else if (!vJ.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f3928d != map.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f3928d; i6++) {
                try {
                    K kH2 = h(i6);
                    V vJ2 = j(i6);
                    Object obj2 = map.get(kH2);
                    if (vJ2 == null) {
                        if (obj2 != null || !map.containsKey(kH2)) {
                            return false;
                        }
                    } else if (!vJ2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    final int g(Object obj) {
        int i5 = this.f3928d * 2;
        Object[] objArr = this.f3927c;
        if (obj == null) {
            for (int i6 = 1; i6 < i5; i6 += 2) {
                if (objArr[i6] == null) {
                    return i6 >> 1;
                }
            }
            return -1;
        }
        for (int i7 = 1; i7 < i5; i7 += 2) {
            if (obj.equals(objArr[i7])) {
                return i7 >> 1;
            }
        }
        return -1;
    }

    public final V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final V getOrDefault(Object obj, V v5) {
        int iE = e(obj);
        return iE >= 0 ? (V) this.f3927c[(iE << 1) + 1] : v5;
    }

    public final K h(int i5) {
        return (K) this.f3927c[i5 << 1];
    }

    public final int hashCode() {
        int[] iArr = this.f3926a;
        Object[] objArr = this.f3927c;
        int i5 = this.f3928d;
        int i6 = 1;
        int i7 = 0;
        int iHashCode = 0;
        while (i7 < i5) {
            Object obj = objArr[i6];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i7];
            i7++;
            i6 += 2;
        }
        return iHashCode;
    }

    public final V i(int i5) {
        Object[] objArr = this.f3927c;
        int i6 = i5 << 1;
        V v5 = (V) objArr[i6 + 1];
        int i7 = this.f3928d;
        int i8 = 0;
        if (i7 <= 1) {
            c(this.f3926a, objArr, i7);
            this.f3926a = c.a.G;
            this.f3927c = c.a.H;
        } else {
            int i9 = i7 - 1;
            int[] iArr = this.f3926a;
            if (iArr.length <= 8 || i7 >= iArr.length / 3) {
                if (i5 < i9) {
                    int i10 = i5 + 1;
                    int i11 = i9 - i5;
                    System.arraycopy(iArr, i10, iArr, i5, i11);
                    Object[] objArr2 = this.f3927c;
                    System.arraycopy(objArr2, i10 << 1, objArr2, i6, i11 << 1);
                }
                Object[] objArr3 = this.f3927c;
                int i12 = i9 << 1;
                objArr3[i12] = null;
                objArr3[i12 + 1] = null;
            } else {
                a(i7 > 8 ? i7 + (i7 >> 1) : 8);
                if (i7 != this.f3928d) {
                    throw new ConcurrentModificationException();
                }
                if (i5 > 0) {
                    System.arraycopy(iArr, 0, this.f3926a, 0, i5);
                    System.arraycopy(objArr, 0, this.f3927c, 0, i6);
                }
                if (i5 < i9) {
                    int i13 = i5 + 1;
                    int i14 = i9 - i5;
                    System.arraycopy(iArr, i13, this.f3926a, i5, i14);
                    System.arraycopy(objArr, i13 << 1, this.f3927c, i6, i14 << 1);
                }
            }
            i8 = i9;
        }
        if (i7 != this.f3928d) {
            throw new ConcurrentModificationException();
        }
        this.f3928d = i8;
        return v5;
    }

    public final boolean isEmpty() {
        return this.f3928d <= 0;
    }

    public final V j(int i5) {
        return (V) this.f3927c[(i5 << 1) + 1];
    }

    public final V put(K k5, V v5) {
        int i5;
        int iD;
        int i6 = this.f3928d;
        if (k5 == null) {
            iD = f();
            i5 = 0;
        } else {
            int iHashCode = k5.hashCode();
            i5 = iHashCode;
            iD = d(iHashCode, k5);
        }
        if (iD >= 0) {
            int i7 = (iD << 1) + 1;
            Object[] objArr = this.f3927c;
            V v6 = (V) objArr[i7];
            objArr[i7] = v5;
            return v6;
        }
        int i8 = ~iD;
        int[] iArr = this.f3926a;
        if (i6 >= iArr.length) {
            int i9 = 8;
            if (i6 >= 8) {
                i9 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i9 = 4;
            }
            Object[] objArr2 = this.f3927c;
            a(i9);
            if (i6 != this.f3928d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f3926a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f3927c, 0, objArr2.length);
            }
            c(iArr, objArr2, i6);
        }
        if (i8 < i6) {
            int[] iArr3 = this.f3926a;
            int i10 = i8 + 1;
            System.arraycopy(iArr3, i8, iArr3, i10, i6 - i8);
            Object[] objArr3 = this.f3927c;
            System.arraycopy(objArr3, i8 << 1, objArr3, i10 << 1, (this.f3928d - i8) << 1);
        }
        int i11 = this.f3928d;
        if (i6 == i11) {
            int[] iArr4 = this.f3926a;
            if (i8 < iArr4.length) {
                iArr4[i8] = i5;
                Object[] objArr4 = this.f3927c;
                int i12 = i8 << 1;
                objArr4[i12] = k5;
                objArr4[i12 + 1] = v5;
                this.f3928d = i11 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final V putIfAbsent(K k5, V v5) {
        V orDefault = getOrDefault(k5, null);
        return orDefault == null ? put(k5, v5) : orDefault;
    }

    public final V remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE);
        }
        return null;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        V vJ = j(iE);
        if (obj2 != vJ && (obj2 == null || !obj2.equals(vJ))) {
            return false;
        }
        i(iE);
        return true;
    }

    public final V replace(K k5, V v5) {
        int iE = e(k5);
        if (iE < 0) {
            return null;
        }
        int i5 = (iE << 1) + 1;
        Object[] objArr = this.f3927c;
        V v6 = (V) objArr[i5];
        objArr[i5] = v5;
        return v6;
    }

    public final int size() {
        return this.f3928d;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3928d * 28);
        sb.append('{');
        for (int i5 = 0; i5 < this.f3928d; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            K kH = h(i5);
            if (kH != this) {
                sb.append(kH);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vJ = j(i5);
            if (vJ != this) {
                sb.append(vJ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final int d(int i5, Object obj) {
        int i6 = this.f3928d;
        if (i6 == 0) {
            return -1;
        }
        try {
            int iK = c.a.k(i6, i5, this.f3926a);
            if (iK < 0 || obj.equals(this.f3927c[iK << 1])) {
                return iK;
            }
            int i7 = iK + 1;
            while (i7 < i6 && this.f3926a[i7] == i5) {
                if (obj.equals(this.f3927c[i7 << 1])) {
                    return i7;
                }
                i7++;
            }
            for (int i8 = iK - 1; i8 >= 0 && this.f3926a[i8] == i5; i8--) {
                if (obj.equals(this.f3927c[i8 << 1])) {
                    return i8;
                }
            }
            return ~i7;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int f() {
        int i5 = this.f3928d;
        if (i5 == 0) {
            return -1;
        }
        try {
            int iK = c.a.k(i5, 0, this.f3926a);
            if (iK < 0 || this.f3927c[iK << 1] == null) {
                return iK;
            }
            int i6 = iK + 1;
            while (i6 < i5 && this.f3926a[i6] == 0) {
                if (this.f3927c[i6 << 1] == null) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = iK - 1; i7 >= 0 && this.f3926a[i7] == 0; i7--) {
                if (this.f3927c[i7 << 1] == null) {
                    return i7;
                }
            }
            return ~i6;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean replace(K k5, V v5, V v6) {
        int iE = e(k5);
        if (iE < 0) {
            return false;
        }
        V vJ = j(iE);
        if (vJ != v5 && (v5 == null || !v5.equals(vJ))) {
            return false;
        }
        int i5 = (iE << 1) + 1;
        Object[] objArr = this.f3927c;
        Object obj = objArr[i5];
        objArr[i5] = v6;
        return true;
    }
}
