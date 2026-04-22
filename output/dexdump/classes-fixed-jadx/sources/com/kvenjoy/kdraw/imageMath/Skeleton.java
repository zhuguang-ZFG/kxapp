package com.kvenjoy.kdraw.imageMath;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public class Skeleton {
    private static final int[] table = {0, 0, 0, 0, 0, 0, 1, 3, 0, 0, 3, 1, 1, 0, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 3, 0, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 3, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 2, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 3, 0, 2, 0, 0, 0, 3, 1, 0, 0, 1, 3, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3, 1, 3, 0, 0, 1, 3, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 0, 1, 0, 0, 0, 0, 2, 2, 0, 0, 2, 0, 0, 0};
    private static final int[] table2 = {0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    private final int height;
    private byte[] pixels;
    private final int width;
    protected int xMax;
    protected int yMax;
    protected int xMin = 1;
    protected int yMin = 1;

    public Skeleton(int i5, int i6, byte[] bArr) {
        this.width = i5;
        this.height = i6;
        this.xMax = i5 - 2;
        this.yMax = i6 - 2;
        this.pixels = bArr;
    }

    private byte[] getPixelsCopy() {
        byte[] bArr = new byte[this.width * this.height];
        byte[] bArr2 = this.pixels;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int thin(int i5, int[] iArr) {
        byte[] pixelsCopy = getPixelsCopy();
        int i6 = this.width;
        int i7 = 0;
        for (int i8 = this.yMin; i8 <= this.yMax; i8++) {
            int i9 = this.xMin;
            int i10 = (this.width * i8) + i9;
            while (i9 <= this.xMax) {
                byte b6 = pixelsCopy[i10];
                if (b6 != 0) {
                    int i11 = i10 - i6;
                    byte b7 = pixelsCopy[i11 - 1];
                    byte b8 = pixelsCopy[i11];
                    byte b9 = pixelsCopy[i11 + 1];
                    byte b10 = pixelsCopy[i10 - 1];
                    byte b11 = pixelsCopy[i10 + 1];
                    int i12 = i10 + i6;
                    byte b12 = pixelsCopy[i12 - 1];
                    byte b13 = pixelsCopy[i12];
                    byte b14 = pixelsCopy[i12 + 1];
                    int i13 = b7 != 0 ? 1 : 0;
                    if (b8 != 0) {
                        i13 |= 2;
                    }
                    if (b9 != 0) {
                        i13 |= 4;
                    }
                    if (b11 != 0) {
                        i13 |= 8;
                    }
                    if (b14 != 0) {
                        i13 |= 16;
                    }
                    if (b13 != 0) {
                        i13 |= 32;
                    }
                    if (b12 != 0) {
                        i13 |= 64;
                    }
                    if (b10 != 0) {
                        i13 |= 128;
                    }
                    int i14 = iArr[i13];
                    if ((i5 & 1) == 1) {
                        if (i14 == 2 || i14 == 3) {
                            i7++;
                            b6 = 0;
                        }
                    } else if (i14 == 1 || i14 == 3) {
                    }
                }
                this.pixels[i10] = b6;
                i9++;
                i10++;
            }
        }
        return i7;
    }

    public void disponse() {
        this.pixels = null;
    }

    public byte[] skeletonize() {
        return skeletonize(Integer.MAX_VALUE);
    }

    public byte[] skeletonize(int i5) {
        int i6;
        int i7 = 0;
        int i8 = i5;
        while (true) {
            int i9 = i7 + 1;
            int[] iArr = table;
            i6 = i9 + 1;
            i8--;
            if (thin(i7, iArr) + thin(i9, iArr) <= 0 || i8 <= 0) {
                break;
            }
            i7 = i6;
        }
        do {
            int i10 = i6 + 1;
            int[] iArr2 = table2;
            int iThin = thin(i6, iArr2);
            i6 = i10 + 1;
            i5--;
            if (iThin + thin(i10, iArr2) <= 0) {
                break;
            }
        } while (i5 > 0);
        return this.pixels;
    }
}
