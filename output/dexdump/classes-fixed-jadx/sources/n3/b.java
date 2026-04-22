package n3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import t2.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3942e;

    public b(Charset charset) {
        super(charset);
        this.f3942e = false;
    }

    @Override // n3.a, u2.h
    public final t2.e a(u2.i iVar, p pVar) {
        c.a.Z(iVar, "Credentials");
        StringBuilder sb = new StringBuilder();
        sb.append(iVar.b().getName());
        sb.append(":");
        sb.append(iVar.a() == null ? "null" : iVar.a());
        String string = sb.toString();
        String strName = (String) pVar.k().getParameter("http.auth.credential-charset");
        if (strName == null) {
            Charset charset = this.f4002d;
            if (charset == null) {
                charset = t2.c.f4953b;
            }
            strName = charset.name();
        }
        byte[] bArrA = l3.a.a(c.a.D(string, strName));
        a4.b bVar = new a4.b(32);
        int i5 = this.f3941a;
        bVar.c(i5 != 0 && i5 == 2 ? "Proxy-Authorization" : HttpHeaders.AUTHORIZATION);
        bVar.c(": Basic ");
        bVar.b(0, bArrA.length, bArrA);
        return new v3.n(bVar);
    }

    @Override // n3.a, u2.b
    public final void b(t2.e eVar) throws u2.k {
        super.b(eVar);
        this.f3942e = true;
    }

    @Override // u2.b
    public final boolean d() {
        return false;
    }

    @Override // u2.b
    public final boolean e() {
        return this.f3942e;
    }

    @Override // u2.b
    public final String f() {
        return "basic";
    }

    @Override // n3.a
    public final String toString() {
        return "BASIC [complete=" + this.f3942e + "]";
    }

    @Override // n3.a, u2.h
    @Deprecated
    public final v3.n a(u2.i iVar, p pVar) {
        new ConcurrentHashMap();
        return (v3.n) a(iVar, pVar);
    }
}
