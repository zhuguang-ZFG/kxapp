package w4;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h0 implements Closeable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f5902m = i0.b(c0.f5854y, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5906e;
    public final RandomAccessFile f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f5908h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f5903a = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5904c = new HashMap(509);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f5909i = new byte[8];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f5910j = new byte[4];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f5911k = new byte[42];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f5912l = new byte[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f5905d = f0.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5907g = true;

    public class a extends InflaterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Inflater f5913a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, Inflater inflater, Inflater inflater2) {
            super(bVar, inflater);
            this.f5913a = inflater2;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Inflater inflater = this.f5913a;
            try {
                super.close();
            } finally {
                inflater.end();
            }
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f5920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f5921b;

        public d(byte[] bArr, byte[] bArr2) {
            this.f5920a = bArr;
            this.f5921b = bArr2;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f5922a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f5923b = -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f5908h = true;
        this.f.close();
    }

    public final void e(int i5) throws IOException {
        int i6 = 0;
        while (i6 < i5) {
            int iSkipBytes = this.f.skipBytes(i5 - i6);
            if (iSkipBytes <= 0) {
                throw new EOFException();
            }
            i6 += iSkipBytes;
        }
    }

    public final void finalize() throws Throwable {
        try {
            if (!this.f5908h) {
                System.err.println("Cleaning up unclosed ZipFile for archive " + this.f5906e);
                close();
            }
        } finally {
            super.finalize();
        }
    }

    public static class c extends b0 {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final e f5919m;

        public c(e eVar) {
            this.f5919m = eVar;
        }

        @Override // w4.b0
        public final boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            e eVar = this.f5919m;
            long j5 = eVar.f5922a;
            e eVar2 = ((c) obj).f5919m;
            if (j5 != eVar2.f5922a || eVar.f5923b != eVar2.f5923b) {
                return false;
            }
            return true;
        }

        @Override // w4.b0, java.util.zip.ZipEntry
        public final int hashCode() {
            return (super.hashCode() * 3) + ((int) (this.f5919m.f5922a % 2147483647L));
        }
    }

    public final InputStream a(b0 b0Var) throws ZipException {
        if (!(b0Var instanceof c)) {
            return null;
        }
        e eVar = ((c) b0Var).f5919m;
        l0.a(b0Var);
        b bVar = new b(eVar.f5923b, b0Var.getCompressedSize());
        int iOrdinal = j0.f5938c.get(Integer.valueOf(b0Var.f5841a)).ordinal();
        if (iOrdinal == 0) {
            return bVar;
        }
        if (iOrdinal == 1) {
            return new p(bVar);
        }
        if (iOrdinal == 6) {
            g gVar = b0Var.f5848j;
            return new w4.e(gVar.f, gVar.f5898g, new BufferedInputStream(bVar));
        }
        if (iOrdinal == 8) {
            bVar.f5917d = true;
            Inflater inflater = new Inflater(true);
            return new a(bVar, inflater, inflater);
        }
        if (iOrdinal == 11) {
            return new y4.a(bVar);
        }
        throw new ZipException("Found unsupported compression method " + b0Var.f5841a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int, long] */
    /* JADX WARN: Type inference failed for: r12v2 */
    public final HashMap b() throws IOException {
        boolean z5;
        boolean zEquals;
        e0 e0Var;
        HashMap map;
        int i5;
        h0 h0Var = this;
        HashMap map2 = new HashMap();
        byte[] bArr = c0.f5855z;
        RandomAccessFile randomAccessFile = h0Var.f;
        long length = randomAccessFile.length() - 22;
        long jMax = Math.max(0L, randomAccessFile.length() - 65557);
        int i6 = 2;
        ?? r12 = 1;
        boolean z6 = false;
        if (length >= 0) {
            while (length >= jMax) {
                randomAccessFile.seek(length);
                int i7 = randomAccessFile.read();
                if (i7 != -1) {
                    if (i7 == bArr[0] && randomAccessFile.read() == bArr[1] && randomAccessFile.read() == bArr[2] && randomAccessFile.read() == bArr[3]) {
                        z5 = true;
                        break;
                    }
                    length--;
                } else {
                    break;
                }
            }
            z5 = false;
        } else {
            z5 = false;
        }
        if (z5) {
            randomAccessFile.seek(length);
        }
        if (!z5) {
            throw new ZipException("archive is not a ZIP archive");
        }
        boolean z7 = randomAccessFile.getFilePointer() > 20;
        byte[] bArr2 = h0Var.f5910j;
        if (z7) {
            randomAccessFile.seek(randomAccessFile.getFilePointer() - 20);
            randomAccessFile.readFully(bArr2);
            zEquals = Arrays.equals(c0.B, bArr2);
        } else {
            zEquals = false;
        }
        char c6 = 16;
        int i8 = 4;
        if (zEquals) {
            h0Var.e(4);
            byte[] bArr3 = h0Var.f5909i;
            randomAccessFile.readFully(bArr3);
            randomAccessFile.seek(d0.d(bArr3, 0).longValue());
            randomAccessFile.readFully(bArr2);
            if (!Arrays.equals(bArr2, c0.A)) {
                throw new ZipException("archive's ZIP64 end of central directory locator is corrupt.");
            }
            h0Var.e(44);
            randomAccessFile.readFully(bArr3);
            randomAccessFile.seek(d0.d(bArr3, 0).longValue());
        } else {
            if (z7) {
                h0Var.e(16);
            }
            h0Var.e(16);
            randomAccessFile.readFully(bArr2);
            randomAccessFile.seek(i0.b(bArr2, 0));
        }
        randomAccessFile.readFully(bArr2);
        long jB = i0.b(bArr2, 0);
        long j5 = f5902m;
        if (jB != j5) {
            randomAccessFile.seek(0L);
            randomAccessFile.readFully(bArr2);
            if (Arrays.equals(bArr2, c0.f5852w)) {
                throw new IOException("central directory is empty, can't expand corrupt archive.");
            }
        }
        while (jB == j5) {
            byte[] bArr4 = h0Var.f5911k;
            randomAccessFile.readFully(bArr4);
            e eVar = new e();
            c cVar = new c(eVar);
            cVar.f5844e = (k0.c(bArr4, z6 ? 1 : 0) >> 8) & 15;
            k0.c(bArr4, i6);
            int iC = k0.c(bArr4, i8);
            g gVar = new g();
            gVar.f5895c = (iC & 8) != 0;
            boolean z8 = (iC & 2048) != 0;
            gVar.f5894a = z8;
            if ((iC & 64) != 0) {
                z6 = true;
            }
            gVar.f5897e = z6;
            if (z6) {
                gVar.f5896d = r12;
            }
            gVar.f5896d = (iC & 1) != 0;
            gVar.f = (iC & 2) != 0 ? OSSConstants.DEFAULT_BUFFER_SIZE : 4096;
            gVar.f5898g = (iC & 4) != 0 ? 3 : 2;
            e0 e0Var2 = z8 ? f0.f5891c : h0Var.f5905d;
            cVar.f5848j = gVar;
            k0.c(bArr4, i8);
            cVar.setMethod(k0.c(bArr4, 6));
            long jB2 = i0.b(bArr4, 8);
            byte[] bArr5 = l0.f5949a;
            Calendar calendar = Calendar.getInstance();
            HashMap map3 = map2;
            calendar.set(r12, ((int) ((jB2 >> 25) & 127)) + 1980);
            calendar.set(i6, ((int) ((jB2 >> 21) & 15)) - r12);
            calendar.set(5, ((int) (jB2 >> c6)) & 31);
            calendar.set(11, ((int) (jB2 >> 11)) & 31);
            calendar.set(12, ((int) (jB2 >> 5)) & 63);
            calendar.set(13, ((int) (jB2 << r12)) & 62);
            calendar.set(14, 0);
            cVar.setTime(calendar.getTime().getTime());
            cVar.setCrc(i0.b(bArr4, 12));
            cVar.setCompressedSize(i0.b(bArr4, 16));
            cVar.setSize(i0.b(bArr4, 20));
            int iC2 = k0.c(bArr4, 24);
            int iC3 = k0.c(bArr4, 26);
            int iC4 = k0.c(bArr4, 28);
            int iC5 = k0.c(bArr4, 30);
            cVar.f5843d = k0.c(bArr4, 32);
            cVar.f = i0.b(bArr4, 34);
            byte[] bArr6 = new byte[iC2];
            randomAccessFile.readFully(bArr6);
            cVar.i(e0Var2.a(bArr6));
            eVar.f5922a = i0.b(bArr4, 38);
            this.f5903a.add(cVar);
            byte[] bArr7 = new byte[iC3];
            randomAccessFile.readFully(bArr7);
            try {
                cVar.e(f.b(bArr7, false), false);
                z zVar = (z) cVar.d(z.f5991g);
                if (zVar != null) {
                    boolean z9 = cVar.f5842c == 4294967295L;
                    boolean z10 = cVar.getCompressedSize() == 4294967295L;
                    e0Var = e0Var2;
                    map = map3;
                    boolean z11 = eVar.f5922a == 4294967295L;
                    boolean z12 = iC5 == 65535;
                    byte[] bArr8 = zVar.f;
                    if (bArr8 != null) {
                        int i9 = (z9 ? 8 : 0) + (z10 ? 8 : 0) + (z11 ? 8 : 0) + (z12 ? 4 : 0);
                        if (bArr8.length < i9) {
                            throw new ZipException("central directory zip64 extended information extra field's length doesn't match central directory data.  Expected length " + i9 + " but is " + zVar.f.length);
                        }
                        if (z9) {
                            zVar.f5993a = new d0(zVar.f, 0);
                            i5 = 8;
                        } else {
                            i5 = 0;
                        }
                        if (z10) {
                            zVar.f5994c = new d0(zVar.f, i5);
                            i5 += 8;
                        }
                        if (z11) {
                            zVar.f5995d = new d0(zVar.f, i5);
                            i5 += 8;
                        }
                        if (z12) {
                            zVar.f5996e = new i0(zVar.f, i5);
                        }
                    }
                    if (z9) {
                        cVar.setSize(zVar.f5993a.f5879a.longValue());
                    } else if (z10) {
                        zVar.f5993a = new d0(cVar.f5842c);
                    }
                    if (z10) {
                        cVar.setCompressedSize(zVar.f5994c.f5879a.longValue());
                    } else if (z9) {
                        zVar.f5994c = new d0(cVar.getCompressedSize());
                    }
                    if (z11) {
                        eVar.f5922a = zVar.f5995d.f5879a.longValue();
                    }
                } else {
                    e0Var = e0Var2;
                    map = map3;
                }
                byte[] bArr9 = new byte[iC4];
                randomAccessFile.readFully(bArr9);
                cVar.setComment(e0Var.a(bArr9));
                if (z8 || !this.f5907g) {
                    map2 = map;
                } else {
                    d dVar = new d(bArr6, bArr9);
                    map2 = map;
                    map2.put(cVar, dVar);
                }
                randomAccessFile.readFully(bArr2);
                jB = i0.b(bArr2, 0);
                i8 = 4;
                i6 = 2;
                r12 = 1;
                z6 = false;
                h0Var = this;
                c6 = 16;
            } catch (ZipException e5) {
                throw new RuntimeException(e5.getMessage(), e5);
            }
        }
        return map2;
    }

    public final void d(HashMap map) throws IOException {
        String strC;
        Iterator it = this.f5903a.iterator();
        while (it.hasNext()) {
            c cVar = (c) ((b0) it.next());
            e eVar = cVar.f5919m;
            long j5 = eVar.f5922a + 26;
            RandomAccessFile randomAccessFile = this.f;
            randomAccessFile.seek(j5);
            byte[] bArr = this.f5912l;
            randomAccessFile.readFully(bArr);
            int iC = k0.c(bArr, 0);
            randomAccessFile.readFully(bArr);
            int iC2 = k0.c(bArr, 0);
            int i5 = iC;
            while (i5 > 0) {
                int iSkipBytes = randomAccessFile.skipBytes(i5);
                if (iSkipBytes <= 0) {
                    throw new IOException("failed to skip file name in local file header");
                }
                i5 -= iSkipBytes;
            }
            byte[] bArr2 = new byte[iC2];
            randomAccessFile.readFully(bArr2);
            cVar.setExtra(bArr2);
            eVar.f5923b = j5 + 2 + 2 + ((long) iC) + ((long) iC2);
            if (map.containsKey(cVar)) {
                d dVar = (d) map.get(cVar);
                byte[] bArr3 = dVar.f5920a;
                byte[] bArr4 = l0.f5949a;
                m mVar = (m) cVar.d(m.f5950e);
                String name = cVar.getName();
                String strC2 = l0.c(mVar, bArr3);
                if (strC2 != null && !name.equals(strC2)) {
                    cVar.i(strC2);
                }
                byte[] bArr5 = dVar.f5921b;
                if (bArr5 != null && bArr5.length > 0 && (strC = l0.c((l) cVar.d(l.f5948e), bArr5)) != null) {
                    cVar.setComment(strC);
                }
            }
            String name2 = cVar.getName();
            HashMap map2 = this.f5904c;
            LinkedList linkedList = (LinkedList) map2.get(name2);
            if (linkedList == null) {
                linkedList = new LinkedList();
                map2.put(name2, linkedList);
            }
            linkedList.addLast(cVar);
        }
    }

    public h0(File file) {
        this.f5908h = true;
        this.f5906e = file.getAbsolutePath();
        this.f = new RandomAccessFile(file, "r");
        try {
            d(b());
            this.f5908h = false;
        } catch (Throwable th) {
            this.f5908h = true;
            RandomAccessFile randomAccessFile = this.f;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException unused) {
                }
            }
            throw th;
        }
    }

    public class b extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f5915a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f5916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5917d = false;

        public b(long j5, long j6) {
            this.f5915a = j6;
            this.f5916c = j5;
        }

        @Override // java.io.InputStream
        public final int read() {
            int i5;
            long j5 = this.f5915a;
            this.f5915a = j5 - 1;
            if (j5 <= 0) {
                if (!this.f5917d) {
                    return -1;
                }
                this.f5917d = false;
                return 0;
            }
            synchronized (h0.this.f) {
                RandomAccessFile randomAccessFile = h0.this.f;
                long j6 = this.f5916c;
                this.f5916c = 1 + j6;
                randomAccessFile.seek(j6);
                i5 = h0.this.f.read();
            }
            return i5;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i5, int i6) {
            int i7;
            long j5 = this.f5915a;
            if (j5 <= 0) {
                if (!this.f5917d) {
                    return -1;
                }
                this.f5917d = false;
                bArr[i5] = 0;
                return 1;
            }
            if (i6 <= 0) {
                return 0;
            }
            if (i6 > j5) {
                i6 = (int) j5;
            }
            synchronized (h0.this.f) {
                h0.this.f.seek(this.f5916c);
                i7 = h0.this.f.read(bArr, i5, i6);
            }
            if (i7 > 0) {
                long j6 = i7;
                this.f5916c += j6;
                this.f5915a -= j6;
            }
            return i7;
        }
    }
}
