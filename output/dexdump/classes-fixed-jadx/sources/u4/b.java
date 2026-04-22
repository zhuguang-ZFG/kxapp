package u4;

import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f5128a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f5129c;

    public b(o oVar, n nVar) {
        this.f5129c = oVar;
        this.f5128a = nVar;
    }

    @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        c cVar = this.f5129c;
        cVar.i();
        try {
            try {
                this.f5128a.close();
                cVar.k(true);
            } catch (IOException e5) {
                throw cVar.j(e5);
            }
        } catch (Throwable th) {
            cVar.k(false);
            throw th;
        }
    }

    @Override // u4.x
    public final long read(d dVar, long j5) throws IOException {
        c cVar = this.f5129c;
        cVar.i();
        try {
            try {
                long j6 = this.f5128a.read(dVar, j5);
                cVar.k(true);
                return j6;
            } catch (IOException e5) {
                throw cVar.j(e5);
            }
        } catch (Throwable th) {
            cVar.k(false);
            throw th;
        }
    }

    @Override // u4.x
    public final y timeout() {
        return this.f5129c;
    }

    public final String toString() {
        return "AsyncTimeout.source(" + this.f5128a + ")";
    }
}
