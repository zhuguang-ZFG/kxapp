package r;

import java.util.ArrayList;
import q.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f4716k = new int[2];

    public l(q.d dVar) {
        super(dVar);
        this.f4732h.f4707e = 4;
        this.f4733i.f4707e = 5;
        this.f = 0;
    }

    public static void m(int[] iArr, int i5, int i6, int i7, int i8, float f, int i9) {
        int i10 = i6 - i5;
        int i11 = i8 - i7;
        if (i9 != -1) {
            if (i9 == 0) {
                iArr[0] = (int) ((i11 * f) + 0.5f);
                iArr[1] = i11;
                return;
            } else {
                if (i9 != 1) {
                    return;
                }
                iArr[0] = i10;
                iArr[1] = (int) ((i10 * f) + 0.5f);
                return;
            }
        }
        int i12 = (int) ((i11 * f) + 0.5f);
        int i13 = (int) ((i10 / f) + 0.5f);
        if (i12 <= i10) {
            iArr[0] = i12;
            iArr[1] = i11;
        } else if (i13 <= i11) {
            iArr[0] = i10;
            iArr[1] = i13;
        }
    }

    @Override // r.p
    public final void f() {
        this.f4728c = null;
        this.f4732h.c();
        this.f4733i.c();
        this.f4730e.c();
        this.f4731g = false;
    }

    @Override // r.p
    public final boolean k() {
        return this.f4729d != 3 || this.f4727b.f4413m == 0;
    }

    public final void n() {
        this.f4731g = false;
        f fVar = this.f4732h;
        fVar.c();
        fVar.f4711j = false;
        f fVar2 = this.f4733i;
        fVar2.c();
        fVar2.f4711j = false;
        this.f4730e.f4711j = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x022d, code lost:
    
        if (r3 != 1) goto L126;
     */
    @Override // r.p, r.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d dVar) {
        int iG;
        int iG2;
        float f;
        int iG3;
        int iG4;
        float f5;
        float f6;
        int i5;
        if (p.f.d(this.f4734j) == 3) {
            q.d dVar2 = this.f4727b;
            l(dVar2.E, dVar2.G, 0);
            return;
        }
        g gVar = this.f4730e;
        boolean z5 = gVar.f4711j;
        f fVar = this.f4732h;
        f fVar2 = this.f4733i;
        if (!z5 && this.f4729d == 3) {
            q.d dVar3 = this.f4727b;
            int i6 = dVar3.f4413m;
            if (i6 == 2) {
                q.d dVar4 = dVar3.Q;
                if (dVar4 != null) {
                    if (dVar4.f4396d.f4730e.f4711j) {
                        gVar.d((int) ((r3.f4708g * dVar3.f4417r) + 0.5f));
                    }
                }
            } else if (i6 == 3) {
                int i7 = dVar3.f4414n;
                if (i7 == 0 || i7 == 3) {
                    n nVar = dVar3.f4398e;
                    f fVar3 = nVar.f4732h;
                    f fVar4 = nVar.f4733i;
                    boolean z6 = dVar3.E.f != null;
                    boolean z7 = dVar3.F.f != null;
                    boolean z8 = dVar3.G.f != null;
                    boolean z9 = dVar3.H.f != null;
                    int i8 = dVar3.U;
                    if (z6 && z7 && z8 && z9) {
                        float f7 = dVar3.T;
                        boolean z10 = fVar3.f4711j;
                        int[] iArr = f4716k;
                        if (z10 && fVar4.f4711j) {
                            if (fVar.f4705c && fVar2.f4705c) {
                                m(iArr, ((f) fVar.f4713l.get(0)).f4708g + fVar.f, ((f) fVar2.f4713l.get(0)).f4708g - fVar2.f, fVar3.f4708g + fVar3.f, fVar4.f4708g - fVar4.f, f7, i8);
                                gVar.d(iArr[0]);
                                this.f4727b.f4398e.f4730e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z11 = fVar.f4711j;
                        ArrayList arrayList = fVar3.f4713l;
                        if (z11 && fVar2.f4711j) {
                            if (!fVar3.f4705c || !fVar4.f4705c) {
                                return;
                            }
                            m(iArr, fVar.f4708g + fVar.f, fVar2.f4708g - fVar2.f, ((f) arrayList.get(0)).f4708g + fVar3.f, ((f) fVar4.f4713l.get(0)).f4708g - fVar4.f, f7, i8);
                            gVar.d(iArr[0]);
                            this.f4727b.f4398e.f4730e.d(iArr[1]);
                        }
                        if (!fVar.f4705c || !fVar2.f4705c || !fVar3.f4705c || !fVar4.f4705c) {
                            return;
                        }
                        m(iArr, ((f) fVar.f4713l.get(0)).f4708g + fVar.f, ((f) fVar2.f4713l.get(0)).f4708g - fVar2.f, ((f) arrayList.get(0)).f4708g + fVar3.f, ((f) fVar4.f4713l.get(0)).f4708g - fVar4.f, f7, i8);
                        gVar.d(iArr[0]);
                        this.f4727b.f4398e.f4730e.d(iArr[1]);
                    } else if (z6 && z8) {
                        if (!fVar.f4705c || !fVar2.f4705c) {
                            return;
                        }
                        float f8 = dVar3.T;
                        int i9 = ((f) fVar.f4713l.get(0)).f4708g + fVar.f;
                        int i10 = ((f) fVar2.f4713l.get(0)).f4708g - fVar2.f;
                        if (i8 == -1 || i8 == 0) {
                            iG3 = g(i10 - i9, 0);
                            int i11 = (int) ((iG3 * f8) + 0.5f);
                            iG4 = g(i11, 1);
                            if (i11 != iG4) {
                                f5 = iG4 / f8;
                                iG3 = (int) (f5 + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f4727b.f4398e.f4730e.d(iG4);
                        } else if (i8 == 1) {
                            iG3 = g(i10 - i9, 0);
                            int i12 = (int) ((iG3 / f8) + 0.5f);
                            iG4 = g(i12, 1);
                            if (i12 != iG4) {
                                f5 = iG4 * f8;
                                iG3 = (int) (f5 + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f4727b.f4398e.f4730e.d(iG4);
                        }
                    } else if (z7 && z9) {
                        if (!fVar3.f4705c || !fVar4.f4705c) {
                            return;
                        }
                        float f9 = dVar3.T;
                        int i13 = ((f) fVar3.f4713l.get(0)).f4708g + fVar3.f;
                        int i14 = ((f) fVar4.f4713l.get(0)).f4708g - fVar4.f;
                        if (i8 == -1) {
                            iG = g(i14 - i13, 1);
                            int i15 = (int) ((iG / f9) + 0.5f);
                            iG2 = g(i15, 0);
                            if (i15 != iG2) {
                                f = iG2 * f9;
                                iG = (int) (f + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f4727b.f4398e.f4730e.d(iG);
                        } else if (i8 == 0) {
                            iG = g(i14 - i13, 1);
                            int i16 = (int) ((iG * f9) + 0.5f);
                            iG2 = g(i16, 0);
                            if (i16 != iG2) {
                                f = iG2 / f9;
                                iG = (int) (f + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f4727b.f4398e.f4730e.d(iG);
                        }
                    }
                } else {
                    int i17 = dVar3.U;
                    if (i17 == -1) {
                        f6 = dVar3.f4398e.f4730e.f4708g * dVar3.T;
                        i5 = (int) (f6 + 0.5f);
                        gVar.d(i5);
                    } else if (i17 != 0) {
                        if (i17 != 1) {
                            i5 = 0;
                            gVar.d(i5);
                        }
                        f6 = dVar3.f4398e.f4730e.f4708g * dVar3.T;
                        i5 = (int) (f6 + 0.5f);
                        gVar.d(i5);
                    } else {
                        f6 = dVar3.f4398e.f4730e.f4708g / dVar3.T;
                        i5 = (int) (f6 + 0.5f);
                        gVar.d(i5);
                    }
                }
            }
        }
        if (fVar.f4705c && fVar2.f4705c) {
            if (fVar.f4711j && fVar2.f4711j && gVar.f4711j) {
                return;
            }
            boolean z12 = gVar.f4711j;
            ArrayList arrayList2 = fVar.f4713l;
            ArrayList arrayList3 = fVar2.f4713l;
            if (!z12 && this.f4729d == 3) {
                q.d dVar5 = this.f4727b;
                if (dVar5.f4413m == 0 && !dVar5.q()) {
                    f fVar5 = (f) arrayList2.get(0);
                    f fVar6 = (f) arrayList3.get(0);
                    int i18 = fVar5.f4708g + fVar.f;
                    int i19 = fVar6.f4708g + fVar2.f;
                    fVar.d(i18);
                    fVar2.d(i19);
                    gVar.d(i19 - i18);
                    return;
                }
            }
            if (!gVar.f4711j && this.f4729d == 3 && this.f4726a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                int iMin = Math.min((((f) arrayList3.get(0)).f4708g + fVar2.f) - (((f) arrayList2.get(0)).f4708g + fVar.f), gVar.f4714m);
                q.d dVar6 = this.f4727b;
                int i20 = dVar6.f4416q;
                int iMax = Math.max(dVar6.f4415p, iMin);
                if (i20 > 0) {
                    iMax = Math.min(i20, iMax);
                }
                gVar.d(iMax);
            }
            if (gVar.f4711j) {
                f fVar7 = (f) arrayList2.get(0);
                f fVar8 = (f) arrayList3.get(0);
                int i21 = fVar7.f4708g;
                int i22 = fVar.f + i21;
                int i23 = fVar8.f4708g;
                int i24 = fVar2.f + i23;
                float f10 = this.f4727b.f4391a0;
                if (fVar7 == fVar8) {
                    f10 = 0.5f;
                } else {
                    i21 = i22;
                    i23 = i24;
                }
                fVar.d((int) ((((i23 - i21) - gVar.f4708g) * f10) + i21 + 0.5f));
                fVar2.d(fVar.f4708g + gVar.f4708g);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0179  */
    @Override // r.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        q.d dVar;
        q.d dVar2;
        q.d dVar3;
        q.c cVar;
        ArrayList arrayList;
        q.d dVar4;
        q.d dVar5 = this.f4727b;
        boolean z5 = dVar5.f4390a;
        g gVar = this.f4730e;
        if (z5) {
            gVar.d(dVar5.k());
        }
        boolean z6 = gVar.f4711j;
        f fVar = this.f4733i;
        f fVar2 = this.f4732h;
        if (!z6) {
            q.d dVar6 = this.f4727b;
            int i5 = dVar6.P[0];
            this.f4729d = i5;
            if (i5 != 3) {
                if (i5 == 4 && (((dVar4 = dVar6.Q) != null && dVar4.P[0] == 1) || dVar4.P[0] == 4)) {
                    int iK = (dVar4.k() - this.f4727b.E.d()) - this.f4727b.G.d();
                    p.b(fVar2, dVar4.f4396d.f4732h, this.f4727b.E.d());
                    p.b(fVar, dVar4.f4396d.f4733i, -this.f4727b.G.d());
                    gVar.d(iK);
                    return;
                }
                if (i5 == 1) {
                    gVar.d(dVar6.k());
                }
            }
        } else if (this.f4729d == 4 && (((dVar2 = (dVar = this.f4727b).Q) != null && dVar2.P[0] == 1) || dVar2.P[0] == 4)) {
            p.b(fVar2, dVar2.f4396d.f4732h, dVar.E.d());
            p.b(fVar, dVar2.f4396d.f4733i, -this.f4727b.G.d());
            return;
        }
        if (gVar.f4711j) {
            q.d dVar7 = this.f4727b;
            if (dVar7.f4390a) {
                q.c[] cVarArr = dVar7.M;
                q.c cVar2 = cVarArr[0];
                q.c cVar3 = cVar2.f;
                if (cVar3 == null || cVarArr[1].f == null) {
                    if (cVar3 != null) {
                        f fVarH = p.h(cVar2);
                        if (fVarH == null) {
                            return;
                        } else {
                            p.b(fVar2, fVarH, this.f4727b.M[0].d());
                        }
                    } else {
                        q.c cVar4 = cVarArr[1];
                        if (cVar4.f != null) {
                            f fVarH2 = p.h(cVar4);
                            if (fVarH2 != null) {
                                p.b(fVar, fVarH2, -this.f4727b.M[1].d());
                                p.b(fVar2, fVar, -gVar.f4708g);
                                return;
                            }
                            return;
                        }
                        if ((dVar7 instanceof q.g) || dVar7.Q == null || dVar7.g(c.a.CENTER).f != null) {
                            return;
                        }
                        q.d dVar8 = this.f4727b;
                        p.b(fVar2, dVar8.Q.f4396d.f4732h, dVar8.l());
                    }
                    p.b(fVar, fVar2, gVar.f4708g);
                    return;
                }
                if (!dVar7.q()) {
                    f fVarH3 = p.h(this.f4727b.M[0]);
                    if (fVarH3 != null) {
                        p.b(fVar2, fVarH3, this.f4727b.M[0].d());
                    }
                    f fVarH4 = p.h(this.f4727b.M[1]);
                    if (fVarH4 != null) {
                        p.b(fVar, fVarH4, -this.f4727b.M[1].d());
                    }
                    fVar2.f4704b = true;
                    fVar.f4704b = true;
                    return;
                }
                fVar2.f = this.f4727b.M[0].d();
                cVar = this.f4727b.M[1];
            } else {
                if (this.f4729d == 3) {
                    q.d dVar9 = this.f4727b;
                    int i6 = dVar9.f4413m;
                    ArrayList arrayList2 = gVar.f4712k;
                    ArrayList arrayList3 = gVar.f4713l;
                    if (i6 == 2) {
                        q.d dVar10 = dVar9.Q;
                        if (dVar10 != null) {
                            g gVar2 = dVar10.f4398e.f4730e;
                            arrayList3.add(gVar2);
                            gVar2.f4712k.add(gVar);
                            gVar.f4704b = true;
                            arrayList2.add(fVar2);
                            arrayList2.add(fVar);
                        }
                    } else if (i6 == 3) {
                        if (dVar9.f4414n == 3) {
                            fVar2.f4703a = this;
                            fVar.f4703a = this;
                            n nVar = dVar9.f4398e;
                            nVar.f4732h.f4703a = this;
                            nVar.f4733i.f4703a = this;
                            gVar.f4703a = this;
                            if (dVar9.r()) {
                                arrayList3.add(this.f4727b.f4398e.f4730e);
                                this.f4727b.f4398e.f4730e.f4712k.add(gVar);
                                n nVar2 = this.f4727b.f4398e;
                                nVar2.f4730e.f4703a = this;
                                arrayList3.add(nVar2.f4732h);
                                arrayList3.add(this.f4727b.f4398e.f4733i);
                                this.f4727b.f4398e.f4732h.f4712k.add(gVar);
                                arrayList = this.f4727b.f4398e.f4733i.f4712k;
                            } else if (this.f4727b.q()) {
                                this.f4727b.f4398e.f4730e.f4713l.add(gVar);
                                arrayList2.add(this.f4727b.f4398e.f4730e);
                            } else {
                                arrayList = this.f4727b.f4398e.f4730e.f4713l;
                            }
                        } else {
                            g gVar3 = dVar9.f4398e.f4730e;
                            arrayList3.add(gVar3);
                            gVar3.f4712k.add(gVar);
                            this.f4727b.f4398e.f4732h.f4712k.add(gVar);
                            this.f4727b.f4398e.f4733i.f4712k.add(gVar);
                            gVar.f4704b = true;
                            arrayList2.add(fVar2);
                            arrayList2.add(fVar);
                            fVar2.f4713l.add(gVar);
                            arrayList = fVar.f4713l;
                        }
                        arrayList.add(gVar);
                    }
                }
                q.d dVar11 = this.f4727b;
                q.c[] cVarArr2 = dVar11.M;
                q.c cVar5 = cVarArr2[0];
                q.c cVar6 = cVar5.f;
                if (cVar6 == null || cVarArr2[1].f == null) {
                    if (cVar6 != null) {
                        f fVarH5 = p.h(cVar5);
                        if (fVarH5 == null) {
                            return;
                        } else {
                            p.b(fVar2, fVarH5, this.f4727b.M[0].d());
                        }
                    } else {
                        q.c cVar7 = cVarArr2[1];
                        if (cVar7.f != null) {
                            f fVarH6 = p.h(cVar7);
                            if (fVarH6 != null) {
                                p.b(fVar, fVarH6, -this.f4727b.M[1].d());
                                c(fVar2, fVar, -1, gVar);
                                return;
                            }
                            return;
                        }
                        if ((dVar11 instanceof q.g) || (dVar3 = dVar11.Q) == null) {
                            return;
                        } else {
                            p.b(fVar2, dVar3.f4396d.f4732h, dVar11.l());
                        }
                    }
                    c(fVar, fVar2, 1, gVar);
                    return;
                }
                if (!dVar11.q()) {
                    f fVarH7 = p.h(this.f4727b.M[0]);
                    f fVarH8 = p.h(this.f4727b.M[1]);
                    fVarH7.b(this);
                    fVarH8.b(this);
                    this.f4734j = 4;
                    return;
                }
                fVar2.f = this.f4727b.M[0].d();
                cVar = this.f4727b.M[1];
            }
        }
        fVar.f = -cVar.d();
    }

    @Override // r.p
    public final void e() {
        f fVar = this.f4732h;
        if (fVar.f4711j) {
            this.f4727b.V = fVar.f4708g;
        }
    }

    public final String toString() {
        return "HorizontalRun " + this.f4727b.f4399e0;
    }
}
