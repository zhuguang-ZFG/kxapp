package com.kvenjoy.kdraw.imageMath;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Thinning {
    private static final byte[] array = {0, 0, 1, 1, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 1, 0, 0, 0};

    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean HThin(byte[][] bArr) {
        boolean z5;
        int i5;
        int length = bArr[0].length;
        int length2 = bArr.length;
        boolean z6 = false;
        boolean z7 = true;
        for (int i6 = 0; i6 < length2; i6++) {
            for (int i7 = 0; i7 < length; i7++) {
                if (!z7) {
                    z7 = true;
                } else if (i7 <= 0 || i7 >= length - 1) {
                    z5 = true;
                    if (bArr[i6][i7] != 1 && z5) {
                        int[] iArr = {0, 0, 0, 0, 0, 0, 0, 0, 0};
                        for (int i8 = 0; i8 < 3; i8++) {
                            for (int i9 = 0; i9 < 3; i9++) {
                                int i10 = (i7 - 1) + i8;
                                if (-1 < i10 && i10 < length && -1 < (i5 = (i6 - 1) + i9) && i5 < length2 && bArr[i5][i10] == 0) {
                                    iArr[(i8 * 3) + i9] = 1;
                                }
                            }
                        }
                        int i11 = (iArr[8] * 128) + (iArr[7] * 64) + (iArr[6] * 32) + (iArr[5] * 16) + (iArr[3] * 8) + (iArr[2] * 4) + (iArr[1] * 2) + iArr[0];
                        byte[] bArr2 = array;
                        if (bArr2[i11] == 0) {
                            bArr[i6][i7] = 1;
                        } else {
                            bArr[i6][i7] = 0;
                            z6 = true;
                        }
                        if (bArr2[i11] == 1) {
                            z7 = false;
                        }
                    }
                } else {
                    byte[] bArr3 = bArr[i6];
                    if (bArr3[i7 - 1] == 1 && bArr3[i7] == 1 && bArr3[i7 + 1] == 1) {
                        z5 = false;
                    }
                    if (bArr[i6][i7] != 1) {
                    }
                }
            }
        }
        return z6;
    }

    public static boolean VThin(byte[][] bArr) {
        int i5;
        int length = bArr[0].length;
        int length2 = bArr.length;
        boolean z5 = false;
        boolean z6 = true;
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = 0;
            while (i7 < length2) {
                if (z6) {
                    boolean z7 = (i7 > 0 && i7 < length2 + (-1) && bArr[i7 + (-1)][i6] == 1 && bArr[i7][i6] == 1 && bArr[i7 + 1][i6] == 1) ? false : true;
                    if (bArr[i7][i6] == 1 && z7) {
                        int[] iArr = {0, 0, 0, 0, 0, 0, 0, 0, 0};
                        for (int i8 = 0; i8 < 3; i8++) {
                            for (int i9 = 0; i9 < 3; i9++) {
                                int i10 = (i6 - 1) + i8;
                                if (-1 < i10 && i10 < length && -1 < (i5 = (i7 - 1) + i9) && i5 < length2 && bArr[i5][i10] == 0) {
                                    iArr[(i8 * 3) + i9] = 1;
                                }
                            }
                        }
                        int i11 = (iArr[8] * 128) + (iArr[7] * 64) + (iArr[6] * 32) + (iArr[5] * 16) + (iArr[3] * 8) + (iArr[2] * 4) + (iArr[1] * 2) + iArr[0];
                        byte[] bArr2 = array;
                        if (bArr2[i11] == 0) {
                            bArr[i7][i6] = 1;
                        } else {
                            bArr[i7][i6] = 0;
                            z5 = true;
                        }
                        if (bArr2[i11] == 1) {
                            z6 = false;
                        }
                    }
                } else {
                    z6 = true;
                }
                i7++;
            }
        }
        return z5;
    }

    public static void thinning(byte[][] bArr) {
        thinning(bArr, -1);
    }

    public static void thinning(byte[][] bArr, int i5) {
        boolean zHThin;
        int i6 = 0;
        do {
            VThin(bArr);
            zHThin = HThin(bArr);
            i6++;
            if (i6 == i5) {
                return;
            }
        } while (zHThin);
    }
}
