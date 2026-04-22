package w0;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g4 extends f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5495a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5496c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5497d = -1;

    static {
        new ReentrantLock();
    }

    public final boolean equals(Object obj) {
        int i5;
        if (this == obj) {
            return true;
        }
        if (obj == null || g4.class != obj.getClass() || (i5 = this.f5495a) != ((g4) obj).f5495a) {
            return false;
        }
        if (i5 != 0) {
            return true;
        }
        throw null;
    }

    public final int hashCode() {
        int i5 = this.f5495a;
        if (i5 != 0) {
            return c.a.L(i5);
        }
        throw null;
    }

    @Override // w0.f4
    public final double a() {
        int i5 = this.f5495a;
        if (i5 == 0) {
            return 0.001d;
        }
        double dA = q4.a(i5);
        if (dA != 1.0E38d) {
            return dA;
        }
        HashMap<Integer, Integer> map = q4.f;
        int iIntValue = map.containsKey(Integer.valueOf(i5)) ? map.get(Integer.valueOf(i5)).intValue() : i5;
        if (iIntValue != i5) {
            dA = q4.a(iIntValue);
        }
        if (dA == 1.0E38d) {
            return 1.0E-10d;
        }
        return dA;
    }
}
