package u4;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q extends AbstractList<g> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f5158d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g[] f5159a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f5160c;

    public q(g[] gVarArr, int[] iArr) {
        this.f5159a = gVarArr;
        this.f5160c = iArr;
    }

    public static void a(long j5, d dVar, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        int iIntValue;
        int i8;
        int i9;
        int i10;
        int i11;
        d dVar2;
        if (i6 >= i7) {
            throw new AssertionError();
        }
        for (int i12 = i6; i12 < i7; i12++) {
            if (((g) arrayList.get(i12)).j() < i5) {
                throw new AssertionError();
            }
        }
        g gVar = (g) arrayList.get(i6);
        g gVar2 = (g) arrayList.get(i7 - 1);
        if (i5 == gVar.j()) {
            int i13 = i6 + 1;
            i8 = i13;
            iIntValue = ((Integer) arrayList2.get(i6)).intValue();
            gVar = (g) arrayList.get(i13);
        } else {
            iIntValue = -1;
            i8 = i6;
        }
        long j6 = 4;
        if (gVar.e(i5) == gVar2.e(i5)) {
            int iMin = Math.min(gVar.j(), gVar2.j());
            int i14 = 0;
            for (int i15 = i5; i15 < iMin && gVar.e(i15) == gVar2.e(i15); i15++) {
                i14++;
            }
            long j7 = 1 + j5 + ((long) ((int) (dVar.f5137c / 4))) + 2 + ((long) i14);
            dVar.F(-i14);
            dVar.F(iIntValue);
            int i16 = i5;
            while (true) {
                i9 = i5 + i14;
                if (i16 >= i9) {
                    break;
                }
                dVar.F(gVar.e(i16) & 255);
                i16++;
            }
            if (i8 + 1 == i7) {
                if (i9 != ((g) arrayList.get(i8)).j()) {
                    throw new AssertionError();
                }
                dVar.F(((Integer) arrayList2.get(i8)).intValue());
                return;
            } else {
                d dVar3 = new d();
                dVar.F((int) ((((long) ((int) (dVar3.f5137c / 4))) + j7) * (-1)));
                a(j7, dVar3, i9, arrayList, i8, i7, arrayList2);
                dVar.write(dVar3, dVar3.f5137c);
                return;
            }
        }
        int i17 = 1;
        for (int i18 = i8 + 1; i18 < i7; i18++) {
            if (((g) arrayList.get(i18 - 1)).e(i5) != ((g) arrayList.get(i18)).e(i5)) {
                i17++;
            }
        }
        long j8 = j5 + ((long) ((int) (dVar.f5137c / 4))) + 2 + ((long) (i17 * 2));
        dVar.F(i17);
        dVar.F(iIntValue);
        for (int i19 = i8; i19 < i7; i19++) {
            byte bE = ((g) arrayList.get(i19)).e(i5);
            if (i19 == i8 || bE != ((g) arrayList.get(i19 - 1)).e(i5)) {
                dVar.F(bE & 255);
            }
        }
        d dVar4 = new d();
        int i20 = i8;
        while (i20 < i7) {
            byte bE2 = ((g) arrayList.get(i20)).e(i5);
            int i21 = i20 + 1;
            int i22 = i21;
            while (true) {
                if (i22 >= i7) {
                    i10 = i7;
                    break;
                } else {
                    if (bE2 != ((g) arrayList.get(i22)).e(i5)) {
                        i10 = i22;
                        break;
                    }
                    i22++;
                }
            }
            if (i21 == i10 && i5 + 1 == ((g) arrayList.get(i20)).j()) {
                dVar.F(((Integer) arrayList2.get(i20)).intValue());
                i11 = i10;
                dVar2 = dVar4;
            } else {
                dVar.F((int) ((((long) ((int) (dVar4.f5137c / j6))) + j8) * (-1)));
                i11 = i10;
                dVar2 = dVar4;
                a(j8, dVar4, i5 + 1, arrayList, i20, i10, arrayList2);
            }
            dVar4 = dVar2;
            i20 = i11;
            j6 = 4;
        }
        d dVar5 = dVar4;
        dVar.write(dVar5, dVar5.f5137c);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        return this.f5159a[i5];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5159a.length;
    }
}
