package y2;

import java.net.URI;
import t2.b0;
import t2.d0;
import t2.m;
import t2.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class i extends v3.a implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f6121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f6122e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b0 f6123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public URI f6124h;

    public static class a extends i implements t2.k {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public t2.j f6125i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(t2.k kVar, m mVar) {
            super((h) kVar, mVar);
            this.f6125i = kVar.e();
        }

        @Override // t2.k
        public final void b(t2.j jVar) {
            this.f6125i = jVar;
        }

        @Override // t2.k
        public final t2.j e() {
            return this.f6125i;
        }

        @Override // t2.k
        public final boolean h() {
            t2.e eVarJ = J("Expect");
            return eVarJ != null && "100-continue".equalsIgnoreCase(eVarJ.getValue());
        }
    }

    public i(h hVar, m mVar) {
        this.f6121d = hVar;
        this.f6122e = mVar;
        this.f6123g = hVar.u().a();
        this.f = hVar.u().c();
        this.f6124h = hVar.E();
        B(hVar.K());
    }

    @Override // y2.j
    public final URI E() {
        return this.f6124h;
    }

    @Override // t2.o
    public final b0 a() {
        b0 b0Var = this.f6123g;
        return b0Var != null ? b0Var : this.f6121d.a();
    }

    @Override // y2.j
    public final boolean d() {
        return false;
    }

    @Override // v3.a, t2.o
    @Deprecated
    public final w3.c k() {
        if (this.f5318c == null) {
            this.f5318c = this.f6121d.k().a();
        }
        return this.f5318c;
    }

    public final String toString() {
        return u() + " " + this.f5317a;
    }

    @Override // t2.p
    public final d0 u() {
        URI uri = this.f6124h;
        String aSCIIString = uri != null ? uri.toASCIIString() : this.f6121d.u().b();
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new v3.k(this.f, aSCIIString, a());
    }
}
