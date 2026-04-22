package q3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y implements i3.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h3.b f4545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile w f4546c;

    public y(int i5, h3.b bVar) {
        this.f4544a = i5 == 0 ? 2 : i5;
        this.f4545b = bVar;
    }

    @Override // i3.k
    public final i3.j a() {
        if (this.f4546c == null) {
            synchronized (this) {
                try {
                    if (this.f4546c == null) {
                        int iD = p.f.d(this.f4544a);
                        this.f4546c = iD != 0 ? iD != 2 ? new z(new e(1), r.e(new e(0), this.f4545b), new n(), new g(0), new m()) : new z(new x(), r.e(new e(0), this.f4545b), new d(1), new g(0), new f(a0.f4502g)) : new a0(new e(1), r.e(new e(0), this.f4545b), new d(1), new g(0), new f(a0.f4502g));
                    }
                } finally {
                }
            }
        }
        return this.f4546c;
    }
}
