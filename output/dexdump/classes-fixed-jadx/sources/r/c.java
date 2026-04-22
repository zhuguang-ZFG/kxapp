package r;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<p> f4694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4695l;

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f A[PHI: r0 r1
  0x009f: PHI (r0v9 int) = (r0v6 int), (r0v13 int) binds: [B:29:0x009d, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x009f: PHI (r1v10 r.f) = (r1v7 r.f), (r1v14 r.f) binds: [B:29:0x009d, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // r.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        f fVarI;
        int iD;
        ArrayList<p> arrayList = this.f4694k;
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        q.d dVar = arrayList.get(0).f4727b;
        q.d dVar2 = arrayList.get(size - 1).f4727b;
        int i5 = this.f;
        f fVar = this.f4733i;
        f fVar2 = this.f4732h;
        if (i5 == 0) {
            q.c cVar = dVar.E;
            q.c cVar2 = dVar2.G;
            f fVarI2 = p.i(cVar, 0);
            int iD2 = cVar.d();
            q.d dVarM = m();
            if (dVarM != null) {
                iD2 = dVarM.E.d();
            }
            if (fVarI2 != null) {
                p.b(fVar2, fVarI2, iD2);
            }
            fVarI = p.i(cVar2, 0);
            iD = cVar2.d();
            q.d dVarN = n();
            if (dVarN != null) {
                iD = dVarN.G.d();
            }
            if (fVarI != null) {
                p.b(fVar, fVarI, -iD);
            }
        } else {
            q.c cVar3 = dVar.F;
            q.c cVar4 = dVar2.H;
            f fVarI3 = p.i(cVar3, 1);
            int iD3 = cVar3.d();
            q.d dVarM2 = m();
            if (dVarM2 != null) {
                iD3 = dVarM2.F.d();
            }
            if (fVarI3 != null) {
                p.b(fVar2, fVarI3, iD3);
            }
            fVarI = p.i(cVar4, 1);
            iD = cVar4.d();
            q.d dVarN2 = n();
            if (dVarN2 != null) {
                iD = dVarN2.H.d();
            }
            if (fVarI != null) {
            }
        }
        fVar2.f4703a = this;
        fVar.f4703a = this;
    }

    @Override // r.p
    public final void e() {
        int i5 = 0;
        while (true) {
            ArrayList<p> arrayList = this.f4694k;
            if (i5 >= arrayList.size()) {
                return;
            }
            arrayList.get(i5).e();
            i5++;
        }
    }

    @Override // r.p
    public final void f() {
        this.f4728c = null;
        Iterator<p> it = this.f4694k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // r.p
    public final long j() {
        ArrayList<p> arrayList = this.f4694k;
        int size = arrayList.size();
        long j5 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            p pVar = arrayList.get(i5);
            j5 = ((long) pVar.f4733i.f) + pVar.j() + j5 + ((long) pVar.f4732h.f);
        }
        return j5;
    }

    @Override // r.p
    public final boolean k() {
        ArrayList<p> arrayList = this.f4694k;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!arrayList.get(i5).k()) {
                return false;
            }
        }
        return true;
    }

    public final q.d m() {
        int i5 = 0;
        while (true) {
            ArrayList<p> arrayList = this.f4694k;
            if (i5 >= arrayList.size()) {
                return null;
            }
            q.d dVar = arrayList.get(i5).f4727b;
            if (dVar.f4397d0 != 8) {
                return dVar;
            }
            i5++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01b9 A[PHI: r2 r25
  0x01b9: PHI (r2v70 int) = (r2v66 int), (r2v75 int) binds: [B:120:0x01b7, B:111:0x0197] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r25v3 float) = (r25v2 float), (r25v5 float) binds: [B:120:0x01b7, B:111:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    @Override // r.p, r.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d dVar) {
        int i5;
        int i6;
        ArrayList<p> arrayList;
        int i7;
        int i8;
        int i9;
        int i10;
        float f;
        int i11;
        boolean z5;
        ArrayList<p> arrayList2;
        int i12;
        int i13;
        int i14;
        boolean z6;
        float f5;
        int i15;
        int iMax;
        int i16;
        boolean z7;
        int i17;
        f fVar = this.f4732h;
        if (fVar.f4711j) {
            f fVar2 = this.f4733i;
            if (fVar2.f4711j) {
                q.d dVar2 = this.f4727b.Q;
                boolean z8 = (dVar2 == null || !(dVar2 instanceof q.e)) ? false : ((q.e) dVar2).f4427q0;
                int i18 = fVar2.f4708g - fVar.f4708g;
                ArrayList<p> arrayList3 = this.f4694k;
                int size = arrayList3.size();
                int i19 = 0;
                while (true) {
                    i5 = -1;
                    i6 = 8;
                    if (i19 >= size) {
                        i19 = -1;
                        break;
                    } else if (arrayList3.get(i19).f4727b.f4397d0 != 8) {
                        break;
                    } else {
                        i19++;
                    }
                }
                int i20 = size - 1;
                int i21 = i20;
                while (true) {
                    if (i21 < 0) {
                        break;
                    }
                    if (arrayList3.get(i21).f4727b.f4397d0 != 8) {
                        i5 = i21;
                        break;
                    }
                    i21--;
                }
                int i22 = 0;
                while (i22 < 2) {
                    i10 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    f = 0.0f;
                    while (i23 < size) {
                        p pVar = arrayList3.get(i23);
                        q.d dVar3 = pVar.f4727b;
                        ArrayList<p> arrayList4 = arrayList3;
                        if (dVar3.f4397d0 == i6) {
                            i16 = i19;
                        } else {
                            i25++;
                            if (i23 > 0 && i23 >= i19) {
                                i10 += pVar.f4732h.f;
                            }
                            g gVar = pVar.f4730e;
                            int i26 = gVar.f4708g;
                            i16 = i19;
                            boolean z9 = pVar.f4729d != 3;
                            if (z9) {
                                int i27 = this.f;
                                if (i27 == 0 && !dVar3.f4396d.f4730e.f4711j) {
                                    return;
                                }
                                if (i27 == 1 && !dVar3.f4398e.f4730e.f4711j) {
                                    return;
                                } else {
                                    z7 = z9;
                                }
                            } else {
                                z7 = z9;
                                if (pVar.f4726a == 1 && i22 == 0) {
                                    i17 = gVar.f4714m;
                                    i24++;
                                } else if (gVar.f4711j) {
                                    i17 = i26;
                                }
                                z7 = true;
                                if (z7) {
                                    i24++;
                                    float f6 = dVar3.f4404h0[this.f];
                                    if (f6 >= 0.0f) {
                                        f += f6;
                                    }
                                } else {
                                    i10 += i17;
                                }
                                if (i23 >= i20 && i23 < i5) {
                                    i10 += -pVar.f4733i.f;
                                }
                            }
                            i17 = i26;
                            if (z7) {
                            }
                            if (i23 >= i20) {
                            }
                        }
                        i23++;
                        arrayList3 = arrayList4;
                        i19 = i16;
                        i6 = 8;
                    }
                    arrayList = arrayList3;
                    i7 = i19;
                    if (i10 < i18 || i24 == 0) {
                        i8 = i24;
                        i9 = i25;
                        break;
                    } else {
                        i22++;
                        arrayList3 = arrayList;
                        i19 = i7;
                        i6 = 8;
                    }
                }
                arrayList = arrayList3;
                i7 = i19;
                i8 = 0;
                i9 = 0;
                i10 = 0;
                f = 0.0f;
                int i28 = fVar.f4708g;
                if (z8) {
                    i28 = fVar2.f4708g;
                }
                if (i10 > i18) {
                    int i29 = (int) (((i10 - i18) / 2.0f) + 0.5f);
                    i28 = z8 ? i28 + i29 : i28 - i29;
                }
                if (i8 > 0) {
                    float f7 = i18 - i10;
                    int i30 = (int) ((f7 / i8) + 0.5f);
                    int i31 = 0;
                    int i32 = 0;
                    while (i31 < size) {
                        ArrayList<p> arrayList5 = arrayList;
                        p pVar2 = arrayList5.get(i31);
                        int i33 = i30;
                        q.d dVar4 = pVar2.f4727b;
                        int i34 = i10;
                        int i35 = i28;
                        if (dVar4.f4397d0 != 8 && pVar2.f4729d == 3) {
                            g gVar2 = pVar2.f4730e;
                            if (gVar2.f4711j) {
                                z6 = z8;
                                f5 = f7;
                            } else {
                                if (f > 0.0f) {
                                    z6 = z8;
                                    i15 = (int) (((dVar4.f4404h0[this.f] * f7) / f) + 0.5f);
                                } else {
                                    z6 = z8;
                                    i15 = i33;
                                }
                                if (this.f == 0) {
                                    int i36 = dVar4.f4416q;
                                    f5 = f7;
                                    iMax = Math.max(dVar4.f4415p, pVar2.f4726a == 1 ? Math.min(i15, gVar2.f4714m) : i15);
                                    if (i36 > 0) {
                                        iMax = Math.min(i36, iMax);
                                    }
                                    if (iMax != i15) {
                                        i32++;
                                        i15 = iMax;
                                    }
                                    gVar2.d(i15);
                                } else {
                                    f5 = f7;
                                    int i37 = dVar4.t;
                                    iMax = Math.max(dVar4.f4418s, pVar2.f4726a == 1 ? Math.min(i15, gVar2.f4714m) : i15);
                                    if (i37 > 0) {
                                        iMax = Math.min(i37, iMax);
                                    }
                                    if (iMax != i15) {
                                    }
                                    gVar2.d(i15);
                                }
                            }
                        }
                        i31++;
                        i30 = i33;
                        i10 = i34;
                        i28 = i35;
                        z8 = z6;
                        f7 = f5;
                        arrayList = arrayList5;
                    }
                    i11 = i28;
                    z5 = z8;
                    arrayList2 = arrayList;
                    int i38 = i10;
                    if (i32 > 0) {
                        i8 -= i32;
                        int i39 = 0;
                        int i40 = 0;
                        while (i39 < size) {
                            p pVar3 = arrayList2.get(i39);
                            if (pVar3.f4727b.f4397d0 == 8) {
                                i14 = i7;
                            } else {
                                i14 = i7;
                                if (i39 > 0 && i39 >= i14) {
                                    i40 += pVar3.f4732h.f;
                                }
                                i40 += pVar3.f4730e.f4708g;
                                if (i39 < i20 && i39 < i5) {
                                    i40 += -pVar3.f4733i.f;
                                }
                            }
                            i39++;
                            i7 = i14;
                        }
                        i12 = i7;
                        i10 = i40;
                    } else {
                        i12 = i7;
                        i10 = i38;
                    }
                    i13 = 2;
                    if (this.f4695l == 2 && i32 == 0) {
                        this.f4695l = 0;
                    }
                } else {
                    i11 = i28;
                    z5 = z8;
                    arrayList2 = arrayList;
                    i12 = i7;
                    i13 = 2;
                }
                if (i10 > i18) {
                    this.f4695l = i13;
                }
                if (i9 > 0 && i8 == 0 && i12 == i5) {
                    this.f4695l = i13;
                }
                int i41 = this.f4695l;
                if (i41 == 1) {
                    int i42 = i9 > 1 ? (i18 - i10) / (i9 - 1) : i9 == 1 ? (i18 - i10) / 2 : 0;
                    if (i8 > 0) {
                        i42 = 0;
                    }
                    int i43 = i11;
                    for (int i44 = 0; i44 < size; i44++) {
                        p pVar4 = arrayList2.get(z5 ? size - (i44 + 1) : i44);
                        int i45 = pVar4.f4727b.f4397d0;
                        f fVar3 = pVar4.f4733i;
                        f fVar4 = pVar4.f4732h;
                        if (i45 == 8) {
                            fVar4.d(i43);
                            fVar3.d(i43);
                        } else {
                            if (i44 > 0) {
                                i43 = z5 ? i43 - i42 : i43 + i42;
                            }
                            if (i44 > 0 && i44 >= i12) {
                                int i46 = fVar4.f;
                                i43 = z5 ? i43 - i46 : i43 + i46;
                            }
                            if (z5) {
                                fVar3.d(i43);
                            } else {
                                fVar4.d(i43);
                            }
                            g gVar3 = pVar4.f4730e;
                            int i47 = gVar3.f4708g;
                            if (pVar4.f4729d == 3 && pVar4.f4726a == 1) {
                                i47 = gVar3.f4714m;
                            }
                            i43 = z5 ? i43 - i47 : i43 + i47;
                            if (z5) {
                                fVar4.d(i43);
                            } else {
                                fVar3.d(i43);
                            }
                            pVar4.f4731g = true;
                            if (i44 < i20 && i44 < i5) {
                                int i48 = -fVar3.f;
                                i43 = z5 ? i43 - i48 : i43 + i48;
                            }
                        }
                    }
                    return;
                }
                if (i41 == 0) {
                    int i49 = (i18 - i10) / (i9 + 1);
                    if (i8 > 0) {
                        i49 = 0;
                    }
                    int i50 = i11;
                    for (int i51 = 0; i51 < size; i51++) {
                        p pVar5 = arrayList2.get(z5 ? size - (i51 + 1) : i51);
                        int i52 = pVar5.f4727b.f4397d0;
                        f fVar5 = pVar5.f4733i;
                        f fVar6 = pVar5.f4732h;
                        if (i52 == 8) {
                            fVar6.d(i50);
                            fVar5.d(i50);
                        } else {
                            int i53 = z5 ? i50 - i49 : i50 + i49;
                            if (i51 > 0 && i51 >= i12) {
                                int i54 = fVar6.f;
                                i53 = z5 ? i53 - i54 : i53 + i54;
                            }
                            if (z5) {
                                fVar5.d(i53);
                            } else {
                                fVar6.d(i53);
                            }
                            g gVar4 = pVar5.f4730e;
                            int iMin = gVar4.f4708g;
                            if (pVar5.f4729d == 3 && pVar5.f4726a == 1) {
                                iMin = Math.min(iMin, gVar4.f4714m);
                            }
                            i50 = z5 ? i53 - iMin : i53 + iMin;
                            if (z5) {
                                fVar6.d(i50);
                            } else {
                                fVar5.d(i50);
                            }
                            if (i51 < i20 && i51 < i5) {
                                int i55 = -fVar5.f;
                                i50 = z5 ? i50 - i55 : i50 + i55;
                            }
                        }
                    }
                    return;
                }
                if (i41 == 2) {
                    float f8 = this.f == 0 ? this.f4727b.f4391a0 : this.f4727b.f4393b0;
                    if (z5) {
                        f8 = 1.0f - f8;
                    }
                    int i56 = (int) (((i18 - i10) * f8) + 0.5f);
                    if (i56 < 0 || i8 > 0) {
                        i56 = 0;
                    }
                    int i57 = z5 ? i11 - i56 : i11 + i56;
                    for (int i58 = 0; i58 < size; i58++) {
                        p pVar6 = arrayList2.get(z5 ? size - (i58 + 1) : i58);
                        int i59 = pVar6.f4727b.f4397d0;
                        f fVar7 = pVar6.f4733i;
                        f fVar8 = pVar6.f4732h;
                        if (i59 == 8) {
                            fVar8.d(i57);
                            fVar7.d(i57);
                        } else {
                            if (i58 > 0 && i58 >= i12) {
                                int i60 = fVar8.f;
                                i57 = z5 ? i57 - i60 : i57 + i60;
                            }
                            if (z5) {
                                fVar7.d(i57);
                            } else {
                                fVar8.d(i57);
                            }
                            g gVar5 = pVar6.f4730e;
                            int i61 = gVar5.f4708g;
                            if (pVar6.f4729d == 3 && pVar6.f4726a == 1) {
                                i61 = gVar5.f4714m;
                            }
                            i57 = z5 ? i57 - i61 : i57 + i61;
                            if (z5) {
                                fVar8.d(i57);
                            } else {
                                fVar7.d(i57);
                            }
                            if (i58 < i20 && i58 < i5) {
                                int i62 = -fVar7.f;
                                i57 = z5 ? i57 - i62 : i57 + i62;
                            }
                        }
                    }
                }
            }
        }
    }

    public final q.d n() {
        ArrayList<p> arrayList = this.f4694k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            q.d dVar = arrayList.get(size).f4727b;
            if (dVar.f4397d0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final String toString() {
        String strConcat = "ChainRun ".concat(this.f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f4694k) {
            strConcat = p.f.c(p.f.c(strConcat, "<") + pVar, "> ");
        }
        return strConcat;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[PHI: r2
  0x001e: PHI (r2v2 q.c) = (r2v0 q.c), (r2v3 q.c) binds: [B:14:0x002b, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(q.d dVar, int i5) {
        q.c cVar;
        q.d dVar2;
        p pVar;
        boolean z5;
        int i6;
        super(dVar);
        this.f4694k = new ArrayList<>();
        this.f = i5;
        q.d dVarJ = this.f4727b;
        while (true) {
            int i7 = this.f;
            if (i7 == 0) {
                q.c cVar2 = dVarJ.E;
                cVar = cVar2.f;
                if (cVar != null && cVar.f == cVar2) {
                    dVar2 = cVar.f4377d;
                } else {
                    dVar2 = null;
                }
            } else {
                if (i7 == 1) {
                    q.c cVar3 = dVarJ.F;
                    cVar = cVar3.f;
                    if (cVar == null || cVar.f != cVar3) {
                    }
                } else {
                    dVarJ.getClass();
                }
                dVar2 = null;
            }
            if (dVar2 == null) {
                break;
            } else {
                dVarJ = dVar2;
            }
        }
        this.f4727b = dVarJ;
        int i8 = this.f;
        if (i8 == 0) {
            pVar = dVarJ.f4396d;
        } else if (i8 == 1) {
            pVar = dVarJ.f4398e;
        } else {
            pVar = null;
        }
        ArrayList<p> arrayList = this.f4694k;
        while (true) {
            arrayList.add(pVar);
            dVarJ = dVarJ.j(this.f);
            if (dVarJ == null) {
                break;
            }
            int i9 = this.f;
            if (i9 == 0) {
                pVar = dVarJ.f4396d;
            } else if (i9 == 1) {
                pVar = dVarJ.f4398e;
            } else {
                pVar = null;
            }
        }
        for (p pVar2 : arrayList) {
            int i10 = this.f;
            if (i10 == 0) {
                pVar2.f4727b.f4392b = this;
            } else if (i10 == 1) {
                pVar2.f4727b.f4394c = this;
            }
        }
        if (this.f == 0 && ((q.e) this.f4727b.Q).f4427q0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 && arrayList.size() > 1) {
            this.f4727b = arrayList.get(arrayList.size() - 1).f4727b;
        }
        if (this.f == 0) {
            i6 = this.f4727b.f4400f0;
        } else {
            i6 = this.f4727b.f4402g0;
        }
        this.f4695l = i6;
    }
}
