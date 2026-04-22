package q3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q implements i3.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile k f4534a;

    @Override // i3.k
    public final i3.j a() {
        if (this.f4534a == null) {
            synchronized (this) {
                if (this.f4534a == null) {
                    this.f4534a = new k((String[]) null);
                }
            }
        }
        return this.f4534a;
    }
}
