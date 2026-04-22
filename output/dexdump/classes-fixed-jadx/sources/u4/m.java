package u4;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f5152a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OutputStream f5153c;

    public m(OutputStream outputStream, o oVar) {
        this.f5152a = oVar;
        this.f5153c = outputStream;
    }

    @Override // u4.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f5153c.close();
    }

    @Override // u4.w, java.io.Flushable
    public final void flush() throws IOException {
        this.f5153c.flush();
    }

    @Override // u4.w
    public final y timeout() {
        return this.f5152a;
    }

    public final String toString() {
        return "sink(" + this.f5153c + ")";
    }

    @Override // u4.w
    public final void write(d dVar, long j5) throws IOException {
        z.a(dVar.f5137c, 0L, j5);
        while (j5 > 0) {
            this.f5152a.f();
            t tVar = dVar.f5136a;
            int iMin = (int) Math.min(j5, tVar.f5170c - tVar.f5169b);
            this.f5153c.write(tVar.f5168a, tVar.f5169b, iMin);
            int i5 = tVar.f5169b + iMin;
            tVar.f5169b = i5;
            long j6 = iMin;
            j5 -= j6;
            dVar.f5137c -= j6;
            if (i5 == tVar.f5170c) {
                dVar.f5136a = tVar.a();
                u.a(tVar);
            }
        }
    }
}
