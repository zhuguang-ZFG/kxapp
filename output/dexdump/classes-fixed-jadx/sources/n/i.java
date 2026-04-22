package n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f3929e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3930a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f3931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3932d;

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f3930a = (int[]) this.f3930a.clone();
            iVar.f3931c = (Object[]) this.f3931c.clone();
            return iVar;
        } catch (CloneNotSupportedException e5) {
            throw new AssertionError(e5);
        }
    }

    public final Object c(int i5, Integer num) {
        Object obj;
        int iK = c.a.k(this.f3932d, i5, this.f3930a);
        return (iK < 0 || (obj = this.f3931c[iK]) == f3929e) ? num : obj;
    }

    public final void a(int i5, E e5) {
        int i6 = this.f3932d;
        if (i6 != 0 && i5 <= this.f3930a[i6 - 1]) {
            d(i5, e5);
            return;
        }
        if (i6 >= this.f3930a.length) {
            int i7 = (i6 + 1) * 4;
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
            int i10 = i7 / 4;
            int[] iArr = new int[i10];
            Object[] objArr = new Object[i10];
            int[] iArr2 = this.f3930a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f3931c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3930a = iArr;
            this.f3931c = objArr;
        }
        this.f3930a[i6] = i5;
        this.f3931c[i6] = e5;
        this.f3932d = i6 + 1;
    }

    public final void d(int i5, E e5) {
        int iK = c.a.k(this.f3932d, i5, this.f3930a);
        if (iK >= 0) {
            this.f3931c[iK] = e5;
            return;
        }
        int i6 = ~iK;
        int i7 = this.f3932d;
        if (i6 < i7) {
            Object[] objArr = this.f3931c;
            if (objArr[i6] == f3929e) {
                this.f3930a[i6] = i5;
                objArr[i6] = e5;
                return;
            }
        }
        if (i7 >= this.f3930a.length) {
            int i8 = (i7 + 1) * 4;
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
            int i11 = i8 / 4;
            int[] iArr = new int[i11];
            Object[] objArr2 = new Object[i11];
            int[] iArr2 = this.f3930a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f3931c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3930a = iArr;
            this.f3931c = objArr2;
        }
        int i12 = this.f3932d - i6;
        if (i12 != 0) {
            int[] iArr3 = this.f3930a;
            int i13 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i13, i12);
            Object[] objArr4 = this.f3931c;
            System.arraycopy(objArr4, i6, objArr4, i13, this.f3932d - i6);
        }
        this.f3930a[i6] = i5;
        this.f3931c[i6] = e5;
        this.f3932d++;
    }

    public final String toString() {
        int i5 = this.f3932d;
        if (i5 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i5 * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f3932d; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(this.f3930a[i6]);
            sb.append('=');
            Object obj = this.f3931c[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public i() {
        int i5;
        int i6 = 4;
        while (true) {
            i5 = 40;
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (40 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 4;
        this.f3930a = new int[i8];
        this.f3931c = new Object[i8];
    }
}
