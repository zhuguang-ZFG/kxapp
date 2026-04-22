package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class z extends b0 {
    public z() {
        this.f5687a = c.a.F();
        this.f = 0;
    }

    public z(o4 o4Var) {
        if (o4Var == null) {
            throw new IllegalArgumentException();
        }
        this.f5687a = o4Var;
        this.f = 0;
    }

    @Override // w0.b0
    public final void D() {
    }

    @Override // w0.q
    public final Object b() {
        return this;
    }

    @Override // w0.b0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // w0.q
    public final q i() {
        return new y(this.f5687a);
    }

    @Override // w0.q
    public final int k() {
        return 0;
    }

    @Override // w0.q
    public final int m() {
        return 5;
    }

    @Override // w0.q
    public final void t() {
        this.f = 0;
        this.f5408g = -1;
        this.f5406d = null;
        K(16777215);
    }

    @Override // w0.b0
    public final void v(b0 b0Var) {
    }

    @Override // w0.b0
    public final void x() {
    }

    @Override // w0.q
    public final void e(m4 m4Var) {
        if (J()) {
            return;
        }
        C();
        b bVar = (b) this.f5406d[0];
        s3 s3Var = new s3();
        for (int i5 = 0; i5 < this.f; i5++) {
            int i6 = i5 * 2;
            double[] dArr = bVar.f5404a;
            s3Var.f5730a = dArr[i6];
            int i7 = i6 + 1;
            s3Var.f5731c = dArr[i7];
            m4Var.b(s3Var, s3Var);
            double d5 = s3Var.f5730a;
            double[] dArr2 = bVar.f5404a;
            dArr2[i6] = d5;
            dArr2[i7] = s3Var.f5731c;
        }
        K(1993);
    }
}
