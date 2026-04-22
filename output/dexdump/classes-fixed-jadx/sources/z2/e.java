package z2;

import t2.b0;
import t2.j;
import t2.k;
import t2.p;
import t2.q;
import t2.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements q {
    @Override // t2.q
    public final void a(p pVar, y3.c cVar) {
        if (pVar.F("Expect") || !(pVar instanceof k)) {
            return;
        }
        b0 b0VarA = pVar.u().a();
        j jVarE = ((k) pVar).e();
        if (jVarE == null || jVarE.getContentLength() == 0 || b0VarA.b(u.f) || !a.d(cVar).e().f5815a) {
            return;
        }
        pVar.r("Expect", "100-continue");
    }
}
