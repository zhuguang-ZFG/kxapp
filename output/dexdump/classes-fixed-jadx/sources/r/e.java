package r;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.e f4696a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q.e f4699d;
    public b.InterfaceC0064b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b.a f4701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<m> f4702h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4697b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4698c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<p> f4700e = new ArrayList<>();

    public e(q.e eVar) {
        new ArrayList();
        this.f = null;
        this.f4701g = new b.a();
        this.f4702h = new ArrayList<>();
        this.f4696a = eVar;
        this.f4699d = eVar;
    }

    public final void e(p pVar, int i5, ArrayList<m> arrayList) {
        f fVar;
        f fVar2;
        f fVar3;
        Iterator it = pVar.f4732h.f4712k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fVar = pVar.f4733i;
            if (!zHasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof f) {
                fVar3 = (f) dVar;
            } else if (dVar instanceof p) {
                fVar3 = ((p) dVar).f4732h;
            }
            a(fVar3, i5, 0, arrayList, null);
        }
        for (d dVar2 : fVar.f4712k) {
            if (dVar2 instanceof f) {
                fVar2 = (f) dVar2;
            } else if (dVar2 instanceof p) {
                fVar2 = ((p) dVar2).f4733i;
            }
            a(fVar2, i5, 1, arrayList, null);
        }
        if (i5 == 1) {
            for (d dVar3 : ((n) pVar).f4719k.f4712k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i5, 2, arrayList, null);
                }
            }
        }
    }

    public final void a(f fVar, int i5, int i6, ArrayList arrayList, m mVar) {
        p pVar = fVar.f4706d;
        if (pVar.f4728c == null) {
            q.e eVar = this.f4696a;
            if (pVar == eVar.f4396d || pVar == eVar.f4398e) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar);
                arrayList.add(mVar);
            }
            pVar.f4728c = mVar;
            mVar.f4718b.add(pVar);
            f fVar2 = pVar.f4732h;
            for (d dVar : fVar2.f4712k) {
                if (dVar instanceof f) {
                    a((f) dVar, i5, 0, arrayList, mVar);
                }
            }
            f fVar3 = pVar.f4733i;
            for (d dVar2 : fVar3.f4712k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i5, 1, arrayList, mVar);
                }
            }
            if (i5 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f4719k.f4712k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i5, 2, arrayList, mVar);
                    }
                }
            }
            Iterator it = fVar2.f4713l.iterator();
            while (it.hasNext()) {
                a((f) it.next(), i5, 0, arrayList, mVar);
            }
            Iterator it2 = fVar3.f4713l.iterator();
            while (it2.hasNext()) {
                a((f) it2.next(), i5, 1, arrayList, mVar);
            }
            if (i5 == 1 && (pVar instanceof n)) {
                Iterator it3 = ((n) pVar).f4719k.f4713l.iterator();
                while (it3.hasNext()) {
                    a((f) it3.next(), i5, 2, arrayList, mVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(q.e eVar) {
        int i5;
        int i6;
        int iK;
        q.d dVar;
        e eVar2;
        int i7;
        int iK2;
        int i8;
        g gVar;
        int i9;
        for (q.d dVar2 : eVar.f4440m0) {
            int[] iArr = dVar2.P;
            int i10 = iArr[0];
            int i11 = iArr[1];
            if (dVar2.f4397d0 != 8) {
                float f = dVar2.f4417r;
                if (f < 1.0f && i10 == 3) {
                    dVar2.f4413m = 2;
                }
                float f5 = dVar2.f4419u;
                if (f5 < 1.0f && i11 == 3) {
                    dVar2.f4414n = 2;
                }
                if (dVar2.T > 0.0f) {
                    if (i10 == 3 && (i11 == 2 || i11 == 1)) {
                        dVar2.f4413m = 3;
                    } else if (i11 != 3 || (i10 != 2 && i10 != 1)) {
                        if (i10 == 3 && i11 == 3) {
                            if (dVar2.f4413m == 0) {
                                dVar2.f4413m = 3;
                            }
                            if (dVar2.f4414n == 0) {
                                dVar2.f4414n = 3;
                            }
                        }
                    }
                }
                q.c cVar = dVar2.G;
                q.c cVar2 = dVar2.E;
                if (i10 == 3 && dVar2.f4413m == 1 && (cVar2.f == null || cVar.f == null)) {
                    i10 = 2;
                }
                q.c cVar3 = dVar2.H;
                q.c cVar4 = dVar2.F;
                int i12 = (i11 == 3 && dVar2.f4414n == 1 && (cVar4.f == null || cVar3.f == null)) ? 2 : i11;
                l lVar = dVar2.f4396d;
                lVar.f4729d = i10;
                int i13 = dVar2.f4413m;
                lVar.f4726a = i13;
                n nVar = dVar2.f4398e;
                nVar.f4729d = i12;
                int i14 = dVar2.f4414n;
                nVar.f4726a = i14;
                if ((i10 == 4 || i10 == 1 || i10 == 2) && (i12 == 4 || i12 == 1 || i12 == 2)) {
                    int iK3 = dVar2.k();
                    if (i10 == 4) {
                        iK3 = (eVar.k() - cVar2.f4379g) - cVar.f4379g;
                        i10 = 1;
                    }
                    int i15 = dVar2.i();
                    if (i12 == 4) {
                        i15 = (eVar.i() - cVar4.f4379g) - cVar3.f4379g;
                        i12 = 1;
                    }
                    i5 = i15;
                    i6 = i12;
                    iK = iK3;
                    eVar2 = this;
                    dVar = dVar2;
                    eVar2.f(dVar, i10, iK, i6, i5);
                    dVar2.f4396d.f4730e.d(dVar2.k());
                    dVar2.f4398e.f4730e.d(dVar2.i());
                } else {
                    int[] iArr2 = eVar.P;
                    q.c[] cVarArr = dVar2.M;
                    if (i10 == 3 && (i12 == 2 || i12 == 1)) {
                        if (i13 == 3) {
                            if (i12 == 2) {
                                f(dVar2, 2, 0, 2, 0);
                            }
                            i5 = dVar2.i();
                            iK = (int) ((i5 * dVar2.T) + 0.5f);
                            i6 = 1;
                            eVar2 = this;
                            dVar = dVar2;
                            i10 = 1;
                            eVar2.f(dVar, i10, iK, i6, i5);
                            dVar2.f4396d.f4730e.d(dVar2.k());
                            dVar2.f4398e.f4730e.d(dVar2.i());
                        } else if (i13 == 1) {
                            f(dVar2, 2, 0, i12, 0);
                            gVar = dVar2.f4396d.f4730e;
                            i9 = dVar2.k();
                            gVar.f4714m = i9;
                        } else {
                            if (i13 == 2) {
                                int i16 = iArr2[0];
                                if (i16 == 1 || i16 == 4) {
                                    iK = (int) ((f * eVar.k()) + 0.5f);
                                    i5 = dVar2.i();
                                    i6 = i12;
                                    i10 = 1;
                                    eVar2 = this;
                                    dVar = dVar2;
                                    eVar2.f(dVar, i10, iK, i6, i5);
                                    dVar2.f4396d.f4730e.d(dVar2.k());
                                    dVar2.f4398e.f4730e.d(dVar2.i());
                                }
                            } else if (cVarArr[0].f == null || cVarArr[1].f == null) {
                                i6 = i12;
                                i10 = 2;
                                iK = 0;
                                i5 = 0;
                                eVar2 = this;
                                dVar = dVar2;
                                eVar2.f(dVar, i10, iK, i6, i5);
                                dVar2.f4396d.f4730e.d(dVar2.k());
                                dVar2.f4398e.f4730e.d(dVar2.i());
                            }
                            if (i12 == 3) {
                                if (i10 == 3) {
                                }
                            }
                        }
                    } else if (i12 == 3 || !(i10 == 2 || i10 == 1)) {
                        if (i10 == 3 && i12 == 3) {
                            if (i13 == 1 || i14 == 1) {
                                f(dVar2, 2, 0, 2, 0);
                                dVar2.f4396d.f4730e.f4714m = dVar2.k();
                                gVar = dVar2.f4398e.f4730e;
                                i9 = dVar2.i();
                                gVar.f4714m = i9;
                            } else if (i14 == 2 && i13 == 2 && ((i7 = iArr2[0]) == 1 || i7 == 1)) {
                                int i17 = iArr2[1];
                                if (i17 == 1 || i17 == 1) {
                                    iK2 = (int) ((f * eVar.k()) + 0.5f);
                                    i8 = (int) ((f5 * eVar.i()) + 0.5f);
                                    i10 = 1;
                                    iK = iK2;
                                    i5 = i8;
                                    i6 = 1;
                                    eVar2 = this;
                                    dVar = dVar2;
                                    eVar2.f(dVar, i10, iK, i6, i5);
                                    dVar2.f4396d.f4730e.d(dVar2.k());
                                    dVar2.f4398e.f4730e.d(dVar2.i());
                                }
                            }
                        }
                    } else if (i14 == 3) {
                        if (i10 == 2) {
                            f(dVar2, 2, 0, 2, 0);
                        }
                        int iK4 = dVar2.k();
                        float f6 = dVar2.T;
                        if (dVar2.U == -1) {
                            f6 = 1.0f / f6;
                        }
                        iK = iK4;
                        i5 = (int) ((iK4 * f6) + 0.5f);
                        i6 = 1;
                        i10 = 1;
                        eVar2 = this;
                        dVar = dVar2;
                        eVar2.f(dVar, i10, iK, i6, i5);
                        dVar2.f4396d.f4730e.d(dVar2.k());
                        dVar2.f4398e.f4730e.d(dVar2.i());
                    } else if (i14 == 1) {
                        f(dVar2, i10, 0, 2, 0);
                        gVar = dVar2.f4398e.f4730e;
                        i9 = dVar2.i();
                        gVar.f4714m = i9;
                    } else {
                        if (i14 == 2) {
                            int i18 = iArr2[1];
                            if (i18 == 1 || i18 == 4) {
                                iK2 = dVar2.k();
                                i8 = (int) ((f5 * eVar.i()) + 0.5f);
                                iK = iK2;
                                i5 = i8;
                                i6 = 1;
                                eVar2 = this;
                                dVar = dVar2;
                                eVar2.f(dVar, i10, iK, i6, i5);
                                dVar2.f4396d.f4730e.d(dVar2.k());
                                dVar2.f4398e.f4730e.d(dVar2.i());
                            }
                        } else if (cVarArr[2].f == null || cVarArr[3].f == null) {
                            iK = 0;
                            i5 = 0;
                            i10 = 2;
                            eVar2 = this;
                            dVar = dVar2;
                            i6 = i12;
                            eVar2.f(dVar, i10, iK, i6, i5);
                            dVar2.f4396d.f4730e.d(dVar2.k());
                            dVar2.f4398e.f4730e.d(dVar2.i());
                        }
                        if (i10 == 3) {
                        }
                    }
                }
            }
            dVar2.f4390a = true;
        }
    }

    public final void c() {
        p jVar;
        ArrayList<p> arrayList = this.f4700e;
        arrayList.clear();
        q.e eVar = this.f4699d;
        eVar.f4396d.f();
        eVar.f4398e.f();
        arrayList.add(eVar.f4396d);
        arrayList.add(eVar.f4398e);
        HashSet hashSet = null;
        for (q.d dVar : eVar.f4440m0) {
            if (dVar instanceof q.f) {
                jVar = new j(dVar);
            } else {
                if (dVar.q()) {
                    if (dVar.f4392b == null) {
                        dVar.f4392b = new c(dVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f4392b);
                } else {
                    arrayList.add(dVar.f4396d);
                }
                if (dVar.r()) {
                    if (dVar.f4394c == null) {
                        dVar.f4394c = new c(dVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f4394c);
                } else {
                    arrayList.add(dVar.f4398e);
                }
                if (dVar instanceof q.h) {
                    jVar = new k(dVar);
                }
            }
            arrayList.add(jVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (p pVar : arrayList) {
            if (pVar.f4727b != eVar) {
                pVar.d();
            }
        }
        ArrayList<m> arrayList2 = this.f4702h;
        arrayList2.clear();
        q.e eVar2 = this.f4696a;
        e(eVar2.f4396d, 0, arrayList2);
        e(eVar2.f4398e, 1, arrayList2);
        this.f4697b = false;
    }

    public final int d(q.e eVar, int i5) {
        long j5;
        ArrayList<m> arrayList;
        int i6;
        long j6;
        long jB;
        float f;
        q.e eVar2 = eVar;
        int i7 = i5;
        ArrayList<m> arrayList2 = this.f4702h;
        int size = arrayList2.size();
        int i8 = 0;
        long jMax = 0;
        while (i8 < size) {
            p pVar = arrayList2.get(i8).f4717a;
            if (!(pVar instanceof c) ? !(i7 != 0 ? (pVar instanceof n) : (pVar instanceof l)) : ((c) pVar).f != i7) {
                f fVar = (i7 == 0 ? eVar2.f4396d : eVar2.f4398e).f4732h;
                f fVar2 = (i7 == 0 ? eVar2.f4396d : eVar2.f4398e).f4733i;
                boolean zContains = pVar.f4732h.f4713l.contains(fVar);
                f fVar3 = pVar.f4733i;
                boolean zContains2 = fVar3.f4713l.contains(fVar2);
                long j7 = pVar.j();
                f fVar4 = pVar.f4732h;
                if (zContains && zContains2) {
                    long jB2 = m.b(fVar4, 0L);
                    long jA = m.a(fVar3, 0L);
                    long j8 = jB2 - j7;
                    int i9 = fVar3.f;
                    arrayList = arrayList2;
                    i6 = size;
                    if (j8 >= (-i9)) {
                        j8 += (long) i9;
                    }
                    long j9 = j8;
                    long j10 = (-jA) - j7;
                    long j11 = fVar4.f;
                    long j12 = j10 - j11;
                    if (j12 >= j11) {
                        j12 -= j11;
                    }
                    q.d dVar = pVar.f4727b;
                    if (i7 == 0) {
                        f = dVar.f4391a0;
                    } else if (i7 == 1) {
                        f = dVar.f4393b0;
                    } else {
                        dVar.getClass();
                        f = -1.0f;
                    }
                    float f5 = f > 0.0f ? (long) ((j9 / (1.0f - f)) + (j12 / f)) : 0L;
                    j5 = (((long) fVar4.f) + ((((long) ((f5 * f) + 0.5f)) + j7) + ((long) androidx.activity.b.g(1.0f, f, f5, 0.5f)))) - ((long) fVar3.f);
                } else {
                    arrayList = arrayList2;
                    i6 = size;
                    if (zContains) {
                        jB = m.b(fVar4, fVar4.f);
                        j6 = ((long) fVar4.f) + j7;
                    } else if (zContains2) {
                        long jA2 = m.a(fVar3, fVar3.f);
                        j6 = ((long) (-fVar3.f)) + j7;
                        jB = -jA2;
                    } else {
                        j5 = (pVar.j() + ((long) fVar4.f)) - ((long) fVar3.f);
                    }
                    j5 = Math.max(jB, j6);
                }
            } else {
                j5 = 0;
                arrayList = arrayList2;
                i6 = size;
            }
            jMax = Math.max(jMax, j5);
            i8++;
            eVar2 = eVar;
            i7 = i5;
            arrayList2 = arrayList;
            size = i6;
        }
        return (int) jMax;
    }

    public final void f(q.d dVar, int i5, int i6, int i7, int i8) {
        b.a aVar = this.f4701g;
        aVar.f4685a = i5;
        aVar.f4686b = i7;
        aVar.f4687c = i6;
        aVar.f4688d = i8;
        ((ConstraintLayout.b) this.f).b(dVar, aVar);
        dVar.C(aVar.f4689e);
        dVar.z(aVar.f);
        dVar.f4424z = aVar.f4691h;
        int i9 = aVar.f4690g;
        dVar.X = i9;
        dVar.f4424z = i9 > 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r10 == 3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        if (r8 == 3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        r2.f4714m = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        r2.d(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        g gVar;
        int iK;
        a aVar;
        for (q.d dVar : this.f4696a.f4440m0) {
            if (!dVar.f4390a) {
                int[] iArr = dVar.P;
                boolean z5 = false;
                int i5 = iArr[0];
                int i6 = iArr[1];
                int i7 = dVar.f4413m;
                int i8 = dVar.f4414n;
                boolean z6 = i5 == 2 || (i5 == 3 && i7 == 1);
                if (i6 == 2 || (i6 == 3 && i8 == 1)) {
                    z5 = true;
                }
                g gVar2 = dVar.f4396d.f4730e;
                boolean z7 = gVar2.f4711j;
                g gVar3 = dVar.f4398e.f4730e;
                boolean z8 = gVar3.f4711j;
                if (z7 && z8) {
                    f(dVar, 1, gVar2.f4708g, 1, gVar3.f4708g);
                } else if (z7 && z5) {
                    f(dVar, 1, gVar2.f4708g, 2, gVar3.f4708g);
                    gVar = dVar.f4398e.f4730e;
                    iK = dVar.i();
                } else {
                    if (z8 && z6) {
                        f(dVar, 2, gVar2.f4708g, 1, gVar3.f4708g);
                        gVar = dVar.f4396d.f4730e;
                        iK = dVar.k();
                    }
                    if (!dVar.f4390a && (aVar = dVar.f4398e.f4720l) != null) {
                        aVar.d(dVar.X);
                    }
                }
                dVar.f4390a = true;
                if (!dVar.f4390a) {
                }
            }
        }
    }
}
