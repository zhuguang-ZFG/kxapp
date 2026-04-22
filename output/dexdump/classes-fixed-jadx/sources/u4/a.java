package u4;

import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f5126a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f5127c;

    public a(o oVar, m mVar) {
        this.f5127c = oVar;
        this.f5126a = mVar;
    }

    @Override // u4.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        c cVar = this.f5127c;
        cVar.i();
        try {
            try {
                this.f5126a.close();
                cVar.k(true);
            } catch (IOException e5) {
                throw cVar.j(e5);
            }
        } catch (Throwable th) {
            cVar.k(false);
            throw th;
        }
    }

    @Override // u4.w, java.io.Flushable
    public final void flush() throws IOException {
        c cVar = this.f5127c;
        cVar.i();
        try {
            try {
                this.f5126a.flush();
                cVar.k(true);
            } catch (IOException e5) {
                throw cVar.j(e5);
            }
        } catch (Throwable th) {
            cVar.k(false);
            throw th;
        }
    }

    @Override // u4.w
    public final y timeout() {
        return this.f5127c;
    }

    public final String toString() {
        return "AsyncTimeout.sink(" + this.f5126a + ")";
    }

    @Override // u4.w
    public final void write(d dVar, long j5) throws IOException {
        z.a(dVar.f5137c, 0L, j5);
        while (true) {
            long j6 = 0;
            if (j5 <= 0) {
                return;
            }
            t tVar = dVar.f5136a;
            while (true) {
                if (j6 >= 65536) {
                    break;
                }
                j6 += (long) (tVar.f5170c - tVar.f5169b);
                if (j6 >= j5) {
                    j6 = j5;
                    break;
                }
                tVar = tVar.f;
            }
            c cVar = this.f5127c;
            cVar.i();
            try {
                try {
                    this.f5126a.write(dVar, j6);
                    j5 -= j6;
                    cVar.k(true);
                } catch (IOException e5) {
                    throw cVar.j(e5);
                }
            } catch (Throwable th) {
                cVar.k(false);
                throw th;
            }
        }
    }
}
