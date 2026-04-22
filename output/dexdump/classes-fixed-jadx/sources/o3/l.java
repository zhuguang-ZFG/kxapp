package o3;

import java.net.URI;
import t2.b0;
import t2.d0;
import t2.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public final class l extends v3.a implements y2.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b0 f4147d;

    @Override // y2.j
    public final URI E() {
        return null;
    }

    @Override // y2.j
    public final boolean d() {
        return false;
    }

    @Override // t2.p
    public final d0 u() {
        return new v3.k(null, "/", a());
    }

    @Override // t2.o
    public final b0 a() {
        if (this.f4147d == null) {
            w3.c cVarK = k();
            c.a.Z(cVarK, "HTTP parameters");
            Object parameter = cVarK.getParameter("http.protocol.version");
            this.f4147d = parameter == null ? u.f4960g : (b0) parameter;
        }
        return this.f4147d;
    }
}
