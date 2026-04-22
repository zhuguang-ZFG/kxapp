package r;

import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<p> f4718b = new ArrayList<>();

    public m(p pVar) {
        this.f4717a = null;
        this.f4717a = pVar;
    }

    public static long a(f fVar, long j5) {
        p pVar = fVar.f4706d;
        if (pVar instanceof k) {
            return j5;
        }
        ArrayList arrayList = fVar.f4712k;
        int size = arrayList.size();
        long jMin = j5;
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = (d) arrayList.get(i5);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f4706d != pVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f) + j5));
                }
            }
        }
        if (fVar != pVar.f4733i) {
            return jMin;
        }
        long j6 = pVar.j();
        f fVar3 = pVar.f4732h;
        long j7 = j5 - j6;
        return Math.min(Math.min(jMin, a(fVar3, j7)), j7 - ((long) fVar3.f));
    }

    public static long b(f fVar, long j5) {
        p pVar = fVar.f4706d;
        if (pVar instanceof k) {
            return j5;
        }
        ArrayList arrayList = fVar.f4712k;
        int size = arrayList.size();
        long jMax = j5;
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = (d) arrayList.get(i5);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f4706d != pVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f) + j5));
                }
            }
        }
        if (fVar != pVar.f4732h) {
            return jMax;
        }
        long j6 = pVar.j();
        f fVar3 = pVar.f4733i;
        long j7 = j5 + j6;
        return Math.max(Math.max(jMax, b(fVar3, j7)), j7 - ((long) fVar3.f));
    }
}
