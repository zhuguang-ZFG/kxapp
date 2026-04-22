package r;

import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {
    public static boolean b(int i5, int i6, int i7, int i8) {
        return (i7 == 1 || i7 == 2 || (i7 == 4 && i5 != 2)) || (i8 == 1 || i8 == 2 || (i8 == 4 && i6 != 2));
    }

    public static o a(q.d dVar, int i5, ArrayList<o> arrayList, o oVar) {
        boolean z5;
        q.c cVar;
        int i6;
        int i7 = i5 == 0 ? dVar.f4410k0 : dVar.f4412l0;
        if (i7 != -1 && (oVar == null || i7 != oVar.f4722b)) {
            int i8 = 0;
            while (true) {
                if (i8 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i8);
                if (oVar2.f4722b == i7) {
                    if (oVar != null) {
                        oVar.c(i5, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i8++;
                }
            }
        } else if (i7 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if (dVar instanceof q.h) {
                q.h hVar = (q.h) dVar;
                int i9 = 0;
                while (true) {
                    if (i9 >= hVar.n0) {
                        i6 = -1;
                        break;
                    }
                    q.d dVar2 = hVar.f4439m0[i9];
                    if ((i5 == 0 && (i6 = dVar2.f4410k0) != -1) || (i5 == 1 && (i6 = dVar2.f4412l0) != -1)) {
                        break;
                    }
                    i9++;
                }
                if (i6 != -1) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= arrayList.size()) {
                            break;
                        }
                        o oVar3 = arrayList.get(i10);
                        if (oVar3.f4722b == i6) {
                            oVar = oVar3;
                            break;
                        }
                        i10++;
                    }
                }
            }
            if (oVar == null) {
                oVar = new o(i5);
            }
            arrayList.add(oVar);
        }
        ArrayList<q.d> arrayList2 = oVar.f4721a;
        if (arrayList2.contains(dVar)) {
            z5 = false;
        } else {
            arrayList2.add(dVar);
            z5 = true;
        }
        if (z5) {
            if (dVar instanceof q.f) {
                q.f fVar = (q.f) dVar;
                fVar.f4437p0.b(fVar.f4438q0 == 0 ? 1 : 0, oVar, arrayList);
            }
            int i11 = oVar.f4722b;
            if (i5 == 0) {
                dVar.f4410k0 = i11;
                dVar.E.b(i5, oVar, arrayList);
                cVar = dVar.G;
            } else {
                dVar.f4412l0 = i11;
                dVar.F.b(i5, oVar, arrayList);
                dVar.I.b(i5, oVar, arrayList);
                cVar = dVar.H;
            }
            cVar.b(i5, oVar, arrayList);
            dVar.L.b(i5, oVar, arrayList);
        }
        return oVar;
    }
}
