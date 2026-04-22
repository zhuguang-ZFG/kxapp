package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class w extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f5750d;

    @Override // w0.q
    public final Object b() {
        return this.f5750d;
    }

    @Override // w0.q
    public final void h(q qVar) {
        if (m() != qVar.m()) {
            throw new IllegalArgumentException();
        }
        this.f5750d.h((q) qVar.b());
    }

    public int hashCode() {
        return this.f5750d.hashCode();
    }

    @Override // w0.q
    public final boolean o() {
        return this.f5750d.J();
    }

    @Override // w0.q
    public final void r(o oVar) {
        this.f5750d.r(oVar);
    }

    public void w(z3 z3Var, boolean z5) {
        this.f5750d.V(z3Var, z5);
    }

    @Override // w0.q
    public final o4 j() {
        return this.f5750d.f5687a;
    }

    @Override // w0.a0
    public final int u() {
        return this.f5750d.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(p pVar) {
        x xVar;
        boolean z5;
        double d5;
        double d6;
        double d7;
        x xVar2;
        x xVar3 = this.f5750d;
        xVar3.getClass();
        if (pVar.o()) {
            return;
        }
        boolean z6 = xVar3.f == 0;
        t3 t3Var = new t3(xVar3.f5687a);
        int i5 = 0;
        while (i5 < 4) {
            t3Var.f(pVar.f5687a);
            int i6 = pVar.f5687a.f5674a - 1;
            int[] iArr = o4.f5673l;
            o oVar = pVar.f5681d;
            if (i5 != 0) {
                if (i5 == 1) {
                    xVar = xVar3;
                    z5 = z6;
                    for (int i7 = 0; i7 < i6; i7++) {
                        int i8 = pVar.f5687a.f[i7];
                        int i9 = iArr[i8];
                        for (int i10 = 0; i10 < i9; i10++) {
                            t3Var.x(pVar.v(1, i8, i10), i8, i10);
                        }
                    }
                    d7 = oVar.f5666a;
                } else if (i5 == 2) {
                    xVar = xVar3;
                    z5 = z6;
                    for (int i11 = 0; i11 < i6; i11++) {
                        int i12 = pVar.f5687a.f[i11];
                        int i13 = iArr[i12];
                        for (int i14 = 0; i14 < i13; i14++) {
                            t3Var.x(pVar.v(0, i12, i14), i12, i14);
                        }
                    }
                    d7 = oVar.f5668d;
                } else {
                    if (i5 != 3) {
                        throw new IndexOutOfBoundsException();
                    }
                    for (int i15 = 0; i15 < i6; i15++) {
                        int i16 = pVar.f5687a.f[i15];
                        int i17 = iArr[i16];
                        int i18 = 0;
                        while (i18 < i17) {
                            t3Var.x(pVar.v(1, i16, i18), i16, i18);
                            i18++;
                            xVar3 = xVar3;
                            z6 = z6;
                        }
                    }
                    d5 = oVar.f5668d;
                    xVar = xVar3;
                    z5 = z6;
                }
                d6 = oVar.f5669e;
                t3Var.c();
                t3Var.f5735d = d7;
                t3Var.f5736e = d6;
                if (i5 != 0) {
                    xVar2 = xVar;
                    xVar2.e0(t3Var);
                } else {
                    xVar2 = xVar;
                    xVar2.S();
                    xVar2.P(xVar2.f - 1, t3Var);
                }
                i5++;
                xVar3 = xVar2;
                z6 = z5;
            } else {
                xVar = xVar3;
                z5 = z6;
                int i19 = 0;
                while (i19 < i6) {
                    x xVar4 = xVar;
                    int i20 = pVar.f5687a.f[i19];
                    int i21 = iArr[i20];
                    for (int i22 = 0; i22 < i21; i22++) {
                        t3Var.x(pVar.v(0, i20, i22), i20, i22);
                    }
                    i19++;
                    xVar = xVar4;
                }
                d5 = oVar.f5666a;
            }
            d7 = d5;
            d6 = oVar.f5667c;
            t3Var.c();
            t3Var.f5735d = d7;
            t3Var.f5736e = d6;
            if (i5 != 0) {
            }
            i5++;
            xVar3 = xVar2;
            z6 = z5;
        }
        xVar3.X();
        xVar3.f5754m = false;
        if (z6) {
            xVar3.z(256, false);
        }
    }
}
