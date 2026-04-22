package n3;

import t2.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f3998c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3999d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4000e = null;

    @Override // u2.b
    public final String c() {
        return null;
    }

    @Override // u2.b
    public final boolean d() {
        return true;
    }

    @Override // u2.b
    public final boolean e() {
        int i5 = this.f3999d;
        return i5 == 5 || i5 == 6;
    }

    @Override // u2.b
    public final String f() {
        return "ntlm";
    }

    @Override // n3.a
    public final void g(a4.b bVar, int i5, int i6) throws u2.k {
        int i7;
        String strI = bVar.i(i5, i6);
        this.f4000e = strI;
        if (strI.isEmpty()) {
            if (this.f3999d != 1) {
                this.f3999d = 6;
                return;
            }
            i7 = 2;
        } else {
            if (p.f.a(this.f3999d, 3) < 0) {
                this.f3999d = 6;
                throw new u2.k("Out of sequence NTLM response message");
            }
            if (this.f3999d != 3) {
                return;
            } else {
                i7 = 4;
            }
        }
        this.f3999d = i7;
    }

    @Override // n3.a, u2.h
    public final v3.n a(u2.i iVar, p pVar) throws u2.f {
        try {
            u2.l lVar = (u2.l) iVar;
            int i5 = this.f3999d;
            if (i5 == 6) {
                throw new u2.f("NTLM authentication failed");
            }
            if (i5 == 2) {
                lVar.getClass();
                throw null;
            }
            if (i5 != 4) {
                throw new u2.f("Unexpected state: ".concat(androidx.activity.b.v(this.f3999d)));
            }
            lVar.getClass();
            throw null;
        } catch (ClassCastException unused) {
            throw new u2.j("Credentials cannot be used for NTLM authentication: ".concat(iVar.getClass().getName()));
        }
    }
}
