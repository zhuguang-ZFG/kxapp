package n2;

import d4.b;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b4.a<Integer> f3936a = new b4.a<>(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3937b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3938c = 7;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f3939d = 2654435769L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f3940e = new int[8];

    public static void a(int[] iArr, int[] iArr2) {
        for (int i5 = 0; i5 < iArr.length; i5++) {
        }
        int[] iArrF = f(iArr);
        int[] iArrF2 = f(iArr2);
        int i6 = iArrF[0];
        int i7 = iArrF[1];
        long j5 = f3939d;
        long j6 = j5 << 4;
        for (int i8 = 0; i8 < 16; i8++) {
            long j7 = i6;
            i7 = (int) (((long) i7) - (((long) ((i6 >>> 5) + iArrF2[3])) ^ (((long) ((i6 << 4) + iArrF2[2])) ^ (j7 + j6))));
            i6 = (int) (j7 - ((((long) ((i7 << 4) + iArrF2[0])) ^ (((long) i7) + j6)) ^ ((long) ((i7 >>> 5) + iArrF2[1]))));
            j6 -= j5;
        }
        b bVar = new b();
        bVar.l((int) e(i7));
        bVar.l((int) e(i6));
        bVar.c();
        int[] iArr3 = new int[8];
        for (int i9 = 0; i9 < 8; i9++) {
            iArr3[i9] = bVar.f2962a.j();
        }
        for (int i10 = 0; i10 < 8; i10++) {
            f3940e[i10] = iArr3[7 - i10];
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        for (int i5 = 0; i5 < iArr.length; i5++) {
        }
        int[] iArrF = f(iArr);
        int[] iArrF2 = f(iArr2);
        int length = iArrF.length - 1;
        int i6 = iArrF[0];
        int i7 = iArrF[length];
        int i8 = 0;
        for (int i9 = 0; i9 < 16; i9++) {
            i8 = (int) (((long) i8) + f3939d);
            i6 += (((i7 << 4) + iArrF2[0]) ^ (i7 + i8)) ^ ((i7 >>> 5) + iArrF2[1]);
            i7 += (((i6 << 4) + iArrF2[2]) ^ (i6 + i8)) ^ ((i6 >>> 5) + iArrF2[3]);
        }
        b bVar = new b();
        bVar.l((int) e(i7));
        bVar.l((int) e(i6));
        bVar.c();
        int[] iArr3 = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr3[i10] = bVar.f2962a.j();
        }
        for (int i11 = 0; i11 < 8; i11++) {
            f3936a.b(Integer.valueOf(iArr3[7 - i11]));
        }
    }

    public static long e(long j5) {
        return ((j5 & 255) << 24) | ((4278190080L & j5) >>> 24) | ((16711680 & j5) >>> 8) | ((65280 & j5) << 8);
    }

    public static int[] f(int[] iArr) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 3);
        int[] iArr2 = new int[length];
        int i5 = 0;
        while (i5 < length) {
            iArr2[i5 >> 2] = iArrCopyOf[i5 + 3] | (iArrCopyOf[i5 + 2] << 8) | (iArrCopyOf[i5 + 1] << 16) | (iArrCopyOf[i5] << 24);
            i5 += 4;
        }
        return Arrays.copyOf(iArr2, i5 >> 2);
    }

    public static b c(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[8];
        int length = iArr.length;
        b4.a<Integer> aVar = f3936a;
        aVar.f1918a.clear();
        a(iArr, iArr2);
        int[] iArr4 = f3940e;
        int i5 = iArr4[0] & 7;
        int i6 = 1;
        int i7 = f3937b;
        int i8 = f3938c;
        int i9 = (((length - 1) - i5) - i7) - i8;
        for (int i10 = 0; i10 < 8; i10++) {
            iArr3[i10] = 0;
        }
        int i11 = i5 + 1;
        int[] iArr5 = iArr;
        int i12 = 1;
        int i13 = 8;
        while (i12 <= i7) {
            if (i11 < 8) {
                i11++;
                i12++;
            } else if (i11 == 8) {
                int[] iArrCopyOf = Arrays.copyOf(iArr5, iArr5.length);
                int[] iArr6 = new int[8];
                for (int i14 = 0; i14 < 8; i14++) {
                    iArr6[i14] = iArr[i13 + i14];
                }
                for (int i15 = 0; i15 < 8; i15++) {
                    iArr4[i15] = iArr4[i15] ^ iArr[i13 + i15];
                }
                a(iArr4, iArr2);
                i13 += 8;
                iArr5 = iArr6;
                iArr3 = iArrCopyOf;
                i11 = 0;
            }
        }
        while (i9 > 0) {
            if (i11 < 8) {
                aVar.b(Integer.valueOf(iArr4[i11] ^ iArr3[i11]));
                i11++;
                i9--;
            } else if (i11 == 8) {
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, iArr5.length);
                int[] iArr7 = new int[8];
                for (int i16 = 0; i16 < 8; i16++) {
                    iArr7[i16] = iArr[i13 + i16];
                }
                for (int i17 = 0; i17 < 8; i17++) {
                    iArr4[i17] = iArr4[i17] ^ iArr[i13 + i17];
                }
                a(iArr4, iArr2);
                i13 += 8;
                iArr3 = iArrCopyOf2;
                iArr5 = iArr7;
                i11 = 0;
            }
        }
        while (i6 <= i8) {
            if (i11 < 8) {
                i11++;
                i6++;
            } else if (i11 == 8) {
                int[] iArr8 = new int[8];
                for (int i18 = 0; i18 < 8; i18++) {
                    iArr8[i18] = iArr[i13 + i18];
                }
                for (int i19 = 0; i19 < 8; i19++) {
                    iArr4[i19] = iArr4[i19] ^ iArr[i13 + i19];
                }
                a(iArr4, iArr2);
                i13 += 8;
                i11 = 0;
            }
        }
        b bVar = new b();
        for (int i20 = 0; i20 < aVar.a(); i20++) {
            bVar.h((byte) aVar.get(i20).intValue());
        }
        bVar.a();
        return bVar;
    }

    public static b d(int[] iArr, int[] iArr2) {
        double d5;
        int length = iArr.length;
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        int i5 = (length + 10) % 8;
        if (i5 != 0) {
            i5 = 8 - i5;
        }
        iArr3[0] = i5 | 32;
        int i6 = 1;
        while (true) {
            int i7 = i5 - 1;
            d5 = 50.0d;
            if (i5 <= 0) {
                break;
            }
            iArr3[i6] = (int) Math.floor((Math.random() * 78.0d) + 50.0d);
            i6++;
            i5 = i7;
        }
        int i8 = 0;
        while (i8 < 8) {
            iArr4[i8] = 0;
            i8++;
            d5 = 50.0d;
        }
        b4.a<Integer> aVar = f3936a;
        aVar.f1918a.clear();
        int[] iArr5 = iArr4;
        int i9 = 1;
        int i10 = 0;
        while (i9 <= f3937b) {
            if (i6 < 8) {
                iArr3[i6] = (int) Math.floor((Math.random() * 78.0d) + d5);
                i9++;
                i6++;
            }
            if (i6 == 8) {
                for (int i11 = 0; i11 < 8; i11++) {
                    iArr3[i11] = iArr3[i11] ^ iArr5[i11];
                }
                b(iArr3, iArr2);
                for (int i12 = 0; i12 < 8; i12++) {
                    aVar.c(i12, Integer.valueOf(aVar.get(i12).intValue() ^ iArr4[i12]));
                }
                for (int i13 = 0; i13 < 8; i13++) {
                    iArr4[i13] = iArr3[i13];
                }
                iArr5 = new int[8];
                for (int i14 = 0; i14 < 8; i14++) {
                    iArr5[i14] = aVar.get(i10 + i14).intValue();
                }
                i10 += 8;
                i6 = 0;
            }
            d5 = 50.0d;
        }
        int i15 = 0;
        while (length > 0) {
            if (i6 < 8) {
                iArr3[i6] = iArr[i15];
                length--;
                i6++;
                i15++;
            }
            if (i6 == 8) {
                for (int i16 = 0; i16 < 8; i16++) {
                    iArr3[i16] = iArr3[i16] ^ iArr5[i16];
                }
                b(iArr3, iArr2);
                for (int i17 = 0; i17 < 8; i17++) {
                    int i18 = i10 + i17;
                    aVar.c(i18, Integer.valueOf(aVar.get(i18).intValue() ^ iArr4[i17]));
                }
                for (int i19 = 0; i19 < 8; i19++) {
                    iArr4[i19] = iArr3[i19];
                }
                iArr5 = new int[8];
                for (int i20 = 0; i20 < 8; i20++) {
                    iArr5[i20] = aVar.get(i10 + i20).intValue();
                }
                i10 += 8;
                i6 = 0;
            }
        }
        int i21 = 1;
        while (i21 <= f3938c) {
            if (i6 < 8) {
                iArr3[i6] = 0;
                i21++;
                i6++;
            }
            if (i6 == 8) {
                for (int i22 = 0; i22 < 8; i22++) {
                    iArr3[i22] = iArr3[i22] ^ iArr5[i22];
                }
                b(iArr3, iArr2);
                for (int i23 = 0; i23 < 8; i23++) {
                    int i24 = i10 + i23;
                    aVar.c(i24, Integer.valueOf(aVar.get(i24).intValue() ^ iArr4[i23]));
                }
                for (int i25 = 0; i25 < 8; i25++) {
                    iArr4[i25] = iArr3[i25];
                }
                iArr5 = new int[8];
                for (int i26 = 0; i26 < 8; i26++) {
                    iArr5[i26] = aVar.get(i10 + i26).intValue();
                }
                i10 += 8;
                i6 = 0;
            }
        }
        b bVar = new b();
        for (int i27 = 0; i27 < aVar.a(); i27++) {
            bVar.h((byte) aVar.get(i27).intValue());
        }
        bVar.c();
        return bVar;
    }
}
