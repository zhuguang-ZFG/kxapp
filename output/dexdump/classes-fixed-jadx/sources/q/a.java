package q;

import q.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends h {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f4356o0 = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f4357p0 = true;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f4358q0 = 0;
    public boolean r0 = false;

    public final boolean G() {
        int i5;
        c cVarG;
        c cVarG2;
        c cVarG3;
        int i6;
        int i7;
        int i8 = 0;
        boolean z5 = true;
        while (true) {
            i5 = this.n0;
            if (i8 >= i5) {
                break;
            }
            d dVar = this.f4439m0[i8];
            if ((this.f4357p0 || dVar.c()) && ((((i6 = this.f4356o0) == 0 || i6 == 1) && !dVar.t()) || (((i7 = this.f4356o0) == 2 || i7 == 3) && !dVar.u()))) {
                z5 = false;
            }
            i8++;
        }
        if (!z5 || i5 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z6 = false;
        for (int i9 = 0; i9 < this.n0; i9++) {
            d dVar2 = this.f4439m0[i9];
            if (this.f4357p0 || dVar2.c()) {
                c.a aVar = c.a.BOTTOM;
                c.a aVar2 = c.a.TOP;
                c.a aVar3 = c.a.RIGHT;
                c.a aVar4 = c.a.LEFT;
                if (!z6) {
                    int i10 = this.f4356o0;
                    if (i10 == 0) {
                        cVarG3 = dVar2.g(aVar4);
                    } else if (i10 == 1) {
                        cVarG3 = dVar2.g(aVar3);
                    } else if (i10 == 2) {
                        cVarG3 = dVar2.g(aVar2);
                    } else {
                        if (i10 == 3) {
                            cVarG3 = dVar2.g(aVar);
                        }
                        z6 = true;
                    }
                    iMax = cVarG3.c();
                    z6 = true;
                }
                int i11 = this.f4356o0;
                if (i11 == 0) {
                    cVarG2 = dVar2.g(aVar4);
                } else {
                    if (i11 == 1) {
                        cVarG = dVar2.g(aVar3);
                    } else if (i11 == 2) {
                        cVarG2 = dVar2.g(aVar2);
                    } else if (i11 == 3) {
                        cVarG = dVar2.g(aVar);
                    }
                    iMax = Math.max(iMax, cVarG.c());
                }
                iMax = Math.min(iMax, cVarG2.c());
            }
        }
        int i12 = iMax + this.f4358q0;
        int i13 = this.f4356o0;
        if (i13 == 0 || i13 == 1) {
            x(i12, i12);
        } else {
            y(i12, i12);
        }
        this.r0 = true;
        return true;
    }

    public final int H() {
        int i5 = this.f4356o0;
        if (i5 == 0 || i5 == 1) {
            return 0;
        }
        return (i5 == 2 || i5 == 3) ? 1 : -1;
    }

    @Override // q.d
    public final boolean c() {
        return true;
    }

    @Override // q.d
    public final boolean t() {
        return this.r0;
    }

    @Override // q.d
    public final boolean u() {
        return this.r0;
    }

    @Override // q.d
    public final void b(p.c cVar, boolean z5) {
        boolean z6;
        p.g gVar;
        c cVar2;
        int i5;
        int i6;
        p.g gVar2;
        int i7;
        c[] cVarArr = this.M;
        c cVar3 = this.E;
        cVarArr[0] = cVar3;
        int i8 = 2;
        c cVar4 = this.F;
        cVarArr[2] = cVar4;
        c cVar5 = this.G;
        cVarArr[1] = cVar5;
        c cVar6 = this.H;
        cVarArr[3] = cVar6;
        for (c cVar7 : cVarArr) {
            cVar7.f4381i = cVar.l(cVar7);
        }
        int i9 = this.f4356o0;
        if (i9 < 0 || i9 >= 4) {
            return;
        }
        c cVar8 = cVarArr[i9];
        if (!this.r0) {
            G();
        }
        if (this.r0) {
            this.r0 = false;
            int i10 = this.f4356o0;
            if (i10 == 0 || i10 == 1) {
                cVar.d(cVar3.f4381i, this.V);
                gVar2 = cVar5.f4381i;
                i7 = this.V;
            } else {
                if (i10 != 2 && i10 != 3) {
                    return;
                }
                cVar.d(cVar4.f4381i, this.W);
                gVar2 = cVar6.f4381i;
                i7 = this.W;
            }
            cVar.d(gVar2, i7);
            return;
        }
        for (int i11 = 0; i11 < this.n0; i11++) {
            d dVar = this.f4439m0[i11];
            if ((this.f4357p0 || dVar.c()) && ((((i6 = this.f4356o0) == 0 || i6 == 1) && dVar.P[0] == 3 && dVar.E.f != null && dVar.G.f != null) || ((i6 == 2 || i6 == 3) && dVar.P[1] == 3 && dVar.F.f != null && dVar.H.f != null))) {
                z6 = true;
                break;
            }
        }
        z6 = false;
        boolean z7 = cVar3.e() || cVar5.e();
        boolean z8 = cVar4.e() || cVar6.e();
        int i12 = !(!z6 && (((i5 = this.f4356o0) == 0 && z7) || ((i5 == 2 && z8) || ((i5 == 1 && z7) || (i5 == 3 && z8))))) ? 4 : 5;
        int i13 = 0;
        while (i13 < this.n0) {
            d dVar2 = this.f4439m0[i13];
            if (this.f4357p0 || dVar2.c()) {
                p.g gVarL = cVar.l(dVar2.M[this.f4356o0]);
                int i14 = this.f4356o0;
                c cVar9 = dVar2.M[i14];
                cVar9.f4381i = gVarL;
                c cVar10 = cVar9.f;
                int i15 = (cVar10 == null || cVar10.f4377d != this) ? 0 : cVar9.f4379g + 0;
                if (i14 == 0 || i14 == i8) {
                    p.g gVar3 = cVar8.f4381i;
                    int i16 = this.f4358q0 - i15;
                    p.b bVarM = cVar.m();
                    p.g gVarN = cVar.n();
                    gVarN.f4215d = 0;
                    bVarM.d(gVar3, gVarL, gVarN, i16);
                    cVar.c(bVarM);
                } else {
                    p.g gVar4 = cVar8.f4381i;
                    int i17 = this.f4358q0 + i15;
                    p.b bVarM2 = cVar.m();
                    p.g gVarN2 = cVar.n();
                    gVarN2.f4215d = 0;
                    bVarM2.c(gVar4, gVarL, gVarN2, i17);
                    cVar.c(bVarM2);
                }
                cVar.e(cVar8.f4381i, gVarL, this.f4358q0 + i15, i12);
            }
            i13++;
            i8 = 2;
        }
        int i18 = this.f4356o0;
        if (i18 == 0) {
            cVar.e(cVar5.f4381i, cVar3.f4381i, 0, 8);
            cVar.e(cVar3.f4381i, this.Q.G.f4381i, 0, 4);
            gVar = cVar3.f4381i;
            cVar2 = this.Q.E;
        } else if (i18 == 1) {
            cVar.e(cVar3.f4381i, cVar5.f4381i, 0, 8);
            cVar.e(cVar3.f4381i, this.Q.E.f4381i, 0, 4);
            gVar = cVar3.f4381i;
            cVar2 = this.Q.G;
        } else if (i18 == 2) {
            cVar.e(cVar6.f4381i, cVar4.f4381i, 0, 8);
            cVar.e(cVar4.f4381i, this.Q.H.f4381i, 0, 4);
            gVar = cVar4.f4381i;
            cVar2 = this.Q.F;
        } else {
            if (i18 != 3) {
                return;
            }
            cVar.e(cVar4.f4381i, cVar6.f4381i, 0, 8);
            cVar.e(cVar4.f4381i, this.Q.F.f4381i, 0, 4);
            gVar = cVar4.f4381i;
            cVar2 = this.Q.H;
        }
        cVar.e(gVar, cVar2.f4381i, 0, 0);
    }

    @Override // q.d
    public final String toString() {
        String strM = androidx.activity.b.m(new StringBuilder("[Barrier] "), this.f4399e0, " {");
        for (int i5 = 0; i5 < this.n0; i5++) {
            d dVar = this.f4439m0[i5];
            if (i5 > 0) {
                strM = p.f.c(strM, ", ");
            }
            strM = strM + dVar.f4399e0;
        }
        return p.f.c(strM, "}");
    }
}
