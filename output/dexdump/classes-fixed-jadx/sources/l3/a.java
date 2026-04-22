package l3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: l3.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0053a {
    }

    public static class b extends AbstractC0053a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f3815a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }

    public static class c extends AbstractC0053a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte[] f3816a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    }

    public static byte[] a(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = c.f3816a;
        int i5 = (length / 3) * 4;
        if (length % 3 > 0) {
            i5 += 4;
        }
        byte[] bArr3 = new byte[i5];
        int i6 = 0;
        int i7 = length + 0;
        int i8 = 0;
        int i9 = -1;
        while (true) {
            int i10 = i6 + 3;
            if (i10 > i7) {
                break;
            }
            int i11 = (bArr[i6 + 2] & 255) | ((bArr[i6] & 255) << 16) | ((bArr[i6 + 1] & 255) << 8);
            bArr3[i8] = bArr2[(i11 >> 18) & 63];
            bArr3[i8 + 1] = bArr2[(i11 >> 12) & 63];
            bArr3[i8 + 2] = bArr2[(i11 >> 6) & 63];
            bArr3[i8 + 3] = bArr2[i11 & 63];
            i8 += 4;
            i9--;
            if (i9 == 0) {
                bArr3[i8] = 10;
                i8++;
                i9 = 19;
            }
            i6 = i10;
        }
        int i12 = i6 + 0;
        if (i12 == i7 - 1) {
            int i13 = (bArr[i6] & 255) << 4;
            int i14 = i8 + 1;
            bArr3[i8] = bArr2[(i13 >> 6) & 63];
            int i15 = i14 + 1;
            bArr3[i14] = bArr2[i13 & 63];
            bArr3[i15] = 61;
            bArr3[i15 + 1] = 61;
        } else if (i12 == i7 - 2) {
            int i16 = ((bArr[i6 + 1] & 255) << 2) | ((bArr[i6] & 255) << 10);
            int i17 = i8 + 1;
            bArr3[i8] = bArr2[(i16 >> 12) & 63];
            int i18 = i17 + 1;
            bArr3[i17] = bArr2[(i16 >> 6) & 63];
            bArr3[i18] = bArr2[i16 & 63];
            bArr3[i18 + 1] = 61;
        }
        return bArr3;
    }
}
