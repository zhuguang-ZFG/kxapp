package q;

import java.util.ArrayList;
import r.o;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class h extends d implements g {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public d[] f4439m0 = new d[4];
    public int n0 = 0;

    public final void F(int i5, o oVar, ArrayList arrayList) {
        for (int i6 = 0; i6 < this.n0; i6++) {
            d dVar = this.f4439m0[i6];
            ArrayList<d> arrayList2 = oVar.f4721a;
            if (!arrayList2.contains(dVar)) {
                arrayList2.add(dVar);
            }
        }
        for (int i7 = 0; i7 < this.n0; i7++) {
            r.i.a(this.f4439m0[i7], i5, arrayList, oVar);
        }
    }
}
