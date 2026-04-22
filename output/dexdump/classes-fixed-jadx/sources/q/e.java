package q;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import q.c;
import r.b;
import r.o;
import r.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends j {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4428s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f4429t0;
    public final r.b n0 = new r.b(this);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final r.e f4425o0 = new r.e(this);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public b.InterfaceC0064b f4426p0 = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f4427q0 = false;
    public final p.c r0 = new p.c();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4430u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f4431v0 = 0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public b[] f4432w0 = new b[4];
    public b[] x0 = new b[4];

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f4433y0 = 257;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f4434z0 = false;
    public boolean A0 = false;
    public WeakReference<c> B0 = null;
    public WeakReference<c> C0 = null;
    public WeakReference<c> D0 = null;
    public WeakReference<c> E0 = null;
    public final b.a F0 = new b.a();

    @Override // q.d
    public final void D(boolean z5, boolean z6) {
        super.D(z5, z6);
        int size = this.f4440m0.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4440m0.get(i5).D(z5, z6);
        }
    }

    public final void G(d dVar, int i5) {
        if (i5 == 0) {
            int i6 = this.f4430u0 + 1;
            b[] bVarArr = this.x0;
            if (i6 >= bVarArr.length) {
                this.x0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.x0;
            int i7 = this.f4430u0;
            bVarArr2[i7] = new b(dVar, 0, this.f4427q0);
            this.f4430u0 = i7 + 1;
            return;
        }
        if (i5 == 1) {
            int i8 = this.f4431v0 + 1;
            b[] bVarArr3 = this.f4432w0;
            if (i8 >= bVarArr3.length) {
                this.f4432w0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f4432w0;
            int i9 = this.f4431v0;
            bVarArr4[i9] = new b(dVar, 1, this.f4427q0);
            this.f4431v0 = i9 + 1;
        }
    }

    public final void I(c cVar) {
        WeakReference<c> weakReference = this.B0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.B0.get().c()) {
            this.B0 = new WeakReference<>(cVar);
        }
    }

    public final boolean J(int i5, boolean z5) {
        boolean z6;
        r.g gVar;
        int i6;
        boolean z7 = true;
        boolean z8 = z5 & true;
        r.e eVar = this.f4425o0;
        e eVar2 = eVar.f4696a;
        int iH = eVar2.h(0);
        int iH2 = eVar2.h(1);
        int iL = eVar2.l();
        int iM = eVar2.m();
        ArrayList<p> arrayList = eVar.f4700e;
        if (z8 && (iH == 2 || iH2 == 2)) {
            Iterator<p> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p next = it.next();
                if (next.f == i5 && !next.k()) {
                    z8 = false;
                    break;
                }
            }
            if (i5 == 0) {
                if (z8 && iH == 2) {
                    eVar2.A(1);
                    eVar2.C(eVar.d(eVar2, 0));
                    gVar = eVar2.f4396d.f4730e;
                    i6 = eVar2.k();
                    gVar.d(i6);
                }
            } else if (z8 && iH2 == 2) {
                eVar2.B(1);
                eVar2.z(eVar.d(eVar2, 1));
                gVar = eVar2.f4398e.f4730e;
                i6 = eVar2.i();
                gVar.d(i6);
            }
        }
        int[] iArr = eVar2.P;
        if (i5 == 0) {
            int i7 = iArr[0];
            if (i7 == 1 || i7 == 4) {
                int iK = eVar2.k() + iL;
                eVar2.f4396d.f4733i.d(iK);
                eVar2.f4396d.f4730e.d(iK - iL);
                z6 = true;
            }
            z6 = false;
        } else {
            int i8 = iArr[1];
            if (i8 == 1 || i8 == 4) {
                int i9 = eVar2.i() + iM;
                eVar2.f4398e.f4733i.d(i9);
                eVar2.f4398e.f4730e.d(i9 - iM);
                z6 = true;
            }
            z6 = false;
        }
        eVar.g();
        for (p pVar : arrayList) {
            if (pVar.f == i5 && (pVar.f4727b != eVar2 || pVar.f4731g)) {
                pVar.e();
            }
        }
        for (p pVar2 : arrayList) {
            if (pVar2.f == i5 && (z6 || pVar2.f4727b != eVar2)) {
                if (!pVar2.f4732h.f4711j || !pVar2.f4733i.f4711j || (!(pVar2 instanceof r.c) && !pVar2.f4730e.f4711j)) {
                    z7 = false;
                    break;
                }
            }
        }
        eVar2.A(iH);
        eVar2.B(iH2);
        return z7;
    }

    public final boolean L(int i5) {
        return (this.f4433y0 & i5) == i5;
    }

    @Override // q.j, q.d
    public final void v() {
        this.r0.u();
        this.f4428s0 = 0;
        this.f4429t0 = 0;
        super.v();
    }

    public static void K(d dVar, b.InterfaceC0064b interfaceC0064b, b.a aVar) {
        int i5;
        int i6;
        if (interfaceC0064b == null) {
            return;
        }
        int[] iArr = dVar.P;
        aVar.f4685a = iArr[0];
        aVar.f4686b = iArr[1];
        aVar.f4687c = dVar.k();
        aVar.f4688d = dVar.i();
        aVar.f4692i = false;
        aVar.f4693j = 0;
        boolean z5 = aVar.f4685a == 3;
        boolean z6 = aVar.f4686b == 3;
        boolean z7 = z5 && dVar.T > 0.0f;
        boolean z8 = z6 && dVar.T > 0.0f;
        if (z5 && dVar.n(0) && dVar.f4413m == 0 && !z7) {
            aVar.f4685a = 2;
            if (z6 && dVar.f4414n == 0) {
                aVar.f4685a = 1;
            }
            z5 = false;
        }
        if (z6 && dVar.n(1) && dVar.f4414n == 0 && !z8) {
            aVar.f4686b = 2;
            if (z5 && dVar.f4413m == 0) {
                aVar.f4686b = 1;
            }
            z6 = false;
        }
        if (dVar.t()) {
            aVar.f4685a = 1;
            z5 = false;
        }
        if (dVar.u()) {
            aVar.f4686b = 1;
            z6 = false;
        }
        int[] iArr2 = dVar.o;
        if (z7) {
            if (iArr2[0] == 4) {
                aVar.f4685a = 1;
            } else if (!z6) {
                if (aVar.f4686b == 1) {
                    i6 = aVar.f4688d;
                } else {
                    aVar.f4685a = 2;
                    ((ConstraintLayout.b) interfaceC0064b).b(dVar, aVar);
                    i6 = aVar.f;
                }
                aVar.f4685a = 1;
                int i7 = dVar.U;
                aVar.f4687c = (int) ((i7 == 0 || i7 == -1) ? dVar.T * i6 : dVar.T / i6);
            }
        }
        if (z8) {
            if (iArr2[1] == 4) {
                aVar.f4686b = 1;
            } else if (!z5) {
                if (aVar.f4685a == 1) {
                    i5 = aVar.f4687c;
                } else {
                    aVar.f4686b = 2;
                    ((ConstraintLayout.b) interfaceC0064b).b(dVar, aVar);
                    i5 = aVar.f4689e;
                }
                aVar.f4686b = 1;
                int i8 = dVar.U;
                aVar.f4688d = (int) ((i8 == 0 || i8 == -1) ? i5 / dVar.T : i5 * dVar.T);
            }
        }
        ((ConstraintLayout.b) interfaceC0064b).b(dVar, aVar);
        dVar.C(aVar.f4689e);
        dVar.z(aVar.f);
        dVar.f4424z = aVar.f4691h;
        int i9 = aVar.f4690g;
        dVar.X = i9;
        dVar.f4424z = i9 > 0;
        aVar.f4693j = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x06a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x072f A[Catch: Exception -> 0x07a3, PHI: r24
  0x072f: PHI (r24v10 java.lang.Object) = (r24v3 java.lang.Object), (r24v3 java.lang.Object), (r24v9 java.lang.Object) binds: [B:423:0x0705, B:425:0x070b, B:430:0x0722] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x07a3, blocks: (B:421:0x0702, B:436:0x072f, B:443:0x0755, B:445:0x0759, B:447:0x075f, B:451:0x0774, B:457:0x077f, B:459:0x0783, B:461:0x0789), top: B:540:0x0702 }] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x08eb  */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean] */
    @Override // q.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F() {
        int i5;
        int i6;
        Object[] objArr;
        Object obj;
        int i7;
        int i8;
        Object obj2;
        int i9;
        int i10;
        p.c cVar;
        int i11;
        boolean z5;
        char c6;
        int i12;
        int i13;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int iMax;
        ?? r6;
        boolean z11;
        int iMax2;
        boolean z12;
        boolean z13;
        WeakReference<c> weakReference;
        WeakReference<c> weakReference2;
        WeakReference<c> weakReference3;
        Object obj3;
        int i14;
        int i15;
        o oVar;
        boolean z14;
        int iB;
        p.c cVar2;
        o oVar2;
        o oVar3;
        ArrayList arrayList;
        Object obj4;
        Object obj5;
        int i16;
        int iK;
        int i17;
        int i18;
        int[] iArr;
        boolean z15 = false;
        this.V = 0;
        this.W = 0;
        this.f4434z0 = false;
        this.A0 = false;
        int size = this.f4440m0.size();
        int iMax3 = Math.max(0, k());
        int iMax4 = Math.max(0, i());
        int[] iArr2 = this.P;
        int i19 = iArr2[1];
        int i20 = iArr2[0];
        boolean zY = c.a.y(this.f4433y0, 1);
        c cVar3 = this.F;
        c cVar4 = this.E;
        if (zY) {
            b.InterfaceC0064b interfaceC0064b = this.f4426p0;
            int i21 = iArr2[0];
            int i22 = iArr2[1];
            this.f4405i = false;
            this.f4407j = false;
            ArrayList<c> arrayList2 = this.N;
            int size2 = arrayList2.size();
            int i23 = 0;
            while (i23 < size2) {
                int i24 = size2;
                c cVar5 = arrayList2.get(i23);
                cVar5.f4376c = false;
                cVar5.f4375b = 0;
                i23++;
                size2 = i24;
            }
            ArrayList<d> arrayList3 = this.f4440m0;
            int size3 = arrayList3.size();
            int i25 = 0;
            while (i25 < size3) {
                int i26 = iMax4;
                d dVar = arrayList3.get(i25);
                dVar.f4405i = z15;
                dVar.f4407j = z15;
                ArrayList<c> arrayList4 = dVar.N;
                int size4 = arrayList4.size();
                int i27 = iMax3;
                int i28 = 0;
                while (i28 < size4) {
                    int i29 = size4;
                    c cVar6 = arrayList4.get(i28);
                    cVar6.f4376c = false;
                    cVar6.f4375b = 0;
                    i28++;
                    arrayList4 = arrayList4;
                    size4 = i29;
                }
                i25++;
                iMax4 = i26;
                iMax3 = i27;
                z15 = false;
            }
            i5 = iMax3;
            i6 = iMax4;
            boolean z16 = this.f4427q0;
            if (i21 == 1) {
                x(0, k());
            } else {
                cVar4.i(0);
                this.V = 0;
            }
            boolean z17 = false;
            int i30 = 0;
            boolean z18 = false;
            while (i30 < size3) {
                d dVar2 = arrayList3.get(i30);
                c cVar7 = cVar4;
                if (dVar2 instanceof f) {
                    f fVar = (f) dVar2;
                    iArr = iArr2;
                    if (fVar.f4438q0 == 1) {
                        int iK2 = fVar.n0;
                        if (iK2 == -1) {
                            if (fVar.f4436o0 == -1 || !t()) {
                                if (t()) {
                                    iK2 = (int) ((fVar.f4435m0 * k()) + 0.5f);
                                }
                                z17 = true;
                            } else {
                                iK2 = k() - fVar.f4436o0;
                            }
                            fVar.f4437p0.i(iK2);
                            fVar.r0 = true;
                            z17 = true;
                        } else {
                            fVar.f4437p0.i(iK2);
                            fVar.r0 = true;
                            z17 = true;
                        }
                    }
                } else {
                    iArr = iArr2;
                    if ((dVar2 instanceof a) && ((a) dVar2).H() == 0) {
                        z18 = true;
                    }
                }
                i30++;
                cVar4 = cVar7;
                iArr2 = iArr;
            }
            objArr = iArr2;
            obj = cVar4;
            if (z17) {
                for (int i31 = 0; i31 < size3; i31++) {
                    d dVar3 = arrayList3.get(i31);
                    if (dVar3 instanceof f) {
                        f fVar2 = (f) dVar3;
                        if (fVar2.f4438q0 == 1) {
                            r.h.b(fVar2, interfaceC0064b, z16);
                        }
                    }
                }
            }
            r.h.b(this, interfaceC0064b, z16);
            if (z18) {
                for (int i32 = 0; i32 < size3; i32++) {
                    d dVar4 = arrayList3.get(i32);
                    if (dVar4 instanceof a) {
                        a aVar = (a) dVar4;
                        if (aVar.H() == 0 && aVar.G()) {
                            r.h.b(aVar, interfaceC0064b, z16);
                        }
                    }
                }
            }
            if (i22 == 1) {
                y(0, i());
            } else {
                cVar3.i(0);
                this.W = 0;
            }
            boolean z19 = false;
            boolean z20 = false;
            for (int i33 = 0; i33 < size3; i33++) {
                d dVar5 = arrayList3.get(i33);
                if (dVar5 instanceof f) {
                    f fVar3 = (f) dVar5;
                    if (fVar3.f4438q0 == 0) {
                        int i34 = fVar3.n0;
                        if (i34 == -1) {
                            if (fVar3.f4436o0 != -1 && u()) {
                                i34 = i() - fVar3.f4436o0;
                            } else if (u()) {
                                i34 = (int) ((fVar3.f4435m0 * i()) + 0.5f);
                            } else {
                                z19 = true;
                            }
                            fVar3.f4437p0.i(i34);
                            fVar3.r0 = true;
                            z19 = true;
                        } else {
                            fVar3.f4437p0.i(i34);
                            fVar3.r0 = true;
                            z19 = true;
                        }
                    }
                } else if ((dVar5 instanceof a) && ((a) dVar5).H() == 1) {
                    z20 = true;
                }
            }
            if (z19) {
                for (int i35 = 0; i35 < size3; i35++) {
                    d dVar6 = arrayList3.get(i35);
                    if (dVar6 instanceof f) {
                        f fVar4 = (f) dVar6;
                        if (fVar4.f4438q0 == 0) {
                            r.h.g(fVar4, interfaceC0064b);
                        }
                    }
                }
            }
            r.h.g(this, interfaceC0064b);
            if (z20) {
                for (int i36 = 0; i36 < size3; i36++) {
                    d dVar7 = arrayList3.get(i36);
                    if (dVar7 instanceof a) {
                        a aVar2 = (a) dVar7;
                        if (aVar2.H() == 1 && aVar2.G()) {
                            r.h.g(aVar2, interfaceC0064b);
                        }
                    }
                }
            }
            for (int i37 = 0; i37 < size3; i37++) {
                d dVar8 = arrayList3.get(i37);
                if (dVar8.s() && r.h.a(dVar8)) {
                    K(dVar8, interfaceC0064b, r.h.f4715a);
                    r.h.b(dVar8, interfaceC0064b, z16);
                    r.h.g(dVar8, interfaceC0064b);
                }
            }
            for (int i38 = 0; i38 < size; i38++) {
                d dVar9 = this.f4440m0.get(i38);
                if (dVar9.s() && !(dVar9 instanceof f) && !(dVar9 instanceof a) && !(dVar9 instanceof i) && !dVar9.B) {
                    if (!(dVar9.h(0) == 3 && dVar9.f4413m != 1 && dVar9.h(1) == 3 && dVar9.f4414n != 1)) {
                        K(dVar9, this.f4426p0, new b.a());
                    }
                }
            }
        } else {
            i5 = iMax3;
            i6 = iMax4;
            objArr = iArr2;
            obj = cVar4;
        }
        p.c cVar8 = this.r0;
        if (size <= 2 || !((i20 == 2 || i19 == 2) && c.a.y(this.f4433y0, 1024))) {
            i7 = size;
            i8 = i19;
            obj2 = cVar3;
            i9 = i6;
            i10 = i5;
            cVar = cVar8;
            i11 = i20;
        } else {
            b.InterfaceC0064b interfaceC0064b2 = this.f4426p0;
            ArrayList<d> arrayList5 = this.f4440m0;
            int size5 = arrayList5.size();
            int i39 = 0;
            while (true) {
                if (i39 < size5) {
                    d dVar10 = arrayList5.get(i39);
                    char c7 = objArr[0];
                    char c8 = objArr[1];
                    int[] iArr3 = dVar10.P;
                    if (!r.i.b(c7, c8, iArr3[0], iArr3[1])) {
                        i7 = size;
                        i14 = i19;
                        i15 = i20;
                        obj2 = cVar3;
                        z14 = false;
                        cVar = cVar8;
                        break;
                    }
                    i39++;
                } else {
                    int i40 = 0;
                    ArrayList arrayList6 = null;
                    ArrayList<h> arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList<h> arrayList9 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    while (i40 < size5) {
                        c cVar9 = cVar3;
                        d dVar11 = arrayList5.get(i40);
                        int i41 = size;
                        char c9 = objArr[0];
                        int i42 = i19;
                        char c10 = objArr[1];
                        int i43 = i20;
                        int[] iArr4 = dVar11.P;
                        p.c cVar10 = cVar8;
                        if (!r.i.b(c9, c10, iArr4[0], iArr4[1])) {
                            K(dVar11, interfaceC0064b2, this.F0);
                        }
                        boolean z21 = dVar11 instanceof f;
                        if (z21) {
                            f fVar5 = (f) dVar11;
                            if (fVar5.f4438q0 == 0) {
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                }
                                arrayList8.add(fVar5);
                            }
                            if (fVar5.f4438q0 == 1) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(fVar5);
                            }
                        }
                        if (dVar11 instanceof h) {
                            if (dVar11 instanceof a) {
                                a aVar3 = (a) dVar11;
                                if (aVar3.H() == 0) {
                                    if (arrayList7 == null) {
                                        arrayList7 = new ArrayList();
                                    }
                                    arrayList7.add(aVar3);
                                }
                                int iH = aVar3.H();
                                obj4 = aVar3;
                                if (iH == 1) {
                                    if (arrayList9 == null) {
                                        arrayList = new ArrayList();
                                        obj5 = aVar3;
                                        arrayList9 = arrayList;
                                        obj4 = obj5;
                                    }
                                    arrayList9.add(obj4);
                                }
                            } else {
                                h hVar = (h) dVar11;
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(hVar);
                                obj4 = hVar;
                                if (arrayList9 == null) {
                                    arrayList = new ArrayList();
                                    obj5 = hVar;
                                    arrayList9 = arrayList;
                                    obj4 = obj5;
                                }
                                arrayList9.add(obj4);
                            }
                        }
                        if (dVar11.E.f == null && dVar11.G.f == null && !z21 && !(dVar11 instanceof a)) {
                            if (arrayList10 == null) {
                                arrayList10 = new ArrayList();
                            }
                            arrayList10.add(dVar11);
                        }
                        if (dVar11.F.f == null && dVar11.H.f == null && dVar11.I.f == null && !z21 && !(dVar11 instanceof a)) {
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                            }
                            arrayList11.add(dVar11);
                        }
                        i40++;
                        size = i41;
                        cVar3 = cVar9;
                        i19 = i42;
                        i20 = i43;
                        cVar8 = cVar10;
                    }
                    p.c cVar11 = cVar8;
                    i7 = size;
                    i14 = i19;
                    i15 = i20;
                    obj2 = cVar3;
                    ArrayList<o> arrayList12 = new ArrayList<>();
                    if (arrayList6 != null) {
                        Iterator it = arrayList6.iterator();
                        while (it.hasNext()) {
                            r.i.a((f) it.next(), 0, arrayList12, null);
                        }
                    }
                    o oVar4 = null;
                    int i44 = 0;
                    if (arrayList7 != null) {
                        for (h hVar2 : arrayList7) {
                            o oVarA = r.i.a(hVar2, i44, arrayList12, oVar4);
                            hVar2.F(i44, oVarA, arrayList12);
                            oVarA.a(arrayList12);
                            oVar4 = null;
                            i44 = 0;
                        }
                    }
                    HashSet<c> hashSet = g(c.a.LEFT).f4374a;
                    if (hashSet != null) {
                        Iterator<c> it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            r.i.a(it2.next().f4377d, 0, arrayList12, null);
                        }
                    }
                    HashSet<c> hashSet2 = g(c.a.RIGHT).f4374a;
                    if (hashSet2 != null) {
                        Iterator<c> it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            r.i.a(it3.next().f4377d, 0, arrayList12, null);
                        }
                    }
                    c.a aVar4 = c.a.CENTER;
                    HashSet<c> hashSet3 = g(aVar4).f4374a;
                    if (hashSet3 != null) {
                        Iterator<c> it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            r.i.a(it4.next().f4377d, 0, arrayList12, null);
                        }
                    }
                    o oVar5 = null;
                    if (arrayList10 != null) {
                        Iterator it5 = arrayList10.iterator();
                        while (it5.hasNext()) {
                            r.i.a((d) it5.next(), 0, arrayList12, null);
                        }
                    }
                    if (arrayList8 != null) {
                        Iterator it6 = arrayList8.iterator();
                        while (it6.hasNext()) {
                            r.i.a((f) it6.next(), 1, arrayList12, null);
                        }
                    }
                    int i45 = 1;
                    if (arrayList9 != null) {
                        for (h hVar3 : arrayList9) {
                            o oVarA2 = r.i.a(hVar3, i45, arrayList12, oVar5);
                            hVar3.F(i45, oVarA2, arrayList12);
                            oVarA2.a(arrayList12);
                            oVar5 = null;
                            i45 = 1;
                        }
                    }
                    HashSet<c> hashSet4 = g(c.a.TOP).f4374a;
                    if (hashSet4 != null) {
                        Iterator<c> it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            r.i.a(it7.next().f4377d, 1, arrayList12, null);
                        }
                    }
                    HashSet<c> hashSet5 = g(c.a.BASELINE).f4374a;
                    if (hashSet5 != null) {
                        Iterator<c> it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            r.i.a(it8.next().f4377d, 1, arrayList12, null);
                        }
                    }
                    HashSet<c> hashSet6 = g(c.a.BOTTOM).f4374a;
                    if (hashSet6 != null) {
                        Iterator<c> it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            r.i.a(it9.next().f4377d, 1, arrayList12, null);
                        }
                    }
                    HashSet<c> hashSet7 = g(aVar4).f4374a;
                    if (hashSet7 != null) {
                        Iterator<c> it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            r.i.a(it10.next().f4377d, 1, arrayList12, null);
                        }
                    }
                    char c11 = 1;
                    if (arrayList11 != null) {
                        Iterator it11 = arrayList11.iterator();
                        while (it11.hasNext()) {
                            r.i.a((d) it11.next(), 1, arrayList12, null);
                        }
                    }
                    int i46 = 0;
                    while (i46 < size5) {
                        d dVar12 = arrayList5.get(i46);
                        int[] iArr5 = dVar12.P;
                        if (iArr5[0] == 3 && iArr5[c11] == 3) {
                            int i47 = dVar12.f4410k0;
                            int size6 = arrayList12.size();
                            int i48 = 0;
                            while (true) {
                                if (i48 >= size6) {
                                    oVar2 = null;
                                    break;
                                }
                                oVar2 = arrayList12.get(i48);
                                if (i47 == oVar2.f4722b) {
                                    break;
                                } else {
                                    i48++;
                                }
                            }
                            int i49 = dVar12.f4412l0;
                            int size7 = arrayList12.size();
                            int i50 = 0;
                            while (true) {
                                if (i50 >= size7) {
                                    oVar3 = null;
                                    break;
                                }
                                oVar3 = arrayList12.get(i50);
                                if (i49 == oVar3.f4722b) {
                                    break;
                                } else {
                                    i50++;
                                }
                            }
                            if (oVar2 != null && oVar3 != null) {
                                oVar2.c(0, oVar3);
                                oVar3.f4723c = 2;
                                arrayList12.remove(oVar2);
                            }
                        }
                        i46++;
                        c11 = 1;
                    }
                    if (arrayList12.size() > 1) {
                        int i51 = 0;
                        if (objArr[0] == 2) {
                            int i52 = 0;
                            oVar = null;
                            for (o oVar6 : arrayList12) {
                                if (oVar6.f4723c == 1) {
                                    cVar2 = cVar11;
                                } else {
                                    cVar2 = cVar11;
                                    int iB2 = oVar6.b(cVar2, i51);
                                    if (iB2 > i52) {
                                        oVar = oVar6;
                                        i52 = iB2;
                                    }
                                }
                                cVar11 = cVar2;
                                i51 = 0;
                            }
                            cVar = cVar11;
                            if (oVar != null) {
                                A(1);
                                C(i52);
                            }
                            if (objArr[1] != 2) {
                                int i53 = 0;
                                o oVar7 = null;
                                for (o oVar8 : arrayList12) {
                                    if (oVar8.f4723c != 0 && (iB = oVar8.b(cVar, 1)) > i53) {
                                        oVar7 = oVar8;
                                        i53 = iB;
                                    }
                                }
                                if (oVar7 != null) {
                                    B(1);
                                    z(i53);
                                } else {
                                    oVar7 = null;
                                }
                                if (oVar != null || oVar7 != null) {
                                    z14 = true;
                                }
                            }
                            boolean z22 = !L(64) || L(128);
                            cVar.getClass();
                            cVar.f4196g = false;
                            if (this.f4433y0 == 0 && z22) {
                                c6 = 1;
                                cVar.f4196g = true;
                            } else {
                                c6 = 1;
                            }
                            ArrayList<d> arrayList13 = this.f4440m0;
                            boolean z23 = objArr[0] != 2 || objArr[c6] == 2;
                            this.f4430u0 = 0;
                            this.f4431v0 = 0;
                            i12 = i7;
                            for (i13 = 0; i13 < i12; i13++) {
                                d dVar13 = this.f4440m0.get(i13);
                                if (dVar13 instanceof j) {
                                    ((j) dVar13).F();
                                }
                            }
                            boolean zL = L(64);
                            z6 = z5;
                            int i54 = 0;
                            z7 = true;
                            while (z7) {
                                int i55 = i54 + 1;
                                try {
                                    cVar.u();
                                    this.f4430u0 = 0;
                                    this.f4431v0 = 0;
                                    e(cVar);
                                    for (int i56 = 0; i56 < i12; i56++) {
                                        this.f4440m0.get(i56).e(cVar);
                                    }
                                    H(cVar);
                                    try {
                                        WeakReference<c> weakReference4 = this.B0;
                                        if (weakReference4 != null) {
                                            try {
                                                if (weakReference4.get() != null) {
                                                    Object obj6 = obj2;
                                                    try {
                                                        obj2 = obj6;
                                                        cVar.f(cVar.l((c) this.B0.get()), cVar.l(obj6), 0, 5);
                                                        this.B0 = null;
                                                        weakReference = this.D0;
                                                        if (weakReference != null && weakReference.get() != null) {
                                                            cVar.f(cVar.l(this.H), cVar.l((c) this.D0.get()), 0, 5);
                                                            this.D0 = null;
                                                        }
                                                        weakReference2 = this.C0;
                                                        if (weakReference2 != null && weakReference2.get() != null) {
                                                            obj3 = obj;
                                                            try {
                                                                obj = obj3;
                                                                cVar.f(cVar.l((c) this.C0.get()), cVar.l(obj3), 0, 5);
                                                                try {
                                                                    this.C0 = null;
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    z7 = true;
                                                                    e.printStackTrace();
                                                                    z8 = z7;
                                                                    System.out.println("EXCEPTION : " + e);
                                                                }
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                obj = obj3;
                                                                z7 = true;
                                                                e.printStackTrace();
                                                                z8 = z7;
                                                                System.out.println("EXCEPTION : " + e);
                                                                boolean[] zArr = c.a.P;
                                                                if (z8) {
                                                                }
                                                                if (z23) {
                                                                    z9 = z23;
                                                                    z10 = false;
                                                                }
                                                                iMax = Math.max(this.Y, k());
                                                                if (iMax > k()) {
                                                                }
                                                                iMax2 = Math.max(this.Z, i());
                                                                if (iMax2 > i()) {
                                                                }
                                                                if (!z13) {
                                                                }
                                                                z6 = z13;
                                                                z7 = z12;
                                                                i54 = i55;
                                                                z23 = z9;
                                                            }
                                                        }
                                                        weakReference3 = this.E0;
                                                        if (weakReference3 == null && weakReference3.get() != null) {
                                                            cVar.f(cVar.l(this.G), cVar.l((c) this.E0.get()), 0, 5);
                                                            this.E0 = null;
                                                        }
                                                        cVar.q();
                                                        z8 = true;
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        obj2 = obj6;
                                                        z7 = true;
                                                        e.printStackTrace();
                                                        z8 = z7;
                                                        System.out.println("EXCEPTION : " + e);
                                                        boolean[] zArr2 = c.a.P;
                                                        if (z8) {
                                                        }
                                                        if (z23) {
                                                        }
                                                        iMax = Math.max(this.Y, k());
                                                        if (iMax > k()) {
                                                        }
                                                        iMax2 = Math.max(this.Z, i());
                                                        if (iMax2 > i()) {
                                                        }
                                                        if (!z13) {
                                                        }
                                                        z6 = z13;
                                                        z7 = z12;
                                                        i54 = i55;
                                                        z23 = z9;
                                                    }
                                                } else {
                                                    weakReference = this.D0;
                                                    if (weakReference != null) {
                                                        cVar.f(cVar.l(this.H), cVar.l((c) this.D0.get()), 0, 5);
                                                        this.D0 = null;
                                                    }
                                                    weakReference2 = this.C0;
                                                    if (weakReference2 != null) {
                                                        obj3 = obj;
                                                        obj = obj3;
                                                        cVar.f(cVar.l((c) this.C0.get()), cVar.l(obj3), 0, 5);
                                                        this.C0 = null;
                                                    }
                                                    weakReference3 = this.E0;
                                                    if (weakReference3 == null) {
                                                        cVar.q();
                                                        z8 = true;
                                                    }
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                            }
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                }
                                boolean[] zArr22 = c.a.P;
                                if (z8) {
                                    zArr22[2] = false;
                                    boolean zL2 = L(64);
                                    E(cVar, zL2);
                                    int i57 = 0;
                                    for (int size8 = this.f4440m0.size(); i57 < size8; size8 = size8) {
                                        this.f4440m0.get(i57).E(cVar, zL2);
                                        i57++;
                                    }
                                } else {
                                    E(cVar, zL);
                                    for (int i58 = 0; i58 < i12; i58++) {
                                        this.f4440m0.get(i58).E(cVar, zL);
                                    }
                                }
                                if (z23 && i55 < 8 && zArr22[2]) {
                                    int i59 = 0;
                                    int iMax5 = 0;
                                    int iMax6 = 0;
                                    while (i59 < i12) {
                                        d dVar14 = this.f4440m0.get(i59);
                                        iMax5 = Math.max(iMax5, dVar14.k() + dVar14.V);
                                        iMax6 = Math.max(iMax6, dVar14.i() + dVar14.W);
                                        i59++;
                                        z23 = z23;
                                    }
                                    z9 = z23;
                                    int iMax7 = Math.max(this.Y, iMax5);
                                    int iMax8 = Math.max(this.Z, iMax6);
                                    if (i11 != 2 || k() >= iMax7) {
                                        z10 = false;
                                    } else {
                                        C(iMax7);
                                        objArr[0] = 2;
                                        z10 = true;
                                        z6 = true;
                                    }
                                    if (i8 == 2 && i() < iMax8) {
                                        z(iMax8);
                                        objArr[1] = 2;
                                        z10 = true;
                                        z6 = true;
                                    }
                                } else {
                                    z9 = z23;
                                    z10 = false;
                                }
                                iMax = Math.max(this.Y, k());
                                if (iMax > k()) {
                                    C(iMax);
                                    r6 = 1;
                                    objArr[0] = 1;
                                    z10 = true;
                                    z11 = true;
                                } else {
                                    r6 = 1;
                                    z11 = z6;
                                }
                                iMax2 = Math.max(this.Z, i());
                                if (iMax2 > i()) {
                                    z(iMax2);
                                    objArr[r6] = r6;
                                    z13 = true;
                                    z12 = true;
                                } else {
                                    z12 = z10;
                                    z13 = z11;
                                }
                                if (!z13) {
                                    if (objArr[0] == 2 && i10 > 0 && k() > i10) {
                                        this.f4434z0 = r6;
                                        objArr[0] = r6;
                                        C(i10);
                                        z13 = true;
                                        z12 = true;
                                    }
                                    if (objArr[r6] == 2 && i9 > 0 && i() > i9) {
                                        this.A0 = r6;
                                        objArr[r6] = r6;
                                        z(i9);
                                        z12 = true;
                                        z6 = true;
                                    }
                                    z7 = z12;
                                    i54 = i55;
                                    z23 = z9;
                                }
                                z6 = z13;
                                z7 = z12;
                                i54 = i55;
                                z23 = z9;
                            }
                            this.f4440m0 = arrayList13;
                            if (z6) {
                                objArr[0] = i11;
                                objArr[1] = i8;
                            }
                            w(cVar.f4201l);
                        }
                        cVar = cVar11;
                        oVar = null;
                        if (objArr[1] != 2) {
                        }
                        if (L(64)) {
                        }
                        cVar.getClass();
                        cVar.f4196g = false;
                        if (this.f4433y0 == 0) {
                            c6 = 1;
                        }
                        ArrayList<d> arrayList132 = this.f4440m0;
                        if (objArr[0] != 2) {
                        }
                        this.f4430u0 = 0;
                        this.f4431v0 = 0;
                        i12 = i7;
                        while (i13 < i12) {
                        }
                        boolean zL3 = L(64);
                        z6 = z5;
                        int i542 = 0;
                        z7 = true;
                        while (z7) {
                        }
                        this.f4440m0 = arrayList132;
                        if (z6) {
                        }
                        w(cVar.f4201l);
                    }
                    cVar = cVar11;
                    z14 = false;
                }
            }
            if (z14) {
                i11 = i15;
                if (i11 == 2) {
                    i16 = i5;
                    if (i16 >= k() || i16 <= 0) {
                        iK = k();
                        i8 = i14;
                        if (i8 != 2) {
                            i17 = i6;
                            if (i17 >= i() || i17 <= 0) {
                                i18 = i();
                                i9 = i18;
                                i10 = iK;
                                z5 = true;
                                if (L(64)) {
                                }
                                cVar.getClass();
                                cVar.f4196g = false;
                                if (this.f4433y0 == 0) {
                                }
                                ArrayList<d> arrayList1322 = this.f4440m0;
                                if (objArr[0] != 2) {
                                }
                                this.f4430u0 = 0;
                                this.f4431v0 = 0;
                                i12 = i7;
                                while (i13 < i12) {
                                }
                                boolean zL32 = L(64);
                                z6 = z5;
                                int i5422 = 0;
                                z7 = true;
                                while (z7) {
                                }
                                this.f4440m0 = arrayList1322;
                                if (z6) {
                                }
                                w(cVar.f4201l);
                            }
                            z(i17);
                            this.A0 = true;
                        } else {
                            i17 = i6;
                        }
                        i18 = i17;
                        i9 = i18;
                        i10 = iK;
                        z5 = true;
                        if (L(64)) {
                        }
                        cVar.getClass();
                        cVar.f4196g = false;
                        if (this.f4433y0 == 0) {
                        }
                        ArrayList<d> arrayList13222 = this.f4440m0;
                        if (objArr[0] != 2) {
                        }
                        this.f4430u0 = 0;
                        this.f4431v0 = 0;
                        i12 = i7;
                        while (i13 < i12) {
                        }
                        boolean zL322 = L(64);
                        z6 = z5;
                        int i54222 = 0;
                        z7 = true;
                        while (z7) {
                        }
                        this.f4440m0 = arrayList13222;
                        if (z6) {
                        }
                        w(cVar.f4201l);
                    }
                    C(i16);
                    this.f4434z0 = true;
                } else {
                    i16 = i5;
                }
                iK = i16;
                i8 = i14;
                if (i8 != 2) {
                }
                i18 = i17;
                i9 = i18;
                i10 = iK;
                z5 = true;
                if (L(64)) {
                }
                cVar.getClass();
                cVar.f4196g = false;
                if (this.f4433y0 == 0) {
                }
                ArrayList<d> arrayList132222 = this.f4440m0;
                if (objArr[0] != 2) {
                }
                this.f4430u0 = 0;
                this.f4431v0 = 0;
                i12 = i7;
                while (i13 < i12) {
                }
                boolean zL3222 = L(64);
                z6 = z5;
                int i542222 = 0;
                z7 = true;
                while (z7) {
                }
                this.f4440m0 = arrayList132222;
                if (z6) {
                }
                w(cVar.f4201l);
            }
            i9 = i6;
            i10 = i5;
            i8 = i14;
            i11 = i15;
        }
        z5 = false;
        if (L(64)) {
        }
        cVar.getClass();
        cVar.f4196g = false;
        if (this.f4433y0 == 0) {
        }
        ArrayList<d> arrayList1322222 = this.f4440m0;
        if (objArr[0] != 2) {
        }
        this.f4430u0 = 0;
        this.f4431v0 = 0;
        i12 = i7;
        while (i13 < i12) {
        }
        boolean zL32222 = L(64);
        z6 = z5;
        int i5422222 = 0;
        z7 = true;
        while (z7) {
        }
        this.f4440m0 = arrayList1322222;
        if (z6) {
        }
        w(cVar.f4201l);
    }

    public final void H(p.c cVar) {
        boolean zL = L(64);
        b(cVar, zL);
        int size = this.f4440m0.size();
        boolean z5 = false;
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = this.f4440m0.get(i5);
            boolean[] zArr = dVar.O;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar instanceof a) {
                z5 = true;
            }
        }
        if (z5) {
            for (int i6 = 0; i6 < size; i6++) {
                d dVar2 = this.f4440m0.get(i6);
                if (dVar2 instanceof a) {
                    a aVar = (a) dVar2;
                    for (int i7 = 0; i7 < aVar.n0; i7++) {
                        d dVar3 = aVar.f4439m0[i7];
                        int i8 = aVar.f4356o0;
                        if (i8 == 0 || i8 == 1) {
                            dVar3.O[0] = true;
                        } else if (i8 == 2 || i8 == 3) {
                            dVar3.O[1] = true;
                        }
                    }
                }
            }
        }
        for (int i9 = 0; i9 < size; i9++) {
            d dVar4 = this.f4440m0.get(i9);
            dVar4.getClass();
            if ((dVar4 instanceof i) || (dVar4 instanceof f)) {
                dVar4.b(cVar, zL);
            }
        }
        if (p.c.f4189p) {
            HashSet<d> hashSet = new HashSet<>();
            for (int i10 = 0; i10 < size; i10++) {
                d dVar5 = this.f4440m0.get(i10);
                dVar5.getClass();
                if (!((dVar5 instanceof i) || (dVar5 instanceof f))) {
                    hashSet.add(dVar5);
                }
            }
            a(this, cVar, hashSet, this.P[0] == 2 ? 0 : 1, false);
            for (d dVar6 : hashSet) {
                c.a.r(this, cVar, dVar6);
                dVar6.b(cVar, zL);
            }
        } else {
            for (int i11 = 0; i11 < size; i11++) {
                d dVar7 = this.f4440m0.get(i11);
                if (dVar7 instanceof e) {
                    int[] iArr = dVar7.P;
                    int i12 = iArr[0];
                    int i13 = iArr[1];
                    if (i12 == 2) {
                        dVar7.A(1);
                    }
                    if (i13 == 2) {
                        dVar7.B(1);
                    }
                    dVar7.b(cVar, zL);
                    if (i12 == 2) {
                        dVar7.A(i12);
                    }
                    if (i13 == 2) {
                        dVar7.B(i13);
                    }
                } else {
                    c.a.r(this, cVar, dVar7);
                    if (!((dVar7 instanceof i) || (dVar7 instanceof f))) {
                        dVar7.b(cVar, zL);
                    }
                }
            }
        }
        if (this.f4430u0 > 0) {
            c.a.i(this, cVar, null, 0);
        }
        if (this.f4431v0 > 0) {
            c.a.i(this, cVar, null, 1);
        }
    }
}
