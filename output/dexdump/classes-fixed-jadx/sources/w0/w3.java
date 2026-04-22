package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class w3 extends w {
    public w3() {
        this.f5750d = new x(false);
    }

    public w3(o4 o4Var) {
        this.f5750d = new x(false, o4Var);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != w3.class) {
            return false;
        }
        return this.f5750d.equals(((w3) obj).f5750d);
    }

    @Override // w0.w
    public final int hashCode() {
        return this.f5750d.hashCode();
    }

    @Override // w0.q
    public final int k() {
        return 1;
    }

    @Override // w0.q
    public final int m() {
        return 6;
    }

    @Override // w0.w
    public final void w(z3 z3Var, boolean z5) {
        this.f5750d.V(z3Var, z5);
    }

    @Override // w0.q
    public final q i() {
        return new w3(this.f5750d.f5687a);
    }
}
