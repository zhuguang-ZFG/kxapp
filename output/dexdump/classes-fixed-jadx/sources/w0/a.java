package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a {
    public abstract int a(int i5, int i6);

    public abstract boolean c(a aVar, int i5);

    public abstract int d();

    public abstract void e(double d5, int i5, int i6, int i7);

    public abstract void f(int i5, a aVar, int i6, int i7, int i8, int i9);

    public abstract double g(int i5);

    public abstract void h(int i5, double d5);

    public abstract a i(int i5);

    public abstract int j();

    public abstract void k(int i5, double d5);

    public static a b(int i5, int i6) {
        int i7 = o4.f5673l[i5];
        int i8 = o4.f5672k[i5];
        int i9 = i6 * i7;
        double d5 = o4.f5670i[i5];
        if (i8 == 0) {
            return new c((float) d5, i9);
        }
        if (i8 == 1) {
            return new b(i9, d5);
        }
        if (i8 == 2) {
            return new e(i9, (int) d5);
        }
        if (i8 == 3) {
            return new f(i9, (long) d5);
        }
        if (i8 == 4) {
            return new g(i9, (byte) d5);
        }
        if (i8 == 5) {
            return new d(i9, (short) d5);
        }
        throw new r("Internal Error");
    }
}
