package t2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u extends b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f4959e = new u(0, 9);
    public static final u f = new u(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f4960g = new u(1, 1);

    public u(int i5, int i6) {
        super("HTTP", i5, i6);
    }

    @Override // t2.b0
    public final b0 a(int i5, int i6) {
        if (i5 == this.f4950c && i6 == this.f4951d) {
            return this;
        }
        if (i5 == 1) {
            if (i6 == 0) {
                return f;
            }
            if (i6 == 1) {
                return f4960g;
            }
        }
        return (i5 == 0 && i6 == 9) ? f4959e : new u(i5, i6);
    }
}
