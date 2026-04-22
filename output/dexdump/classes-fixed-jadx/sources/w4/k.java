package w4;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class k implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Deflater f5941a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CRC32 f5942c = new CRC32();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5943d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5944e = 0;
    public long f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f5945g = new byte[4096];

    public static final class a extends k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final OutputStream f5946h;

        public a(ByteArrayOutputStream byteArrayOutputStream, Deflater deflater) {
            super(deflater);
            this.f5946h = byteArrayOutputStream;
        }

        @Override // w4.k
        public final void b(int i5, int i6, byte[] bArr) throws IOException {
            this.f5946h.write(bArr, i5, i6);
        }
    }

    public k(Deflater deflater) {
        this.f5941a = deflater;
    }

    public final void a(int i5, int i6, byte[] bArr) {
        b(i5, i6, bArr);
        long j5 = i6;
        this.f5943d += j5;
        this.f += j5;
    }

    public abstract void b(int i5, int i6, byte[] bArr);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5941a.end();
    }
}
