package com.kvenjoy.kdraw.imageMath;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Gray {
    private static int colorToRGB(int i5, int i6, int i7, int i8) {
        return (i5 << 24) | (i6 << 16) | (i7 << 8) | i8;
    }

    public static int[][] toGray(int[][] iArr) {
        int length = iArr.length;
        int length2 = iArr[0].length;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length, length2);
        for (int i5 = 0; i5 < length; i5++) {
            for (int i6 = 0; i6 < length2; i6++) {
                int i7 = iArr[i5][i6];
                int iRound = Math.round(((i7 & 255) * 0.11f) + (((i7 >> 8) & 255) * 0.59f) + (((i7 >> 16) & 255) * 0.3f));
                iArr2[i5][i6] = colorToRGB(1, iRound, iRound, iRound);
            }
        }
        return iArr2;
    }
}
