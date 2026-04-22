package u4;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.logging.Logger;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k implements x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Inflater f5146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f5147e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5144a = 0;
    public final CRC32 f = new CRC32();

    public static void a(String str, int i5, int i6) throws IOException {
        if (i6 != i5) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i6), Integer.valueOf(i5)));
        }
    }

    public final void b(d dVar, long j5, long j6) {
        t tVar = dVar.f5136a;
        while (true) {
            int i5 = tVar.f5170c;
            int i6 = tVar.f5169b;
            if (j5 < i5 - i6) {
                break;
            }
            j5 -= (long) (i5 - i6);
            tVar = tVar.f;
        }
        while (j6 > 0) {
            int i7 = (int) (((long) tVar.f5169b) + j5);
            int iMin = (int) Math.min(tVar.f5170c - i7, j6);
            this.f.update(tVar.f5168a, i7, iMin);
            j6 -= (long) iMin;
            tVar = tVar.f;
            j5 = 0;
        }
    }

    @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5147e.close();
    }

    @Override // u4.x
    public final y timeout() {
        return this.f5145c.timeout();
    }

    @Override // u4.x
    public final long read(d dVar, long j5) throws IOException {
        s sVar;
        d dVar2;
        long j6;
        if (j5 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j5);
        }
        if (j5 == 0) {
            return 0L;
        }
        int i5 = this.f5144a;
        CRC32 crc32 = this.f;
        s sVar2 = this.f5145c;
        if (i5 == 0) {
            sVar2.Q(10L);
            d dVar3 = sVar2.f5164a;
            byte bD = dVar3.d(3L);
            boolean z5 = ((bD >> 1) & 1) == 1;
            if (z5) {
                dVar2 = dVar3;
                b(sVar2.f5164a, 0L, 10L);
            } else {
                dVar2 = dVar3;
            }
            a("ID1ID2", 8075, sVar2.readShort());
            sVar2.skip(8L);
            if (((bD >> 2) & 1) == 1) {
                sVar2.Q(2L);
                if (z5) {
                    b(sVar2.f5164a, 0L, 2L);
                }
                short s5 = dVar2.readShort();
                Charset charset = z.f5182a;
                int i6 = s5 & 65535;
                long j7 = (short) (((i6 & 255) << 8) | ((i6 & 65280) >>> 8));
                sVar2.Q(j7);
                if (z5) {
                    b(sVar2.f5164a, 0L, j7);
                    j6 = j7;
                } else {
                    j6 = j7;
                }
                sVar2.skip(j6);
            }
            if (((bD >> 3) & 1) == 1) {
                long jA = sVar2.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA == -1) {
                    throw new EOFException();
                }
                if (z5) {
                    sVar = sVar2;
                    b(sVar2.f5164a, 0L, jA + 1);
                } else {
                    sVar = sVar2;
                }
                sVar.skip(jA + 1);
            } else {
                sVar = sVar2;
            }
            if (((bD >> 4) & 1) == 1) {
                long jA2 = sVar.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA2 == -1) {
                    throw new EOFException();
                }
                if (z5) {
                    b(sVar.f5164a, 0L, jA2 + 1);
                }
                sVar.skip(jA2 + 1);
            }
            if (z5) {
                sVar.Q(2L);
                short s6 = dVar2.readShort();
                Charset charset2 = z.f5182a;
                int i7 = s6 & 65535;
                a("FHCRC", (short) (((i7 & 255) << 8) | ((i7 & 65280) >>> 8)), (short) crc32.getValue());
                crc32.reset();
            }
            this.f5144a = 1;
        } else {
            sVar = sVar2;
        }
        if (this.f5144a == 1) {
            long j8 = dVar.f5137c;
            long j9 = this.f5147e.read(dVar, j5);
            if (j9 != -1) {
                b(dVar, j8, j9);
                return j9;
            }
            this.f5144a = 2;
        }
        if (this.f5144a == 2) {
            sVar.Q(4L);
            int i8 = sVar.f5164a.readInt();
            Charset charset3 = z.f5182a;
            a("CRC", ((i8 & 255) << 24) | ((i8 & (-16777216)) >>> 24) | ((i8 & 16711680) >>> 8) | ((i8 & 65280) << 8), (int) crc32.getValue());
            sVar.Q(4L);
            int i9 = sVar.f5164a.readInt();
            a("ISIZE", ((i9 & 255) << 24) | ((i9 & (-16777216)) >>> 24) | ((i9 & 16711680) >>> 8) | ((65280 & i9) << 8), (int) this.f5146d.getBytesWritten());
            this.f5144a = 3;
            if (!sVar.x()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    public k(x xVar) {
        if (xVar != null) {
            Inflater inflater = new Inflater(true);
            this.f5146d = inflater;
            Logger logger = p.f5157a;
            s sVar = new s(xVar);
            this.f5145c = sVar;
            this.f5147e = new l(sVar, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }
}
