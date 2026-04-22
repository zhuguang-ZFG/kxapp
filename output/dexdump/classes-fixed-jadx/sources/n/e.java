package n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e<E> implements Cloneable {
    public static final Object f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3900a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f3901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f3902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3903e;

    public final void b() {
        int i5 = this.f3903e;
        Object[] objArr = this.f3902d;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = null;
        }
        this.f3903e = 0;
        this.f3900a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.f3901c = (long[]) this.f3901c.clone();
            eVar.f3902d = (Object[]) this.f3902d.clone();
            return eVar;
        } catch (CloneNotSupportedException e5) {
            throw new AssertionError(e5);
        }
    }

    public final void d() {
        int i5 = this.f3903e;
        long[] jArr = this.f3901c;
        Object[] objArr = this.f3902d;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            if (obj != f) {
                if (i7 != i6) {
                    jArr[i6] = jArr[i7];
                    objArr[i6] = obj;
                    objArr[i7] = null;
                }
                i6++;
            }
        }
        this.f3900a = false;
        this.f3903e = i6;
    }

    public final Object e(long j5, Long l5) {
        Object obj;
        int iL = c.a.l(this.f3901c, this.f3903e, j5);
        return (iL < 0 || (obj = this.f3902d[iL]) == f) ? l5 : obj;
    }

    public final E g(int i5) {
        if (this.f3900a) {
            d();
        }
        return (E) this.f3902d[i5];
    }

    public final void a(long j5, Long l5) {
        int i5 = this.f3903e;
        if (i5 != 0 && j5 <= this.f3901c[i5 - 1]) {
            f(j5, l5);
            return;
        }
        if (this.f3900a && i5 >= this.f3901c.length) {
            d();
        }
        int i6 = this.f3903e;
        if (i6 >= this.f3901c.length) {
            int i7 = (i6 + 1) * 8;
            int i8 = 4;
            while (true) {
                if (i8 >= 32) {
                    break;
                }
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
                i8++;
            }
            int i10 = i7 / 8;
            long[] jArr = new long[i10];
            Object[] objArr = new Object[i10];
            long[] jArr2 = this.f3901c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f3902d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3901c = jArr;
            this.f3902d = objArr;
        }
        this.f3901c[i6] = j5;
        this.f3902d[i6] = l5;
        this.f3903e = i6 + 1;
    }

    public final void f(long j5, E e5) {
        int iL = c.a.l(this.f3901c, this.f3903e, j5);
        if (iL >= 0) {
            this.f3902d[iL] = e5;
            return;
        }
        int i5 = ~iL;
        int i6 = this.f3903e;
        if (i5 < i6) {
            Object[] objArr = this.f3902d;
            if (objArr[i5] == f) {
                this.f3901c[i5] = j5;
                objArr[i5] = e5;
                return;
            }
        }
        if (this.f3900a && i6 >= this.f3901c.length) {
            d();
            i5 = ~c.a.l(this.f3901c, this.f3903e, j5);
        }
        int i7 = this.f3903e;
        if (i7 >= this.f3901c.length) {
            int i8 = (i7 + 1) * 8;
            int i9 = 4;
            while (true) {
                if (i9 >= 32) {
                    break;
                }
                int i10 = (1 << i9) - 12;
                if (i8 <= i10) {
                    i8 = i10;
                    break;
                }
                i9++;
            }
            int i11 = i8 / 8;
            long[] jArr = new long[i11];
            Object[] objArr2 = new Object[i11];
            long[] jArr2 = this.f3901c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f3902d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3901c = jArr;
            this.f3902d = objArr2;
        }
        int i12 = this.f3903e - i5;
        if (i12 != 0) {
            long[] jArr3 = this.f3901c;
            int i13 = i5 + 1;
            System.arraycopy(jArr3, i5, jArr3, i13, i12);
            Object[] objArr4 = this.f3902d;
            System.arraycopy(objArr4, i5, objArr4, i13, this.f3903e - i5);
        }
        this.f3901c[i5] = j5;
        this.f3902d[i5] = e5;
        this.f3903e++;
    }

    public final String toString() {
        if (this.f3900a) {
            d();
        }
        int i5 = this.f3903e;
        if (i5 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i5 * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f3903e; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            if (this.f3900a) {
                d();
            }
            sb.append(this.f3901c[i6]);
            sb.append('=');
            E eG = g(i6);
            if (eG != this) {
                sb.append(eG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public e() {
        int i5;
        int i6 = 4;
        while (true) {
            i5 = 80;
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (80 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 8;
        this.f3901c = new long[i8];
        this.f3902d = new Object[i8];
    }
}
