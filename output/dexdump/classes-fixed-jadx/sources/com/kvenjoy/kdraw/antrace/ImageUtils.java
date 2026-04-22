package com.kvenjoy.kdraw.antrace;

import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ImageUtils {
    public static double epsilon = 1.0E-6d;

    public static BitmapFactory.Options calculateSampleSize(String str, int i5, int i6, boolean z5) {
        BitmapFactory.Options bmpOptions = getBmpOptions(str);
        bmpOptions.inSampleSize = computeSampleSize(bmpOptions, i5, i6, z5);
        bmpOptions.inJustDecodeBounds = false;
        return bmpOptions;
    }

    public static int computeInitialSampleSize(BitmapFactory.Options options, int i5, int i6) {
        int iMin;
        double d5 = options.outWidth;
        double d6 = options.outHeight;
        int iCeil = i6 == -1 ? 1 : (int) Math.ceil(Math.sqrt((d5 * d6) / ((double) i6)));
        if (i5 == -1) {
            iMin = 128;
        } else {
            double d7 = i5;
            iMin = (int) Math.min(Math.floor(d5 / d7), Math.floor(d6 / d7));
        }
        if (iMin < iCeil) {
            return iCeil;
        }
        if (i6 == -1 && i5 == -1) {
            return 1;
        }
        return i5 == -1 ? iCeil : iMin;
    }

    public static int computeMaxSampleSize(BitmapFactory.Options options, int i5, int i6) {
        int iComputeInitialSampleSize = computeInitialSampleSize(options, i5, i6);
        if (iComputeInitialSampleSize > 8) {
            return ((iComputeInitialSampleSize + 7) / 8) * 8;
        }
        int i7 = 1;
        while (i7 < iComputeInitialSampleSize) {
            i7 <<= 1;
        }
        return i7;
    }

    public static int computeSampleSize(BitmapFactory.Options options, int i5, int i6, boolean z5) {
        int i7 = options.outHeight;
        int i8 = options.outWidth;
        float f = i7 / i5;
        float f5 = i8 / i6;
        if (f >= f5) {
            f = f5;
        }
        if (f < epsilon) {
            f = 1.0f;
        }
        long j5 = i7 * i8;
        long j6 = z5 ? 8000000L : 4000000L;
        int i9 = 1;
        while (true) {
            int i10 = i9 * 2;
            if (i10 >= f && j5 <= j6) {
                return i9;
            }
            j5 /= 2;
            i9 = i10;
        }
    }

    public static BitmapFactory.Options getBmpOptions(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return options;
    }
}
