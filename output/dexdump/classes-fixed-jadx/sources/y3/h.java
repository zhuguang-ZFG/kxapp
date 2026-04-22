package y3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.net.InetAddress;
import t2.a0;
import t2.b0;
import t2.i;
import t2.m;
import t2.n;
import t2.p;
import t2.q;
import t2.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements q {
    @Override // t2.q
    public final void a(p pVar, c cVar) throws a0 {
        d dVar = cVar instanceof d ? (d) cVar : new d(cVar);
        b0 b0VarA = pVar.u().a();
        if ((pVar.u().c().equalsIgnoreCase("CONNECT") && b0VarA.b(u.f)) || pVar.F(HttpHeaders.HOST)) {
            return;
        }
        m mVarC = dVar.c();
        if (mVarC == null) {
            i iVar = (i) dVar.b(i.class, "http.connection");
            if (iVar instanceof n) {
                n nVar = (n) iVar;
                InetAddress inetAddressM = nVar.M();
                int iW = nVar.w();
                if (inetAddressM != null) {
                    mVarC = new m(inetAddressM.getHostName(), iW, (String) null);
                }
            }
            if (mVarC == null) {
                if (!b0VarA.b(u.f)) {
                    throw new a0("Target host missing");
                }
                return;
            }
        }
        pVar.r(HttpHeaders.HOST, mVarC.a());
    }
}
