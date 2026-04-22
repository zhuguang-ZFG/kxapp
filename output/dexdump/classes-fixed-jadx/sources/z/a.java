package z;

import android.graphics.Color;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {
    static {
        new ThreadLocal();
    }

    public static int b(int i5, int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        return (((255 - i6) * (i7 * i8)) + ((i5 * 255) * i6)) / (i9 * 255);
    }

    public static int c(int i5, int i6) {
        if (i6 < 0 || i6 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i5 & 16777215) | (i6 << 24);
    }

    public static int a(int i5, int i6) {
        int iAlpha = Color.alpha(i6);
        int iAlpha2 = Color.alpha(i5);
        int i7 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i7, b(Color.red(i5), iAlpha2, Color.red(i6), iAlpha, i7), b(Color.green(i5), iAlpha2, Color.green(i6), iAlpha, i7), b(Color.blue(i5), iAlpha2, Color.blue(i6), iAlpha, i7));
    }
}
