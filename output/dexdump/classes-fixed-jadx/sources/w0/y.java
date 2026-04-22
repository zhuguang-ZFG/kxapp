package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f5779d;

    public y() {
        this.f5779d = new z();
    }

    public y(o4 o4Var) {
        this.f5779d = new z(o4Var);
    }

    @Override // w0.q
    public final Object b() {
        return this.f5779d;
    }

    @Override // w0.q
    public final void e(m4 m4Var) {
        this.f5779d.e(m4Var);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != y.class) {
            return false;
        }
        return this.f5779d.equals(((y) obj).f5779d);
    }

    @Override // w0.q
    public final void h(q qVar) {
        this.f5779d.h((q) qVar.b());
    }

    public final int hashCode() {
        return this.f5779d.hashCode();
    }

    @Override // w0.q
    public final o4 j() {
        return this.f5779d.f5687a;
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
    public final boolean o() {
        return this.f5779d.J();
    }

    @Override // w0.q
    public final void q(o4 o4Var) {
        this.f5779d.q(o4Var);
    }

    @Override // w0.q
    public final void r(o oVar) {
        this.f5779d.r(oVar);
    }

    @Override // w0.a0
    public final int u() {
        return this.f5779d.f;
    }

    @Override // w0.q
    public final q i() {
        return new y(this.f5779d.f5687a);
    }

    public final void v(a0 a0Var, int i5, int i6) {
        b0 b0Var = (b0) a0Var.b();
        z zVar = this.f5779d;
        zVar.getClass();
        int i7 = i6 < 0 ? b0Var.f : i6;
        if (i5 < 0 || i5 > b0Var.f || i7 < i5) {
            throw new IllegalArgumentException();
        }
        if (i5 == i7) {
            return;
        }
        zVar.q(b0Var.f5687a);
        int i8 = i7 - i5;
        int i9 = zVar.f;
        zVar.y(i9 + i8);
        zVar.C();
        int i10 = b0Var.f5687a.f5674a;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = b0Var.f5687a.f[i11];
            int i13 = o4.f5673l[i12];
            int i14 = i9 * i13;
            zVar.F(i12).f(i14, b0Var.F(i12), i5 * i13, i8 * i13, 1, i14);
        }
    }

    public final void w(t3 t3Var) {
        z zVar = this.f5779d;
        zVar.y(zVar.f + 1);
        int i5 = zVar.f;
        int i6 = i5 - 1;
        if (i6 < 0 || i6 >= i5) {
            throw new IndexOutOfBoundsException();
        }
        if (t3Var.w()) {
            throw new IllegalArgumentException();
        }
        zVar.C();
        o4 o4Var = t3Var.f5687a;
        for (int i7 = 0; i7 < o4Var.f5674a; i7++) {
            int i8 = o4Var.f[i7];
            int i9 = o4.f5673l[i8];
            for (int i10 = 0; i10 < i9; i10++) {
                zVar.M(t3Var.u(i8, i10), i8, i6, i10);
            }
        }
    }
}
