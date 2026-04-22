package r;

import java.util.ArrayList;
import q.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f4719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f4720l;

    public n(q.d dVar) {
        super(dVar);
        f fVar = new f(this);
        this.f4719k = fVar;
        this.f4720l = null;
        this.f4732h.f4707e = 6;
        this.f4733i.f4707e = 7;
        fVar.f4707e = 8;
        this.f = 1;
    }

    @Override // r.p
    public final void f() {
        this.f4728c = null;
        this.f4732h.c();
        this.f4733i.c();
        this.f4719k.c();
        this.f4730e.c();
        this.f4731g = false;
    }

    @Override // r.p
    public final boolean k() {
        return this.f4729d != 3 || this.f4727b.f4414n == 0;
    }

    public final void m() {
        this.f4731g = false;
        f fVar = this.f4732h;
        fVar.c();
        fVar.f4711j = false;
        f fVar2 = this.f4733i;
        fVar2.c();
        fVar2.f4711j = false;
        f fVar3 = this.f4719k;
        fVar3.c();
        fVar3.f4711j = false;
        this.f4730e.f4711j = false;
    }

    @Override // r.p, r.d
    public final void a(d dVar) {
        float f;
        int i5;
        if (p.f.d(this.f4734j) == 3) {
            q.d dVar2 = this.f4727b;
            l(dVar2.F, dVar2.H, 1);
            return;
        }
        g gVar = this.f4730e;
        if (gVar.f4705c && !gVar.f4711j && this.f4729d == 3) {
            q.d dVar3 = this.f4727b;
            int i6 = dVar3.f4414n;
            if (i6 == 2) {
                q.d dVar4 = dVar3.Q;
                if (dVar4 != null) {
                    if (dVar4.f4398e.f4730e.f4711j) {
                        f = r5.f4708g * dVar3.f4419u;
                        i5 = (int) (f + 0.5f);
                    }
                }
            } else if (i6 == 3) {
                if (dVar3.f4396d.f4730e.f4711j) {
                    int i7 = dVar3.U;
                    if (i7 == -1) {
                        f = r5.f4708g / dVar3.T;
                        i5 = (int) (f + 0.5f);
                    } else if (i7 != 0) {
                        if (i7 != 1) {
                            i5 = 0;
                        }
                        f = r5.f4708g / dVar3.T;
                        i5 = (int) (f + 0.5f);
                    } else {
                        f = r5.f4708g * dVar3.T;
                        i5 = (int) (f + 0.5f);
                    }
                }
            }
            gVar.d(i5);
        }
        f fVar = this.f4732h;
        if (fVar.f4705c) {
            f fVar2 = this.f4733i;
            if (fVar2.f4705c) {
                if (fVar.f4711j && fVar2.f4711j && gVar.f4711j) {
                    return;
                }
                boolean z5 = gVar.f4711j;
                ArrayList arrayList = fVar.f4713l;
                ArrayList arrayList2 = fVar2.f4713l;
                if (!z5 && this.f4729d == 3) {
                    q.d dVar5 = this.f4727b;
                    if (dVar5.f4413m == 0 && !dVar5.r()) {
                        f fVar3 = (f) arrayList.get(0);
                        f fVar4 = (f) arrayList2.get(0);
                        int i8 = fVar3.f4708g + fVar.f;
                        int i9 = fVar4.f4708g + fVar2.f;
                        fVar.d(i8);
                        fVar2.d(i9);
                        gVar.d(i9 - i8);
                        return;
                    }
                }
                if (!gVar.f4711j && this.f4729d == 3 && this.f4726a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    f fVar5 = (f) arrayList.get(0);
                    int i10 = (((f) arrayList2.get(0)).f4708g + fVar2.f) - (fVar5.f4708g + fVar.f);
                    int i11 = gVar.f4714m;
                    if (i10 < i11) {
                        gVar.d(i10);
                    } else {
                        gVar.d(i11);
                    }
                }
                if (gVar.f4711j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    f fVar6 = (f) arrayList.get(0);
                    f fVar7 = (f) arrayList2.get(0);
                    int i12 = fVar6.f4708g;
                    int i13 = fVar.f + i12;
                    int i14 = fVar7.f4708g;
                    int i15 = fVar2.f + i14;
                    float f5 = this.f4727b.f4393b0;
                    if (fVar6 == fVar7) {
                        f5 = 0.5f;
                    } else {
                        i12 = i13;
                        i14 = i15;
                    }
                    fVar.d((int) ((((i14 - i12) - gVar.f4708g) * f5) + i12 + 0.5f));
                    fVar2.d(fVar.f4708g + gVar.f4708g);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0307 A[PHI: r0
  0x0307: PHI (r0v22 r.l) = (r0v15 r.l), (r0v33 r.l) binds: [B:147:0x0305, B:121:0x028e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // r.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        q.d dVar;
        q.d dVar2;
        q.d dVar3;
        l lVar;
        p pVar;
        q.d dVar4;
        q.d dVar5;
        q.d dVar6 = this.f4727b;
        boolean z5 = dVar6.f4390a;
        g gVar = this.f4730e;
        if (z5) {
            gVar.d(dVar6.i());
        }
        boolean z6 = gVar.f4711j;
        f fVar = this.f4733i;
        f fVar2 = this.f4732h;
        if (!z6) {
            q.d dVar7 = this.f4727b;
            this.f4729d = dVar7.P[1];
            if (dVar7.f4424z) {
                this.f4720l = new a(this);
            }
            int i5 = this.f4729d;
            if (i5 != 3) {
                if (i5 == 4 && (dVar5 = this.f4727b.Q) != null && dVar5.P[1] == 1) {
                    int i6 = (dVar5.i() - this.f4727b.F.d()) - this.f4727b.H.d();
                    p.b(fVar2, dVar5.f4398e.f4732h, this.f4727b.F.d());
                    p.b(fVar, dVar5.f4398e.f4733i, -this.f4727b.H.d());
                    gVar.d(i6);
                    return;
                }
                if (i5 == 1) {
                    gVar.d(this.f4727b.i());
                }
            }
        } else if (this.f4729d == 4 && (dVar2 = (dVar = this.f4727b).Q) != null && dVar2.P[1] == 1) {
            p.b(fVar2, dVar2.f4398e.f4732h, dVar.F.d());
            p.b(fVar, dVar2.f4398e.f4733i, -this.f4727b.H.d());
            return;
        }
        boolean z7 = gVar.f4711j;
        f fVar3 = this.f4719k;
        if (z7) {
            q.d dVar8 = this.f4727b;
            if (dVar8.f4390a) {
                q.c[] cVarArr = dVar8.M;
                q.c cVar = cVarArr[2];
                q.c cVar2 = cVar.f;
                if (cVar2 != null && cVarArr[3].f != null) {
                    if (dVar8.r()) {
                        fVar2.f = this.f4727b.M[2].d();
                        fVar.f = -this.f4727b.M[3].d();
                    } else {
                        f fVarH = p.h(this.f4727b.M[2]);
                        if (fVarH != null) {
                            p.b(fVar2, fVarH, this.f4727b.M[2].d());
                        }
                        f fVarH2 = p.h(this.f4727b.M[3]);
                        if (fVarH2 != null) {
                            p.b(fVar, fVarH2, -this.f4727b.M[3].d());
                        }
                        fVar2.f4704b = true;
                        fVar.f4704b = true;
                    }
                    dVar4 = this.f4727b;
                    if (!dVar4.f4424z) {
                        return;
                    }
                } else if (cVar2 != null) {
                    f fVarH3 = p.h(cVar);
                    if (fVarH3 == null) {
                        return;
                    }
                    p.b(fVar2, fVarH3, this.f4727b.M[2].d());
                    p.b(fVar, fVar2, gVar.f4708g);
                    dVar4 = this.f4727b;
                    if (!dVar4.f4424z) {
                        return;
                    }
                } else {
                    q.c cVar3 = cVarArr[3];
                    if (cVar3.f != null) {
                        f fVarH4 = p.h(cVar3);
                        if (fVarH4 != null) {
                            p.b(fVar, fVarH4, -this.f4727b.M[3].d());
                            p.b(fVar2, fVar, -gVar.f4708g);
                        }
                        dVar4 = this.f4727b;
                        if (!dVar4.f4424z) {
                            return;
                        }
                    } else {
                        q.c cVar4 = cVarArr[4];
                        if (cVar4.f != null) {
                            f fVarH5 = p.h(cVar4);
                            if (fVarH5 != null) {
                                p.b(fVar3, fVarH5, 0);
                                p.b(fVar2, fVar3, -this.f4727b.X);
                                p.b(fVar, fVar2, gVar.f4708g);
                                return;
                            }
                            return;
                        }
                        if ((dVar8 instanceof q.g) || dVar8.Q == null || dVar8.g(c.a.CENTER).f != null) {
                            return;
                        }
                        q.d dVar9 = this.f4727b;
                        p.b(fVar2, dVar9.Q.f4398e.f4732h, dVar9.m());
                        p.b(fVar, fVar2, gVar.f4708g);
                        dVar4 = this.f4727b;
                        if (!dVar4.f4424z) {
                            return;
                        }
                    }
                }
                p.b(fVar3, fVar2, dVar4.X);
                return;
            }
        }
        ArrayList arrayList = gVar.f4713l;
        if (z7 || this.f4729d != 3) {
            gVar.b(this);
        } else {
            q.d dVar10 = this.f4727b;
            int i7 = dVar10.f4414n;
            if (i7 == 2) {
                q.d dVar11 = dVar10.Q;
                if (dVar11 != null) {
                    pVar = dVar11.f4398e;
                    g gVar2 = pVar.f4730e;
                    arrayList.add(gVar2);
                    gVar2.f4712k.add(gVar);
                    gVar.f4704b = true;
                    ArrayList arrayList2 = gVar.f4712k;
                    arrayList2.add(fVar2);
                    arrayList2.add(fVar);
                }
            } else if (i7 == 3 && !dVar10.r()) {
                q.d dVar12 = this.f4727b;
                if (dVar12.f4413m != 3) {
                    pVar = dVar12.f4396d;
                    g gVar22 = pVar.f4730e;
                    arrayList.add(gVar22);
                    gVar22.f4712k.add(gVar);
                    gVar.f4704b = true;
                    ArrayList arrayList22 = gVar.f4712k;
                    arrayList22.add(fVar2);
                    arrayList22.add(fVar);
                }
            }
        }
        q.d dVar13 = this.f4727b;
        q.c[] cVarArr2 = dVar13.M;
        q.c cVar5 = cVarArr2[2];
        q.c cVar6 = cVar5.f;
        if (cVar6 != null && cVarArr2[3].f != null) {
            if (dVar13.r()) {
                fVar2.f = this.f4727b.M[2].d();
                fVar.f = -this.f4727b.M[3].d();
            } else {
                f fVarH6 = p.h(this.f4727b.M[2]);
                f fVarH7 = p.h(this.f4727b.M[3]);
                fVarH6.b(this);
                fVarH7.b(this);
                this.f4734j = 4;
            }
            if (this.f4727b.f4424z) {
            }
        } else if (cVar6 != null) {
            f fVarH8 = p.h(cVar5);
            if (fVarH8 != null) {
                p.b(fVar2, fVarH8, this.f4727b.M[2].d());
                c(fVar, fVar2, 1, gVar);
                if (this.f4727b.f4424z) {
                    c(fVar3, fVar2, 1, this.f4720l);
                }
                if (this.f4729d == 3) {
                    q.d dVar14 = this.f4727b;
                    if (dVar14.T > 0.0f) {
                        lVar = dVar14.f4396d;
                        if (lVar.f4729d == 3) {
                            lVar.f4730e.f4712k.add(gVar);
                            arrayList.add(this.f4727b.f4396d.f4730e);
                            gVar.f4703a = this;
                        }
                    }
                }
            }
        } else {
            q.c cVar7 = cVarArr2[3];
            if (cVar7.f != null) {
                f fVarH9 = p.h(cVar7);
                if (fVarH9 != null) {
                    p.b(fVar, fVarH9, -this.f4727b.M[3].d());
                    c(fVar2, fVar, -1, gVar);
                    if (this.f4727b.f4424z) {
                        c(fVar3, fVar2, 1, this.f4720l);
                    }
                }
            } else {
                q.c cVar8 = cVarArr2[4];
                if (cVar8.f != null) {
                    f fVarH10 = p.h(cVar8);
                    if (fVarH10 != null) {
                        p.b(fVar3, fVarH10, 0);
                        c(fVar2, fVar3, -1, this.f4720l);
                        c(fVar, fVar2, 1, gVar);
                    }
                } else if (!(dVar13 instanceof q.g) && (dVar3 = dVar13.Q) != null) {
                    p.b(fVar2, dVar3.f4398e.f4732h, dVar13.m());
                    c(fVar, fVar2, 1, gVar);
                    if (this.f4727b.f4424z) {
                        c(fVar3, fVar2, 1, this.f4720l);
                    }
                    if (this.f4729d == 3) {
                        q.d dVar15 = this.f4727b;
                        if (dVar15.T > 0.0f) {
                            lVar = dVar15.f4396d;
                            if (lVar.f4729d == 3) {
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.size() == 0) {
            gVar.f4705c = true;
        }
    }

    @Override // r.p
    public final void e() {
        f fVar = this.f4732h;
        if (fVar.f4711j) {
            this.f4727b.W = fVar.f4708g;
        }
    }

    public final String toString() {
        return "VerticalRun " + this.f4727b.f4399e0;
    }
}
