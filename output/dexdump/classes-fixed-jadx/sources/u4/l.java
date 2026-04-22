package u4;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f5148a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Inflater f5149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5151e;

    public l(s sVar, Inflater inflater) {
        this.f5148a = sVar;
        this.f5149c = inflater;
    }

    @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f5151e) {
            return;
        }
        this.f5149c.end();
        this.f5151e = true;
        this.f5148a.close();
    }

    @Override // u4.x
    public final y timeout() {
        return this.f5148a.timeout();
    }

    @Override // u4.x
    public final long read(d dVar, long j5) throws IOException {
        boolean z5;
        if (j5 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j5);
        }
        if (this.f5151e) {
            throw new IllegalStateException("closed");
        }
        if (j5 == 0) {
            return 0L;
        }
        do {
            Inflater inflater = this.f5149c;
            boolean zNeedsInput = inflater.needsInput();
            f fVar = this.f5148a;
            if (zNeedsInput) {
                int i5 = this.f5150d;
                if (i5 != 0) {
                    int remaining = i5 - inflater.getRemaining();
                    this.f5150d -= remaining;
                    fVar.skip(remaining);
                }
                if (inflater.getRemaining() != 0) {
                    throw new IllegalStateException("?");
                }
                if (fVar.x()) {
                    z5 = true;
                } else {
                    t tVar = fVar.c().f5136a;
                    int i6 = tVar.f5170c;
                    int i7 = tVar.f5169b;
                    int i8 = i6 - i7;
                    this.f5150d = i8;
                    inflater.setInput(tVar.f5168a, i7, i8);
                    z5 = false;
                }
            } else {
                z5 = false;
            }
            try {
                t tVarV = dVar.v(1);
                int iInflate = inflater.inflate(tVarV.f5168a, tVarV.f5170c, (int) Math.min(j5, 8192 - tVarV.f5170c));
                if (iInflate > 0) {
                    tVarV.f5170c += iInflate;
                    long j6 = iInflate;
                    dVar.f5137c += j6;
                    return j6;
                }
                if (!inflater.finished() && !inflater.needsDictionary()) {
                }
                int i9 = this.f5150d;
                if (i9 != 0) {
                    int remaining2 = i9 - inflater.getRemaining();
                    this.f5150d -= remaining2;
                    fVar.skip(remaining2);
                }
                if (tVarV.f5169b != tVarV.f5170c) {
                    return -1L;
                }
                dVar.f5136a = tVarV.a();
                u.a(tVarV);
                return -1L;
            } catch (DataFormatException e5) {
                throw new IOException(e5);
            }
        } while (!z5);
        throw new EOFException("source exhausted prematurely");
    }
}
