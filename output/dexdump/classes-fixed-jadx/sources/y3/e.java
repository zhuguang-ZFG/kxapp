package y3;

import java.io.IOException;
import t2.a0;
import t2.b0;
import t2.k;
import t2.l;
import t2.p;
import t2.r;
import t2.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6131a;

    public e() {
        c.a.e0(3000, "Wait for continue time");
        this.f6131a = 3000;
    }

    public static boolean a(p pVar, r rVar) {
        int iB;
        return ("HEAD".equalsIgnoreCase(pVar.u().c()) || (iB = rVar.S().b()) < 200 || iB == 204 || iB == 304 || iB == 205) ? false : true;
    }

    public static r b(p pVar, p3.c cVar, c cVar2) {
        r rVarD = null;
        int iB = 0;
        while (true) {
            if (rVarD != null && iB >= 200) {
                return rVarD;
            }
            rVarD = cVar.D();
            if (a(pVar, rVarD)) {
                cVar.m(rVarD);
            }
            iB = rVarD.S().b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r c(p pVar, p3.c cVar, c cVar2) throws a0 {
        boolean z5;
        cVar2.a(cVar, "http.connection");
        cVar2.a(Boolean.FALSE, "http.request_sent");
        cVar.n(pVar);
        r rVar = null;
        if (pVar instanceof k) {
            b0 b0VarA = pVar.u().a();
            k kVar = (k) pVar;
            if (!kVar.h() || b0VarA.b(u.f)) {
                z5 = true;
                if (z5) {
                    cVar.C(kVar);
                }
            } else {
                cVar.flush();
                if (cVar.l(this.f6131a)) {
                    r rVarD = cVar.D();
                    if (a(pVar, rVarD)) {
                        cVar.m(rVarD);
                    }
                    int iB = rVarD.S().b();
                    if (iB < 200) {
                        if (iB != 100) {
                            throw new a0("Unexpected response: " + rVarD.S());
                        }
                        z5 = true;
                        if (z5) {
                        }
                    } else {
                        z5 = false;
                        rVar = rVarD;
                        if (z5) {
                        }
                    }
                }
            }
        }
        cVar.flush();
        cVar2.a(Boolean.TRUE, "http.request_sent");
        return rVar;
    }

    public final r d(p pVar, p3.c cVar, c cVar2) throws l, IOException {
        try {
            r rVarC = c(pVar, cVar, cVar2);
            if (rVarC == null) {
                return b(pVar, cVar, cVar2);
            }
            return rVarC;
        } catch (IOException e5) {
            try {
                cVar.close();
            } catch (IOException unused) {
            }
            throw e5;
        } catch (RuntimeException e6) {
            try {
                cVar.close();
            } catch (IOException unused2) {
            }
            throw e6;
        } catch (l e7) {
            try {
                cVar.close();
            } catch (IOException unused3) {
            }
            throw e7;
        }
    }
}
