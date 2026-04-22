package q3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j implements i3.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h3.b f4521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile i f4522b;

    public j(h3.b bVar) {
        this.f4521a = bVar;
    }

    @Override // i3.k
    public final i3.j a() {
        if (this.f4522b == null) {
            synchronized (this) {
                if (this.f4522b == null) {
                    this.f4522b = new i(new v(false, new e(4), new e(1), r.e(new u(), this.f4521a), new t(1), new d(1), new g(0), new d(0), new t(0), new e(3)), new s(false, new g(1), new e(1), r.e(new e(2), this.f4521a), new d(1), new g(0), new d(0)), new k(new i3.b[]{r.e(new e(0), this.f4521a), new e(1), new g(0), new d(0), new f(new String[]{"EEE, dd-MMM-yy HH:mm:ss z"})}));
                }
            }
        }
        return this.f4522b;
    }
}
