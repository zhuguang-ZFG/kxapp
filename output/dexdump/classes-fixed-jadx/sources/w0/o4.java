package w0;

import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o4 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final double[] f5670i = {0.0d, 0.0d, Double.NaN, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f5671j = {1, 1, 1, 0, 2, 1, 1, 1, 0};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f5672k = {1, 1, 1, 2, 0, 0, 0, 0, 2};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f5673l = {2, 1, 1, 1, 3, 1, 2, 3, 2};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5676c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f5678e;
    public final int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f5679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double[] f5680h;

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return this.f5677d;
    }

    public o4(int i5) {
        int[] iArr;
        this.f5675b = i5;
        this.f5674a = 0;
        int[] iArr2 = new int[9];
        this.f5678e = iArr2;
        Arrays.fill(iArr2, -1);
        int i6 = 0;
        int i7 = 1;
        while (true) {
            iArr = f5673l;
            if (i6 >= 9) {
                break;
            }
            if ((i5 & i7) != 0) {
                int[] iArr3 = this.f5678e;
                int i8 = this.f5674a;
                iArr3[i6] = i8;
                this.f5674a = i8 + 1;
                this.f5676c += iArr[i6];
            }
            i7 <<= 1;
            i6++;
        }
        this.f = new int[this.f5674a];
        for (int i9 = 0; i9 < 9; i9++) {
            int i10 = this.f5678e[i9];
            if (i10 >= 0) {
                this.f[i10] = i9;
            }
        }
        this.f5680h = new double[this.f5676c];
        int i11 = this.f5674a;
        this.f5679g = new int[i11];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = this.f[i13];
            int i15 = iArr[i14];
            double d5 = f5670i[i14];
            this.f5679g[i13] = i12;
            for (int i16 = 0; i16 < i15; i16++) {
                this.f5680h[i12] = d5;
                i12++;
            }
        }
        this.f5677d = c.a.L(this.f5675b);
    }
}
