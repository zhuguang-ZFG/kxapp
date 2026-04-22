package y2;

import java.net.URI;
import t2.b0;
import t2.d0;
import t2.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class h extends a implements j, b {
    public b0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public URI f6119g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w2.a f6120h;

    @Override // y2.j
    public final URI E() {
        return this.f6119g;
    }

    public abstract String c();

    @Override // y2.b
    public final w2.a v() {
        return this.f6120h;
    }

    @Override // t2.o
    public final b0 a() {
        b0 b0Var = this.f;
        if (b0Var != null) {
            return b0Var;
        }
        w3.c cVarK = k();
        c.a.Z(cVarK, "HTTP parameters");
        Object parameter = cVarK.getParameter("http.protocol.version");
        return parameter == null ? u.f4960g : (b0) parameter;
    }

    public final String toString() {
        return c() + " " + this.f6119g + " " + a();
    }

    @Override // t2.p
    public final d0 u() {
        String aSCIIString;
        String strC = c();
        b0 b0VarA = a();
        URI uri = this.f6119g;
        if (uri != null) {
            aSCIIString = uri.toASCIIString();
        } else {
            aSCIIString = null;
        }
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new v3.k(strC, aSCIIString, b0VarA);
    }
}
