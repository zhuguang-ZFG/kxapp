package o2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f4101a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final float[] f4102a = new float[16384];

        static {
            for (int i5 = 0; i5 < 16384; i5++) {
                f4102a[i5] = (float) Math.sin(((i5 + 0.5f) / 16384.0f) * 6.2831855f);
            }
            for (int i6 = 0; i6 < 360; i6 += 90) {
                f4102a[((int) (45.511112f * i6)) & 16383] = (float) Math.sin(r2 * 0.017453292f);
            }
        }
    }

    static {
        Math.sqrt(16384.0d);
        f4101a = new h();
    }

    public static float a(float f) {
        return a.f4102a[((int) ((f + 90.0f) * 45.511112f)) & 16383];
    }

    public static float b(float f, float f5) {
        return androidx.activity.b.g(f5, f, f4101a.nextFloat(), f);
    }
}
