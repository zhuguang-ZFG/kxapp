package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v3 extends w {
    public v3() {
        this.f5750d = new x(true);
    }

    public v3(o4 o4Var) {
        this.f5750d = new x(true, o4Var);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != v3.class) {
            return false;
        }
        return this.f5750d.equals(((v3) obj).f5750d);
    }

    @Override // w0.w
    public final int hashCode() {
        return this.f5750d.hashCode();
    }

    @Override // w0.q
    public final int k() {
        return 2;
    }

    @Override // w0.q
    public final int m() {
        return 7;
    }

    @Override // w0.q
    public final q i() {
        return new v3(this.f5750d.f5687a);
    }
}
