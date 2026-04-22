package u4;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f5154a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InputStream f5155c;

    public n(InputStream inputStream, y yVar) {
        this.f5154a = yVar;
        this.f5155c = inputStream;
    }

    @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f5155c.close();
    }

    @Override // u4.x
    public final y timeout() {
        return this.f5154a;
    }

    public final String toString() {
        return "source(" + this.f5155c + ")";
    }

    @Override // u4.x
    public final long read(d dVar, long j5) throws IOException {
        if (j5 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j5);
        }
        if (j5 == 0) {
            return 0L;
        }
        try {
            this.f5154a.f();
            t tVarV = dVar.v(1);
            int i5 = this.f5155c.read(tVarV.f5168a, tVarV.f5170c, (int) Math.min(j5, 8192 - tVarV.f5170c));
            if (i5 == -1) {
                return -1L;
            }
            tVarV.f5170c += i5;
            long j6 = i5;
            dVar.f5137c += j6;
            return j6;
        } catch (AssertionError e5) {
            if ((e5.getCause() == null || e5.getMessage() == null || !e5.getMessage().contains("getsockname failed")) ? false : true) {
                throw new IOException(e5);
            }
            throw e5;
        }
    }
}
