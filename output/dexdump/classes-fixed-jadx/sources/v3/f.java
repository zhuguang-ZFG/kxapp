package v3;

import t2.b0;
import t2.d0;
import t2.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends a implements t2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5332e;
    public d0 f;

    @Override // t2.o
    public final b0 a() {
        return u().a();
    }

    public final String toString() {
        return this.f5331d + ' ' + this.f5332e + ' ' + this.f5317a;
    }

    @Override // t2.p
    public final d0 u() {
        if (this.f == null) {
            this.f = new k(this.f5331d, this.f5332e, u.f4960g);
        }
        return this.f;
    }

    public f(String str, b0 b0Var) {
        k kVar = new k("CONNECT", str, b0Var);
        this.f = kVar;
        this.f5331d = kVar.f5348c;
        this.f5332e = kVar.f5349d;
    }
}
