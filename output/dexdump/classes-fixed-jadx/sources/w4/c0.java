package w4;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.ZipException;
import w4.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c0 extends v4.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f5857d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k.a f5860h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final OutputStream f5865m;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f5849s = new byte[0];
    public static final byte[] t = {0, 0};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte[] f5850u = {0, 0, 0, 0};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f5851v = i0.a(1);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[] f5852w = i0.a(67324752);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f5853x = i0.a(134695760);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f5854y = i0.a(33639248);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f5855z = i0.a(101010256);
    public static final byte[] A = i0.a(101075792);
    public static final byte[] B = i0.a(117853008);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5856c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5858e = GcodePreprocessorUtils.EMPTY;
    public final int f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedList f5859g = new LinkedList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5861i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f5862j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f5863k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e0 f5864l = f0.b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f5866n = true;
    public final b o = b.f5873c;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5867p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f5868q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Calendar f5869r = Calendar.getInstance();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b0 f5870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f5871b = 0;

        public a(b0 b0Var) {
            this.f5870a = b0Var;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f5872b = new b("always");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f5873c = new b("never");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5874a;

        public b(String str) {
            this.f5874a = str;
        }

        public final String toString() {
            return this.f5874a;
        }
    }

    public final z b(b0 b0Var) {
        this.f5867p = true;
        k0 k0Var = z.f5991g;
        z zVar = (z) b0Var.d(k0Var);
        if (zVar == null) {
            zVar = new z();
        }
        if (zVar instanceof n) {
            b0Var.f5846h = (n) zVar;
        } else {
            if (b0Var.d(k0Var) != null) {
                b0Var.f(k0Var);
            }
            g0[] g0VarArr = b0Var.f5845g;
            int length = g0VarArr != null ? g0VarArr.length + 1 : 1;
            g0[] g0VarArr2 = new g0[length];
            b0Var.f5845g = g0VarArr2;
            g0VarArr2[0] = zVar;
            if (g0VarArr != null) {
                System.arraycopy(g0VarArr, 0, g0VarArr2, 1, length - 1);
            }
        }
        b0Var.g();
        return zVar;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        OutputStream outputStream = this.f5865m;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z5;
        if (this.f5856c) {
            throw new IOException("Stream has already been finished");
        }
        if (this.f5857d == null) {
            throw new IOException("No current entry to close");
        }
        write(f5849s, 0, 0);
        int i5 = this.f5857d.f5870a.f5841a;
        k.a aVar = this.f5860h;
        if (i5 == 8) {
            Deflater deflater = aVar.f5941a;
            deflater.finish();
            while (!deflater.finished()) {
                byte[] bArr = aVar.f5945g;
                int iDeflate = aVar.f5941a.deflate(bArr, 0, bArr.length);
                if (iDeflate > 0) {
                    aVar.a(0, iDeflate, bArr);
                }
            }
        }
        long j5 = aVar.f - this.f5857d.f5871b;
        CRC32 crc32 = aVar.f5942c;
        long value = crc32.getValue();
        a aVar2 = this.f5857d;
        long j6 = aVar.f5944e;
        aVar2.getClass();
        b0 b0Var = aVar2.f5870a;
        int i6 = this.f5868q;
        if (i6 == 3 && b0Var.f5841a == 8 && b0Var.f5842c == -1) {
            i6 = 2;
        }
        if (b0Var.f5841a == 8) {
            b0Var.setSize(j6);
            this.f5857d.f5870a.setCompressedSize(j5);
            this.f5857d.f5870a.setCrc(value);
        } else {
            if (b0Var.getCrc() != value) {
                throw new ZipException("bad CRC checksum for entry " + this.f5857d.f5870a.getName() + ": " + Long.toHexString(this.f5857d.f5870a.getCrc()) + " instead of " + Long.toHexString(value));
            }
            if (this.f5857d.f5870a.f5842c != j5) {
                throw new ZipException("bad size for entry " + this.f5857d.f5870a.getName() + ": " + this.f5857d.f5870a.f5842c + " instead of " + j5);
            }
        }
        b0 b0Var2 = this.f5857d.f5870a;
        if (i6 == 1) {
            z5 = true;
        } else {
            if (!(b0Var2.f5842c >= 4294967295L || b0Var2.getCompressedSize() >= 4294967295L)) {
                z5 = false;
            }
        }
        if (z5 && i6 == 2) {
            throw new a0(this.f5857d.f5870a.getName() + "'s size exceeds the limit of 4GByte.");
        }
        b0 b0Var3 = this.f5857d.f5870a;
        if (b0Var3.f5841a == 8) {
            d(f5853x);
            d(i0.a(b0Var3.getCrc()));
            boolean z6 = b0Var3.d(z.f5991g) != null;
            long compressedSize = b0Var3.getCompressedSize();
            if (z6) {
                d(d0.b(compressedSize));
                d(d0.b(b0Var3.f5842c));
            } else {
                d(i0.a(compressedSize));
                d(i0.a(b0Var3.f5842c));
            }
        }
        this.f5857d = null;
        crc32.reset();
        aVar.f5941a.reset();
        aVar.f5944e = 0L;
        aVar.f5943d = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0225  */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        LinkedList linkedList;
        Iterator it;
        boolean z5;
        int i5;
        String comment;
        byte[] bArr;
        int i6;
        int i7;
        d0 d0Var;
        boolean z6 = this.f5856c;
        if (!z6) {
            if (z6) {
                throw new IOException("This archive has already been finished");
            }
            if (this.f5857d != null) {
                throw new IOException("This archive contains unclosed entries.");
            }
            k.a aVar = this.f5860h;
            this.f5861i = aVar.f;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(70000);
            LinkedList linkedList2 = this.f5859g;
            Iterator it2 = linkedList2.iterator();
            int i8 = 0;
            while (true) {
                boolean zHasNext = it2.hasNext();
                byte[] bArr2 = t;
                HashMap map = this.f5863k;
                e0 e0Var = this.f5864l;
                int i9 = this.f5868q;
                if (zHasNext) {
                    b0 b0Var = (b0) it2.next();
                    long jLongValue = ((Long) map.get(b0Var)).longValue();
                    if ((b0Var.d(z.f5991g) != null) || b0Var.getCompressedSize() >= 4294967295L) {
                        linkedList = linkedList2;
                        it = it2;
                    } else {
                        linkedList = linkedList2;
                        it = it2;
                        if (b0Var.f5842c < 4294967295L && jLongValue < 4294967295L && i9 != 1) {
                            z5 = false;
                        }
                        if (!z5 && i9 == 2) {
                            throw new a0("archive's size exceeds the limit of 4GByte.");
                        }
                        if (z5) {
                            i5 = i8;
                        } else {
                            z zVarB = b(b0Var);
                            i5 = i8;
                            if (b0Var.getCompressedSize() >= 4294967295L || b0Var.f5842c >= 4294967295L || i9 == 1) {
                                zVarB.f5994c = new d0(b0Var.getCompressedSize());
                                d0Var = new d0(b0Var.f5842c);
                            } else {
                                d0Var = null;
                                zVarB.f5994c = null;
                            }
                            zVarB.f5993a = d0Var;
                            if (jLongValue >= 4294967295L || i9 == 1) {
                                zVarB.f5995d = new d0(jLongValue);
                            }
                            b0Var.g();
                        }
                        e0Var.b(b0Var.getName());
                        ByteBuffer byteBufferC = e0Var.c(b0Var.getName());
                        byte[] bArrC = b0Var.c();
                        comment = b0Var.getComment();
                        if (comment == null) {
                            comment = GcodePreprocessorUtils.EMPTY;
                        }
                        e0Var.b(b0Var.getName());
                        ByteBuffer byteBufferC2 = e0Var.c(comment);
                        int iLimit = byteBufferC.limit() - byteBufferC.position();
                        int iLimit2 = byteBufferC2.limit() - byteBufferC2.position();
                        int i10 = iLimit + 46;
                        k.a aVar2 = aVar;
                        bArr = new byte[bArrC.length + i10 + iLimit2];
                        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                        System.arraycopy(f5854y, 0, bArr, 0, 4);
                        k0.d((b0Var.f5844e << 8) | (this.f5867p ? 20 : 45), 4, bArr);
                        i6 = b0Var.f5841a;
                        e0Var.b(b0Var.getName());
                        if (z5) {
                            i7 = i6 == 8 ? 20 : 10;
                        } else {
                            i7 = 45;
                        }
                        k0.d(i7, 6, bArr);
                        g gVar = new g();
                        gVar.f5894a = this.f5866n;
                        if (i6 != 8) {
                            gVar.f5895c = true;
                        }
                        gVar.a(bArr, 8);
                        k0.d(i6, 10, bArr);
                        l0.e(this.f5869r, b0Var.getTime(), bArr, 12);
                        i0.c(b0Var.getCrc(), bArr, 16);
                        if (b0Var.getCompressedSize() < 4294967295L || b0Var.f5842c >= 4294967295L || i9 == 1) {
                            i0.c(4294967295L, bArr, 20);
                            i0.c(4294967295L, bArr, 24);
                        } else {
                            i0.c(b0Var.getCompressedSize(), bArr, 20);
                            i0.c(b0Var.f5842c, bArr, 24);
                        }
                        k0.d(iLimit, 28, bArr);
                        k0.d(bArrC.length, 30, bArr);
                        k0.d(iLimit2, 32, bArr);
                        System.arraycopy(bArr2, 0, bArr, 34, 2);
                        k0.d(b0Var.f5843d, 36, bArr);
                        i0.c(b0Var.f, bArr, 38);
                        i0.c((jLongValue < 4294967295L || i9 == 1) ? 4294967295L : Math.min(jLongValue, 4294967295L), bArr, 42);
                        System.arraycopy(byteBufferC.array(), byteBufferC.arrayOffset(), bArr, 46, iLimit);
                        System.arraycopy(bArrC, 0, bArr, i10, bArrC.length);
                        System.arraycopy(byteBufferC2.array(), byteBufferC2.arrayOffset(), bArr, bArrC.length + i10, iLimit2);
                        byteArrayOutputStream = byteArrayOutputStream2;
                        byteArrayOutputStream.write(bArr);
                        i8 = i5 + 1;
                        if (i8 <= 1000) {
                            d(byteArrayOutputStream.toByteArray());
                            byteArrayOutputStream.reset();
                            i8 = 0;
                        }
                        linkedList2 = linkedList;
                        it2 = it;
                        aVar = aVar2;
                    }
                    z5 = true;
                    if (!z5) {
                    }
                    if (z5) {
                    }
                    e0Var.b(b0Var.getName());
                    ByteBuffer byteBufferC3 = e0Var.c(b0Var.getName());
                    byte[] bArrC2 = b0Var.c();
                    comment = b0Var.getComment();
                    if (comment == null) {
                    }
                    e0Var.b(b0Var.getName());
                    ByteBuffer byteBufferC22 = e0Var.c(comment);
                    int iLimit3 = byteBufferC3.limit() - byteBufferC3.position();
                    int iLimit22 = byteBufferC22.limit() - byteBufferC22.position();
                    int i102 = iLimit3 + 46;
                    k.a aVar22 = aVar;
                    bArr = new byte[bArrC2.length + i102 + iLimit22];
                    ByteArrayOutputStream byteArrayOutputStream22 = byteArrayOutputStream;
                    System.arraycopy(f5854y, 0, bArr, 0, 4);
                    k0.d((b0Var.f5844e << 8) | (this.f5867p ? 20 : 45), 4, bArr);
                    i6 = b0Var.f5841a;
                    e0Var.b(b0Var.getName());
                    if (z5) {
                    }
                    k0.d(i7, 6, bArr);
                    g gVar2 = new g();
                    gVar2.f5894a = this.f5866n;
                    if (i6 != 8) {
                    }
                    gVar2.a(bArr, 8);
                    k0.d(i6, 10, bArr);
                    l0.e(this.f5869r, b0Var.getTime(), bArr, 12);
                    i0.c(b0Var.getCrc(), bArr, 16);
                    if (b0Var.getCompressedSize() < 4294967295L) {
                        i0.c(4294967295L, bArr, 20);
                        i0.c(4294967295L, bArr, 24);
                    }
                    k0.d(iLimit3, 28, bArr);
                    k0.d(bArrC2.length, 30, bArr);
                    k0.d(iLimit22, 32, bArr);
                    System.arraycopy(bArr2, 0, bArr, 34, 2);
                    k0.d(b0Var.f5843d, 36, bArr);
                    i0.c(b0Var.f, bArr, 38);
                    i0.c((jLongValue < 4294967295L || i9 == 1) ? 4294967295L : Math.min(jLongValue, 4294967295L), bArr, 42);
                    System.arraycopy(byteBufferC3.array(), byteBufferC3.arrayOffset(), bArr, 46, iLimit3);
                    System.arraycopy(bArrC2, 0, bArr, i102, bArrC2.length);
                    System.arraycopy(byteBufferC22.array(), byteBufferC22.arrayOffset(), bArr, bArrC2.length + i102, iLimit22);
                    byteArrayOutputStream = byteArrayOutputStream22;
                    byteArrayOutputStream.write(bArr);
                    i8 = i5 + 1;
                    if (i8 <= 1000) {
                    }
                    linkedList2 = linkedList;
                    it2 = it;
                    aVar = aVar22;
                } else {
                    k.a aVar3 = aVar;
                    LinkedList linkedList3 = linkedList2;
                    d(byteArrayOutputStream.toByteArray());
                    long j5 = aVar3.f;
                    long j6 = this.f5861i;
                    long j7 = j5 - j6;
                    this.f5862j = j7;
                    if (i9 != 2) {
                        if (!this.f5867p && (j6 >= 4294967295L || j7 >= 4294967295L || linkedList3.size() >= 65535)) {
                            this.f5867p = true;
                        }
                        if (this.f5867p) {
                            long j8 = aVar3.f;
                            byte[] bArr3 = A;
                            aVar3.b(0, bArr3.length, bArr3);
                            aVar3.b(0, 8, d0.b(44L));
                            aVar3.b(0, 2, k0.b(45));
                            aVar3.b(0, 2, k0.b(45));
                            byte[] bArr4 = f5850u;
                            aVar3.b(0, 4, bArr4);
                            aVar3.b(0, 4, bArr4);
                            byte[] bArrB = d0.b(linkedList3.size());
                            aVar3.b(0, 8, bArrB);
                            aVar3.b(0, 8, bArrB);
                            aVar3.b(0, 8, d0.b(this.f5862j));
                            aVar3.b(0, 8, d0.b(this.f5861i));
                            byte[] bArr5 = B;
                            aVar3.b(0, bArr5.length, bArr5);
                            aVar3.b(0, 4, bArr4);
                            aVar3.b(0, 8, d0.b(j8));
                            byte[] bArr6 = f5851v;
                            aVar3.b(0, bArr6.length, bArr6);
                        }
                    }
                    d(f5855z);
                    d(bArr2);
                    d(bArr2);
                    int size = linkedList3.size();
                    if (size > 65535 && i9 == 2) {
                        throw new a0("archive contains more than 65535 entries.");
                    }
                    if (this.f5861i > 4294967295L && i9 == 2) {
                        throw new a0("archive's size exceeds the limit of 4GByte.");
                    }
                    byte[] bArrB2 = k0.b(Math.min(size, 65535));
                    d(bArrB2);
                    d(bArrB2);
                    d(i0.a(Math.min(this.f5862j, 4294967295L)));
                    d(i0.a(Math.min(this.f5861i, 4294967295L)));
                    ByteBuffer byteBufferC4 = e0Var.c(this.f5858e);
                    int iLimit4 = byteBufferC4.limit() - byteBufferC4.position();
                    d(k0.b(iLimit4));
                    aVar3.a(byteBufferC4.arrayOffset(), iLimit4, byteBufferC4.array());
                    map.clear();
                    linkedList3.clear();
                    aVar3.close();
                    this.f5856c = true;
                }
            }
        }
        OutputStream outputStream = this.f5865m;
        if (outputStream != null) {
            outputStream.close();
        }
    }

    public final void d(byte[] bArr) {
        k.a aVar = this.f5860h;
        aVar.getClass();
        aVar.a(0, bArr.length, bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) throws q {
        int i7;
        a aVar = this.f5857d;
        if (aVar == null) {
            throw new IllegalStateException("No current entry");
        }
        l0.a(aVar.f5870a);
        int i8 = this.f5857d.f5870a.f5841a;
        k.a aVar2 = this.f5860h;
        long j5 = aVar2.f5943d;
        aVar2.f5942c.update(bArr, i5, i6);
        if (i8 != 8) {
            aVar2.a(i5, i6, bArr);
        } else if (i6 > 0) {
            Deflater deflater = aVar2.f5941a;
            if (!deflater.finished()) {
                byte[] bArr2 = aVar2.f5945g;
                if (i6 <= 8192) {
                    i7 = i6;
                } else {
                    int i9 = i6 / OSSConstants.DEFAULT_BUFFER_SIZE;
                    for (int i10 = 0; i10 < i9; i10++) {
                        deflater.setInput(bArr, (i10 * OSSConstants.DEFAULT_BUFFER_SIZE) + i5, OSSConstants.DEFAULT_BUFFER_SIZE);
                        while (!deflater.needsInput()) {
                            int iDeflate = deflater.deflate(bArr2, 0, bArr2.length);
                            if (iDeflate > 0) {
                                aVar2.a(0, iDeflate, bArr2);
                            }
                        }
                    }
                    int i11 = i9 * OSSConstants.DEFAULT_BUFFER_SIZE;
                    if (i11 < i6) {
                        i5 += i11;
                        i7 = i6 - i11;
                    }
                }
                deflater.setInput(bArr, i5, i7);
                while (!deflater.needsInput()) {
                    int iDeflate2 = deflater.deflate(bArr2, 0, bArr2.length);
                    if (iDeflate2 > 0) {
                        aVar2.a(0, iDeflate2, bArr2);
                    }
                }
            }
        }
        aVar2.f5944e += (long) i6;
    }

    public c0(ByteArrayOutputStream byteArrayOutputStream) {
        this.f5865m = byteArrayOutputStream;
        this.f5860h = new k.a(byteArrayOutputStream, new Deflater(-1, true));
    }
}
