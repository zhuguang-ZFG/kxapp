package w0;

import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5498a = new e(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5499b = new e(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f5500c = 1.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f5501d = Double.NaN;

    public final boolean a(int i5, double d5, double d6, int i6) {
        int i7;
        if (i5 < 2 || d6 == d5) {
            return false;
        }
        int iMin = Math.min(65536, i5);
        e eVar = this.f5498a;
        eVar.r(iMin);
        eVar.s(iMin);
        int i8 = eVar.f5460c;
        if (i8 < 0 || (i7 = i8 + 0) > i8) {
            throw new IllegalArgumentException();
        }
        Arrays.fill(eVar.f5459a, 0, i7, (int) 0.0d);
        this.f5500c = d5;
        this.f5499b.s(i6);
        this.f5501d = (d6 - d5) / ((double) (iMin - 1));
        return true;
    }
}
