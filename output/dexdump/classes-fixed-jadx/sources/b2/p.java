package b2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2.q<String, m> f1915a = new d2.q<>();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof p) && ((p) obj).f1915a.equals(this.f1915a));
    }

    public final int hashCode() {
        return this.f1915a.hashCode();
    }
}
