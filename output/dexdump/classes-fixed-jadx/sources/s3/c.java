package s3;

import java.io.Closeable;
import t2.b0;
import t2.e0;
import t2.j;
import t2.r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements r, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f4834a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f4835c;

    @Override // t2.o
    public final void A(String str) {
        this.f4834a.A(str);
    }

    @Override // t2.o
    public final void B(t2.e[] eVarArr) {
        this.f4834a.B(eVarArr);
    }

    @Override // t2.o
    public final t2.e J(String str) {
        return this.f4834a.J(str);
    }

    @Override // t2.o
    public final t2.e[] K() {
        return this.f4834a.K();
    }

    @Override // t2.o
    public final t2.g L() {
        return this.f4834a.L();
    }

    @Override // t2.o
    public final t2.e[] P(String str) {
        return this.f4834a.P(str);
    }

    @Override // t2.r
    public final e0 S() {
        return this.f4834a.S();
    }

    @Override // t2.o
    public final b0 a() {
        return this.f4834a.a();
    }

    @Override // t2.r
    public final void b(j jVar) {
        this.f4834a.b(jVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b bVar = this.f4835c;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // t2.r
    public final j e() {
        return this.f4834a.e();
    }

    public final String toString() {
        return "HttpResponseProxy{" + this.f4834a + '}';
    }

    @Override // t2.o
    public final t2.g y(String str) {
        return this.f4834a.y(str);
    }

    public c(r rVar, b bVar) {
        this.f4834a = rVar;
        this.f4835c = bVar;
        j jVarE = rVar.e();
        if (jVarE != null && jVarE.isStreaming() && bVar != null) {
            rVar.b(new g(jVarE, bVar));
        }
    }
}
