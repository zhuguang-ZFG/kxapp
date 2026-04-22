package r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4714m;

    public g(p pVar) {
        super(pVar);
        this.f4707e = pVar instanceof l ? 2 : 3;
    }

    @Override // r.f
    public final void d(int i5) {
        if (this.f4711j) {
            return;
        }
        this.f4711j = true;
        this.f4708g = i5;
        for (d dVar : this.f4712k) {
            dVar.a(dVar);
        }
    }
}
