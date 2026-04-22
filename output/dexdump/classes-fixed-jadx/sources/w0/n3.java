package w0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import w0.d0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n3 extends d2.w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d2.w f5646b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5648d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5649e = false;
    public final boolean[] f = new boolean[4];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f5650g = new int[4];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5651h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5652i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5653j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<TreeMap<Integer, a>> f5654k = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g4 f5647c = null;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5655a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<b> f5656b = new ArrayList<>();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public q f5657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5659c;
    }

    public n3(d4 d4Var) {
        this.f5646b = d4Var;
    }

    @Override // d2.w
    public final int d() {
        return this.f5648d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0177, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [w0.q] */
    /* JADX WARN: Type inference failed for: r22v0, types: [w0.n3] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // d2.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q h() {
        ?? r12;
        int i5;
        q qVarK;
        d2.w wVar = null;
        if (this.f5649e && this.f5653j == this.f5651h) {
            return null;
        }
        while (true) {
            boolean z5 = this.f5649e;
            g4 g4Var = this.f5647c;
            ArrayList<TreeMap<Integer, a>> arrayList = this.f5654k;
            int i6 = 2;
            int i7 = 0;
            boolean z6 = true;
            boolean z7 = true;
            if (z5) {
                i5 = -1;
            } else {
                d2.w wVar2 = this.f5646b;
                if (wVar2 != null) {
                    q qVarH = wVar2.h();
                    r12 = qVarH;
                    if (qVarH == null) {
                        this.f5649e = true;
                        this.f5646b = wVar;
                        r12 = qVarH;
                    }
                } else {
                    r12 = wVar;
                }
                int[] iArr = this.f5650g;
                if (r12 != 0) {
                    int iK = r12.k();
                    this.f[iK] = true;
                    if (iK >= this.f5651h) {
                        k(iK, false, r12);
                        if (iK > this.f5651h) {
                            for (int i8 = 0; i8 < iK; i8++) {
                                arrayList.get(i8).clear();
                                this.f5652i -= iArr[i8];
                                iArr[i8] = 0;
                            }
                        }
                    }
                }
                if (this.f5652i > 0) {
                    int i9 = 0;
                    while (true) {
                        ?? r8 = z6;
                        if (i9 > this.f5651h) {
                            break;
                        }
                        while (iArr[i9] > r8) {
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            Set<Map.Entry<Integer, a>> setEntrySet = arrayList.get(i9).entrySet();
                            ?? r82 = r8;
                            for (Map.Entry<Integer, a> entry : setEntrySet) {
                                a value = entry.getValue();
                                if (this.f5649e || (value.f5655a > 10000 && value.f5656b.size() > 1)) {
                                    iArr[i9] = iArr[i9] - value.f5656b.size();
                                    int i10 = this.f5652i;
                                    ArrayList<b> arrayList4 = value.f5656b;
                                    this.f5652i = i10 - arrayList4.size();
                                    while (arrayList4.size() > 0) {
                                        arrayList2.add(arrayList4.get(arrayList4.size() - 1).f5657a);
                                        value.f5655a -= arrayList4.get(arrayList4.size() - 1).f5658b;
                                        arrayList4.remove(arrayList4.size() - 1);
                                    }
                                    arrayList3.add(entry);
                                }
                                i6 = 2;
                                i7 = 0;
                                r82 = 1;
                            }
                            setEntrySet.removeAll(arrayList3);
                            if (arrayList2.size() != 0) {
                                if (arrayList2.size() < i6) {
                                    throw new IllegalArgumentException("not enough geometries to dissolve");
                                }
                                int size = arrayList2.size();
                                int i11 = 0;
                                int iMax = 0;
                                ?? r83 = r82;
                                while (i11 < size) {
                                    iMax = Math.max(((q) arrayList2.get(i11)).k(), iMax);
                                    i11++;
                                    i6 = 2;
                                    i7 = 0;
                                    r83 = 1;
                                }
                                o oVar = new o();
                                oVar.n();
                                m mVar = new m();
                                int size2 = arrayList2.size();
                                int i12 = 0;
                                int i13 = -1;
                                int iA = -1;
                                ?? r84 = r83;
                                while (i7 < size2) {
                                    if (((q) arrayList2.get(i7)).k() == iMax) {
                                        if (!((q) arrayList2.get(i7)).o()) {
                                            q qVarI = l4.i((q) arrayList2.get(i7));
                                            if (iA == -1) {
                                                iA = mVar.a(qVarI);
                                            } else {
                                                int iM = qVarI.m();
                                                if (q.p(androidx.activity.b.e(iM))) {
                                                    mVar.c(iA, (w) qVarI);
                                                } else {
                                                    if (androidx.activity.b.e(iM) != 550) {
                                                        throw r.a();
                                                    }
                                                    mVar.d(iA, (y) qVarI);
                                                }
                                            }
                                            o oVar2 = new o();
                                            ((q) arrayList2.get(i7)).s(oVar2);
                                            oVar.j(oVar2);
                                            i12++;
                                        } else if (i13 == -1) {
                                        }
                                        i13 = i7;
                                    }
                                    i7++;
                                    i6 = 2;
                                    r84 = 1;
                                }
                                if (i12 < i6) {
                                    qVarK = l4.i((q) arrayList2.get(i13));
                                } else {
                                    qVarK = new l4().k(mVar, iA, v.a.c(iMax == 0 ? g4Var : null, oVar, r84), iMax == i6, true);
                                }
                                k(i9, r84, qVarK);
                                i7 = 0;
                                r8 = r84;
                            }
                        }
                        i9++;
                        i6 = 2;
                        i7 = 0;
                        z6 = true;
                    }
                }
                i5 = -1;
                z7 = this.f5649e;
            }
            if (z7) {
                int i14 = this.f5651h;
                if (i14 == i5) {
                    return null;
                }
                this.f5648d = 0;
                this.f5653j = i14;
                TreeMap<Integer, a> treeMap = arrayList.get(i14);
                Map.Entry<Integer, a> entryFirstEntry = treeMap.firstEntry();
                a value2 = entryFirstEntry.getValue();
                q qVar = value2.f5656b.get(r6.size() - 1).f5657a;
                boolean z8 = value2.f5656b.get(r5.size() - 1).f5659c;
                treeMap.remove(entryFirstEntry.getKey());
                if (!z8) {
                    return qVar;
                }
                HashMap<d0.a, d0> map = q1.f5689a;
                q qVarA = ((d3) q1.a(d0.a.Simplify)).a(qVar, g4Var);
                if (i14 != 0 || qVarA.m() != 2) {
                    return qVarA;
                }
                y yVar = new y(qVarA.j());
                if (!qVarA.o()) {
                    yVar.w((t3) qVarA);
                }
                return yVar;
            }
            wVar = null;
        }
    }

    public final void k(int i5, boolean z5, q qVar) {
        int iU;
        b bVar = new b();
        bVar.f5658b = -1;
        bVar.f5659c = false;
        bVar.f5657a = qVar;
        int iE = androidx.activity.b.e(qVar.m());
        if ((iE & 512) != 0) {
            iU = ((a0) qVar).u();
        } else if (iE == 33) {
            iU = 1;
        } else if (iE == 197) {
            iU = 4;
        } else {
            if (!((iE & 256) != 0)) {
                throw r.a();
            }
            iU = 2;
        }
        bVar.f5658b = iU;
        int iLog = iU > 0 ? (int) ((Math.log(iU) / Math.log(4.0d)) + 0.5d) : 0;
        int i6 = i5 + 1;
        ArrayList<TreeMap<Integer, a>> arrayList = this.f5654k;
        if (i6 > arrayList.size()) {
            int iMax = Math.max(2, i6);
            for (int i7 = 0; i7 < iMax; i7++) {
                arrayList.add(new TreeMap<>());
            }
        }
        a aVar = arrayList.get(i5).get(Integer.valueOf(iLog));
        if (aVar == null) {
            aVar = new a();
            arrayList.get(i5).put(Integer.valueOf(iLog), aVar);
        }
        bVar.f5659c = z5;
        aVar.f5655a += bVar.f5658b;
        aVar.f5656b.add(bVar);
        int[] iArr = this.f5650g;
        iArr[i5] = iArr[i5] + 1;
        this.f5652i++;
        this.f5651h = Math.max(this.f5651h, i5);
    }
}
