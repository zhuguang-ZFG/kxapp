package z2;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import t2.m;
import t2.p;
import t2.q;
import u2.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6220b;

    public d() {
        this.f6219a = 0;
        this.f6220b = new c.a(d.class);
    }

    public d(String str) {
        this.f6219a = 1;
        this.f6220b = str;
    }

    @Override // t2.q
    public final void a(p pVar, y3.c cVar) {
        v2.e eVar;
        e3.b bVar;
        m mVarC;
        u2.b bVarA;
        u2.b bVarA2;
        int i5 = this.f6219a;
        Object obj = this.f6220b;
        switch (i5) {
            case 0:
                a aVarD = a.d(cVar);
                v2.a aVar = (v2.a) aVarD.b(v2.a.class, "http.auth.auth-cache");
                if (aVar == null || (eVar = (v2.e) aVarD.b(v2.e.class, "http.auth.credentials-provider")) == null || (bVar = (e3.b) aVarD.b(e3.a.class, "http.route")) == null || (mVarC = aVarD.c()) == null) {
                    ((c.a) obj).getClass();
                    break;
                } else {
                    if (mVarC.f4957d < 0) {
                        mVarC = new m(mVarC.f4955a, bVar.d().f4957d, mVarC.f4958e);
                    }
                    u2.e eVar2 = (u2.e) aVarD.b(u2.e.class, "http.auth.target-scope");
                    if (eVar2 != null && eVar2.f5119a == 1 && (bVarA2 = aVar.a(mVarC)) != null) {
                        b(mVarC, bVarA2, eVar2, eVar);
                    }
                    m mVarE = bVar.e();
                    u2.e eVar3 = (u2.e) aVarD.b(u2.e.class, "http.auth.proxy-scope");
                    if (mVarE != null && eVar3 != null && eVar3.f5119a == 1 && (bVarA = aVar.a(mVarE)) != null) {
                        b(mVarE, bVarA, eVar3, eVar);
                        break;
                    }
                }
                break;
            default:
                if (!pVar.F(HttpHeaders.USER_AGENT)) {
                    w3.c cVarK = pVar.k();
                    String str = cVarK != null ? (String) cVarK.getParameter("http.useragent") : null;
                    if (str == null) {
                        str = (String) obj;
                    }
                    if (str != null) {
                        pVar.r(HttpHeaders.USER_AGENT, str);
                    }
                }
                break;
        }
    }

    public final void b(m mVar, u2.b bVar, u2.e eVar, v2.e eVar2) {
        int i5;
        String strF = bVar.f();
        c.a aVar = (c.a) this.f6220b;
        aVar.getClass();
        i iVarB = eVar2.b(new u2.d(mVar, strF));
        if (iVarB != null) {
            if ("BASIC".equalsIgnoreCase(bVar.f())) {
                i5 = 2;
            } else {
                i5 = 5;
            }
            eVar.b(i5);
            eVar.f5120b = bVar;
            eVar.f5121c = iVarB;
            eVar.f5122d = null;
            return;
        }
        aVar.getClass();
    }
}
