package com.alibaba.sdk.android.oss.common.utils;

import java.lang.reflect.Array;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CRC64 implements Checksum {
    private static final int GF2_DIM = 64;
    private static final long POLY = -3932672073523589310L;
    private static final long[][] table = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 8, 256);
    private long value = 0;

    static {
        for (int i5 = 0; i5 < 256; i5++) {
            long j5 = i5;
            for (int i6 = 0; i6 < 8; i6++) {
                long j6 = j5 & 1;
                j5 >>>= 1;
                if (j6 == 1) {
                    j5 ^= POLY;
                }
            }
            table[0][i5] = j5;
        }
        for (int i7 = 0; i7 < 256; i7++) {
            long j7 = table[0][i7];
            for (int i8 = 1; i8 < 8; i8++) {
                long[][] jArr = table;
                j7 = (j7 >>> 8) ^ jArr[0][(int) (255 & j7)];
                jArr[i8][i7] = j7;
            }
        }
    }

    public static long combine(long j5, long j6, long j7) {
        if (j7 == 0) {
            return j5;
        }
        long[] jArr = new long[64];
        long[] jArr2 = new long[64];
        jArr2[0] = -3932672073523589310L;
        long j8 = 1;
        for (int i5 = 1; i5 < 64; i5++) {
            jArr2[i5] = j8;
            j8 <<= 1;
        }
        gf2MatrixSquare(jArr, jArr2);
        gf2MatrixSquare(jArr2, jArr);
        long jGf2MatrixTimes = j5;
        long j9 = j7;
        do {
            gf2MatrixSquare(jArr, jArr2);
            if ((j9 & 1) == 1) {
                jGf2MatrixTimes = gf2MatrixTimes(jArr, jGf2MatrixTimes);
            }
            long j10 = j9 >>> 1;
            if (j10 == 0) {
                break;
            }
            gf2MatrixSquare(jArr2, jArr);
            if ((j10 & 1) == 1) {
                jGf2MatrixTimes = gf2MatrixTimes(jArr2, jGf2MatrixTimes);
            }
            j9 = j10 >>> 1;
        } while (j9 != 0);
        return jGf2MatrixTimes ^ j6;
    }

    private static void gf2MatrixSquare(long[] jArr, long[] jArr2) {
        for (int i5 = 0; i5 < 64; i5++) {
            jArr[i5] = gf2MatrixTimes(jArr2, jArr2[i5]);
        }
    }

    private static long gf2MatrixTimes(long[] jArr, long j5) {
        int i5 = 0;
        long j6 = 0;
        while (j5 != 0) {
            if ((j5 & 1) == 1) {
                j6 ^= jArr[i5];
            }
            j5 >>>= 1;
            i5++;
        }
        return j6;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return this.value;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        this.value = 0L;
    }

    @Override // java.util.zip.Checksum
    public void update(int i5) {
        update(new byte[]{(byte) (i5 & 255)}, 1);
    }

    public void update(byte[] bArr, int i5) {
        update(bArr, 0, i5);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i5, int i6) {
        this.value = ~this.value;
        int i7 = i5;
        int i8 = i6;
        while (i8 >= 8) {
            long[][] jArr = table;
            long[] jArr2 = jArr[7];
            long j5 = this.value;
            this.value = ((((((jArr[6][(int) (((long) (bArr[i7 + 1] & 255)) ^ ((j5 >>> 8) & 255))] ^ jArr2[(int) ((j5 & 255) ^ ((long) (bArr[i7] & 255)))]) ^ jArr[5][(int) (((j5 >>> 16) & 255) ^ ((long) (bArr[i7 + 2] & 255)))]) ^ jArr[4][(int) (((j5 >>> 24) & 255) ^ ((long) (bArr[i7 + 3] & 255)))]) ^ jArr[3][(int) (((j5 >>> 32) & 255) ^ ((long) (bArr[i7 + 4] & 255)))]) ^ jArr[2][(int) (((j5 >>> 40) & 255) ^ ((long) (bArr[i7 + 5] & 255)))]) ^ jArr[1][(int) ((255 & (j5 >>> 48)) ^ ((long) (bArr[i7 + 6] & 255)))]) ^ jArr[0][(int) ((j5 >>> 56) ^ ((long) (bArr[i7 + 7] & 255)))];
            i7 += 8;
            i8 -= 8;
        }
        while (i8 > 0) {
            long[] jArr3 = table[0];
            long j6 = this.value;
            this.value = (j6 >>> 8) ^ jArr3[(int) ((((long) bArr[i7]) ^ j6) & 255)];
            i7++;
            i8--;
        }
        this.value = ~this.value;
    }
}
