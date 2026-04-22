package p;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4212a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4216e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4219i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4213b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4214c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4215d = 0;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f4217g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f4218h = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b[] f4220j = new b[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4221k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4222l = 0;

    public g(int i5) {
        this.f4219i = i5;
    }

    public final void a(b bVar) {
        int i5 = 0;
        while (true) {
            int i6 = this.f4221k;
            if (i5 >= i6) {
                b[] bVarArr = this.f4220j;
                if (i6 >= bVarArr.length) {
                    this.f4220j = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f4220j;
                int i7 = this.f4221k;
                bVarArr2[i7] = bVar;
                this.f4221k = i7 + 1;
                return;
            }
            if (this.f4220j[i5] == bVar) {
                return;
            } else {
                i5++;
            }
        }
    }

    public final void b(b bVar) {
        int i5 = this.f4221k;
        int i6 = 0;
        while (i6 < i5) {
            if (this.f4220j[i6] == bVar) {
                while (i6 < i5 - 1) {
                    b[] bVarArr = this.f4220j;
                    int i7 = i6 + 1;
                    bVarArr[i6] = bVarArr[i7];
                    i6 = i7;
                }
                this.f4221k--;
                return;
            }
            i6++;
        }
    }

    public final void c() {
        this.f4219i = 5;
        this.f4215d = 0;
        this.f4213b = -1;
        this.f4214c = -1;
        this.f4216e = 0.0f;
        this.f = false;
        int i5 = this.f4221k;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f4220j[i6] = null;
        }
        this.f4221k = 0;
        this.f4222l = 0;
        this.f4212a = false;
        Arrays.fill(this.f4218h, 0.0f);
    }

    public final void d(c cVar, float f) {
        this.f4216e = f;
        this.f = true;
        int i5 = this.f4221k;
        this.f4214c = -1;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f4220j[i6].h(cVar, this, false);
        }
        this.f4221k = 0;
    }

    public final void e(c cVar, b bVar) {
        int i5 = this.f4221k;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f4220j[i6].i(cVar, bVar, false);
        }
        this.f4221k = 0;
    }

    public final String toString() {
        return GcodePreprocessorUtils.EMPTY + this.f4213b;
    }
}
