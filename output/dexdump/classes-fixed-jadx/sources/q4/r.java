package q4;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import q4.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Logger f4667h = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u4.e f4668a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u4.d f4670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4671e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c.b f4672g;

    public r(u4.e eVar, boolean z5) {
        this.f4668a = eVar;
        this.f4669c = z5;
        u4.d dVar = new u4.d();
        this.f4670d = dVar;
        this.f4672g = new c.b(dVar);
        this.f4671e = 16384;
    }

    public final synchronized void a(f0.d dVar) {
        if (this.f) {
            throw new IOException("closed");
        }
        int i5 = this.f4671e;
        int i6 = dVar.f3143a;
        if ((i6 & 32) != 0) {
            i5 = ((int[]) dVar.f3144b)[5];
        }
        this.f4671e = i5;
        if (((i6 & 2) != 0 ? ((int[]) dVar.f3144b)[1] : -1) != -1) {
            c.b bVar = this.f4672g;
            int i7 = (i6 & 2) != 0 ? ((int[]) dVar.f3144b)[1] : -1;
            bVar.getClass();
            int iMin = Math.min(i7, 16384);
            int i8 = bVar.f4567d;
            if (i8 != iMin) {
                if (iMin < i8) {
                    bVar.f4565b = Math.min(bVar.f4565b, iMin);
                }
                bVar.f4566c = true;
                bVar.f4567d = iMin;
                int i9 = bVar.f4570h;
                if (iMin < i9) {
                    if (iMin == 0) {
                        Arrays.fill(bVar.f4568e, (Object) null);
                        bVar.f = bVar.f4568e.length - 1;
                        bVar.f4569g = 0;
                        bVar.f4570h = 0;
                    } else {
                        bVar.a(i9 - iMin);
                    }
                }
            }
        }
        d(0, 0, (byte) 4, (byte) 1);
        this.f4668a.flush();
    }

    public final synchronized void b(boolean z5, int i5, u4.d dVar, int i6) {
        if (this.f) {
            throw new IOException("closed");
        }
        d(i5, i6, (byte) 0, z5 ? (byte) 1 : (byte) 0);
        if (i6 > 0) {
            this.f4668a.write(dVar, i6);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f = true;
        this.f4668a.close();
    }

    public final synchronized void e(int i5, int i6, byte[] bArr) {
        if (this.f) {
            throw new IOException("closed");
        }
        if (androidx.activity.b.f(i6) == -1) {
            u4.g gVar = d.f4571a;
            throw new IllegalArgumentException(l4.e.k("errorCode.httpCode == -1", new Object[0]));
        }
        d(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.f4668a.writeInt(i5);
        this.f4668a.writeInt(androidx.activity.b.f(i6));
        if (bArr.length > 0) {
            this.f4668a.write(bArr);
        }
        this.f4668a.flush();
    }

    public final synchronized void flush() {
        if (this.f) {
            throw new IOException("closed");
        }
        this.f4668a.flush();
    }

    public final synchronized void h(int i5, ArrayList arrayList, boolean z5) {
        if (this.f) {
            throw new IOException("closed");
        }
        this.f4672g.d(arrayList);
        long j5 = this.f4670d.f5137c;
        int iMin = (int) Math.min(this.f4671e, j5);
        long j6 = iMin;
        byte b6 = j5 == j6 ? (byte) 4 : (byte) 0;
        if (z5) {
            b6 = (byte) (b6 | 1);
        }
        d(i5, iMin, (byte) 1, b6);
        this.f4668a.write(this.f4670d, j6);
        if (j5 > j6) {
            v(i5, j5 - j6);
        }
    }

    public final synchronized void k(int i5, boolean z5, int i6) {
        if (this.f) {
            throw new IOException("closed");
        }
        d(0, 8, (byte) 6, z5 ? (byte) 1 : (byte) 0);
        this.f4668a.writeInt(i5);
        this.f4668a.writeInt(i6);
        this.f4668a.flush();
    }

    public final synchronized void o(int i5, int i6) {
        if (this.f) {
            throw new IOException("closed");
        }
        if (androidx.activity.b.f(i6) == -1) {
            throw new IllegalArgumentException();
        }
        d(i5, 4, (byte) 3, (byte) 0);
        this.f4668a.writeInt(androidx.activity.b.f(i6));
        this.f4668a.flush();
    }

    public final synchronized void r(f0.d dVar) {
        if (this.f) {
            throw new IOException("closed");
        }
        d(0, Integer.bitCount(dVar.f3143a) * 6, (byte) 4, (byte) 0);
        int i5 = 0;
        while (i5 < 10) {
            boolean z5 = true;
            if (((1 << i5) & dVar.f3143a) == 0) {
                z5 = false;
            }
            if (z5) {
                this.f4668a.writeShort(i5 == 4 ? 3 : i5 == 7 ? 4 : i5);
                this.f4668a.writeInt(((int[]) dVar.f3144b)[i5]);
            }
            i5++;
        }
        this.f4668a.flush();
    }

    public final synchronized void u(int i5, long j5) {
        if (this.f) {
            throw new IOException("closed");
        }
        if (j5 == 0 || j5 > 2147483647L) {
            Object[] objArr = {Long.valueOf(j5)};
            u4.g gVar = d.f4571a;
            throw new IllegalArgumentException(l4.e.k("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", objArr));
        }
        d(i5, 4, (byte) 8, (byte) 0);
        this.f4668a.writeInt((int) j5);
        this.f4668a.flush();
    }

    public final void v(int i5, long j5) {
        while (j5 > 0) {
            int iMin = (int) Math.min(this.f4671e, j5);
            long j6 = iMin;
            j5 -= j6;
            d(i5, iMin, (byte) 9, j5 == 0 ? (byte) 4 : (byte) 0);
            this.f4668a.write(this.f4670d, j6);
        }
    }

    public final void d(int i5, int i6, byte b6, byte b7) {
        Level level = Level.FINE;
        Logger logger = f4667h;
        if (logger.isLoggable(level)) {
            logger.fine(d.a(false, i5, i6, b6, b7));
        }
        int i7 = this.f4671e;
        if (i6 > i7) {
            Object[] objArr = {Integer.valueOf(i7), Integer.valueOf(i6)};
            u4.g gVar = d.f4571a;
            throw new IllegalArgumentException(l4.e.k("FRAME_SIZE_ERROR length > %d: %d", objArr));
        }
        if ((Integer.MIN_VALUE & i5) != 0) {
            Object[] objArr2 = {Integer.valueOf(i5)};
            u4.g gVar2 = d.f4571a;
            throw new IllegalArgumentException(l4.e.k("reserved bit set: %s", objArr2));
        }
        u4.e eVar = this.f4668a;
        eVar.writeByte((i6 >>> 16) & 255);
        eVar.writeByte((i6 >>> 8) & 255);
        eVar.writeByte(i6 & 255);
        eVar.writeByte(b6 & 255);
        eVar.writeByte(b7 & 255);
        eVar.writeInt(i5 & Integer.MAX_VALUE);
    }
}
