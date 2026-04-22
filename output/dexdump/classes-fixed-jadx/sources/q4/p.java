package q4;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import q4.c;
import q4.f;
import q4.f.e;
import q4.q;
import u4.x;
import u4.y;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p implements Closeable {
    public static final Logger f = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u4.f f4637a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.a f4640e;

    public static final class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u4.f f4641a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte f4643d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4644e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public short f4645g;

        public a(u4.f fVar) {
            this.f4641a = fVar;
        }

        @Override // u4.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // u4.x
        public final y timeout() {
            return this.f4641a.timeout();
        }

        @Override // u4.x
        public final long read(u4.d dVar, long j5) {
            int i5;
            int i6;
            do {
                int i7 = this.f;
                u4.f fVar = this.f4641a;
                if (i7 != 0) {
                    long j6 = fVar.read(dVar, Math.min(j5, i7));
                    if (j6 == -1) {
                        return -1L;
                    }
                    this.f = (int) (((long) this.f) - j6);
                    return j6;
                }
                fVar.skip(this.f4645g);
                this.f4645g = (short) 0;
                if ((this.f4643d & 4) != 0) {
                    return -1L;
                }
                i5 = this.f4644e;
                int i8 = ((fVar.readByte() & 255) << 16) | ((fVar.readByte() & 255) << 8) | (fVar.readByte() & 255);
                this.f = i8;
                this.f4642c = i8;
                byte b6 = (byte) (fVar.readByte() & 255);
                this.f4643d = (byte) (fVar.readByte() & 255);
                Logger logger = p.f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(d.a(true, this.f4644e, this.f4642c, b6, this.f4643d));
                }
                i6 = fVar.readInt() & Integer.MAX_VALUE;
                this.f4644e = i6;
                if (b6 != 9) {
                    d.b("%s != TYPE_CONTINUATION", Byte.valueOf(b6));
                    throw null;
                }
            } while (i6 == i5);
            d.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }
    }

    public interface b {
    }

    public p(u4.f fVar, boolean z5) {
        this.f4637a = fVar;
        this.f4639d = z5;
        a aVar = new a(fVar);
        this.f4638c = aVar;
        this.f4640e = new c.a(aVar);
    }

    public static int a(int i5, byte b6, short s5) {
        if ((b6 & 8) != 0) {
            i5--;
        }
        if (s5 <= i5) {
            return (short) (i5 - s5);
        }
        d.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s5), Integer.valueOf(i5));
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4637a.close();
    }

    public final void d(b bVar) {
        if (this.f4639d) {
            if (b(true, bVar)) {
                return;
            }
            d.b("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
        u4.g gVar = d.f4571a;
        u4.g gVarJ = this.f4637a.j(gVar.f5140a.length);
        Level level = Level.FINE;
        Logger logger = f;
        if (logger.isLoggable(level)) {
            logger.fine(l4.e.k("<< CONNECTION %s", gVarJ.f()));
        }
        if (gVar.equals(gVarJ)) {
            return;
        }
        d.b("Expected a connection header but was %s", gVarJ.m());
        throw null;
    }

    public final void e(b bVar, int i5, int i6) {
        int i7;
        q[] qVarArr;
        if (i5 < 8) {
            d.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i5));
            throw null;
        }
        if (i6 != 0) {
            d.b("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
        int i8 = this.f4637a.readInt();
        int i9 = this.f4637a.readInt();
        int i10 = i5 - 8;
        int[] iArr_values = androidx.activity.b._values();
        int length = iArr_values.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i7 = 0;
                break;
            }
            i7 = iArr_values[i11];
            if (androidx.activity.b.f(i7) == i9) {
                break;
            } else {
                i11++;
            }
        }
        if (i7 == 0) {
            d.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i9));
            throw null;
        }
        u4.g gVarJ = u4.g.f;
        if (i10 > 0) {
            gVarJ = this.f4637a.j(i10);
        }
        f.C0063f c0063f = (f.C0063f) bVar;
        c0063f.getClass();
        gVarJ.j();
        synchronized (f.this) {
            qVarArr = (q[]) f.this.f4581d.values().toArray(new q[f.this.f4581d.size()]);
            f.this.f4584h = true;
        }
        for (q qVar : qVarArr) {
            if (qVar.f4648c > i8 && qVar.f()) {
                qVar.i(5);
                f.this.k(qVar.f4648c);
            }
        }
    }

    public final void k(b bVar, int i5, byte b6, int i6) throws IOException {
        if (i6 == 0) {
            d.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }
        boolean z5 = (b6 & 1) != 0;
        short s5 = (b6 & 8) != 0 ? (short) (this.f4637a.readByte() & 255) : (short) 0;
        if ((b6 & 32) != 0) {
            u4.f fVar = this.f4637a;
            fVar.readInt();
            fVar.readByte();
            bVar.getClass();
            i5 -= 5;
        }
        ArrayList arrayListH = h(a(i5, b6, s5), s5, b6, i6);
        f.C0063f c0063f = (f.C0063f) bVar;
        f.this.getClass();
        if (i6 != 0 && (i6 & 1) == 0) {
            f fVar2 = f.this;
            fVar2.getClass();
            try {
                fVar2.h(new i(fVar2, new Object[]{fVar2.f4582e, Integer.valueOf(i6)}, i6, arrayListH, z5));
                return;
            } catch (RejectedExecutionException unused) {
                return;
            }
        }
        synchronized (f.this) {
            try {
                q qVarD = f.this.d(i6);
                if (qVarD != null) {
                    qVarD.h(l4.e.v(arrayListH), z5);
                    return;
                }
                f fVar3 = f.this;
                if (!fVar3.f4584h && i6 > fVar3.f && i6 % 2 != fVar3.f4583g % 2) {
                    q qVar = new q(i6, f.this, false, z5, l4.e.v(arrayListH));
                    f fVar4 = f.this;
                    fVar4.f = i6;
                    fVar4.f4581d.put(Integer.valueOf(i6), qVar);
                    f.f4578y.execute(new l(c0063f, new Object[]{f.this.f4582e, Integer.valueOf(i6)}, qVar));
                }
            } finally {
            }
        }
    }

    public final void o(b bVar, int i5, byte b6, int i6) {
        if (i5 != 8) {
            d.b("TYPE_PING length != 8: %s", Integer.valueOf(i5));
            throw null;
        }
        if (i6 != 0) {
            d.b("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        int i7 = this.f4637a.readInt();
        int i8 = this.f4637a.readInt();
        boolean z5 = (b6 & 1) != 0;
        f.C0063f c0063f = (f.C0063f) bVar;
        c0063f.getClass();
        if (!z5) {
            try {
                f fVar = f.this;
                fVar.f4585i.execute(fVar.new e(i7, i8));
                return;
            } catch (RejectedExecutionException unused) {
                return;
            }
        }
        synchronized (f.this) {
            try {
                if (i7 == 1) {
                    f.this.f4589m++;
                } else if (i7 == 2) {
                    f.this.o++;
                } else if (i7 == 3) {
                    f fVar2 = f.this;
                    fVar2.getClass();
                    fVar2.notifyAll();
                }
            } finally {
            }
        }
    }

    public final void r(b bVar, int i5, byte b6, int i6) throws IOException {
        if (i6 == 0) {
            d.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s5 = (b6 & 8) != 0 ? (short) (this.f4637a.readByte() & 255) : (short) 0;
        int i7 = this.f4637a.readInt() & Integer.MAX_VALUE;
        ArrayList arrayListH = h(a(i5 - 4, b6, s5), s5, b6, i6);
        f fVar = f.this;
        synchronized (fVar) {
            if (fVar.f4598x.contains(Integer.valueOf(i7))) {
                fVar.v(i7, 2);
                return;
            }
            fVar.f4598x.add(Integer.valueOf(i7));
            try {
                fVar.h(new h(fVar, new Object[]{fVar.f4582e, Integer.valueOf(i7)}, i7, arrayListH));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public final void u(b bVar, int i5, int i6) {
        if (i5 != 4) {
            d.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i5));
            throw null;
        }
        long j5 = ((long) this.f4637a.readInt()) & 2147483647L;
        if (j5 == 0) {
            d.b("windowSizeIncrement was 0", Long.valueOf(j5));
            throw null;
        }
        f.C0063f c0063f = (f.C0063f) bVar;
        f fVar = f.this;
        if (i6 == 0) {
            synchronized (fVar) {
                f fVar2 = f.this;
                fVar2.f4593r += j5;
                fVar2.notifyAll();
            }
            return;
        }
        q qVarD = fVar.d(i6);
        if (qVarD != null) {
            synchronized (qVarD) {
                qVarD.f4647b += j5;
                if (j5 > 0) {
                    qVarD.notifyAll();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x02fc, code lost:
    
        if (r18 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02fe, code lost:
    
        r7.h(l4.e.f3823c, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(boolean z5, b bVar) throws IOException {
        short s5;
        boolean z6;
        boolean z7;
        long j5;
        int i5;
        try {
            this.f4637a.Q(9L);
            u4.f fVar = this.f4637a;
            int i6 = (fVar.readByte() & 255) | ((fVar.readByte() & 255) << 16) | ((fVar.readByte() & 255) << 8);
            if (i6 < 0 || i6 > 16384) {
                d.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(i6));
                throw null;
            }
            byte b6 = (byte) (this.f4637a.readByte() & 255);
            if (z5 && b6 != 4) {
                d.b("Expected a SETTINGS frame but was %s", Byte.valueOf(b6));
                throw null;
            }
            byte b7 = (byte) (this.f4637a.readByte() & 255);
            int i7 = this.f4637a.readInt() & Integer.MAX_VALUE;
            Logger logger = f;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(d.a(true, i7, i6, b6, b7));
            }
            switch (b6) {
                case 0:
                    if (i7 == 0) {
                        d.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
                        throw null;
                    }
                    boolean z8 = (b7 & 1) != 0;
                    if ((b7 & 32) != 0) {
                        d.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                        throw null;
                    }
                    short s6 = (b7 & 8) != 0 ? (short) (this.f4637a.readByte() & 255) : (short) 0;
                    int iA = a(i6, b7, s6);
                    u4.f fVar2 = this.f4637a;
                    f.C0063f c0063f = (f.C0063f) bVar;
                    f.this.getClass();
                    if (!(i7 != 0 && (i7 & 1) == 0)) {
                        q qVarD = f.this.d(i7);
                        if (qVarD != null) {
                            q.b bVar2 = qVarD.f4651g;
                            long j6 = iA;
                            while (true) {
                                if (j6 <= 0) {
                                    s5 = s6;
                                    bVar2.getClass();
                                } else {
                                    synchronized (q.this) {
                                        z6 = bVar2.f;
                                        s5 = s6;
                                        z7 = bVar2.f4662c.f5137c + j6 > bVar2.f4663d;
                                    }
                                    if (z7) {
                                        fVar2.skip(j6);
                                        q.this.e(4);
                                    } else if (z6) {
                                        fVar2.skip(j6);
                                    } else {
                                        long j7 = fVar2.read(bVar2.f4661a, j6);
                                        if (j7 == -1) {
                                            throw new EOFException();
                                        }
                                        j6 -= j7;
                                        synchronized (q.this) {
                                            if (bVar2.f4664e) {
                                                u4.d dVar = bVar2.f4661a;
                                                j5 = dVar.f5137c;
                                                dVar.a();
                                            } else {
                                                u4.d dVar2 = bVar2.f4662c;
                                                boolean z9 = dVar2.f5137c == 0;
                                                dVar2.I(bVar2.f4661a);
                                                if (z9) {
                                                    q.this.notifyAll();
                                                }
                                                j5 = 0;
                                            }
                                        }
                                        if (j5 > 0) {
                                            q.this.f4649d.r(j5);
                                        }
                                        s6 = s5;
                                    }
                                }
                            }
                        } else {
                            f.this.v(i7, 2);
                            long j8 = iA;
                            f.this.r(j8);
                            fVar2.skip(j8);
                        }
                        break;
                    } else {
                        f fVar3 = f.this;
                        fVar3.getClass();
                        u4.d dVar3 = new u4.d();
                        long j9 = iA;
                        fVar2.Q(j9);
                        fVar2.read(dVar3, j9);
                        if (dVar3.f5137c != j9) {
                            throw new IOException(dVar3.f5137c + " != " + iA);
                        }
                        fVar3.h(new j(fVar3, new Object[]{fVar3.f4582e, Integer.valueOf(i7)}, i7, dVar3, iA, z8));
                    }
                    s5 = s6;
                    this.f4637a.skip(s5);
                    return true;
                case 1:
                    k(bVar, i6, b7, i7);
                    return true;
                case 2:
                    if (i6 != 5) {
                        d.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i6));
                        throw null;
                    }
                    if (i7 == 0) {
                        d.b("TYPE_PRIORITY streamId == 0", new Object[0]);
                        throw null;
                    }
                    u4.f fVar4 = this.f4637a;
                    fVar4.readInt();
                    fVar4.readByte();
                    bVar.getClass();
                    return true;
                case 3:
                    if (i6 != 4) {
                        d.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i6));
                        throw null;
                    }
                    if (i7 == 0) {
                        d.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
                        throw null;
                    }
                    int i8 = this.f4637a.readInt();
                    int[] iArr_values = androidx.activity.b._values();
                    int length = iArr_values.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length) {
                            i5 = iArr_values[i9];
                            if (androidx.activity.b.f(i5) != i8) {
                                i9++;
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    if (i5 == 0) {
                        d.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i8));
                        throw null;
                    }
                    f fVar5 = f.this;
                    fVar5.getClass();
                    if (i7 != 0 && (i7 & 1) == 0) {
                        fVar5.h(new k(fVar5, new Object[]{fVar5.f4582e, Integer.valueOf(i7)}, i7, i5));
                        return true;
                    }
                    q qVarK = fVar5.k(i7);
                    if (qVarK == null) {
                        return true;
                    }
                    qVarK.i(i5);
                    return true;
                case 4:
                    if (i7 != 0) {
                        d.b("TYPE_SETTINGS streamId != 0", new Object[0]);
                        throw null;
                    }
                    if ((b7 & 1) != 0) {
                        if (i6 == 0) {
                            bVar.getClass();
                            return true;
                        }
                        d.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                        throw null;
                    }
                    if (i6 % 6 != 0) {
                        d.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i6));
                        throw null;
                    }
                    f0.d dVar4 = new f0.d();
                    for (int i10 = 0; i10 < i6; i10 += 6) {
                        u4.f fVar6 = this.f4637a;
                        int i11 = fVar6.readShort() & 65535;
                        int i12 = fVar6.readInt();
                        if (i11 == 2) {
                            if (i12 != 0 && i12 != 1) {
                                d.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                throw null;
                            }
                        } else if (i11 == 3) {
                            i11 = 4;
                        } else if (i11 != 4) {
                            if (i11 == 5 && (i12 < 16384 || i12 > 16777215)) {
                                d.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i12));
                                throw null;
                            }
                        } else {
                            if (i12 < 0) {
                                d.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                throw null;
                            }
                            i11 = 7;
                        }
                        dVar4.d(i11, i12);
                    }
                    f.C0063f c0063f2 = (f.C0063f) bVar;
                    c0063f2.getClass();
                    try {
                        f fVar7 = f.this;
                        fVar7.f4585i.execute(new m(c0063f2, new Object[]{fVar7.f4582e}, dVar4));
                        return true;
                    } catch (RejectedExecutionException unused) {
                        return true;
                    }
                case 5:
                    r(bVar, i6, b7, i7);
                    return true;
                case 6:
                    o(bVar, i6, b7, i7);
                    return true;
                case 7:
                    e(bVar, i6, i7);
                    return true;
                case 8:
                    u(bVar, i6, i7);
                    return true;
                default:
                    this.f4637a.skip(i6);
                    return true;
            }
        } catch (EOFException unused2) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        throw new java.io.IOException("Header index too large " + (r4 + 1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList h(int i5, short s5, byte b6, int i6) throws IOException {
        c.a aVar;
        q4.b bVar;
        a aVar2 = this.f4638c;
        aVar2.f = i5;
        aVar2.f4642c = i5;
        aVar2.f4645g = s5;
        aVar2.f4643d = b6;
        aVar2.f4644e = i6;
        while (true) {
            aVar = this.f4640e;
            u4.s sVar = aVar.f4558b;
            boolean zX = sVar.x();
            ArrayList arrayList = aVar.f4557a;
            if (zX) {
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                return arrayList2;
            }
            int i7 = sVar.readByte() & 255;
            if (i7 == 128) {
                throw new IOException("index == 0");
            }
            boolean z5 = false;
            if ((i7 & 128) == 128) {
                int iE = aVar.e(i7, 127) - 1;
                if (iE >= 0 && iE <= c.f4555a.length - 1) {
                    z5 = true;
                }
                if (!z5) {
                    int length = aVar.f + 1 + (iE - c.f4555a.length);
                    if (length < 0) {
                        break;
                    }
                    q4.b[] bVarArr = aVar.f4561e;
                    if (length >= bVarArr.length) {
                        break;
                    }
                    bVar = bVarArr[length];
                } else {
                    bVar = c.f4555a[iE];
                }
                arrayList.add(bVar);
            } else if (i7 == 64) {
                u4.g gVarD = aVar.d();
                c.a(gVarD);
                aVar.c(new q4.b(gVarD, aVar.d()));
            } else if ((i7 & 64) == 64) {
                aVar.c(new q4.b(aVar.b(aVar.e(i7, 63) - 1), aVar.d()));
            } else if ((i7 & 32) == 32) {
                int iE2 = aVar.e(i7, 31);
                aVar.f4560d = iE2;
                if (iE2 < 0 || iE2 > aVar.f4559c) {
                    break;
                }
                int i8 = aVar.f4563h;
                if (iE2 < i8) {
                    if (iE2 == 0) {
                        Arrays.fill(aVar.f4561e, (Object) null);
                        aVar.f = aVar.f4561e.length - 1;
                        aVar.f4562g = 0;
                        aVar.f4563h = 0;
                    } else {
                        aVar.a(i8 - iE2);
                    }
                }
            } else if (i7 == 16 || i7 == 0) {
                u4.g gVarD2 = aVar.d();
                c.a(gVarD2);
                arrayList.add(new q4.b(gVarD2, aVar.d()));
            } else {
                arrayList.add(new q4.b(aVar.b(aVar.e(i7, 15) - 1), aVar.d()));
            }
        }
        throw new IOException("Invalid dynamic table size update " + aVar.f4560d);
    }
}
