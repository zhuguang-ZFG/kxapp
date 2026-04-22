package y4;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import w4.h0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends x4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6134a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6137e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6138g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InputStream f6141j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6144m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6145n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6146p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6149s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public char f6152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C0076a f6153x;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f6139h = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6142k = 1;

    /* JADX INFO: renamed from: y4.a$a, reason: collision with other inner class name */
    public static final class C0076a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean[] f6154a = new boolean[256];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f6155b = new byte[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f6156c = new byte[18002];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f6157d = new byte[18002];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f6158e = new int[256];
        public final int[][] f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int[][] f6159g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int[][] f6160h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int[] f6161i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int[] f6162j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final char[] f6163k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final char[][] f6164l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final byte[] f6165m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int[] f6166n;
        public final byte[] o;

        public C0076a(int i5) {
            Class cls = Integer.TYPE;
            this.f = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
            this.f6159g = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
            this.f6160h = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
            this.f6161i = new int[6];
            this.f6162j = new int[257];
            this.f6163k = new char[256];
            this.f6164l = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, 258);
            this.f6165m = new byte[6];
            this.o = new byte[i5 * 100000];
        }
    }

    public a(h0.b bVar) throws IOException {
        this.f6141j = bVar;
        h(true);
        k();
    }

    public final char b() {
        return (char) d(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.f6141j;
        if (inputStream != null) {
            try {
                if (inputStream != System.in) {
                    inputStream.close();
                }
            } finally {
                this.f6153x = null;
                this.f6141j = null;
            }
        }
    }

    public final int d(int i5) throws IOException {
        int i6 = this.f6138g;
        int i7 = this.f;
        if (i6 < i5) {
            InputStream inputStream = this.f6141j;
            do {
                int i8 = inputStream.read();
                if (i8 < 0) {
                    throw new IOException("unexpected end of stream");
                }
                i7 = (i7 << 8) | i8;
                i6 += 8;
            } while (i6 < i5);
            this.f = i7;
        }
        int i9 = i6 - i5;
        this.f6138g = i9;
        return ((1 << i5) - 1) & (i7 >> i9);
    }

    public final boolean h(boolean z5) throws IOException {
        InputStream inputStream = this.f6141j;
        if (inputStream == null) {
            throw new IOException("No InputStream");
        }
        int i5 = inputStream.read();
        if (i5 == -1 && !z5) {
            return false;
        }
        int i6 = this.f6141j.read();
        int i7 = this.f6141j.read();
        if (i5 != 66 || i6 != 90 || i7 != 104) {
            throw new IOException(z5 ? "Stream is not in the BZip2 format" : "Garbage after a valid BZip2 stream");
        }
        int i8 = this.f6141j.read();
        if (i8 < 49 || i8 > 57) {
            throw new IOException("BZip2 block size is invalid");
        }
        this.f6136d = i8 - 48;
        this.f6138g = 0;
        this.f6145n = 0;
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f6141j == null) {
            throw new IOException("stream closed");
        }
        int iO = o();
        a(iO < 0 ? -1 : 1);
        return iO;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) throws IOException {
        if (i5 < 0) {
            throw new IndexOutOfBoundsException("offs(" + i5 + ") < 0.");
        }
        if (i6 < 0) {
            throw new IndexOutOfBoundsException("len(" + i6 + ") < 0.");
        }
        int i7 = i5 + i6;
        if (i7 > bArr.length) {
            throw new IndexOutOfBoundsException("offs(" + i5 + ") + len(" + i6 + ") > dest.length(" + bArr.length + ").");
        }
        if (this.f6141j == null) {
            throw new IOException("stream closed");
        }
        if (i6 == 0) {
            return 0;
        }
        int i8 = i5;
        while (i8 < i7) {
            int iO = o();
            if (iO < 0) {
                break;
            }
            bArr[i8] = (byte) iO;
            a(1);
            i8++;
        }
        if (i8 == i5) {
            return -1;
        }
        return i8 - i5;
    }

    public final int u() throws IOException {
        int i5 = this.f6148r;
        if (i5 > this.f6134a) {
            this.f6142k = 5;
            e();
            k();
            return r();
        }
        this.f6147q = this.f6146p;
        C0076a c0076a = this.f6153x;
        byte[] bArr = c0076a.o;
        int i6 = this.f6151v;
        int i7 = bArr[i6] & 255;
        this.f6146p = i7;
        this.f6151v = c0076a.f6166n[i6];
        this.f6148r = i5 + 1;
        this.f6142k = 6;
        this.f6139h.a(i7);
        return i7;
    }

    public final int v() {
        if (this.f6149s >= this.f6152w) {
            this.f6148r++;
            this.o = 0;
            return u();
        }
        int i5 = this.f6146p;
        this.f6139h.a(i5);
        this.f6149s++;
        this.f6142k = 7;
        return i5;
    }

    public final int z() {
        if (this.f6149s < this.f6152w) {
            this.f6139h.a(this.f6146p);
            this.f6149s++;
            return this.f6146p;
        }
        this.f6142k = 2;
        this.f6148r++;
        this.o = 0;
        return y();
    }

    public final void e() throws IOException {
        int i5 = ~this.f6139h.f6168a;
        int i6 = this.f6143l;
        if (i6 == i5) {
            int i7 = this.f6145n;
            this.f6145n = i5 ^ ((i7 >>> 31) | (i7 << 1));
        } else {
            int i8 = this.f6144m;
            this.f6145n = ((i8 >>> 31) | (i8 << 1)) ^ i6;
            throw new IOException("BZip2 CRC error");
        }
    }

    public final void k() throws IOException {
        byte[] bArr;
        byte[] bArr2;
        int[] iArr;
        char[] cArr;
        int i5;
        int i6;
        char c6;
        int i7;
        int i8;
        a aVar = this;
        char cB = b();
        char cB2 = b();
        char cB3 = b();
        char cB4 = b();
        char cB5 = b();
        char cB6 = b();
        if (cB == 23 && cB2 == 'r' && cB3 == 'E' && cB4 == '8' && cB5 == 'P' && cB6 == 144) {
            int iD = (((((aVar.d(8) << 8) | aVar.d(8)) << 8) | aVar.d(8)) << 8) | aVar.d(8);
            aVar.f6144m = iD;
            aVar.f6142k = 0;
            aVar.f6153x = null;
            if (iD != aVar.f6145n) {
                throw new IOException("BZip2 CRC error");
            }
            return;
        }
        if (cB != '1' || cB2 != 'A' || cB3 != 'Y' || cB4 != '&' || cB5 != 'S' || cB6 != 'Y') {
            aVar.f6142k = 0;
            throw new IOException("bad block header");
        }
        aVar.f6143l = (((((aVar.d(8) << 8) | aVar.d(8)) << 8) | aVar.d(8)) << 8) | aVar.d(8);
        aVar.f6137e = aVar.d(1) == 1;
        if (aVar.f6153x == null) {
            aVar.f6153x = new C0076a(aVar.f6136d);
        }
        aVar.f6135c = aVar.d(24);
        C0076a c0076a = aVar.f6153x;
        boolean[] zArr = c0076a.f6154a;
        int i9 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            if (aVar.d(1) != 0) {
                i9 |= 1 << i10;
            }
        }
        int i11 = 256;
        while (true) {
            i11--;
            if (i11 < 0) {
                break;
            } else {
                zArr[i11] = false;
            }
        }
        for (int i12 = 0; i12 < 16; i12++) {
            if (((1 << i12) & i9) != 0) {
                int i13 = i12 << 4;
                for (int i14 = 0; i14 < 16; i14++) {
                    if (aVar.d(1) != 0) {
                        zArr[i13 + i14] = true;
                    }
                }
            }
        }
        C0076a c0076a2 = aVar.f6153x;
        boolean[] zArr2 = c0076a2.f6154a;
        int i15 = 0;
        for (int i16 = 0; i16 < 256; i16++) {
            if (zArr2[i16]) {
                c0076a2.f6155b[i15] = (byte) i16;
                i15++;
            }
        }
        aVar.f6140i = i15;
        int i17 = i15 + 2;
        int iD2 = aVar.d(3);
        int iD3 = aVar.d(15);
        int i18 = 0;
        while (true) {
            bArr = c0076a.f6157d;
            if (i18 >= iD3) {
                break;
            }
            while (true) {
                i8 = aVar.d(1) != 0 ? i8 + 1 : 0;
            }
            bArr[i18] = (byte) i8;
            i18++;
        }
        int i19 = iD2;
        while (true) {
            i19--;
            bArr2 = c0076a.f6165m;
            if (i19 < 0) {
                break;
            } else {
                bArr2[i19] = (byte) i19;
            }
        }
        for (int i20 = 0; i20 < iD3; i20++) {
            int i21 = bArr[i20] & 255;
            byte b6 = bArr2[i21];
            while (i21 > 0) {
                int i22 = i21 - 1;
                bArr2[i21] = bArr2[i22];
                i21 = i22;
            }
            bArr2[0] = b6;
            c0076a.f6156c[i20] = b6;
        }
        for (int i23 = 0; i23 < iD2; i23++) {
            int iD4 = aVar.d(5);
            char[] cArr2 = c0076a.f6164l[i23];
            for (int i24 = 0; i24 < i17; i24++) {
                while (true) {
                    if (aVar.d(1) != 0) {
                        iD4 += aVar.d(1) != 0 ? -1 : 1;
                    }
                }
                cArr2[i24] = (char) iD4;
            }
        }
        C0076a c0076a3 = aVar.f6153x;
        char[][] cArr3 = c0076a3.f6164l;
        for (int i25 = 0; i25 < iD2; i25++) {
            char[] cArr4 = cArr3[i25];
            char c7 = ' ';
            int i26 = i17;
            char c8 = 0;
            while (true) {
                i26--;
                if (i26 < 0) {
                    break;
                }
                char c9 = cArr4[i26];
                if (c9 > c8) {
                    c8 = c9;
                }
                if (c9 < c7) {
                    c7 = c9;
                }
            }
            int[] iArr2 = c0076a3.f[i25];
            int[] iArr3 = c0076a3.f6159g[i25];
            int[] iArr4 = c0076a3.f6160h[i25];
            char[] cArr5 = cArr3[i25];
            int i27 = 0;
            for (int i28 = c7; i28 <= c8; i28++) {
                for (int i29 = 0; i29 < i17; i29++) {
                    if (cArr5[i29] == i28) {
                        iArr4[i27] = i29;
                        i27++;
                    }
                }
            }
            int i30 = 23;
            while (true) {
                i30--;
                if (i30 <= 0) {
                    break;
                }
                iArr3[i30] = 0;
                iArr2[i30] = 0;
            }
            for (int i31 = 0; i31 < i17; i31++) {
                int i32 = cArr5[i31] + 1;
                iArr3[i32] = iArr3[i32] + 1;
            }
            int i33 = iArr3[0];
            for (int i34 = 1; i34 < 23; i34++) {
                i33 += iArr3[i34];
                iArr3[i34] = i33;
            }
            int i35 = iArr3[c7];
            int i36 = c7;
            int i37 = 0;
            while (i36 <= c8) {
                int i38 = i36 + 1;
                int i39 = iArr3[i38];
                int i40 = (i39 - i35) + i37;
                iArr2[i36] = i40 - 1;
                i37 = i40 << 1;
                i36 = i38;
                i35 = i39;
            }
            int i41 = 1;
            int i42 = c7 + 1;
            while (i42 <= c8) {
                iArr3[i42] = ((iArr2[i42 - 1] + i41) << i41) - iArr3[i42];
                i42++;
                i41 = 1;
            }
            c0076a3.f6161i[i25] = c7;
        }
        InputStream inputStream = aVar.f6141j;
        C0076a c0076a4 = aVar.f6153x;
        byte[] bArr3 = c0076a4.o;
        int i43 = aVar.f6136d * 100000;
        int i44 = 256;
        while (true) {
            int i45 = i44 - 1;
            iArr = c0076a4.f6158e;
            cArr = c0076a4.f6163k;
            if (i45 < 0) {
                break;
            }
            cArr[i45] = (char) i45;
            iArr[i45] = 0;
            i44 = i45;
        }
        int i46 = aVar.f6140i + 1;
        InputStream inputStream2 = aVar.f6141j;
        C0076a c0076a5 = aVar.f6153x;
        int i47 = c0076a5.f6156c[0] & 255;
        int[] iArr5 = c0076a5.f[i47];
        int i48 = c0076a5.f6161i[i47];
        int iD5 = aVar.d(i48);
        int i49 = aVar.f6138g;
        int i50 = aVar.f;
        while (true) {
            int[] iArr6 = iArr5;
            if (iD5 <= iArr5[i48]) {
                aVar.f6138g = i49;
                aVar.f = i50;
                int i51 = c0076a5.f6160h[i47][iD5 - c0076a5.f6159g[i47][i48]];
                byte[] bArr4 = c0076a4.f6156c;
                int i52 = bArr4[0] & 255;
                int[][] iArr7 = c0076a4.f6159g;
                int[] iArr8 = iArr7[i52];
                int[][] iArr9 = c0076a4.f;
                int[] iArr10 = iArr9[i52];
                int[][] iArr11 = c0076a4.f6160h;
                int[] iArr12 = iArr11[i52];
                int i53 = i50;
                int[] iArr13 = c0076a4.f6161i;
                int[] iArr14 = iArr12;
                int i54 = i53;
                int i55 = 0;
                int i56 = 49;
                int[] iArr15 = iArr10;
                int i57 = iArr13[i52];
                int i58 = i51;
                int[] iArr16 = iArr8;
                int i59 = i49;
                int i60 = -1;
                while (i58 != i46) {
                    int i61 = i46;
                    int i62 = i59;
                    byte[] bArr5 = c0076a4.f6155b;
                    C0076a c0076a6 = c0076a4;
                    if (i58 == 0 || i58 == 1) {
                        int i63 = 1;
                        int i64 = -1;
                        while (true) {
                            if (i58 == 0) {
                                i64 += i63;
                                i5 = i60;
                            } else {
                                i5 = i60;
                                if (i58 == 1) {
                                    i64 += i63 << 1;
                                } else {
                                    int[][] iArr17 = iArr11;
                                    byte b7 = bArr5[cArr[0]];
                                    int i65 = b7 & 255;
                                    iArr[i65] = i64 + 1 + iArr[i65];
                                    i60 = i5;
                                    while (true) {
                                        int i66 = i64 - 1;
                                        if (i64 < 0) {
                                            break;
                                        }
                                        i60++;
                                        bArr3[i60] = b7;
                                        i64 = i66;
                                    }
                                    if (i60 >= i43) {
                                        throw new IOException("block overrun");
                                    }
                                    aVar = this;
                                    i46 = i61;
                                    i59 = i62;
                                    c0076a4 = c0076a6;
                                    iArr11 = iArr17;
                                }
                            }
                            if (i56 == 0) {
                                i55++;
                                int i67 = bArr4[i55] & 255;
                                iArr16 = iArr7[i67];
                                iArr15 = iArr9[i67];
                                iArr14 = iArr11[i67];
                                i6 = iArr13[i67];
                                i56 = 49;
                            } else {
                                i56--;
                                i6 = i57;
                            }
                            int i68 = i62;
                            while (i68 < i6) {
                                int i69 = inputStream.read();
                                if (i69 < 0) {
                                    throw new IOException("unexpected end of stream");
                                }
                                i54 = (i54 << 8) | i69;
                                i68 += 8;
                            }
                            int i70 = i68 - i6;
                            int[][] iArr18 = iArr11;
                            i62 = i70;
                            int i71 = (i54 >> i70) & ((1 << i6) - 1);
                            int i72 = i6;
                            while (i71 > iArr15[i72]) {
                                i72++;
                                int i73 = i64;
                                int i74 = i62;
                                while (i74 < 1) {
                                    int i75 = inputStream.read();
                                    if (i75 < 0) {
                                        throw new IOException("unexpected end of stream");
                                    }
                                    i54 = (i54 << 8) | i75;
                                    i74 += 8;
                                }
                                i62 = i74 - 1;
                                i71 = (i71 << 1) | ((i54 >> i62) & 1);
                                i64 = i73;
                            }
                            int i76 = iArr14[i71 - iArr16[i72]];
                            i63 <<= 1;
                            i57 = i6;
                            i60 = i5;
                            i58 = i76;
                            iArr11 = iArr18;
                        }
                    } else {
                        i60++;
                        if (i60 >= i43) {
                            throw new IOException("block overrun");
                        }
                        int i77 = i58 - 1;
                        char c10 = cArr[i77];
                        byte b8 = bArr5[c10];
                        int i78 = b8 & 255;
                        iArr[i78] = iArr[i78] + 1;
                        bArr3[i60] = b8;
                        if (i58 <= 16) {
                            while (i77 > 0) {
                                int i79 = i77 - 1;
                                cArr[i77] = cArr[i79];
                                i77 = i79;
                            }
                            c6 = 0;
                        } else {
                            c6 = 0;
                            System.arraycopy(cArr, 0, cArr, 1, i77);
                        }
                        cArr[c6] = c10;
                        if (i56 == 0) {
                            i55++;
                            int i80 = bArr4[i55] & 255;
                            int[] iArr19 = iArr7[i80];
                            int[] iArr20 = iArr9[i80];
                            int[] iArr21 = iArr11[i80];
                            i7 = iArr13[i80];
                            iArr16 = iArr19;
                            iArr15 = iArr20;
                            iArr14 = iArr21;
                            i56 = 49;
                        } else {
                            i56--;
                            i7 = i57;
                        }
                        int i81 = i62;
                        while (i81 < i7) {
                            int i82 = inputStream.read();
                            if (i82 < 0) {
                                throw new IOException("unexpected end of stream");
                            }
                            i54 = (i54 << 8) | i82;
                            i81 += 8;
                        }
                        i59 = i81 - i7;
                        int i83 = 1;
                        int i84 = (i54 >> i59) & ((1 << i7) - 1);
                        int i85 = i7;
                        while (i84 > iArr15[i85]) {
                            i85++;
                            while (i59 < i83) {
                                int i86 = inputStream.read();
                                if (i86 < 0) {
                                    throw new IOException("unexpected end of stream");
                                }
                                i54 = (i54 << 8) | i86;
                                i59 += 8;
                                i83 = 1;
                            }
                            i59--;
                            i84 = ((i54 >> i59) & 1) | (i84 << 1);
                            i83 = 1;
                        }
                        i58 = iArr14[i84 - iArr16[i85]];
                        aVar = this;
                        i57 = i7;
                        i46 = i61;
                        c0076a4 = c0076a6;
                    }
                }
                aVar.f6134a = i60;
                aVar.f6138g = i59;
                aVar.f = i54;
                aVar.f6139h.f6168a = -1;
                aVar.f6142k = 1;
                return;
            }
            i48++;
            while (i49 < 1) {
                int i87 = inputStream2.read();
                if (i87 < 0) {
                    throw new IOException("unexpected end of stream");
                }
                i50 = (i50 << 8) | i87;
                i49 += 8;
            }
            i49--;
            iD5 = (iD5 << 1) | ((i50 >> i49) & 1);
            iArr5 = iArr6;
        }
    }

    public final int o() {
        switch (this.f6142k) {
            case 0:
                return -1;
            case 1:
                return r();
            case 2:
                throw new IllegalStateException();
            case 3:
                if (this.f6146p != this.f6147q) {
                    this.f6142k = 2;
                    this.o = 1;
                } else {
                    int i5 = this.o + 1;
                    this.o = i5;
                    if (i5 >= 4) {
                        C0076a c0076a = this.f6153x;
                        byte[] bArr = c0076a.o;
                        int i6 = this.f6151v;
                        char c6 = (char) (bArr[i6] & 255);
                        this.f6152w = c6;
                        this.f6151v = c0076a.f6166n[i6];
                        int i7 = this.t;
                        if (i7 == 0) {
                            int i8 = this.f6150u;
                            this.t = v.a.O[i8] - 1;
                            int i9 = i8 + 1;
                            this.f6150u = i9;
                            if (i9 == 512) {
                                this.f6150u = 0;
                            }
                        } else {
                            this.t = i7 - 1;
                        }
                        this.f6149s = 0;
                        this.f6142k = 4;
                        if (this.t == 1) {
                            this.f6152w = (char) (c6 ^ 1);
                        }
                        return z();
                    }
                    this.f6142k = 2;
                }
                return y();
            case 4:
                return z();
            case 5:
                throw new IllegalStateException();
            case 6:
                if (this.f6146p != this.f6147q) {
                    this.o = 1;
                } else {
                    int i10 = this.o + 1;
                    this.o = i10;
                    if (i10 >= 4) {
                        C0076a c0076a2 = this.f6153x;
                        byte[] bArr2 = c0076a2.o;
                        int i11 = this.f6151v;
                        this.f6152w = (char) (bArr2[i11] & 255);
                        this.f6151v = c0076a2.f6166n[i11];
                        this.f6149s = 0;
                        return v();
                    }
                }
                return u();
            case 7:
                return v();
            default:
                throw new IllegalStateException();
        }
    }

    public final int r() throws IOException {
        C0076a c0076a;
        if (this.f6142k == 0 || (c0076a = this.f6153x) == null) {
            return -1;
        }
        int[] iArr = c0076a.f6162j;
        int i5 = this.f6134a + 1;
        int[] iArr2 = c0076a.f6166n;
        if (iArr2 == null || iArr2.length < i5) {
            iArr2 = new int[i5];
            c0076a.f6166n = iArr2;
        }
        byte[] bArr = c0076a.o;
        iArr[0] = 0;
        System.arraycopy(c0076a.f6158e, 0, iArr, 1, 256);
        int i6 = iArr[0];
        for (int i7 = 1; i7 <= 256; i7++) {
            i6 += iArr[i7];
            iArr[i7] = i6;
        }
        int i8 = this.f6134a;
        for (int i9 = 0; i9 <= i8; i9++) {
            int i10 = bArr[i9] & 255;
            int i11 = iArr[i10];
            iArr[i10] = i11 + 1;
            iArr2[i11] = i9;
        }
        int i12 = this.f6135c;
        if (i12 < 0 || i12 >= iArr2.length) {
            throw new IOException("stream corrupted");
        }
        this.f6151v = iArr2[i12];
        this.o = 0;
        this.f6148r = 0;
        this.f6146p = 256;
        if (!this.f6137e) {
            return u();
        }
        this.t = 0;
        this.f6150u = 0;
        return y();
    }

    public final int y() throws IOException {
        int i5 = this.f6148r;
        if (i5 > this.f6134a) {
            e();
            k();
            return r();
        }
        this.f6147q = this.f6146p;
        C0076a c0076a = this.f6153x;
        byte[] bArr = c0076a.o;
        int i6 = this.f6151v;
        int i7 = bArr[i6] & 255;
        this.f6151v = c0076a.f6166n[i6];
        int i8 = this.t;
        if (i8 == 0) {
            int i9 = this.f6150u;
            this.t = v.a.O[i9] - 1;
            int i10 = i9 + 1;
            this.f6150u = i10;
            if (i10 == 512) {
                this.f6150u = 0;
            }
        } else {
            this.t = i8 - 1;
        }
        int i11 = i7 ^ (this.t == 1 ? 1 : 0);
        this.f6146p = i11;
        this.f6148r = i5 + 1;
        this.f6142k = 3;
        this.f6139h.a(i11);
        return i11;
    }
}
