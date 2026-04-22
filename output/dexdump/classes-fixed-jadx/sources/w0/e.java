package w0;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends w0.a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient int[] f5459a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5460c;

    public static abstract class a {
        public abstract int a(int i5, int i6);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5461a = 1973;
    }

    public e(int i5) {
        this.f5459a = null;
        this.f5459a = new int[i5 >= 2 ? i5 : 2];
        this.f5460c = i5;
    }

    public e(int i5, int i6) {
        this.f5459a = null;
        int[] iArr = new int[i5 >= 2 ? i5 : 2];
        this.f5459a = iArr;
        this.f5460c = i5;
        Arrays.fill(iArr, 0, i5, i6);
    }

    public e(e eVar) {
        this.f5459a = null;
        this.f5459a = (int[]) eVar.f5459a.clone();
        this.f5460c = eVar.f5460c;
    }

    @Override // w0.a
    public final boolean c(w0.a aVar, int i5) {
        if (aVar == null || !(aVar instanceof e)) {
            return false;
        }
        e eVar = (e) aVar;
        int i6 = this.f5460c;
        int i7 = eVar.f5460c;
        if (i5 > i6 || (i5 > i7 && i6 != i7)) {
            return false;
        }
        if (i5 > i6) {
            i5 = i6;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            if (this.f5459a[i8] != eVar.f5459a[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.a
    public final int d() {
        return 2;
    }

    @Override // w0.a
    public final void e(double d5, int i5, int i6, int i7) {
        int[] iArr = this.f5459a;
        int i8 = i6 + i5;
        System.arraycopy(iArr, i5, iArr, i8, i7 - i5);
        Arrays.fill(this.f5459a, i5, i8, (int) d5);
    }

    @Override // w0.a
    public final void f(int i5, w0.a aVar, int i6, int i7, int i8, int i9) {
        int[] iArr = this.f5459a;
        System.arraycopy(iArr, i5, iArr, i5 + i7, i9 - i5);
        int[] iArr2 = this.f5459a;
        int[] iArr3 = ((e) aVar).f5459a;
        if (iArr2 == iArr3 && i5 < i6) {
            i6 += i7;
        }
        System.arraycopy(iArr3, i6, iArr2, i5, i7);
    }

    @Override // w0.a
    public final double g(int i5) {
        return this.f5459a[i5];
    }

    @Override // w0.a
    public final void h(int i5, double d5) {
        if (i5 <= this.f5460c) {
            int i6 = (i5 * 5) / 4;
            int[] iArr = this.f5459a;
            if (i6 < iArr.length) {
                int[] iArr2 = new int[i5];
                System.arraycopy(iArr, 0, iArr2, 0, i5);
                this.f5459a = iArr2;
            }
        } else {
            if (i5 > this.f5459a.length) {
                int[] iArr3 = new int[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
                System.arraycopy(this.f5459a, 0, iArr3, 0, this.f5460c);
                this.f5459a = iArr3;
            }
            Arrays.fill(this.f5459a, this.f5460c, i5, (int) d5);
        }
        this.f5460c = i5;
    }

    @Override // w0.a
    public final w0.a i(int i5) {
        int i6 = this.f5460c;
        if (i5 >= i6) {
            i5 = i6;
        }
        int[] iArr = new int[i5];
        System.arraycopy(this.f5459a, 0, iArr, 0, i5);
        this.f5459a = iArr;
        this.f5460c = i5;
        return this;
    }

    @Override // w0.a
    public final int j() {
        return this.f5460c;
    }

    @Override // w0.a
    public final void k(int i5, double d5) {
        this.f5459a[i5] = (int) d5;
    }

    public final void l(int i5, int i6, a aVar) {
        if (i6 - i5 < 10) {
            o(i5, i6, aVar);
        } else {
            p(i5, i6 - 1, aVar, new b());
        }
    }

    public final void m(int i5) {
        s(this.f5460c + 1);
        this.f5459a[this.f5460c - 1] = i5;
    }

    public final int n() {
        return this.f5459a[this.f5460c - 1];
    }

    public final void o(int i5, int i6, a aVar) {
        for (int i7 = i5; i7 < i6; i7++) {
            int i8 = this.f5459a[i7];
            int i9 = i7 - 1;
            while (i9 >= i5 && aVar.a(this.f5459a[i9], i8) > 0) {
                int[] iArr = this.f5459a;
                iArr[i9 + 1] = iArr[i9];
                i9--;
            }
            this.f5459a[i9 + 1] = i8;
        }
    }

    public final void q() {
        s(this.f5460c - 1);
    }

    public final void r(int i5) {
        if (i5 <= 0) {
            return;
        }
        int[] iArr = this.f5459a;
        if (iArr == null) {
            this.f5459a = new int[i5];
        } else {
            if (i5 <= iArr.length) {
                return;
            }
            int[] iArr2 = new int[i5];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f5459a = iArr2;
        }
    }

    public final void s(int i5) {
        if (i5 <= this.f5460c) {
            int i6 = (i5 * 5) / 4;
            int[] iArr = this.f5459a;
            if (i6 < iArr.length) {
                int[] iArr2 = new int[i5];
                System.arraycopy(iArr, 0, iArr2, 0, i5);
                this.f5459a = iArr2;
            }
        } else if (i5 > this.f5459a.length) {
            int[] iArr3 = new int[i5 < 64 ? Math.max(i5 * 2, 4) : (i5 * 5) / 4];
            System.arraycopy(this.f5459a, 0, iArr3, 0, this.f5460c);
            this.f5459a = iArr3;
        }
        this.f5460c = i5;
    }

    public final void t() {
        int[] iArr = this.f5459a;
        if (iArr == null || iArr.length < 0) {
            s(0);
        }
        this.f5460c = 0;
    }

    @Override // w0.a
    public final int a(int i5, int i6) {
        int i7 = this.f5460c;
        for (int i8 = 0; i8 < i7 && i8 < i6; i8++) {
            i5 = c.a.N(i5, this.f5459a[i8]);
        }
        return i5;
    }

    public final void p(int i5, int i6, a aVar, b bVar) {
        if (i5 >= i6) {
            return;
        }
        while (true) {
            int i7 = i6 - i5;
            if (i7 < 9) {
                o(i5, i6 + 1, aVar);
                return;
            }
            int i8 = ((bVar.f5461a * 1103515245) + 12345) & Integer.MAX_VALUE;
            bVar.f5461a = i8;
            int i9 = ((int) ((((long) i7) * ((long) i8)) / ((long) Integer.MAX_VALUE))) + i5;
            int[] iArr = this.f5459a;
            int i10 = iArr[i9];
            int i11 = iArr[i6];
            iArr[i6] = i10;
            iArr[i9] = i11;
            int i12 = i5;
            int i13 = i12;
            while (i12 < i6) {
                if (aVar.a(this.f5459a[i12], i10) <= 0) {
                    int[] iArr2 = this.f5459a;
                    int i14 = iArr2[i12];
                    iArr2[i12] = iArr2[i13];
                    iArr2[i13] = i14;
                    i13++;
                }
                i12++;
            }
            int[] iArr3 = this.f5459a;
            int i15 = iArr3[i6];
            iArr3[i6] = iArr3[i13];
            iArr3[i13] = i15;
            if (i13 - i5 < i6 - i13) {
                p(i5, i13 - 1, aVar, bVar);
                i5 = i13 + 1;
            } else {
                p(i13 + 1, i6, aVar, bVar);
                i6 = i13 - 1;
            }
        }
    }
}
