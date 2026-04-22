package com.kvenjoy.kdraw.imageMath;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class DotGray {
    private final int height;
    private final int[][] image;
    private final int width;

    public DotGray(int[][] iArr) {
        this.image = iArr;
        this.width = iArr.length;
        this.height = iArr[0].length;
    }

    private boolean searchNear(int[][] iArr, int i5, int i6, int i7) {
        for (int i8 = i5 - i7; i8 <= i5 + i7; i8++) {
            for (int i9 = i6 - i7; i9 <= i6 + i7; i9++) {
                if (i8 >= 0 && i8 <= this.width - 1 && i9 >= 0 && i9 <= this.height - 1 && iArr[i8][i9] == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public int[][] process(int i5, int i6, int i7, int i8, int i9) {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, this.width, this.height);
        float f = (i7 - i6) / (i9 - i8);
        int i10 = 0;
        while (i10 < this.height) {
            int i11 = 0;
            while (i11 < this.width) {
                int i12 = this.image[i11][i10];
                if (Math.round(((i12 & 255) * 0.11f) + (((i12 >> 8) & 255) * 0.59f) + (((i12 >> 16) & 255) * 0.3f)) < i5 && !searchNear(iArr, i11, i10, Math.round(((r4 - i8) * f) + i6))) {
                    iArr[i11][i10] = 1;
                }
                i11 += i6;
            }
            i10 += i6;
        }
        return iArr;
    }
}
