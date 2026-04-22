package com.kvenjoy.kdraw.imageMath;

import androidx.activity.b;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Canny {
    public static final double MAG_SCALE = 20.0d;
    public static final double ORI_SCALE = 40.0d;
    private int[] data;
    private int[] derivative_mag;
    private int height;
    private int[][] image;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    int f2698j1;
    private int[] magnitude;
    private int[] orientation;
    private int picsize;
    private float sigma;
    private int threshold;
    private int widGaussianKernel;
    private int width;
    final float ORIENT_SCALE = 40.0f;
    private int threshold1 = 10;
    private int threshold2 = 1;

    public Canny() {
        setThreshold(128);
        setGaussKernel(3);
        setSigma(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0260  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void canny(float f, int i5) {
        int i6;
        boolean z5;
        int i7 = this.picsize;
        this.derivative_mag = new int[i7];
        float[] fArr = new float[i7];
        float[] fArr2 = new float[i7];
        float[] fArr3 = new float[i5];
        float[] fArr4 = new float[i5];
        this.data = image2pixels(this.image);
        char c6 = 0;
        int i8 = 0;
        while (true) {
            System.out.println("k4 = " + i8);
            if (i8 >= i5) {
                break;
            }
            float f5 = i8;
            if (gauss(f5, f) <= 0.005f) {
                break;
            }
            float[] fArr5 = fArr3;
            float f6 = f5 - 0.5f;
            float fGauss = gauss(f5, f) + gauss(f6, f);
            float f7 = f5 + 0.5f;
            float fGauss2 = fGauss + gauss(f7, f);
            fArr5[i8] = fGauss2;
            fArr5[i8] = (fGauss2 / 3.0f) / ((6.283185f * f) * f);
            fArr4[i8] = gauss(f7, f) - gauss(f6, f);
            i8++;
            c6 = 0;
            fArr3 = fArr5;
        }
        int i9 = this.width;
        int i10 = i8 - 1;
        this.f2698j1 = i9 - i10;
        int i11 = i9 * i10;
        int i12 = (this.height - i10) * i9;
        int i13 = i10;
        while (i13 < this.f2698j1) {
            int i14 = i11;
            while (i14 < i12) {
                int i15 = i13 + i14;
                float f8 = this.data[i15] * fArr3[c6];
                int i16 = this.width;
                int i17 = i15 - i16;
                int i18 = i16 + i15;
                int i19 = i10;
                int i20 = i17;
                int i21 = 1;
                float f9 = f8;
                while (i21 < i8) {
                    float f10 = fArr3[i21];
                    int i22 = i11;
                    int[] iArr = this.data;
                    float[] fArr6 = fArr3;
                    f8 += (iArr[i20] + iArr[i18]) * f10;
                    f9 = (f10 * (iArr[i15 - i21] + iArr[i15 + i21])) + f9;
                    i21++;
                    int i23 = this.width;
                    i20 -= i23;
                    i18 += i23;
                    i11 = i22;
                    fArr3 = fArr6;
                }
                fArr[i15] = f8;
                fArr2[i15] = f9;
                i14 += this.width;
                c6 = 0;
                i10 = i19;
            }
            i13++;
            c6 = 0;
        }
        int i24 = i11;
        float[] fArr7 = new float[this.picsize];
        while (i10 < this.f2698j1) {
            int i25 = i24;
            while (i25 < i12) {
                int i26 = i10 + i25;
                float fG = 0.0f;
                for (int i27 = 1; i27 < i8; i27++) {
                    fG = b.g(fArr[i26 - i27], fArr[i26 + i27], fArr4[i27], fG);
                }
                fArr7[i26] = fG;
                i25 += this.width;
            }
            i10++;
        }
        float[] fArr8 = new float[this.picsize];
        int i28 = i8;
        while (true) {
            i6 = this.width;
            if (i28 >= i6 - i8) {
                break;
            }
            int i29 = i24;
            while (i29 < i12) {
                int i30 = i28 + i29;
                int i31 = this.width;
                int i32 = 1;
                float fG2 = 0.0f;
                while (i32 < i8) {
                    fG2 = b.g(fArr2[i30 - i31], fArr2[i30 + i31], fArr4[i32], fG2);
                    i32++;
                    i31 += this.width;
                }
                fArr8[i30] = fG2;
                i29 += this.width;
            }
            i28++;
        }
        this.f2698j1 = i6 - i8;
        int i33 = i6 * i8;
        int i34 = (this.height - i8) * i6;
        while (i8 < this.f2698j1) {
            int i35 = i33;
            while (i35 < i34) {
                int i36 = i8 + i35;
                int i37 = this.width;
                int i38 = i36 - i37;
                int i39 = i37 + i36;
                int i40 = i36 - 1;
                int i41 = i36 + 1;
                int i42 = i38 - 1;
                int i43 = i38 + 1;
                int i44 = i39 - 1;
                int i45 = i39 + 1;
                int i46 = i33;
                float f11 = fArr7[i36];
                int i47 = i34;
                float f12 = fArr8[i36];
                int i48 = i8;
                float fModulus = modulus(f11, f12);
                int i49 = (int) (((double) fModulus) * 20.0d);
                if (i49 >= 256) {
                    this.derivative_mag[i36] = 255;
                } else {
                    this.derivative_mag[i36] = i49;
                }
                float fModulus2 = modulus(fArr7[i38], fArr8[i38]);
                float fModulus3 = modulus(fArr7[i39], fArr8[i39]);
                float fModulus4 = modulus(fArr7[i40], fArr8[i40]);
                float fModulus5 = modulus(fArr7[i41], fArr8[i41]);
                float fModulus6 = modulus(fArr7[i42], fArr8[i42]);
                float fModulus7 = modulus(fArr7[i43], fArr8[i43]);
                float fModulus8 = modulus(fArr7[i44], fArr8[i44]);
                float fModulus9 = modulus(fArr7[i45], fArr8[i45]);
                if (f11 * f12 <= 0.0f) {
                    if (Math.abs(f11) >= Math.abs(f12)) {
                        float f13 = f11 * fModulus;
                        float f14 = f11 + f12;
                        z5 = Math.abs(f13) >= Math.abs((fModulus7 * f12) - (fModulus5 * f14)) && Math.abs(f13) > Math.abs((fModulus8 * f12) - (f14 * fModulus4));
                    } else {
                        float f15 = fModulus * f12;
                        float f16 = f12 + f11;
                        if (Math.abs(f15) < Math.abs((f11 * fModulus7) - (fModulus2 * f16)) || Math.abs(f15) <= Math.abs((f11 * fModulus8) - (f16 * fModulus3))) {
                        }
                    }
                } else if (Math.abs(f11) >= Math.abs(f12)) {
                    float f17 = f11 * fModulus;
                    float f18 = f11 - f12;
                    if (Math.abs(f17) >= Math.abs((fModulus5 * f18) + (fModulus9 * f12))) {
                        if (Math.abs(f17) > Math.abs((f18 * fModulus4) + (fModulus6 * f12))) {
                        }
                    }
                } else {
                    float f19 = fModulus * f12;
                    float f20 = f12 - f11;
                    if (Math.abs(f19) >= Math.abs((fModulus3 * f20) + (f11 * fModulus9))) {
                        if (Math.abs(f19) > Math.abs((f20 * fModulus2) + (f11 * fModulus6))) {
                        }
                    }
                }
                if (z5) {
                    this.magnitude[i36] = this.derivative_mag[i36];
                    this.orientation[i36] = (int) (Math.atan2(f12, f11) * 40.0d);
                }
                i35 += this.width;
                i33 = i46;
                i34 = i47;
                i8 = i48;
            }
            i8++;
        }
        this.derivative_mag = null;
    }

    private float gauss(float f, float f5) {
        return (float) Math.exp(((-f) * f) / ((2.0f * f5) * f5));
    }

    private int[] image2pixels(int[][] iArr) {
        boolean z5;
        int[] iArr2 = new int[this.picsize];
        int i5 = 0;
        for (int i6 = 0; i6 < this.picsize; i6++) {
            int i7 = this.width;
            iArr2[i6] = iArr[i6 % i7][i6 / i7];
        }
        for (int i8 = 0; i8 < 16; i8++) {
            int i9 = iArr2[i8];
            int i10 = (i9 & 16711680) >> 16;
            int i11 = (i9 & 65280) >> 8;
            int i12 = i9 & 255;
            if (i10 != i11 || i11 != i12) {
                z5 = true;
                break;
            }
        }
        z5 = false;
        if (z5) {
            while (i5 < this.picsize) {
                int i13 = iArr2[i5];
                int i14 = (i13 & 16711680) >> 16;
                int i15 = (i13 & 65280) >> 8;
                int i16 = i13 & 255;
                this.f2698j1 = i16;
                iArr2[i5] = (int) ((((double) i16) * 0.113d) + (((double) i15) * 0.586d) + (((double) i14) * 0.298d));
                i5++;
            }
        } else {
            while (i5 < this.picsize) {
                iArr2[i5] = iArr2[i5] & 255;
                i5++;
            }
        }
        return iArr2;
    }

    private boolean linking(int i5, int i6, int i7) {
        int i8 = i5 + 1;
        this.f2698j1 = i8;
        int i9 = i5 - 1;
        int i10 = i6 + 1;
        int i11 = i6 - 1;
        int i12 = this.width;
        int i13 = (i6 * i12) + i5;
        int i14 = this.height;
        if (i10 >= i14) {
            i10 = i14 - 1;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if (i8 >= i12) {
            this.f2698j1 = i12 - 1;
        }
        if (i9 < 0) {
            i9 = 0;
        }
        int[] iArr = this.data;
        if (iArr[i13] != 0) {
            return false;
        }
        iArr[i13] = this.magnitude[i13];
        boolean z5 = false;
        while (i9 <= this.f2698j1) {
            int i15 = i11;
            while (true) {
                if (i15 > i10) {
                    break;
                }
                int i16 = (this.width * i15) + i9;
                if (!(i15 == i6 && i9 == i5) && this.magnitude[i16] >= i7 && linking(i9, i15, i7)) {
                    z5 = true;
                    break;
                }
                i15++;
            }
            if (!z5) {
                break;
            }
            i9++;
        }
        return true;
    }

    private float modulus(float f, float f5) {
        if (f == 0.0f && f5 == 0.0f) {
            return 0.0f;
        }
        return (float) Math.sqrt((f5 * f5) + (f * f));
    }

    private void thresholding(int i5, int i6) {
        if (i5 < i6) {
            System.out.println("Errore: soglia superiore < soglia inferiore!");
            return;
        }
        for (int i7 = 0; i7 < this.picsize; i7++) {
            this.data[i7] = 0;
        }
        for (int i8 = 0; i8 < this.width; i8++) {
            for (int i9 = 0; i9 < this.height; i9++) {
                if (this.magnitude[(this.width * i9) + i8] >= i5) {
                    linking(i8, i9, i6);
                }
            }
        }
    }

    public byte[][] getEdgeImage() {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.width, this.height);
        for (int i5 = 0; i5 < this.picsize; i5++) {
            byte b6 = (byte) this.data[i5];
            int i6 = this.width;
            bArr[i5 % i6][i5 / i6] = b6;
        }
        return bArr;
    }

    public void process() throws Exception {
        int i5 = this.threshold;
        if (i5 < 0 || i5 > 255) {
            throw new Exception("Threshold out of range.");
        }
        int i6 = this.widGaussianKernel;
        if (i6 < 3 || i6 > 40) {
            throw new Exception("widGaussianKernel out of its range.");
        }
        int i7 = this.picsize;
        this.data = new int[i7];
        this.magnitude = new int[i7];
        this.orientation = new int[i7];
        canny(this.sigma, i6);
        thresholding(this.threshold1, this.threshold2);
        for (int i8 = 0; i8 < this.picsize; i8++) {
            int[] iArr = this.data;
            if (iArr[i8] <= this.threshold) {
                iArr[i8] = 0;
            } else {
                iArr[i8] = 1;
            }
        }
        this.magnitude = null;
        this.orientation = null;
    }

    public void setGaussKernel(int i5) {
        this.widGaussianKernel = i5;
        System.out.println("Gauss kernel: " + i5);
    }

    public void setHighThreshold(int i5) {
        this.threshold1 = i5;
        System.out.println("High Threshold: " + i5);
    }

    public void setLowThreshold(int i5) {
        this.threshold2 = i5;
        System.out.println("Low Threshold: " + i5);
    }

    public void setSigma(float f) {
        this.sigma = f;
        System.out.println("sigma: " + f);
    }

    public void setSourceImage(int[][] iArr) {
        this.image = iArr;
        int length = iArr.length;
        this.width = length;
        int length2 = iArr[0].length;
        this.height = length2;
        this.picsize = length * length2;
    }

    public void setThreshold(int i5) {
        this.threshold = i5;
        System.out.println("Threshold: " + i5);
    }
}
