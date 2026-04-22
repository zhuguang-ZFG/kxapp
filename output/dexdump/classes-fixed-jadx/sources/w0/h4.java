package w0;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h4 implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f5502k = {16, 32, 64, 128, 256, 512, 1024, 2048, 4096, OSSConstants.DEFAULT_BUFFER_SIZE, 16384};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[][] f5503a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5504c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5505d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5506e = 0;
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5507g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5510j;

    public h4(int i5) {
        this.f5508h = i5;
        this.f5509i = i5;
        this.f5510j = 16384 / i5;
    }

    public final void a(boolean z5) {
        this.f5504c = -1;
        this.f5505d = 0;
        this.f5506e = 0;
        if (z5) {
            this.f5503a = null;
            this.f = 0;
        }
    }

    public final void b(int i5) {
        int i6 = i5 >> 14;
        int i7 = this.f5510j * i6;
        int i8 = this.f5509i;
        int i9 = i5 & 16383;
        int i10 = (i7 * i8) + i9;
        int i11 = this.f5505d;
        if (i10 < i8 * i11) {
            this.f5503a[i6][i9] = this.f5504c;
            this.f5504c = i5;
        } else {
            this.f5505d = i11 - 1;
        }
        this.f5506e--;
    }

    public final int c(int i5) {
        return ((i5 & 16383) / this.f5509i) + ((i5 >> 14) * this.f5510j);
    }

    public final int d(int i5, int i6) {
        return this.f5503a[i5 >> 14][(i5 & 16383) + i6];
    }

    public final int f() {
        int i5 = this.f5504c;
        if (i5 == -1) {
            int i6 = this.f5505d;
            int i7 = this.f;
            if (i6 == i7) {
                long j5 = i7 != 0 ? ((((long) i7) + 1) * 3) / 2 : 1L;
                if (j5 > 2147483647L) {
                    j5 = 2147483647L;
                }
                if (j5 == i7) {
                    throw new IndexOutOfBoundsException();
                }
                e(j5);
            }
            int i8 = this.f5505d;
            int i9 = this.f5510j;
            int i10 = ((i8 % i9) * this.f5509i) + ((i8 / i9) << 14);
            this.f5505d = i8 + 1;
            i5 = i10;
        } else {
            this.f5504c = this.f5503a[i5 >> 14][i5 & 16383];
        }
        this.f5506e++;
        int[] iArr = this.f5503a[i5 >> 14];
        int i11 = i5 & 16383;
        for (int i12 = 0; i12 < this.f5508h; i12++) {
            iArr[i11 + i12] = -1;
        }
        return i5;
    }

    public final void g(int i5) {
        if (i5 > this.f) {
            e(i5);
        }
    }

    public final void h(int i5, int i6, int i7) {
        this.f5503a[i5 >> 14][(i5 & 16383) + i6] = i7;
    }

    public final void i(int i5, int i6, int i7) {
        int[][] iArr = this.f5503a;
        int[] iArr2 = iArr[i5 >> 14];
        int[] iArr3 = iArr[i6 >> 14];
        int i8 = (i5 & 16383) + i7;
        int i9 = (i6 & 16383) + i7;
        int i10 = iArr2[i8];
        iArr2[i8] = iArr3[i9];
        iArr3[i9] = i10;
    }

    public final void e(long j5) {
        int i5;
        if (this.f5503a == null) {
            this.f5507g = 0;
            this.f5503a = new int[8][];
        }
        int i6 = this.f5510j;
        long j6 = ((((long) i6) + j5) - 1) / ((long) i6);
        if (j6 > 2147483647L) {
            throw new IndexOutOfBoundsException();
        }
        int i7 = (int) j6;
        if (this.f5503a.length < i7) {
            int[][] iArr = new int[i7][];
            int i8 = 0;
            while (true) {
                int[][] iArr2 = this.f5503a;
                if (i8 >= iArr2.length) {
                    break;
                }
                iArr[i8] = iArr2[i8];
                i8++;
            }
            this.f5503a = iArr;
        }
        if (j6 == 1) {
            int i9 = (int) j5;
            int i10 = this.f5509i;
            int i11 = i9 * i10;
            int i12 = 0;
            while (true) {
                i5 = f5502k[i12];
                if (i11 <= i5) {
                    break;
                } else {
                    i12++;
                }
            }
            int[] iArr3 = new int[i5];
            int i13 = this.f5507g;
            if (i13 == 1) {
                int[] iArr4 = this.f5503a[0];
                System.arraycopy(iArr4, 0, iArr3, 0, iArr4.length);
                this.f5503a[0] = iArr3;
            } else {
                this.f5503a[i13] = iArr3;
                this.f5507g = i13 + 1;
            }
            this.f = i5 / i10;
            return;
        }
        if (((long) i6) * j6 > 2147483647L) {
            throw new IndexOutOfBoundsException();
        }
        if (this.f5507g == 1) {
            int[] iArr5 = this.f5503a[0];
            if (iArr5.length < 16384) {
                int[] iArr6 = new int[16384];
                System.arraycopy(iArr5, 0, iArr6, 0, iArr5.length);
                this.f5503a[0] = iArr6;
                this.f = i6;
            }
        }
        while (true) {
            int i14 = this.f5507g;
            if (i14 >= j6) {
                return;
            }
            int[][] iArr7 = this.f5503a;
            this.f5507g = i14 + 1;
            iArr7[i14] = new int[16384];
            this.f += i6;
        }
    }
}
