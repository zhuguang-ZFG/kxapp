package r;

import java.util.HashSet;
import java.util.Iterator;
import q.c;
import r.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.a f4715a = new b.a();

    public static boolean a(q.d dVar) {
        int[] iArr = dVar.P;
        int i5 = iArr[0];
        int i6 = iArr[1];
        q.d dVar2 = dVar.Q;
        q.e eVar = dVar2 != null ? (q.e) dVar2 : null;
        if (eVar != null) {
            int i7 = eVar.P[0];
        }
        if (eVar != null) {
            int i8 = eVar.P[1];
        }
        boolean z5 = i5 == 1 || i5 == 2 || (i5 == 3 && dVar.f4413m == 0 && dVar.T == 0.0f && dVar.n(0)) || dVar.t();
        boolean z6 = i6 == 1 || i6 == 2 || (i6 == 3 && dVar.f4414n == 0 && dVar.T == 0.0f && dVar.n(1)) || dVar.u();
        if (dVar.T <= 0.0f || !(z5 || z6)) {
            return z5 && z6;
        }
        return true;
    }

    public static void b(q.d dVar, b.InterfaceC0064b interfaceC0064b, boolean z5) {
        HashSet<q.c> hashSet;
        q.c cVar;
        q.c cVar2;
        q.c cVar3;
        q.c cVar4;
        q.c cVar5;
        if (!(dVar instanceof q.e) && dVar.s() && a(dVar)) {
            q.e.K(dVar, interfaceC0064b, new b.a());
        }
        q.c cVarG = dVar.g(c.a.LEFT);
        q.c cVarG2 = dVar.g(c.a.RIGHT);
        int iC = cVarG.c();
        int iC2 = cVarG2.c();
        HashSet<q.c> hashSet2 = cVarG.f4374a;
        char c6 = 0;
        if (hashSet2 != null && cVarG.f4376c) {
            Iterator<q.c> it = hashSet2.iterator();
            while (it.hasNext()) {
                q.c next = it.next();
                q.d dVar2 = next.f4377d;
                boolean zA = a(dVar2);
                if (dVar2.s() && zA) {
                    q.e.K(dVar2, interfaceC0064b, new b.a());
                }
                int i5 = dVar2.P[c6];
                q.c cVar6 = dVar2.E;
                q.c cVar7 = dVar2.G;
                if (i5 != 3 || zA) {
                    if (!dVar2.s()) {
                        if (next == cVar6 && cVar7.f == null) {
                            int iD = cVar6.d() + iC;
                            dVar2.x(iD, dVar2.k() + iD);
                        } else if (next == cVar7 && cVar6.f == null) {
                            int iD2 = iC - cVar7.d();
                            dVar2.x(iD2 - dVar2.k(), iD2);
                        } else if (next == cVar6 && (cVar3 = cVar7.f) != null && cVar3.f4376c && !dVar2.q()) {
                            c(dVar2, interfaceC0064b, z5);
                        }
                        b(dVar2, interfaceC0064b, z5);
                    }
                } else if (i5 == 3 && dVar2.f4416q >= 0 && dVar2.f4415p >= 0 && ((dVar2.f4397d0 == 8 || (dVar2.f4413m == 0 && dVar2.T == 0.0f)) && !dVar2.q() && !dVar2.B)) {
                    if (((next == cVar6 && (cVar5 = cVar7.f) != null && cVar5.f4376c) || (next == cVar7 && (cVar4 = cVar6.f) != null && cVar4.f4376c)) && !dVar2.q()) {
                        d(dVar, interfaceC0064b, dVar2, z5);
                    }
                }
                c6 = 0;
            }
        }
        if ((dVar instanceof q.f) || (hashSet = cVarG2.f4374a) == null || !cVarG2.f4376c) {
            return;
        }
        Iterator<q.c> it2 = hashSet.iterator();
        while (it2.hasNext()) {
            q.c next2 = it2.next();
            q.d dVar3 = next2.f4377d;
            boolean zA2 = a(dVar3);
            if (dVar3.s() && zA2) {
                q.e.K(dVar3, interfaceC0064b, new b.a());
            }
            q.c cVar8 = dVar3.E;
            q.c cVar9 = dVar3.G;
            boolean z6 = (next2 == cVar8 && (cVar2 = cVar9.f) != null && cVar2.f4376c) || (next2 == cVar9 && (cVar = cVar8.f) != null && cVar.f4376c);
            int i6 = dVar3.P[0];
            if (i6 != 3 || zA2) {
                if (!dVar3.s()) {
                    if (next2 == cVar8 && cVar9.f == null) {
                        int iD3 = cVar8.d() + iC2;
                        dVar3.x(iD3, dVar3.k() + iD3);
                    } else if (next2 == cVar9 && cVar8.f == null) {
                        int iD4 = iC2 - cVar9.d();
                        dVar3.x(iD4 - dVar3.k(), iD4);
                    } else if (z6 && !dVar3.q()) {
                        c(dVar3, interfaceC0064b, z5);
                    }
                    b(dVar3, interfaceC0064b, z5);
                }
            } else if (i6 == 3 && dVar3.f4416q >= 0 && dVar3.f4415p >= 0 && (dVar3.f4397d0 == 8 || (dVar3.f4413m == 0 && dVar3.T == 0.0f))) {
                if (!dVar3.q() && !dVar3.B && z6 && !dVar3.q()) {
                    d(dVar, interfaceC0064b, dVar3, z5);
                }
            }
        }
    }

    public static void c(q.d dVar, b.InterfaceC0064b interfaceC0064b, boolean z5) {
        float f = dVar.f4391a0;
        q.c cVar = dVar.E;
        int iC = cVar.f.c();
        q.c cVar2 = dVar.G;
        int iC2 = cVar2.f.c();
        int iD = cVar.d() + iC;
        int iD2 = iC2 - cVar2.d();
        if (iC == iC2) {
            f = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int iK = dVar.k();
        int i5 = (iC2 - iC) - iK;
        if (iC > iC2) {
            i5 = (iC - iC2) - iK;
        }
        int i6 = ((int) ((f * i5) + 0.5f)) + iC;
        int i7 = i6 + iK;
        if (iC > iC2) {
            i7 = i6 - iK;
        }
        dVar.x(i6, i7);
        b(dVar, interfaceC0064b, z5);
    }

    public static void d(q.d dVar, b.InterfaceC0064b interfaceC0064b, q.d dVar2, boolean z5) {
        float f = dVar2.f4391a0;
        q.c cVar = dVar2.E;
        int iD = cVar.d() + cVar.f.c();
        q.c cVar2 = dVar2.G;
        int iC = cVar2.f.c() - cVar2.d();
        if (iC >= iD) {
            int iK = dVar2.k();
            if (dVar2.f4397d0 != 8) {
                int i5 = dVar2.f4413m;
                if (i5 == 2) {
                    if (!(dVar instanceof q.e)) {
                        dVar = dVar.Q;
                    }
                    iK = (int) (dVar2.f4391a0 * 0.5f * dVar.k());
                } else if (i5 == 0) {
                    iK = iC - iD;
                }
                iK = Math.max(dVar2.f4415p, iK);
                int i6 = dVar2.f4416q;
                if (i6 > 0) {
                    iK = Math.min(i6, iK);
                }
            }
            int i7 = iD + ((int) ((f * ((iC - iD) - iK)) + 0.5f));
            dVar2.x(i7, iK + i7);
            b(dVar2, interfaceC0064b, z5);
        }
    }

    public static void e(q.d dVar, b.InterfaceC0064b interfaceC0064b) {
        float f = dVar.f4393b0;
        q.c cVar = dVar.F;
        int iC = cVar.f.c();
        q.c cVar2 = dVar.H;
        int iC2 = cVar2.f.c();
        int iD = cVar.d() + iC;
        int iD2 = iC2 - cVar2.d();
        if (iC == iC2) {
            f = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int i5 = dVar.i();
        int i6 = (iC2 - iC) - i5;
        if (iC > iC2) {
            i6 = (iC - iC2) - i5;
        }
        int i7 = (int) ((f * i6) + 0.5f);
        int i8 = iC + i7;
        int i9 = i8 + i5;
        if (iC > iC2) {
            i8 = iC - i7;
            i9 = i8 - i5;
        }
        dVar.y(i8, i9);
        g(dVar, interfaceC0064b);
    }

    public static void f(q.d dVar, b.InterfaceC0064b interfaceC0064b, q.d dVar2) {
        float f = dVar2.f4393b0;
        q.c cVar = dVar2.F;
        int iD = cVar.d() + cVar.f.c();
        q.c cVar2 = dVar2.H;
        int iC = cVar2.f.c() - cVar2.d();
        if (iC >= iD) {
            int i5 = dVar2.i();
            if (dVar2.f4397d0 != 8) {
                int i6 = dVar2.f4414n;
                if (i6 == 2) {
                    if (!(dVar instanceof q.e)) {
                        dVar = dVar.Q;
                    }
                    i5 = (int) (f * 0.5f * dVar.i());
                } else if (i6 == 0) {
                    i5 = iC - iD;
                }
                i5 = Math.max(dVar2.f4418s, i5);
                int i7 = dVar2.t;
                if (i7 > 0) {
                    i5 = Math.min(i7, i5);
                }
            }
            int i8 = iD + ((int) ((f * ((iC - iD) - i5)) + 0.5f));
            dVar2.y(i8, i5 + i8);
            g(dVar2, interfaceC0064b);
        }
    }

    public static void g(q.d dVar, b.InterfaceC0064b interfaceC0064b) {
        q.c cVar;
        q.c cVar2;
        q.c cVar3;
        q.c cVar4;
        q.c cVar5;
        q.c cVar6;
        if (!(dVar instanceof q.e) && dVar.s() && a(dVar)) {
            q.e.K(dVar, interfaceC0064b, new b.a());
        }
        q.c cVarG = dVar.g(c.a.TOP);
        q.c cVarG2 = dVar.g(c.a.BOTTOM);
        int iC = cVarG.c();
        int iC2 = cVarG2.c();
        HashSet<q.c> hashSet = cVarG.f4374a;
        if (hashSet != null && cVarG.f4376c) {
            Iterator<q.c> it = hashSet.iterator();
            while (it.hasNext()) {
                q.c next = it.next();
                q.d dVar2 = next.f4377d;
                boolean zA = a(dVar2);
                if (dVar2.s() && zA) {
                    q.e.K(dVar2, interfaceC0064b, new b.a());
                }
                int i5 = dVar2.P[1];
                q.c cVar7 = dVar2.F;
                q.c cVar8 = dVar2.H;
                if (i5 != 3 || zA) {
                    if (!dVar2.s()) {
                        if (next == cVar7 && cVar8.f == null) {
                            int iD = cVar7.d() + iC;
                            dVar2.y(iD, dVar2.i() + iD);
                        } else if (next == cVar8 && cVar8.f == null) {
                            int iD2 = iC - cVar8.d();
                            dVar2.y(iD2 - dVar2.i(), iD2);
                        } else if (next == cVar7 && (cVar4 = cVar8.f) != null && cVar4.f4376c) {
                            e(dVar2, interfaceC0064b);
                        }
                        g(dVar2, interfaceC0064b);
                    }
                } else if (i5 == 3 && dVar2.t >= 0 && dVar2.f4418s >= 0 && (dVar2.f4397d0 == 8 || (dVar2.f4414n == 0 && dVar2.T == 0.0f))) {
                    if (!dVar2.r() && !dVar2.B) {
                        if (((next == cVar7 && (cVar6 = cVar8.f) != null && cVar6.f4376c) || (next == cVar8 && (cVar5 = cVar7.f) != null && cVar5.f4376c)) && !dVar2.r()) {
                            f(dVar, interfaceC0064b, dVar2);
                        }
                    }
                }
            }
        }
        if (dVar instanceof q.f) {
            return;
        }
        HashSet<q.c> hashSet2 = cVarG2.f4374a;
        if (hashSet2 != null && cVarG2.f4376c) {
            Iterator<q.c> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                q.c next2 = it2.next();
                q.d dVar3 = next2.f4377d;
                boolean zA2 = a(dVar3);
                if (dVar3.s() && zA2) {
                    q.e.K(dVar3, interfaceC0064b, new b.a());
                }
                q.c cVar9 = dVar3.F;
                q.c cVar10 = dVar3.H;
                boolean z5 = (next2 == cVar9 && (cVar3 = cVar10.f) != null && cVar3.f4376c) || (next2 == cVar10 && (cVar2 = cVar9.f) != null && cVar2.f4376c);
                int i6 = dVar3.P[1];
                if (i6 != 3 || zA2) {
                    if (!dVar3.s()) {
                        if (next2 == cVar9 && cVar10.f == null) {
                            int iD3 = cVar9.d() + iC2;
                            dVar3.y(iD3, dVar3.i() + iD3);
                        } else if (next2 == cVar10 && cVar9.f == null) {
                            int iD4 = iC2 - cVar10.d();
                            dVar3.y(iD4 - dVar3.i(), iD4);
                        } else if (z5 && !dVar3.r()) {
                            e(dVar3, interfaceC0064b);
                        }
                        g(dVar3, interfaceC0064b);
                    }
                } else if (i6 == 3 && dVar3.t >= 0 && dVar3.f4418s >= 0 && (dVar3.f4397d0 == 8 || (dVar3.f4414n == 0 && dVar3.T == 0.0f))) {
                    if (!dVar3.r() && !dVar3.B && z5 && !dVar3.r()) {
                        f(dVar, interfaceC0064b, dVar3);
                    }
                }
            }
        }
        q.c cVarG3 = dVar.g(c.a.BASELINE);
        if (cVarG3.f4374a == null || !cVarG3.f4376c) {
            return;
        }
        int iC3 = cVarG3.c();
        for (q.c cVar11 : cVarG3.f4374a) {
            q.d dVar4 = cVar11.f4377d;
            boolean zA3 = a(dVar4);
            if (dVar4.s() && zA3) {
                q.e.K(dVar4, interfaceC0064b, new b.a());
            }
            if (dVar4.P[1] != 3 || zA3) {
                if (!dVar4.s() && cVar11 == (cVar = dVar4.I)) {
                    if (dVar4.f4424z) {
                        int i7 = iC3 - dVar4.X;
                        int i8 = dVar4.S + i7;
                        dVar4.W = i7;
                        dVar4.F.i(i7);
                        dVar4.H.i(i8);
                        cVar.i(iC3);
                        dVar4.f4407j = true;
                    }
                    g(dVar4, interfaceC0064b);
                }
            }
        }
    }
}
