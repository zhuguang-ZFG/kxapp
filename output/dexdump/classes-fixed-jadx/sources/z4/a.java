package z4;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a implements Closeable {
    public static final long[] f = new long[64];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f6225a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteOrder f6226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6227d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6228e = 0;

    static {
        for (int i5 = 1; i5 <= 63; i5++) {
            long[] jArr = f;
            jArr[i5] = (jArr[i5 - 1] << 1) + 1;
        }
    }

    public a(InputStream inputStream, ByteOrder byteOrder) {
        this.f6225a = inputStream;
        this.f6226c = byteOrder;
    }

    public final long a(int i5) {
        long j5;
        long j6;
        if (i5 < 0 || i5 > 63) {
            throw new IllegalArgumentException("count must not be negative or greater than 63");
        }
        while (true) {
            int i6 = this.f6228e;
            ByteOrder byteOrder = this.f6226c;
            if (i6 >= i5) {
                ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                long[] jArr = f;
                if (byteOrder == byteOrder2) {
                    long j7 = this.f6227d;
                    j5 = j7 & jArr[i5];
                    this.f6227d = j7 >>> i5;
                } else {
                    j5 = (this.f6227d >> (i6 - i5)) & jArr[i5];
                }
                this.f6228e = i6 - i5;
                return j5;
            }
            long j8 = this.f6225a.read();
            if (j8 < 0) {
                return j8;
            }
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                j6 = this.f6227d;
                j8 <<= this.f6228e;
            } else {
                j6 = this.f6227d << 8;
            }
            this.f6227d = j6 | j8;
            this.f6228e += 8;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f6225a.close();
    }
}
