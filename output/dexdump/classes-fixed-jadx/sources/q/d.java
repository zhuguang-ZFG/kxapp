package q;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p.b;
import q.c;
import r.l;
import r.n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class d {
    public boolean A;
    public final c E;
    public final c F;
    public final c G;
    public final c H;
    public final c I;
    public final c J;
    public final c K;
    public final c L;
    public final c[] M;
    public final ArrayList<c> N;
    public final boolean[] O;
    public final int[] P;
    public d Q;
    public int R;
    public int S;
    public float T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f4391a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r.c f4392b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f4393b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r.c f4394c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Object f4395c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f4397d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f4399e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f4400f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f4402g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final float[] f4404h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final d[] f4406i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final d[] f4408j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f4410k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f4412l0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4390a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f4396d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f4398e = null;
    public final boolean[] f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4401g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4403h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4405i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4407j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4409k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4411l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4413m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4414n = 0;
    public final int[] o = new int[2];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4415p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4416q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4417r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4418s = 0;
    public int t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f4419u = 1.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4420v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f4421w = 1.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f4422x = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f4423y = 0.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4424z = false;
    public boolean B = false;
    public int C = 0;
    public int D = 0;

    public final void A(int i5) {
        this.P[0] = i5;
    }

    public final void B(int i5) {
        this.P[1] = i5;
    }

    public final void C(int i5) {
        this.R = i5;
        int i6 = this.Y;
        if (i5 < i6) {
            this.R = i6;
        }
    }

    public boolean c() {
        return this.f4397d0 != 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x042d A[PHI: r3
  0x042d: PHI (r3v22 int) = (r3v21 int), (r3v26 int), (r3v26 int), (r3v26 int) binds: [B:261:0x041d, B:263:0x0423, B:264:0x0425, B:266:0x0429] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x047c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:330:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(p.c cVar, boolean z5, boolean z6, boolean z7, boolean z8, p.g gVar, p.g gVar2, int i5, boolean z9, c cVar2, c cVar3, int i6, int i7, int i8, int i9, float f, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, int i11, int i12, int i13, float f5, boolean z15) {
        int iMin;
        boolean z16;
        int i14;
        int i15;
        boolean z17;
        int i16;
        boolean z18;
        p.g gVarL;
        c cVarG;
        boolean z19;
        boolean z20;
        c cVar4;
        p.g gVar3;
        int i17;
        p.g gVar4;
        int i18;
        int i19;
        int i20;
        boolean z21;
        boolean z22;
        p.g gVar5;
        int iD;
        boolean z23;
        boolean z24;
        boolean z25;
        d dVar;
        c cVar5;
        p.g gVar6;
        p.g gVar7;
        p.g gVar8;
        p.g gVar9;
        boolean z26;
        int i21;
        int i22;
        d dVar2;
        int i23;
        boolean z27;
        p.g gVar10;
        p.g gVar11;
        p.g gVar12;
        int iMin2;
        boolean z28;
        int i24;
        int i25;
        int i26;
        boolean z29;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z30;
        boolean z31;
        boolean z32;
        p.g gVar13;
        int iD2;
        int i32 = i12;
        int i33 = i13;
        p.g gVarL2 = cVar.l(cVar2);
        p.g gVarL3 = cVar.l(cVar3);
        p.g gVarL4 = cVar.l(cVar2.f);
        p.g gVarL5 = cVar.l(cVar3.f);
        boolean zF = cVar2.f();
        boolean zF2 = cVar3.f();
        boolean zF3 = this.L.f();
        int i34 = zF2 ? (zF ? 1 : 0) + 1 : zF ? 1 : 0;
        if (zF3) {
            i34++;
        }
        int i35 = i34;
        int i36 = z10 ? 3 : i10;
        if (i5 == 0) {
            throw null;
        }
        int i37 = i5 - 1;
        boolean z33 = (i37 == 0 || i37 == 1 || i37 != 2 || i36 == 4) ? false : true;
        if (this.f4397d0 == 8) {
            iMin = 0;
            z33 = false;
        } else {
            iMin = i7;
        }
        if (z15) {
            if (!zF && !zF2 && !zF3) {
                cVar.d(gVarL2, i6);
            } else if (zF && !zF2) {
                z16 = zF3;
                i14 = 8;
                cVar.e(gVarL2, gVarL4, cVar2.d(), 8);
            }
            z16 = zF3;
            i14 = 8;
        } else {
            z16 = zF3;
            i14 = 8;
        }
        if (z33) {
            if (i35 == 2 || z10 || !(i36 == 1 || i36 == 0)) {
                if (i32 == -2) {
                    i32 = iMin;
                }
                if (i33 == -2) {
                    i33 = iMin;
                }
                if (iMin > 0 && i36 != 1) {
                    iMin = 0;
                }
                if (i32 > 0) {
                    cVar.f(gVarL3, gVarL2, i32, 8);
                    iMin = Math.max(iMin, i32);
                }
                if (i33 > 0) {
                    if ((z6 && i36 == 1) ? false : true) {
                        i15 = 8;
                        cVar.g(gVarL3, gVarL2, i33, 8);
                    } else {
                        i15 = 8;
                    }
                    iMin = Math.min(iMin, i33);
                } else {
                    i15 = 8;
                }
                if (i36 == 1) {
                    if (z6) {
                        cVar.e(gVarL3, gVarL2, iMin, i15);
                    } else {
                        cVar.e(gVarL3, gVarL2, iMin, 5);
                        cVar.g(gVarL3, gVarL2, iMin, i15);
                    }
                } else if (i36 == 2) {
                    c.a aVar = c.a.TOP;
                    c.a aVar2 = c.a.BOTTOM;
                    c.a aVar3 = cVar2.f4378e;
                    if (aVar3 == aVar || aVar3 == aVar2) {
                        gVarL = cVar.l(this.Q.g(aVar));
                        cVarG = this.Q.g(aVar2);
                    } else {
                        gVarL = cVar.l(this.Q.g(c.a.LEFT));
                        cVarG = this.Q.g(c.a.RIGHT);
                    }
                    p.g gVarL6 = cVar.l(cVarG);
                    p.b bVarM = cVar.m();
                    b.a aVar4 = bVarM.f4187d;
                    z19 = i35 == true ? 1 : 0;
                    aVar4.d(gVarL3, -1.0f);
                    bVarM.f4187d.d(gVarL2, 1.0f);
                    bVarM.f4187d.d(gVarL6, f5);
                    bVarM.f4187d.d(gVarL, -f5);
                    cVar.c(bVarM);
                    z18 = z8;
                } else {
                    z17 = i35 == true ? 1 : 0;
                    i16 = i32;
                    z18 = true;
                    if (z15 || z12) {
                        boolean z34 = z18;
                        if (z17 < 2 && z6 && z34) {
                            cVar.f(gVarL2, gVar, 0, 8);
                            c cVar6 = this.I;
                            boolean z35 = z5 || cVar6.f == null;
                            if (z5 || (cVar4 = cVar6.f) == null) {
                                z20 = z35;
                            } else {
                                d dVar3 = cVar4.f4377d;
                                if (dVar3.T != 0.0f) {
                                    int[] iArr = dVar3.P;
                                    z20 = iArr[0] == 3 && iArr[1] == 3;
                                }
                            }
                            if (z20) {
                                cVar.f(gVar2, gVarL3, 0, 8);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if ((zF || zF2 || z16) && (!zF || zF2)) {
                        if (zF || !zF2) {
                            gVar3 = gVarL5;
                            if (zF && zF2) {
                                d dVar4 = cVar2.f.f4377d;
                                d dVar5 = cVar3.f.f4377d;
                                d dVar6 = this.Q;
                                int i38 = 6;
                                if (z33) {
                                    if (i36 == 0) {
                                        if (i33 != 0 || i16 != 0) {
                                            i30 = 5;
                                            i31 = 5;
                                            z30 = true;
                                            z31 = true;
                                            z32 = false;
                                        } else if (gVarL4.f && gVar3.f) {
                                            cVar.e(gVarL2, gVarL4, cVar2.d(), 8);
                                            cVar.e(gVarL3, gVar3, -cVar3.d(), 8);
                                            return;
                                        } else {
                                            i30 = 8;
                                            i31 = 8;
                                            z30 = false;
                                            z31 = false;
                                            z32 = true;
                                        }
                                        if ((dVar4 instanceof a) || (dVar5 instanceof a)) {
                                            i17 = i36;
                                            z22 = z31;
                                            z23 = z32;
                                            i18 = 6;
                                            gVar4 = gVar2;
                                            i20 = i30;
                                            z21 = z30;
                                            i19 = 4;
                                            if (z21 && gVarL4 == gVar3 && dVar4 != dVar6) {
                                                z25 = false;
                                                z24 = false;
                                            } else {
                                                z24 = z21;
                                                z25 = true;
                                            }
                                            if (z22) {
                                                dVar = dVar5;
                                                cVar5 = cVar3;
                                                gVar6 = gVar3;
                                                gVar7 = gVarL4;
                                                gVar8 = gVarL3;
                                                gVar9 = gVarL2;
                                                z26 = z18;
                                                i21 = i16;
                                                i22 = 8;
                                                dVar2 = dVar4;
                                                i23 = i20;
                                                z27 = z6;
                                            } else {
                                                if (z33 || z11 || z13 || gVarL4 != gVar || gVar3 != gVar4) {
                                                    i23 = i20;
                                                    z29 = z25;
                                                    z27 = z6;
                                                    i27 = i18;
                                                } else {
                                                    z27 = false;
                                                    i27 = 8;
                                                    i23 = 8;
                                                    z29 = false;
                                                }
                                                dVar = dVar5;
                                                cVar5 = cVar3;
                                                z26 = z18;
                                                dVar2 = dVar4;
                                                i21 = i16;
                                                gVar6 = gVar3;
                                                i22 = 8;
                                                gVar7 = gVarL4;
                                                gVar8 = gVarL3;
                                                gVar9 = gVarL2;
                                                cVar.b(gVarL2, gVarL4, cVar2.d(), f, gVar3, gVarL3, cVar3.d(), i27);
                                                z25 = z29;
                                            }
                                            if (this.f4397d0 == i22) {
                                                HashSet<c> hashSet = cVar5.f4374a;
                                                if (!(hashSet != null && hashSet.size() > 0)) {
                                                    return;
                                                }
                                            }
                                            gVar10 = gVar6;
                                            p.g gVar14 = gVar7;
                                            if (z24) {
                                                gVar11 = gVar8;
                                                gVar12 = gVar9;
                                            } else {
                                                int i39 = (!z27 || gVar14 == gVar10 || z33 || !((dVar2 instanceof a) || (dVar instanceof a))) ? i23 : 6;
                                                gVar12 = gVar9;
                                                cVar.f(gVar12, gVar14, cVar2.d(), i39);
                                                gVar11 = gVar8;
                                                cVar.g(gVar11, gVar10, -cVar3.d(), i39);
                                                i23 = i39;
                                            }
                                            if (z27 || !z14 || (dVar2 instanceof a) || (dVar instanceof a)) {
                                                iMin2 = i19;
                                                z28 = z25;
                                                i24 = i23;
                                            } else {
                                                iMin2 = 6;
                                                i24 = 6;
                                                z28 = true;
                                            }
                                            if (z28) {
                                                if (z23 && (!z13 || z7)) {
                                                    if (dVar2 != dVar6 && dVar != dVar6) {
                                                        i38 = iMin2;
                                                    }
                                                    if ((dVar2 instanceof f) || (dVar instanceof f)) {
                                                        i38 = 5;
                                                    }
                                                    if ((dVar2 instanceof a) || (dVar instanceof a)) {
                                                        i38 = 5;
                                                    }
                                                    iMin2 = Math.max(z13 ? 5 : i38, iMin2);
                                                }
                                                if (z27) {
                                                    iMin2 = Math.min(i24, iMin2);
                                                    int i40 = (z10 && !z13 && (dVar2 == dVar6 || dVar == dVar6)) ? 4 : iMin2;
                                                    cVar.e(gVar12, gVar14, cVar2.d(), i40);
                                                    cVar.e(gVar11, gVar10, -cVar3.d(), i40);
                                                }
                                            }
                                            if (z27) {
                                                i25 = 5;
                                                i26 = 8;
                                            } else {
                                                i26 = 8;
                                                int iD3 = gVar == gVar14 ? cVar2.d() : 0;
                                                if (gVar14 != gVar) {
                                                    i25 = 5;
                                                    cVar.f(gVar12, gVar, iD3, 5);
                                                } else {
                                                    i25 = 5;
                                                }
                                            }
                                            if (z27 && z33 && i8 == 0 && i21 == 0) {
                                                if (z33 || i17 != 3) {
                                                    cVar.f(gVar11, gVar12, 0, i25);
                                                } else {
                                                    cVar.f(gVar11, gVar12, 0, i26);
                                                }
                                            }
                                        } else {
                                            z22 = z31;
                                            z23 = z32;
                                            i18 = 6;
                                            i20 = i30;
                                            z21 = z30;
                                            i19 = i31;
                                            i17 = i36;
                                            gVar4 = gVar2;
                                            if (z21) {
                                                z24 = z21;
                                                z25 = true;
                                                if (z22) {
                                                }
                                                if (this.f4397d0 == i22) {
                                                }
                                                gVar10 = gVar6;
                                                p.g gVar142 = gVar7;
                                                if (z24) {
                                                }
                                                if (z27) {
                                                    iMin2 = i19;
                                                    z28 = z25;
                                                    i24 = i23;
                                                    if (z28) {
                                                    }
                                                    if (z27) {
                                                    }
                                                    if (z27) {
                                                        if (z33) {
                                                            cVar.f(gVar11, gVar12, 0, i25);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (i36 == 1) {
                                            i17 = i36;
                                            i18 = 6;
                                            i19 = 4;
                                            i20 = 8;
                                            z21 = true;
                                            z22 = true;
                                            z23 = false;
                                        } else if (i36 == 3) {
                                            i17 = i36;
                                            if (this.f4420v == -1) {
                                                gVar4 = gVar2;
                                                i18 = z13 ? z6 ? 5 : 4 : 8;
                                                i19 = 5;
                                                i20 = 8;
                                            } else if (z10) {
                                                if (i11 == 2 || i11 == 1) {
                                                    i28 = 5;
                                                    i29 = 4;
                                                } else {
                                                    i28 = 8;
                                                    i29 = 5;
                                                }
                                                i20 = i28;
                                                i19 = i29;
                                                i18 = 6;
                                                z21 = true;
                                                z22 = true;
                                                z23 = true;
                                            } else {
                                                if (i33 > 0) {
                                                    gVar4 = gVar2;
                                                    i18 = 6;
                                                    i19 = 5;
                                                } else if (i33 != 0 || i16 != 0) {
                                                    gVar4 = gVar2;
                                                    i18 = 6;
                                                    i19 = 4;
                                                } else if (z13) {
                                                    gVar4 = gVar2;
                                                    i20 = (dVar4 == dVar6 || dVar5 == dVar6) ? 5 : 4;
                                                    i18 = 6;
                                                    i19 = 4;
                                                } else {
                                                    gVar4 = gVar2;
                                                    i18 = 6;
                                                    i19 = 8;
                                                }
                                                i20 = 5;
                                            }
                                            z21 = true;
                                            z22 = true;
                                            z23 = true;
                                            if (z21) {
                                            }
                                        } else {
                                            i17 = i36;
                                            gVar4 = gVar2;
                                            i18 = 6;
                                            i19 = 4;
                                            i20 = 5;
                                            z21 = false;
                                            z22 = false;
                                        }
                                        gVar4 = gVar2;
                                        if (z21) {
                                        }
                                    }
                                    if (z27 || !z26) {
                                        return;
                                    }
                                    if (cVar5.f != null) {
                                        iD2 = cVar3.d();
                                        gVar13 = gVar2;
                                    } else {
                                        gVar13 = gVar2;
                                        iD2 = 0;
                                    }
                                    if (gVar10 != gVar13) {
                                        cVar.f(gVar13, gVar11, iD2, i25);
                                        return;
                                    }
                                    return;
                                }
                                i17 = i36;
                                if (gVarL4.f && gVar3.f) {
                                    cVar.b(gVarL2, gVarL4, cVar2.d(), f, gVar3, gVarL3, cVar3.d(), 8);
                                    if (z6 && z18) {
                                        if (cVar3.f != null) {
                                            iD = cVar3.d();
                                            gVar5 = gVar2;
                                        } else {
                                            gVar5 = gVar2;
                                            iD = 0;
                                        }
                                        if (gVar3 != gVar5) {
                                            cVar.f(gVar5, gVarL3, iD, 5);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                gVar4 = gVar2;
                                i18 = 6;
                                i19 = 4;
                                i20 = 5;
                                z21 = true;
                                z22 = true;
                                z23 = false;
                                if (z21) {
                                }
                                if (z27) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        } else {
                            gVar3 = gVarL5;
                            cVar.e(gVarL3, gVar3, -cVar3.d(), 8);
                            if (z6) {
                                i25 = 5;
                                cVar.f(gVarL2, gVar, 0, 5);
                                cVar5 = cVar3;
                                gVar10 = gVar3;
                                gVar11 = gVarL3;
                                z26 = z18;
                                z27 = z6;
                                if (z27) {
                                }
                            }
                        }
                        cVar5 = cVar3;
                        gVar10 = gVar3;
                        gVar11 = gVarL3;
                        z26 = z18;
                    } else {
                        cVar5 = cVar3;
                        gVar11 = gVarL3;
                        z26 = z18;
                        gVar10 = gVarL5;
                    }
                    i25 = 5;
                    z27 = z6;
                    if (z27) {
                    }
                }
            } else {
                int iMax = Math.max(i32, iMin);
                if (i33 > 0) {
                    iMax = Math.min(i33, iMax);
                }
                cVar.e(gVarL3, gVarL2, iMax, 8);
                z18 = z8;
                z19 = i35 == true ? 1 : 0;
            }
            i16 = i32;
            z33 = false;
            z17 = z19;
            if (z15) {
            }
            boolean z342 = z18;
            if (z17 < 2) {
                return;
            } else {
                return;
            }
        }
        if (z9) {
            cVar.e(gVarL3, gVarL2, 0, 3);
            if (i8 > 0) {
                cVar.f(gVarL3, gVarL2, i8, i14);
            }
            if (i9 < Integer.MAX_VALUE) {
                cVar.g(gVarL3, gVarL2, i9, i14);
            }
        } else {
            cVar.e(gVarL3, gVarL2, iMin, i14);
        }
        z18 = z8;
        z17 = i35 == true ? 1 : 0;
        i16 = i32;
        if (z15) {
        }
        boolean z3422 = z18;
        if (z17 < 2) {
        }
    }

    public final void e(p.c cVar) {
        cVar.l(this.E);
        cVar.l(this.F);
        cVar.l(this.G);
        cVar.l(this.H);
        if (this.X > 0) {
            cVar.l(this.I);
        }
    }

    public final void f() {
        if (this.f4396d == null) {
            this.f4396d = new l(this);
        }
        if (this.f4398e == null) {
            this.f4398e = new n(this);
        }
    }

    public c g(c.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.E;
            case 2:
                return this.F;
            case 3:
                return this.G;
            case 4:
                return this.H;
            case 5:
                return this.I;
            case 6:
                return this.L;
            case 7:
                return this.J;
            case 8:
                return this.K;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public final int h(int i5) {
        int[] iArr = this.P;
        if (i5 == 0) {
            return iArr[0];
        }
        if (i5 == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int i() {
        if (this.f4397d0 == 8) {
            return 0;
        }
        return this.S;
    }

    public final d j(int i5) {
        c cVar;
        c cVar2;
        if (i5 != 0) {
            if (i5 == 1 && (cVar2 = (cVar = this.H).f) != null && cVar2.f == cVar) {
                return cVar2.f4377d;
            }
            return null;
        }
        c cVar3 = this.G;
        c cVar4 = cVar3.f;
        if (cVar4 == null || cVar4.f != cVar3) {
            return null;
        }
        return cVar4.f4377d;
    }

    public final int k() {
        if (this.f4397d0 == 8) {
            return 0;
        }
        return this.R;
    }

    public final int l() {
        d dVar = this.Q;
        return (dVar == null || !(dVar instanceof e)) ? this.V : ((e) dVar).f4428s0 + this.V;
    }

    public final int m() {
        d dVar = this.Q;
        return (dVar == null || !(dVar instanceof e)) ? this.W : ((e) dVar).f4429t0 + this.W;
    }

    public final boolean n(int i5) {
        if (i5 == 0) {
            return (this.E.f != null ? 1 : 0) + (this.G.f != null ? 1 : 0) < 2;
        }
        return ((this.F.f != null ? 1 : 0) + (this.H.f != null ? 1 : 0)) + (this.I.f != null ? 1 : 0) < 2;
    }

    public final void o(c.a aVar, d dVar, c.a aVar2, int i5, int i6) {
        g(aVar).a(dVar.g(aVar2), i5, i6);
    }

    public final boolean p(int i5) {
        c cVar;
        c cVar2;
        int i6 = i5 * 2;
        c[] cVarArr = this.M;
        c cVar3 = cVarArr[i6];
        c cVar4 = cVar3.f;
        return (cVar4 == null || cVar4.f == cVar3 || (cVar2 = (cVar = cVarArr[i6 + 1]).f) == null || cVar2.f != cVar) ? false : true;
    }

    public final boolean q() {
        c cVar = this.E;
        c cVar2 = cVar.f;
        if (cVar2 != null && cVar2.f == cVar) {
            return true;
        }
        c cVar3 = this.G;
        c cVar4 = cVar3.f;
        return cVar4 != null && cVar4.f == cVar3;
    }

    public final boolean r() {
        c cVar = this.F;
        c cVar2 = cVar.f;
        if (cVar2 != null && cVar2.f == cVar) {
            return true;
        }
        c cVar3 = this.H;
        c cVar4 = cVar3.f;
        return cVar4 != null && cVar4.f == cVar3;
    }

    public final boolean s() {
        return this.f4401g && this.f4397d0 != 8;
    }

    public void v() {
        this.E.g();
        this.F.g();
        this.G.g();
        this.H.g();
        this.I.g();
        this.J.g();
        this.K.g();
        this.L.g();
        this.Q = null;
        this.f4423y = 0.0f;
        this.R = 0;
        this.S = 0;
        this.T = 0.0f;
        this.U = -1;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.f4391a0 = 0.5f;
        this.f4393b0 = 0.5f;
        int[] iArr = this.P;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f4395c0 = null;
        this.f4397d0 = 0;
        this.f4400f0 = 0;
        this.f4402g0 = 0;
        float[] fArr = this.f4404h0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f4409k = -1;
        this.f4411l = -1;
        int[] iArr2 = this.f4422x;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.f4413m = 0;
        this.f4414n = 0;
        this.f4417r = 1.0f;
        this.f4419u = 1.0f;
        this.f4416q = Integer.MAX_VALUE;
        this.t = Integer.MAX_VALUE;
        this.f4415p = 0;
        this.f4418s = 0;
        this.f4420v = -1;
        this.f4421w = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.B = false;
        boolean[] zArr2 = this.O;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f4401g = true;
    }

    public void w(u.a aVar) {
        this.E.h();
        this.F.h();
        this.G.h();
        this.H.h();
        this.I.h();
        this.L.h();
        this.J.h();
        this.K.h();
    }

    public final void x(int i5, int i6) {
        this.E.i(i5);
        this.G.i(i6);
        this.V = i5;
        this.R = i6 - i5;
        this.f4405i = true;
    }

    public final void y(int i5, int i6) {
        this.F.i(i5);
        this.H.i(i6);
        this.W = i5;
        this.S = i6 - i5;
        if (this.f4424z) {
            this.I.i(i5 + this.X);
        }
        this.f4407j = true;
    }

    public final void z(int i5) {
        this.S = i5;
        int i6 = this.Z;
        if (i5 < i6) {
            this.S = i6;
        }
    }

    public d() {
        c cVar = new c(this, c.a.LEFT);
        this.E = cVar;
        c cVar2 = new c(this, c.a.TOP);
        this.F = cVar2;
        c cVar3 = new c(this, c.a.RIGHT);
        this.G = cVar3;
        c cVar4 = new c(this, c.a.BOTTOM);
        this.H = cVar4;
        c cVar5 = new c(this, c.a.BASELINE);
        this.I = cVar5;
        c cVar6 = new c(this, c.a.CENTER_X);
        this.J = cVar6;
        c cVar7 = new c(this, c.a.CENTER_Y);
        this.K = cVar7;
        c cVar8 = new c(this, c.a.CENTER);
        this.L = cVar8;
        this.M = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar8};
        ArrayList<c> arrayList = new ArrayList<>();
        this.N = arrayList;
        this.O = new boolean[2];
        this.P = new int[]{1, 1};
        this.Q = null;
        this.R = 0;
        this.S = 0;
        this.T = 0.0f;
        this.U = -1;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.f4391a0 = 0.5f;
        this.f4393b0 = 0.5f;
        this.f4397d0 = 0;
        this.f4399e0 = null;
        this.f4400f0 = 0;
        this.f4402g0 = 0;
        this.f4404h0 = new float[]{-1.0f, -1.0f};
        this.f4406i0 = new d[]{null, null};
        this.f4408j0 = new d[]{null, null};
        this.f4410k0 = -1;
        this.f4412l0 = -1;
        arrayList.add(cVar);
        arrayList.add(cVar2);
        arrayList.add(cVar3);
        arrayList.add(cVar4);
        arrayList.add(cVar6);
        arrayList.add(cVar7);
        arrayList.add(cVar8);
        arrayList.add(cVar5);
    }

    public void D(boolean z5, boolean z6) {
        int i5;
        int i6;
        l lVar = this.f4396d;
        boolean z7 = z5 & lVar.f4731g;
        n nVar = this.f4398e;
        boolean z8 = z6 & nVar.f4731g;
        int i7 = lVar.f4732h.f4708g;
        int i8 = nVar.f4732h.f4708g;
        int i9 = lVar.f4733i.f4708g;
        int i10 = nVar.f4733i.f4708g;
        int i11 = i10 - i8;
        if (i9 - i7 < 0 || i11 < 0 || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE) {
            i9 = 0;
            i10 = 0;
            i7 = 0;
            i8 = 0;
        }
        int i12 = i9 - i7;
        int i13 = i10 - i8;
        if (z7) {
            this.V = i7;
        }
        if (z8) {
            this.W = i8;
        }
        if (this.f4397d0 == 8) {
            this.R = 0;
            this.S = 0;
            return;
        }
        int[] iArr = this.P;
        if (z7) {
            if (iArr[0] == 1 && i12 < (i6 = this.R)) {
                i12 = i6;
            }
            this.R = i12;
            int i14 = this.Y;
            if (i12 < i14) {
                this.R = i14;
            }
        }
        if (z8) {
            if (iArr[1] == 1 && i13 < (i5 = this.S)) {
                i13 = i5;
            }
            this.S = i13;
            int i15 = this.Z;
            if (i13 < i15) {
                this.S = i15;
            }
        }
    }

    public final void a(e eVar, p.c cVar, HashSet<d> hashSet, int i5, boolean z5) {
        if (z5) {
            if (!hashSet.contains(this)) {
                return;
            }
            c.a.r(eVar, cVar, this);
            hashSet.remove(this);
            b(cVar, eVar.L(64));
        }
        if (i5 == 0) {
            HashSet<c> hashSet2 = this.E.f4374a;
            if (hashSet2 != null) {
                Iterator<c> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().f4377d.a(eVar, cVar, hashSet, i5, true);
                }
            }
            HashSet<c> hashSet3 = this.G.f4374a;
            if (hashSet3 != null) {
                Iterator<c> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().f4377d.a(eVar, cVar, hashSet, i5, true);
                }
                return;
            }
            return;
        }
        HashSet<c> hashSet4 = this.F.f4374a;
        if (hashSet4 != null) {
            Iterator<c> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().f4377d.a(eVar, cVar, hashSet, i5, true);
            }
        }
        HashSet<c> hashSet5 = this.H.f4374a;
        if (hashSet5 != null) {
            Iterator<c> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().f4377d.a(eVar, cVar, hashSet, i5, true);
            }
        }
        HashSet<c> hashSet6 = this.I.f4374a;
        if (hashSet6 != null) {
            Iterator<c> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().f4377d.a(eVar, cVar, hashSet, i5, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(p.c cVar, boolean z5) {
        boolean z6;
        boolean z7;
        boolean[] zArr;
        boolean z8;
        d dVar;
        d dVar2;
        c cVar2;
        boolean z9;
        boolean z10;
        int i5;
        int i6;
        int i7;
        boolean z11;
        int i8;
        char c6;
        boolean z12;
        c cVar3;
        int i9;
        int[] iArr;
        c cVar4;
        int[] iArr2;
        c cVar5;
        c cVar6;
        p.g gVar;
        p.g gVar2;
        p.g gVar3;
        p.g gVar4;
        int[] iArr3;
        int i10;
        int i11;
        char c7;
        d dVar3;
        p.c cVar7;
        p.g gVar5;
        p.g gVar6;
        p.g gVar7;
        boolean z13;
        p.g gVar8;
        p.g gVar9;
        p.g gVar10;
        p.g gVar11;
        p.g gVar12;
        p.g gVar13;
        boolean z14;
        l lVar;
        int i12;
        int i13;
        int i14;
        boolean zQ;
        boolean zR;
        boolean z15;
        l lVar2;
        n nVar;
        boolean z16;
        boolean z17;
        c cVar8 = this.E;
        p.g gVarL = cVar.l(cVar8);
        c cVar9 = this.G;
        p.g gVarL2 = cVar.l(cVar9);
        c cVar10 = this.F;
        p.g gVarL3 = cVar.l(cVar10);
        c cVar11 = this.H;
        p.g gVarL4 = cVar.l(cVar11);
        c cVar12 = this.I;
        p.g gVarL5 = cVar.l(cVar12);
        d dVar4 = this.Q;
        int i15 = 0;
        if (dVar4 != null) {
            int[] iArr4 = dVar4.P;
            boolean z18 = iArr4[0] == 2;
            z6 = iArr4[1] == 2;
            z7 = z18;
        } else {
            z6 = false;
            z7 = false;
        }
        int i16 = this.f4397d0;
        boolean[] zArr2 = this.O;
        if (i16 == 8) {
            ArrayList<c> arrayList = this.N;
            int size = arrayList.size();
            while (true) {
                if (i15 >= size) {
                    z17 = false;
                    break;
                }
                ArrayList<c> arrayList2 = arrayList;
                HashSet<c> hashSet = arrayList.get(i15).f4374a;
                if (hashSet != null && hashSet.size() > 0) {
                    z17 = true;
                    break;
                } else {
                    i15++;
                    arrayList = arrayList2;
                }
            }
            if (!z17 && !zArr2[0] && !zArr2[1]) {
                return;
            }
        }
        boolean z19 = this.f4405i;
        if (z19 || this.f4407j) {
            boolean z20 = this.f4403h;
            if (z19) {
                cVar.d(gVarL, this.V);
                cVar.d(gVarL2, this.V + this.R);
                if (!z7 || (dVar2 = this.Q) == null) {
                    zArr = zArr2;
                } else if (z20) {
                    e eVar = (e) dVar2;
                    eVar.I(cVar8);
                    WeakReference<c> weakReference = eVar.E0;
                    if (weakReference == null || weakReference.get() == null) {
                        zArr = zArr2;
                    } else {
                        zArr = zArr2;
                        if (cVar9.c() > eVar.E0.get().c()) {
                        }
                    }
                    eVar.E0 = new WeakReference<>(cVar9);
                } else {
                    zArr = zArr2;
                    cVar.f(cVar.l(dVar2.G), gVarL2, 0, 5);
                }
                if (this.f4407j) {
                    cVar.d(gVarL3, this.W);
                    cVar.d(gVarL4, this.W + this.S);
                    HashSet<c> hashSet2 = cVar12.f4374a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        cVar.d(gVarL5, this.W + this.X);
                    }
                    if (!z6 || (dVar = this.Q) == null) {
                        z8 = false;
                        if (this.f4405i && this.f4407j) {
                            this.f4405i = z8;
                            this.f4407j = z8;
                            return;
                        }
                    } else if (z20) {
                        e eVar2 = (e) dVar;
                        eVar2.I(cVar10);
                        WeakReference<c> weakReference2 = eVar2.D0;
                        if (weakReference2 == null || weakReference2.get() == null || cVar11.c() > eVar2.D0.get().c()) {
                            eVar2.D0 = new WeakReference<>(cVar11);
                        }
                        z8 = false;
                        if (this.f4405i) {
                            this.f4405i = z8;
                            this.f4407j = z8;
                            return;
                        }
                    } else {
                        z8 = false;
                        cVar.f(cVar.l(dVar.H), gVarL4, 0, 5);
                        if (this.f4405i) {
                        }
                    }
                }
            }
        } else {
            zArr = zArr2;
        }
        boolean[] zArr3 = this.f;
        if (!z5 || (lVar2 = this.f4396d) == null || (nVar = this.f4398e) == null) {
            cVar2 = cVar12;
        } else {
            r.f fVar = lVar2.f4732h;
            cVar2 = cVar12;
            if (fVar.f4711j && lVar2.f4733i.f4711j && nVar.f4732h.f4711j && nVar.f4733i.f4711j) {
                cVar.d(gVarL, fVar.f4708g);
                cVar.d(gVarL2, this.f4396d.f4733i.f4708g);
                cVar.d(gVarL3, this.f4398e.f4732h.f4708g);
                cVar.d(gVarL4, this.f4398e.f4733i.f4708g);
                cVar.d(gVarL5, this.f4398e.f4719k.f4708g);
                if (this.Q == null) {
                    z16 = false;
                } else {
                    if (z7 && zArr3[0] && !q()) {
                        cVar.f(cVar.l(this.Q.G), gVarL2, 0, 8);
                    }
                    if (z6 && zArr3[1] && !r()) {
                        z16 = false;
                        cVar.f(cVar.l(this.Q.H), gVarL4, 0, 8);
                    }
                }
                this.f4405i = z16;
                this.f4407j = z16;
                return;
            }
        }
        if (this.Q != null) {
            if (p(0)) {
                ((e) this.Q).G(this, 0);
                zQ = true;
            } else {
                zQ = q();
            }
            if (p(1)) {
                ((e) this.Q).G(this, 1);
                zR = true;
            } else {
                zR = r();
            }
            if (!zQ && z7 && this.f4397d0 != 8 && cVar8.f == null && cVar9.f == null) {
                z15 = zQ;
                cVar.f(cVar.l(this.Q.G), gVarL2, 0, 1);
            } else {
                z15 = zQ;
            }
            if (!zR && z6 && this.f4397d0 != 8 && cVar10.f == null && cVar11.f == null && cVar2 == null) {
                cVar.f(cVar.l(this.Q.H), gVarL4, 0, 1);
            }
            z9 = zR;
            z10 = z15;
        } else {
            z9 = false;
            z10 = false;
        }
        int i17 = this.R;
        int i18 = this.Y;
        if (i17 >= i18) {
            i18 = i17;
        }
        int i19 = this.S;
        int i20 = this.Z;
        if (i19 >= i20) {
            i20 = i19;
        }
        int[] iArr5 = this.P;
        int i21 = i18;
        int i22 = iArr5[0];
        boolean z21 = i22 != 3;
        int i23 = iArr5[1];
        boolean z22 = i23 != 3;
        int i24 = this.U;
        this.f4420v = i24;
        int i25 = i20;
        float f = this.T;
        this.f4421w = f;
        int i26 = this.f4413m;
        p.g gVar14 = gVarL2;
        int i27 = this.f4414n;
        if (f <= 0.0f || this.f4397d0 == 8) {
            i5 = i26;
            i6 = i27;
            i7 = i21;
            z11 = false;
        } else {
            if (i22 == 3 && i26 == 0) {
                i26 = 3;
            }
            if (i23 == 3 && i27 == 0) {
                i27 = 3;
            }
            if (i22 == 3 && i23 == 3 && i26 == 3 && i27 == 3) {
                if (i24 == -1) {
                    if (z21 && !z22) {
                        this.f4420v = 0;
                    } else if (!z21 && z22) {
                        this.f4420v = 1;
                        if (i24 == -1) {
                            this.f4421w = 1.0f / f;
                        }
                    }
                }
                if (this.f4420v != 0 || (cVar10.f() && cVar11.f())) {
                    i14 = (this.f4420v == 1 && !(cVar8.f() && cVar9.f())) ? 0 : 1;
                    if (this.f4420v == -1 && (!cVar10.f() || !cVar11.f() || !cVar8.f() || !cVar9.f())) {
                        if (!cVar10.f() && cVar11.f()) {
                            this.f4420v = 0;
                        } else if (cVar8.f() && cVar9.f()) {
                            this.f4421w = 1.0f / this.f4421w;
                            this.f4420v = 1;
                        }
                    }
                    if (this.f4420v == -1) {
                        int i28 = this.f4415p;
                        if (i28 > 0 && this.f4418s == 0) {
                            this.f4420v = 0;
                        } else if (i28 == 0 && this.f4418s > 0) {
                            this.f4421w = 1.0f / this.f4421w;
                            this.f4420v = 1;
                        }
                    }
                }
                this.f4420v = i14;
                if (this.f4420v == -1) {
                    if (!cVar10.f()) {
                        if (cVar8.f()) {
                            this.f4421w = 1.0f / this.f4421w;
                            this.f4420v = 1;
                        }
                    }
                }
                if (this.f4420v == -1) {
                }
            } else if (i22 == 3 && i26 == 3) {
                this.f4420v = 0;
                i7 = (int) (f * i19);
                if (i23 != 3) {
                    i6 = i27;
                    z11 = false;
                    i5 = 4;
                } else {
                    i13 = i25;
                    i5 = i26;
                    i25 = i13;
                    i6 = i27;
                    z11 = true;
                }
            } else {
                if (i23 == 3 && i27 == 3) {
                    this.f4420v = 1;
                    if (i24 == -1) {
                        this.f4421w = 1.0f / f;
                    }
                    i13 = (int) (this.f4421w * i17);
                    if (i22 != 3) {
                        i5 = i26;
                        i25 = i13;
                        i7 = i21;
                        z11 = false;
                        i6 = 4;
                    }
                }
                i7 = i21;
                i5 = i26;
                i25 = i13;
                i6 = i27;
                z11 = true;
            }
            i13 = i25;
            i7 = i21;
            i5 = i26;
            i25 = i13;
            i6 = i27;
            z11 = true;
        }
        int[] iArr6 = this.o;
        iArr6[0] = i5;
        iArr6[1] = i6;
        if (z11) {
            int i29 = this.f4420v;
            i8 = -1;
            boolean z23 = i29 == 0 || i29 == -1;
            if (z11 || !((i12 = this.f4420v) == 1 || i12 == i8)) {
                c6 = 0;
                z12 = false;
            } else {
                c6 = 0;
                z12 = true;
            }
            boolean z24 = iArr5[c6] != 2 && (this instanceof e);
            int i30 = !z24 ? 0 : i7;
            cVar3 = this.L;
            boolean z25 = !cVar3.f();
            boolean z26 = zArr[0];
            boolean z27 = zArr[1];
            i9 = this.f4409k;
            iArr = this.f4422x;
            if (i9 != 2 || this.f4405i) {
                cVar4 = cVar11;
                iArr2 = iArr;
                cVar5 = cVar3;
                cVar6 = cVar2;
                gVar = gVarL3;
                gVar2 = gVarL4;
                gVar3 = gVarL5;
                gVar4 = gVarL;
                iArr3 = iArr5;
            } else {
                if (z5 && (lVar = this.f4396d) != null) {
                    r.f fVar2 = lVar.f4732h;
                    if (fVar2.f4711j && lVar.f4733i.f4711j) {
                        if (z5) {
                            cVar.d(gVarL, fVar2.f4708g);
                            cVar.d(gVar14, this.f4396d.f4733i.f4708g);
                            if (this.Q != null && z7 && zArr3[0] && !q()) {
                                cVar.f(cVar.l(this.Q.G), gVar14, 0, 8);
                            }
                            gVar14 = gVar14;
                            gVar4 = gVarL;
                            cVar4 = cVar11;
                            iArr2 = iArr;
                            cVar5 = cVar3;
                            cVar6 = cVar2;
                            gVar = gVarL3;
                            gVar2 = gVarL4;
                            gVar3 = gVarL5;
                            iArr3 = iArr5;
                        } else {
                            cVar4 = cVar11;
                            iArr2 = iArr;
                            cVar5 = cVar3;
                            cVar6 = cVar2;
                            gVar = gVarL3;
                            gVar2 = gVarL4;
                            gVar3 = gVarL5;
                            gVar4 = gVarL;
                            iArr3 = iArr5;
                        }
                    }
                }
                d dVar5 = this.Q;
                p.g gVarL6 = dVar5 != null ? cVar.l(dVar5.G) : null;
                d dVar6 = this.Q;
                gVar3 = gVarL5;
                cVar6 = cVar2;
                gVar2 = gVarL4;
                cVar4 = cVar11;
                iArr3 = iArr5;
                gVar = gVarL3;
                iArr2 = iArr;
                gVar14 = gVar14;
                gVar4 = gVarL;
                cVar5 = cVar3;
                d(cVar, true, z7, z6, zArr3[0], dVar6 != null ? cVar.l(dVar6.E) : null, gVarL6, iArr5[0], z24, this.E, this.G, this.V, i30, this.Y, iArr[0], this.f4391a0, z23, iArr5[1] == 3, z10, z9, z26, i5, i6, this.f4415p, this.f4416q, this.f4417r, z25);
            }
            if (z5) {
                i10 = 8;
                i11 = 0;
                c7 = 1;
                dVar3 = this;
                cVar7 = cVar;
                gVar5 = gVar3;
                gVar6 = gVar2;
                gVar7 = gVar;
            } else {
                dVar3 = this;
                n nVar2 = dVar3.f4398e;
                if (nVar2 != null) {
                    r.f fVar3 = nVar2.f4732h;
                    if (fVar3.f4711j && nVar2.f4733i.f4711j) {
                        cVar7 = cVar;
                        gVar7 = gVar;
                        cVar7.d(gVar7, fVar3.f4708g);
                        gVar6 = gVar2;
                        cVar7.d(gVar6, dVar3.f4398e.f4733i.f4708g);
                        gVar5 = gVar3;
                        cVar7.d(gVar5, dVar3.f4398e.f4719k.f4708g);
                        d dVar7 = dVar3.Q;
                        if (dVar7 == null || z9 || !z6) {
                            i10 = 8;
                            i11 = 0;
                            c7 = 1;
                        } else {
                            c7 = 1;
                            if (zArr3[1]) {
                                i10 = 8;
                                i11 = 0;
                                cVar7.f(cVar7.l(dVar7.H), gVar6, 0, 8);
                            } else {
                                i10 = 8;
                                i11 = 0;
                            }
                        }
                        z13 = false;
                        if (!(dVar3.f4411l == 2 ? false : z13) || dVar3.f4407j) {
                            gVar8 = gVar6;
                            gVar9 = gVar7;
                        } else {
                            boolean z28 = iArr3[c7] == 2 && (dVar3 instanceof e);
                            if (z28) {
                                i25 = 0;
                            }
                            d dVar8 = dVar3.Q;
                            p.g gVarL7 = dVar8 != null ? cVar7.l(dVar8.H) : null;
                            d dVar9 = dVar3.Q;
                            p.g gVarL8 = dVar9 != null ? cVar7.l(dVar9.F) : null;
                            int i31 = dVar3.X;
                            if (i31 > 0 || dVar3.f4397d0 == i10) {
                                c cVar13 = cVar6;
                                if (cVar13.f != null) {
                                    cVar7.e(gVar5, gVar7, i31, i10);
                                    cVar7.e(gVar5, cVar7.l(cVar13.f), i11, i10);
                                    if (z6) {
                                        cVar7.f(gVarL7, cVar7.l(cVar4), i11, 5);
                                    }
                                    z14 = false;
                                    boolean z29 = z6;
                                    boolean z30 = z7;
                                    gVar8 = gVar6;
                                    gVar9 = gVar7;
                                    d(cVar, false, z29, z30, zArr3[c7], gVarL8, gVarL7, iArr3[c7], z28, dVar3.F, dVar3.H, dVar3.W, i25, dVar3.Z, iArr2[c7], dVar3.f4393b0, z12, iArr3[i11] == 3, z9, z10, z27, i6, i5, dVar3.f4418s, dVar3.t, dVar3.f4419u, z14);
                                } else {
                                    if (dVar3.f4397d0 == i10) {
                                        cVar7.e(gVar5, gVar7, i11, i10);
                                    } else {
                                        cVar7.e(gVar5, gVar7, i31, i10);
                                    }
                                    z14 = z25;
                                    boolean z292 = z6;
                                    boolean z302 = z7;
                                    gVar8 = gVar6;
                                    gVar9 = gVar7;
                                    d(cVar, false, z292, z302, zArr3[c7], gVarL8, gVarL7, iArr3[c7], z28, dVar3.F, dVar3.H, dVar3.W, i25, dVar3.Z, iArr2[c7], dVar3.f4393b0, z12, iArr3[i11] == 3, z9, z10, z27, i6, i5, dVar3.f4418s, dVar3.t, dVar3.f4419u, z14);
                                }
                            } else {
                                z14 = z25;
                                boolean z2922 = z6;
                                boolean z3022 = z7;
                                gVar8 = gVar6;
                                gVar9 = gVar7;
                                d(cVar, false, z2922, z3022, zArr3[c7], gVarL8, gVarL7, iArr3[c7], z28, dVar3.F, dVar3.H, dVar3.W, i25, dVar3.Z, iArr2[c7], dVar3.f4393b0, z12, iArr3[i11] == 3, z9, z10, z27, i6, i5, dVar3.f4418s, dVar3.t, dVar3.f4419u, z14);
                            }
                        }
                        if (z11) {
                            int i32 = this.f4420v;
                            float f5 = this.f4421w;
                            if (i32 == 1) {
                                gVar12 = gVar8;
                                gVar13 = gVar9;
                                gVar10 = gVar14;
                                gVar11 = gVar4;
                            } else {
                                gVar10 = gVar8;
                                gVar11 = gVar9;
                                gVar12 = gVar14;
                                gVar13 = gVar4;
                            }
                            cVar.h(gVar12, gVar13, gVar10, gVar11, f5);
                        }
                        if (cVar5.f()) {
                            c cVar14 = cVar5;
                            d dVar10 = cVar14.f.f4377d;
                            float radians = (float) Math.toRadians(this.f4423y + 90.0f);
                            int iD = cVar14.d();
                            c.a aVar = c.a.LEFT;
                            p.g gVarL9 = cVar.l(g(aVar));
                            c.a aVar2 = c.a.TOP;
                            p.g gVarL10 = cVar.l(g(aVar2));
                            c.a aVar3 = c.a.RIGHT;
                            p.g gVarL11 = cVar.l(g(aVar3));
                            c.a aVar4 = c.a.BOTTOM;
                            p.g gVarL12 = cVar.l(g(aVar4));
                            p.g gVarL13 = cVar.l(dVar10.g(aVar));
                            p.g gVarL14 = cVar.l(dVar10.g(aVar2));
                            p.g gVarL15 = cVar.l(dVar10.g(aVar3));
                            p.g gVarL16 = cVar.l(dVar10.g(aVar4));
                            p.b bVarM = cVar.m();
                            double d5 = radians;
                            double d6 = iD;
                            float fSin = (float) (Math.sin(d5) * d6);
                            bVarM.f4187d.d(gVarL14, 0.5f);
                            bVarM.f4187d.d(gVarL16, 0.5f);
                            bVarM.f4187d.d(gVarL10, -0.5f);
                            bVarM.f4187d.d(gVarL12, -0.5f);
                            bVarM.f4185b = -fSin;
                            cVar.c(bVarM);
                            p.b bVarM2 = cVar.m();
                            float fCos = (float) (Math.cos(d5) * d6);
                            bVarM2.f4187d.d(gVarL13, 0.5f);
                            bVarM2.f4187d.d(gVarL15, 0.5f);
                            bVarM2.f4187d.d(gVarL9, -0.5f);
                            bVarM2.f4187d.d(gVarL11, -0.5f);
                            bVarM2.f4185b = -fCos;
                            cVar.c(bVarM2);
                        }
                        this.f4405i = false;
                        this.f4407j = false;
                    }
                }
                cVar7 = cVar;
                gVar5 = gVar3;
                gVar6 = gVar2;
                gVar7 = gVar;
                i10 = 8;
                i11 = 0;
                c7 = 1;
            }
            z13 = true;
            if (dVar3.f4411l == 2 ? false : z13) {
                gVar8 = gVar6;
                gVar9 = gVar7;
            }
            if (z11) {
            }
            if (cVar5.f()) {
            }
            this.f4405i = false;
            this.f4407j = false;
        }
        i8 = -1;
        if (z11) {
            c6 = 0;
            z12 = false;
        }
        if (iArr5[c6] != 2) {
        }
        if (!z24) {
        }
        cVar3 = this.L;
        boolean z252 = !cVar3.f();
        boolean z262 = zArr[0];
        boolean z272 = zArr[1];
        i9 = this.f4409k;
        iArr = this.f4422x;
        if (i9 != 2) {
            cVar4 = cVar11;
            iArr2 = iArr;
            cVar5 = cVar3;
            cVar6 = cVar2;
            gVar = gVarL3;
            gVar2 = gVarL4;
            gVar3 = gVarL5;
            gVar4 = gVarL;
            iArr3 = iArr5;
        }
        if (z5) {
        }
        z13 = true;
        if (dVar3.f4411l == 2 ? false : z13) {
        }
        if (z11) {
        }
        if (cVar5.f()) {
        }
        this.f4405i = false;
        this.f4407j = false;
    }

    public boolean t() {
        return this.f4405i || (this.E.f4376c && this.G.f4376c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String strM = GcodePreprocessorUtils.EMPTY;
        sb.append(GcodePreprocessorUtils.EMPTY);
        if (this.f4399e0 != null) {
            strM = androidx.activity.b.m(new StringBuilder("id: "), this.f4399e0, " ");
        }
        sb.append(strM);
        sb.append("(");
        sb.append(this.V);
        sb.append(", ");
        sb.append(this.W);
        sb.append(") - (");
        sb.append(this.R);
        sb.append(" x ");
        sb.append(this.S);
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        return this.f4407j || (this.F.f4376c && this.H.f4376c);
    }

    public void E(p.c cVar, boolean z5) {
        int i5;
        int i6;
        n nVar;
        l lVar;
        cVar.getClass();
        int iO = p.c.o(this.E);
        int iO2 = p.c.o(this.F);
        int iO3 = p.c.o(this.G);
        int iO4 = p.c.o(this.H);
        if (z5 && (lVar = this.f4396d) != null) {
            r.f fVar = lVar.f4732h;
            if (fVar.f4711j) {
                r.f fVar2 = lVar.f4733i;
                if (fVar2.f4711j) {
                    iO = fVar.f4708g;
                    iO3 = fVar2.f4708g;
                }
            }
        }
        if (z5 && (nVar = this.f4398e) != null) {
            r.f fVar3 = nVar.f4732h;
            if (fVar3.f4711j) {
                r.f fVar4 = nVar.f4733i;
                if (fVar4.f4711j) {
                    iO2 = fVar3.f4708g;
                    iO4 = fVar4.f4708g;
                }
            }
        }
        int i7 = iO4 - iO2;
        if (iO3 - iO < 0 || i7 < 0 || iO == Integer.MIN_VALUE || iO == Integer.MAX_VALUE || iO2 == Integer.MIN_VALUE || iO2 == Integer.MAX_VALUE || iO3 == Integer.MIN_VALUE || iO3 == Integer.MAX_VALUE || iO4 == Integer.MIN_VALUE || iO4 == Integer.MAX_VALUE) {
            iO = 0;
            iO2 = 0;
            iO3 = 0;
            iO4 = 0;
        }
        int i8 = iO3 - iO;
        int i9 = iO4 - iO2;
        this.V = iO;
        this.W = iO2;
        if (this.f4397d0 == 8) {
            this.R = 0;
            this.S = 0;
            return;
        }
        int[] iArr = this.P;
        if (iArr[0] == 1 && i8 < (i6 = this.R)) {
            i8 = i6;
        }
        if (iArr[1] == 1 && i9 < (i5 = this.S)) {
            i9 = i5;
        }
        this.R = i8;
        this.S = i9;
        int i10 = this.Z;
        if (i9 < i10) {
            this.S = i10;
        }
        int i11 = this.Y;
        if (i8 < i11) {
            this.R = i11;
        }
    }
}
