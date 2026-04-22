package com.kvenjoy.kdraw.imageMath;

import java.lang.reflect.Array;
import java.util.Random;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Halftone {
    private float[][] errorFilter;
    private final int height;
    private final int method;
    private final float[][] orig;
    private final Random random;
    private int screenSize;
    private float[][] theScreen;
    private final int variety;
    private final int width;
    private final float[][] jarvisFilter = {new float[]{0.0f, 3.0f, 1.0f}, new float[]{0.0f, 5.0f, 3.0f}, new float[]{0.0f, 7.0f, 5.0f}, new float[]{7.0f, 5.0f, 3.0f}, new float[]{5.0f, 3.0f, 1.0f}};
    private final float[][] stuckiFilter = {new float[]{0.0f, 2.0f, 1.0f}, new float[]{0.0f, 4.0f, 2.0f}, new float[]{0.0f, 8.0f, 4.0f}, new float[]{8.0f, 4.0f, 2.0f}, new float[]{4.0f, 2.0f, 1.0f}};
    private final float[][] floyFilter = {new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 3.0f, 0.0f}, new float[]{0.0f, 5.0f, 0.0f}, new float[]{7.0f, 1.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}};

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private final float[][] f2699n1 = {new float[]{1.0f, 2.0f}, new float[]{2.0f, 1.0f}};

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private final float[][] f2700n2 = {new float[]{2.0f, 4.0f}, new float[]{3.0f, 1.0f}};

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private final float[][] f2701n3 = {new float[]{1.0f, 5.0f, 2.0f, 6.0f}, new float[]{8.0f, 3.0f, 7.0f, 4.0f}, new float[]{2.0f, 6.0f, 1.0f, 5.0f}, new float[]{7.0f, 4.0f, 8.0f, 3.0f}};

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private final float[][] f2702n4 = {new float[]{2.0f, 10.0f, 4.0f, 12.0f}, new float[]{16.0f, 6.0f, 14.0f, 8.0f}, new float[]{3.0f, 11.0f, 1.0f, 9.0f}, new float[]{13.0f, 7.0f, 15.0f, 5.0f}};
    private final float[][] n5 = {new float[]{1.0f, 17.0f, 5.0f, 21.0f, 2.0f, 18.0f, 6.0f, 22.0f}, new float[]{30.0f, 9.0f, 25.0f, 13.0f, 29.0f, 10.0f, 26.0f, 14.0f}, new float[]{8.0f, 24.0f, 3.0f, 19.0f, 7.0f, 23.0f, 4.0f, 20.0f}, new float[]{28.0f, 16.0f, 32.0f, 11.0f, 27.0f, 15.0f, 31.0f, 12.0f}, new float[]{2.0f, 18.0f, 6.0f, 22.0f, 1.0f, 17.0f, 5.0f, 21.0f}, new float[]{29.0f, 10.0f, 26.0f, 14.0f, 30.0f, 9.0f, 25.0f, 13.0f}, new float[]{7.0f, 23.0f, 4.0f, 20.0f, 8.0f, 24.0f, 3.0f, 19.0f}, new float[]{27.0f, 15.0f, 31.0f, 12.0f, 28.0f, 16.0f, 32.0f, 11.0f}};
    private final float[][] n6 = {new float[]{2.0f, 34.0f, 10.0f, 42.0f, 4.0f, 36.0f, 12.0f, 44.0f}, new float[]{60.0f, 18.0f, 50.0f, 26.0f, 58.0f, 20.0f, 52.0f, 28.0f}, new float[]{16.0f, 48.0f, 6.0f, 38.0f, 14.0f, 46.0f, 8.0f, 40.0f}, new float[]{56.0f, 32.0f, 64.0f, 22.0f, 54.0f, 30.0f, 62.0f, 24.0f}, new float[]{3.0f, 35.0f, 11.0f, 43.0f, 1.0f, 33.0f, 9.0f, 41.0f}, new float[]{57.0f, 19.0f, 51.0f, 27.0f, 59.0f, 17.0f, 49.0f, 25.0f}, new float[]{13.0f, 45.0f, 7.0f, 39.0f, 15.0f, 47.0f, 5.0f, 37.0f}, new float[]{53.0f, 29.0f, 61.0f, 23.0f, 55.0f, 31.0f, 63.0f, 21.0f}};
    private final int filterY = 3;
    private final int filterX = 5;

    public Halftone(int[][] iArr, int i5, int i6) {
        this.method = i5;
        this.variety = i6;
        int length = iArr.length;
        this.width = length;
        int length2 = iArr[0].length;
        this.height = length2;
        this.orig = (float[][]) Array.newInstance((Class<?>) Float.TYPE, length, length2);
        for (int i7 = 0; i7 < this.width; i7++) {
            for (int i8 = 0; i8 < this.height; i8++) {
                this.orig[i7][i8] = iArr[i7][i8] & 255;
            }
        }
        this.random = new Random();
        setErrorFilter();
        setScreen();
    }

    private int doScreening(int i5, int i6) {
        float f = this.orig[i5][i6];
        float[][] fArr = this.theScreen;
        int i7 = this.screenSize;
        return f > fArr[i5 % i7][i6 % i7] ? 0 : 1;
    }

    private int errorDiffuse(int i5, int i6) {
        float f = this.orig[i5][i6];
        int i7 = ((double) f) > 127.5d ? 255 : 0;
        float f5 = f - i7;
        for (int i8 = 0; i8 < 3; i8++) {
            int i9 = i6 + i8;
            if (i9 < this.height) {
                for (int i10 = -2; i10 < 3; i10++) {
                    int i11 = i5 + i10;
                    if (i11 >= 0 && i11 < this.width) {
                        float[] fArr = this.orig[i11];
                        fArr[i9] = (this.errorFilter[i10 + 2][i8] * f5) + fArr[i9];
                    }
                }
            }
        }
        return i7;
    }

    private int errorDiffuseBackwards(int i5, int i6) {
        float f = this.orig[i5][i6];
        int i7 = f > 127.5f ? 255 : 0;
        float f5 = f - i7;
        for (int i8 = 0; i8 < 3; i8++) {
            int i9 = i6 + i8;
            if (i9 < this.height) {
                for (int i10 = -2; i10 < 3; i10++) {
                    int i11 = i5 - i10;
                    if (i11 >= 0 && i11 < this.width) {
                        float[] fArr = this.orig[i11];
                        fArr[i9] = (this.errorFilter[i10 + 2][i8] * f5) + fArr[i9];
                    }
                }
            }
        }
        return i7;
    }

    private int randomDither(int i5, int i6) {
        float f = this.orig[i5][i6];
        return this.orig[i5][i6] + ((float) (Math.sqrt((double) ((255.0f - f) * f)) * this.random.nextGaussian())) > 127.5f ? 0 : 1;
    }

    private void setDispersedScreen() {
        double dPow = Math.pow(2.0d, this.variety + 1) + 1.0d;
        this.screenSize = (int) Math.pow(2.0d, (this.variety + 2) / 2);
        int i5 = this.variety;
        if (i5 == 1) {
            this.theScreen = this.f2700n2;
        } else if (i5 == 2) {
            this.theScreen = this.f2701n3;
        } else if (i5 == 3) {
            this.theScreen = this.f2702n4;
        } else if (i5 == 4) {
            this.theScreen = this.n5;
        } else if (i5 != 5) {
            this.theScreen = this.f2699n1;
        } else {
            this.theScreen = this.n6;
        }
        for (int i6 = 0; i6 < this.screenSize; i6++) {
            for (int i7 = 0; i7 < this.screenSize; i7++) {
                float[] fArr = this.theScreen[i7];
                float f = (float) (((double) fArr[i6]) / dPow);
                fArr[i6] = f;
                fArr[i6] = (float) (((double) f) * 255.0d);
            }
        }
    }

    private void setErrorFilter() {
        float f;
        int i5 = this.method;
        if (i5 == 3 || i5 == 4) {
            int i6 = this.variety;
            if (i6 == 1) {
                this.errorFilter = this.jarvisFilter;
                f = 48.0f;
            } else if (i6 != 2) {
                this.errorFilter = this.floyFilter;
                f = 16.0f;
            } else {
                this.errorFilter = this.stuckiFilter;
                f = 42.0f;
            }
            for (int i7 = 0; i7 < 3; i7++) {
                for (int i8 = 0; i8 < 5; i8++) {
                    float[] fArr = this.errorFilter[i8];
                    fArr[i7] = fArr[i7] / f;
                }
            }
        }
    }

    private void setScreen() {
        if (this.method == 1) {
            setDispersedScreen();
        }
    }

    public int[][] filter(int i5) {
        int i6;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, this.width, this.height);
        if (this.method != 4) {
            for (int i7 = 0; i7 < this.height; i7++) {
                for (int i8 = 0; i8 < this.width; i8++) {
                    if (this.orig[i8][i7] <= i5) {
                        int i9 = this.method;
                        iArr[i8][i7] = i9 != 0 ? (i9 == 1 || i9 == 2) ? doScreening(i8, i7) : i9 != 3 ? 0 : errorDiffuse(i8, i7) : randomDither(i8, i7);
                    }
                }
            }
        } else {
            for (int i10 = 0; i10 < this.height; i10 += 2) {
                int i11 = 0;
                while (true) {
                    i6 = this.width;
                    if (i11 >= i6) {
                        break;
                    }
                    if (this.orig[i11][i10] <= i5) {
                        iArr[i11][i10] = errorDiffuse(i11, i10) == 255 ? 0 : 1;
                    }
                    i11++;
                }
                int i12 = i10 + 1;
                if (i12 < this.height) {
                    for (int i13 = i6 - 1; i13 >= 0; i13--) {
                        if (this.orig[i13][i10] <= i5) {
                            iArr[i13][i12] = errorDiffuseBackwards(i13, i12) == 255 ? 0 : 1;
                        }
                    }
                }
            }
        }
        return iArr;
    }
}
