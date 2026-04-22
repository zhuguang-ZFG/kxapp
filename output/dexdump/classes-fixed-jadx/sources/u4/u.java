package u4;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static t f5174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f5175b;

    public static void a(t tVar) {
        if (tVar.f != null || tVar.f5173g != null) {
            throw new IllegalArgumentException();
        }
        if (tVar.f5171d) {
            return;
        }
        synchronized (u.class) {
            long j5 = f5175b + 8192;
            if (j5 > 65536) {
                return;
            }
            f5175b = j5;
            tVar.f = f5174a;
            tVar.f5170c = 0;
            tVar.f5169b = 0;
            f5174a = tVar;
        }
    }

    public static t b() {
        synchronized (u.class) {
            t tVar = f5174a;
            if (tVar == null) {
                return new t();
            }
            f5174a = tVar.f;
            tVar.f = null;
            f5175b -= 8192;
            return tVar;
        }
    }
}
