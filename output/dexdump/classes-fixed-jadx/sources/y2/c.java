package y2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class c extends h implements t2.k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t2.j f6118i;

    @Override // t2.k
    public final void b(t2.j jVar) {
        this.f6118i = jVar;
    }

    @Override // y2.a
    public final Object clone() {
        c cVar = (c) super.clone();
        t2.j jVar = this.f6118i;
        if (jVar != null) {
            cVar.f6118i = (t2.j) c.a.u(jVar);
        }
        return cVar;
    }

    @Override // t2.k
    public final t2.j e() {
        return this.f6118i;
    }

    @Override // t2.k
    public final boolean h() {
        t2.e eVarJ = J("Expect");
        return eVarJ != null && "100-continue".equalsIgnoreCase(eVarJ.getValue());
    }
}
