package com.kvenjoy.kdraw.imageMath;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Smooth {
    public static void cubicSmooth5(float[] fArr, float[] fArr2, int i5) {
        if (i5 < 5) {
            for (int i6 = 0; i6 <= i5 - 1; i6++) {
                fArr2[i6] = fArr[i6];
            }
            return;
        }
        float f = fArr[0] * 69.0f;
        float f5 = fArr[1];
        float f6 = (f5 * 4.0f) + f;
        int i7 = 2;
        float f7 = fArr[2];
        float f8 = fArr[3];
        float f9 = (f8 * 4.0f) + (f6 - (f7 * 6.0f));
        float f10 = fArr[4];
        fArr2[0] = (f9 - f10) / 70.0f;
        float f11 = f10 * 2.0f;
        fArr2[1] = (f11 + (((f7 * 12.0f) + ((f5 * 27.0f) + (fArr[0] * 2.0f))) - (f8 * 8.0f))) / 35.0f;
        while (true) {
            int i8 = i5 - 3;
            if (i7 > i8) {
                int i9 = i5 - 2;
                int i10 = i5 - 5;
                int i11 = i5 - 4;
                int i12 = i5 - 1;
                fArr2[i9] = ((fArr[i12] * 2.0f) + ((fArr[i9] * 27.0f) + ((fArr[i8] * 12.0f) + ((fArr[i10] * 2.0f) - (fArr[i11] * 8.0f))))) / 35.0f;
                fArr2[i12] = ((fArr[i12] * 69.0f) + ((fArr[i9] * 4.0f) + (((fArr[i11] * 4.0f) + (-fArr[i10])) - (fArr[i8] * 6.0f)))) / 70.0f;
                return;
            }
            int i13 = i7 + 1;
            fArr2[i7] = ((fArr[i7] * 17.0f) + (((fArr[i7 - 1] + fArr[i13]) * 12.0f) + ((fArr[i7 - 2] + fArr[i7 + 2]) * (-3.0f)))) / 35.0f;
            i7 = i13;
        }
    }

    public static void cubicSmooth7(float[] fArr, float[] fArr2, int i5) {
        if (i5 < 7) {
            for (int i6 = 0; i6 <= i5 - 1; i6++) {
                fArr2[i6] = fArr[i6];
            }
            return;
        }
        float f = fArr[0] * 39.0f;
        float f5 = fArr[1];
        float f6 = fArr[2];
        int i7 = 3;
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = fArr[6];
        fArr2[0] = (((f9 * 4.0f) + (((((f5 * 8.0f) + f) - (f6 * 4.0f)) - (f7 * 4.0f)) + f8)) - (f10 * 2.0f)) / 42.0f;
        float f11 = fArr[0];
        float f12 = f7 * 6.0f;
        fArr2[1] = ((f10 * 4.0f) + (((f12 + ((f6 * 16.0f) + ((f5 * 19.0f) + (f11 * 8.0f)))) - (f8 * 4.0f)) - (f9 * 7.0f))) / 42.0f;
        float f13 = f7 * 12.0f;
        float f14 = f8 * 2.0f;
        fArr2[2] = (((f14 + (f13 + ((f6 * 19.0f) + ((fArr[1] * 16.0f) + (f11 * (-4.0f)))))) - (f9 * 4.0f)) + f10) / 42.0f;
        while (true) {
            int i8 = i5 - 4;
            if (i7 > i8) {
                int i9 = i5 - 3;
                int i10 = i5 - 1;
                int i11 = i5 - 2;
                int i12 = i5 - 5;
                int i13 = i5 - 6;
                int i14 = i5 - 7;
                fArr2[i9] = ((((fArr[i12] * 2.0f) + ((fArr[i8] * 12.0f) + ((fArr[i9] * 19.0f) + ((fArr[i11] * 16.0f) + (fArr[i10] * (-4.0f)))))) - (fArr[i13] * 4.0f)) + fArr[i14]) / 42.0f;
                fArr2[i11] = ((fArr[i14] * 4.0f) + ((((fArr[i8] * 6.0f) + ((fArr[i9] * 16.0f) + ((fArr[i11] * 19.0f) + (fArr[i10] * 8.0f)))) - (fArr[i12] * 4.0f)) - (fArr[i13] * 7.0f))) / 42.0f;
                fArr2[i10] = (((fArr[i13] * 4.0f) + (((((fArr[i11] * 8.0f) + (fArr[i10] * 39.0f)) - (fArr[i9] * 4.0f)) - (fArr[i8] * 4.0f)) + fArr[i12])) - (fArr[i14] * 2.0f)) / 42.0f;
                return;
            }
            int i15 = i7 + 1;
            fArr2[i7] = ((fArr[i7] * 7.0f) + (((fArr[i7 - 1] + fArr[i15]) * 6.0f) + (((fArr[i7 - 2] + fArr[i7 + 2]) * 3.0f) + ((fArr[i7 - 3] + fArr[i7 + 3]) * (-2.0f))))) / 21.0f;
            i7 = i15;
        }
    }

    public static void linearSmooth3(float[] fArr, float[] fArr2, int i5) {
        int i6 = 1;
        if (i5 < 3) {
            for (int i7 = 0; i7 <= i5 - 1; i7++) {
                fArr2[i7] = fArr[i7];
            }
            return;
        }
        fArr2[0] = (((fArr[1] * 2.0f) + (fArr[0] * 5.0f)) - fArr[2]) / 6.0f;
        while (true) {
            int i8 = i5 - 2;
            if (i6 > i8) {
                int i9 = i5 - 1;
                fArr2[i9] = (((fArr[i8] * 2.0f) + (fArr[i9] * 5.0f)) - fArr[i5 - 3]) / 6.0f;
                return;
            } else {
                int i10 = i6 + 1;
                fArr2[i6] = ((fArr[i6 - 1] + fArr[i6]) + fArr[i10]) / 3.0f;
                i6 = i10;
            }
        }
    }

    public static void linearSmooth5(float[] fArr, float[] fArr2, int i5) {
        if (i5 < 5) {
            for (int i6 = 0; i6 <= i5 - 1; i6++) {
                fArr2[i6] = fArr[i6];
            }
            return;
        }
        float f = fArr[0] * 3.0f;
        float f5 = fArr[1];
        float f6 = (f5 * 2.0f) + f;
        int i7 = 2;
        float f7 = fArr[2];
        fArr2[0] = ((f6 + f7) - fArr[4]) / 5.0f;
        fArr2[1] = (((f7 * 2.0f) + ((f5 * 3.0f) + (fArr[0] * 4.0f))) + fArr[3]) / 10.0f;
        while (true) {
            int i8 = i5 - 3;
            if (i7 > i8) {
                int i9 = i5 - 2;
                int i10 = i5 - 1;
                fArr2[i9] = (((fArr[i8] * 2.0f) + ((fArr[i9] * 3.0f) + (fArr[i10] * 4.0f))) + fArr[i5 - 4]) / 10.0f;
                fArr2[i10] = ((((fArr[i9] * 2.0f) + (fArr[i10] * 3.0f)) + fArr[i8]) - fArr[i5 - 5]) / 5.0f;
                return;
            }
            int i11 = i7 + 1;
            fArr2[i7] = ((((fArr[i7 - 2] + fArr[i7 - 1]) + fArr[i7]) + fArr[i11]) + fArr[i7 + 2]) / 5.0f;
            i7 = i11;
        }
    }

    public static void linearSmooth7(float[] fArr, float[] fArr2, int i5) {
        if (i5 < 7) {
            for (int i6 = 0; i6 <= i5 - 1; i6++) {
                fArr2[i6] = fArr[i6];
            }
            return;
        }
        float f = fArr[0] * 13.0f;
        float f5 = fArr[1];
        float f6 = fArr[2];
        int i7 = 3;
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = fArr[6];
        fArr2[0] = (((((f7 * 4.0f) + ((f6 * 7.0f) + ((f5 * 10.0f) + f))) + f8) - (f9 * 2.0f)) - (f10 * 5.0f)) / 28.0f;
        float f11 = fArr[0];
        fArr2[1] = ((((f7 * 2.0f) + ((f6 * 3.0f) + ((f5 * 4.0f) + (f11 * 5.0f)))) + f8) - f10) / 14.0f;
        float f12 = f7 * 4.0f;
        float f13 = f8 * 3.0f;
        float f14 = f9 * 2.0f;
        fArr2[2] = ((f14 + (f13 + (f12 + ((f6 * 5.0f) + ((fArr[1] * 6.0f) + (f11 * 7.0f)))))) + f10) / 28.0f;
        while (true) {
            int i8 = i5 - 4;
            if (i7 > i8) {
                int i9 = i5 - 3;
                int i10 = i5 - 1;
                int i11 = i5 - 2;
                int i12 = i5 - 5;
                float f15 = (fArr[i12] * 3.0f) + (fArr[i8] * 4.0f) + (fArr[i9] * 5.0f) + (fArr[i11] * 6.0f) + (fArr[i10] * 7.0f);
                int i13 = i5 - 6;
                int i14 = i5 - 7;
                fArr2[i9] = (((fArr[i13] * 2.0f) + f15) + fArr[i14]) / 28.0f;
                fArr2[i11] = ((((fArr[i8] * 2.0f) + ((fArr[i9] * 3.0f) + ((fArr[i11] * 4.0f) + (fArr[i10] * 5.0f)))) + fArr[i12]) - fArr[i14]) / 14.0f;
                fArr2[i10] = (((((fArr[i8] * 4.0f) + ((fArr[i9] * 7.0f) + ((fArr[i11] * 10.0f) + (fArr[i10] * 13.0f)))) + fArr[i12]) - (fArr[i13] * 2.0f)) - (fArr[i14] * 5.0f)) / 28.0f;
                return;
            }
            int i15 = i7 + 1;
            fArr2[i7] = ((((((fArr[i7 - 3] + fArr[i7 - 2]) + fArr[i7 - 1]) + fArr[i7]) + fArr[i15]) + fArr[i7 + 2]) + fArr[i7 + 3]) / 7.0f;
            i7 = i15;
        }
    }

    public static void quadraticSmooth5(float[] fArr, float[] fArr2, int i5) {
        if (i5 < 5) {
            for (int i6 = 0; i6 <= i5 - 1; i6++) {
                fArr2[i6] = fArr[i6];
            }
            return;
        }
        float f = fArr[0] * 31.0f;
        float f5 = fArr[1];
        float f6 = (f5 * 9.0f) + f;
        int i7 = 2;
        float f7 = fArr[2];
        float f8 = fArr[3];
        float f9 = fArr[4];
        fArr2[0] = ((f9 * 3.0f) + ((f6 - (f7 * 3.0f)) - (f8 * 5.0f))) / 35.0f;
        float f10 = f8 * 6.0f;
        fArr2[1] = ((f10 + ((f7 * 12.0f) + ((f5 * 13.0f) + (fArr[0] * 9.0f)))) - (f9 * 5.0f)) / 35.0f;
        while (true) {
            int i8 = i5 - 3;
            if (i7 > i8) {
                int i9 = i5 - 2;
                int i10 = i5 - 1;
                int i11 = i5 - 4;
                int i12 = i5 - 5;
                fArr2[i9] = (((fArr[i11] * 6.0f) + ((fArr[i8] * 12.0f) + ((fArr[i9] * 13.0f) + (fArr[i10] * 9.0f)))) - (fArr[i12] * 5.0f)) / 35.0f;
                fArr2[i10] = ((fArr[i12] * 3.0f) + ((((fArr[i9] * 9.0f) + (fArr[i10] * 31.0f)) - (fArr[i8] * 3.0f)) - (fArr[i11] * 5.0f))) / 35.0f;
                return;
            }
            int i13 = i7 + 1;
            fArr2[i7] = ((fArr[i7] * 17.0f) + (((fArr[i7 - 1] + fArr[i13]) * 12.0f) + ((fArr[i7 - 2] + fArr[i7 + 2]) * (-3.0f)))) / 35.0f;
            i7 = i13;
        }
    }

    public static void quadraticSmooth7(float[] fArr, float[] fArr2, int i5) {
        if (i5 < 7) {
            for (int i6 = 0; i6 <= i5 - 1; i6++) {
                fArr2[i6] = fArr[i6];
            }
            return;
        }
        float f = fArr[0] * 32.0f;
        float f5 = fArr[1];
        float f6 = fArr[2];
        int i7 = 3;
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = fArr[6];
        fArr2[0] = ((f10 * 5.0f) + (((((f6 * 3.0f) + ((f5 * 15.0f) + f)) - (f7 * 4.0f)) - (f8 * 6.0f)) - (f9 * 3.0f))) / 42.0f;
        float f11 = fArr[0];
        fArr2[1] = ((((f7 * 2.0f) + ((f6 * 3.0f) + ((f5 * 4.0f) + (f11 * 5.0f)))) + f8) - f10) / 14.0f;
        float f12 = f8 * 3.0f;
        fArr2[2] = (((f12 + ((f7 * 4.0f) + ((f6 * 4.0f) + ((fArr[1] * 3.0f) + f11)))) + f9) - (f10 * 2.0f)) / 14.0f;
        while (true) {
            int i8 = i5 - 4;
            if (i7 > i8) {
                int i9 = i5 - 3;
                int i10 = i5 - 1;
                int i11 = i5 - 2;
                int i12 = i5 - 5;
                float f13 = (fArr[i12] * 3.0f) + (fArr[i8] * 4.0f) + (fArr[i9] * 4.0f) + (fArr[i11] * 3.0f) + fArr[i10];
                int i13 = i5 - 6;
                int i14 = i5 - 7;
                fArr2[i9] = ((f13 + fArr[i13]) - (fArr[i14] * 2.0f)) / 14.0f;
                fArr2[i11] = ((((fArr[i8] * 2.0f) + ((fArr[i9] * 3.0f) + ((fArr[i11] * 4.0f) + (fArr[i10] * 5.0f)))) + fArr[i12]) - fArr[i14]) / 14.0f;
                fArr2[i10] = ((fArr[i14] * 5.0f) + (((((fArr[i9] * 3.0f) + ((fArr[i11] * 15.0f) + (fArr[i10] * 32.0f))) - (fArr[i8] * 4.0f)) - (fArr[i12] * 6.0f)) - (fArr[i13] * 3.0f))) / 42.0f;
                return;
            }
            int i15 = i7 + 1;
            fArr2[i7] = ((fArr[i7] * 7.0f) + (((fArr[i7 - 1] + fArr[i15]) * 6.0f) + (((fArr[i7 - 2] + fArr[i7 + 2]) * 3.0f) + ((fArr[i7 - 3] + fArr[i7 + 3]) * (-2.0f))))) / 21.0f;
            i7 = i15;
        }
    }
}
