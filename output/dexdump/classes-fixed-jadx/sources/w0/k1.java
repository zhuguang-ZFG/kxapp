package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k1 extends i1 {
    @Override // w0.i1
    public final String a(f4 f4Var, q qVar) {
        qVar.getClass();
        androidx.appcompat.widget.x xVar = new androidx.appcompat.widget.x(1);
        try {
            int iE = androidx.activity.b.e(qVar.m());
            if (iE != 33) {
                if (iE != 197) {
                    if (iE != 550) {
                        if (iE != 1607) {
                            if (iE == 1736) {
                                j1.n((v3) qVar, "rings", f4Var, xVar);
                            } else {
                                throw new RuntimeException("not implemented for this geometry type");
                            }
                        } else {
                            j1.n((w3) qVar, "paths", f4Var, xVar);
                        }
                    } else {
                        j1.l((y) qVar, f4Var, xVar);
                    }
                } else {
                    j1.k((p) qVar, f4Var, xVar);
                }
            } else {
                j1.m((t3) qVar, f4Var, xVar);
            }
        } catch (Exception unused) {
        }
        xVar.i(0);
        return ((StringBuilder) xVar.f942a).toString();
    }
}
