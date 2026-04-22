package com.kvenjoy.kdraw.imageMath;

import r2.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public class Binaryzation {
    public static byte[] binaryImage(int[] iArr, byte[] bArr, int i5) {
        if (i5 <= 0) {
            i5 = getThreshold(iArr);
        }
        int length = iArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (((iArr[i6] >> 16) & 255) > i5) {
                bArr[i6] = 0;
            } else {
                bArr[i6] = 1;
            }
        }
        return bArr;
    }

    private static int getMeans(b bVar) {
        int iD = bVar.d();
        float[] fArrC = bVar.c();
        float f = 0.0f;
        for (int i5 = 0; i5 < iD; i5++) {
            f += fArrC[i5];
        }
        return (int) (f / iD);
    }

    public static int getThreshold(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            iArr2[i5] = (iArr[i5] >> 16) & 255;
        }
        b bVar = new b(length, 100);
        b bVar2 = new b(length, 100);
        int i6 = 127;
        int i7 = 0;
        while (i7 != i6) {
            for (int i8 = 0; i8 < length; i8++) {
                int i9 = iArr2[i8];
                float[] fArr = new float[1];
                if (i9 <= i6) {
                    fArr[0] = i9;
                    bVar.a(fArr);
                } else {
                    fArr[0] = i9;
                    bVar2.a(fArr);
                }
            }
            int means = getMeans(bVar);
            int means2 = getMeans(bVar2);
            bVar.f4749b = 0;
            bVar2.f4749b = 0;
            int i10 = (means + means2) / 2;
            i7 = i6;
            i6 = i10;
        }
        return i7;
    }
}
