package u4;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class g implements Serializable, Comparable<g> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f5139e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final g f = g(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5140a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f5141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient String f5142d;

    public g(byte[] bArr) {
        this.f5140a = bArr;
    }

    public static g b(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = i5 * 2;
            bArr[i5] = (byte) (c(str.charAt(i6 + 1)) + (c(str.charAt(i6)) << 4));
        }
        return g(bArr);
    }

    public static int c(char c6) {
        if (c6 >= '0' && c6 <= '9') {
            return c6 - '0';
        }
        char c7 = 'a';
        if (c6 < 'a' || c6 > 'f') {
            c7 = 'A';
            if (c6 < 'A' || c6 > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c6);
            }
        }
        return (c6 - c7) + 10;
    }

    public static g d(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        g gVar = new g(str.getBytes(z.f5182a));
        gVar.f5142d = str;
        return gVar;
    }

    public static g g(byte... bArr) {
        if (bArr != null) {
            return new g((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public byte e(int i5) {
        return this.f5140a[i5];
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            int iJ = gVar.j();
            byte[] bArr = this.f5140a;
            if (iJ == bArr.length && gVar.h(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        byte[] bArr = this.f5140a;
        char[] cArr = new char[bArr.length * 2];
        int i5 = 0;
        for (byte b6 : bArr) {
            int i6 = i5 + 1;
            char[] cArr2 = f5139e;
            cArr[i5] = cArr2[(b6 >> 4) & 15];
            i5 = i6 + 1;
            cArr[i6] = cArr2[b6 & 15];
        }
        return new String(cArr);
    }

    public boolean h(int i5, int i6, int i7, byte[] bArr) {
        boolean z5;
        if (i5 < 0) {
            return false;
        }
        byte[] bArr2 = this.f5140a;
        if (i5 > bArr2.length - i7 || i6 < 0 || i6 > bArr.length - i7) {
            return false;
        }
        Charset charset = z.f5182a;
        int i8 = 0;
        while (true) {
            if (i8 >= i7) {
                z5 = true;
                break;
            }
            if (bArr2[i8 + i5] != bArr[i8 + i6]) {
                z5 = false;
                break;
            }
            i8++;
        }
        return z5;
    }

    public int hashCode() {
        int i5 = this.f5141c;
        if (i5 != 0) {
            return i5;
        }
        int iHashCode = Arrays.hashCode(this.f5140a);
        this.f5141c = iHashCode;
        return iHashCode;
    }

    public boolean i(g gVar, int i5) {
        return gVar.h(0, 0, i5, this.f5140a);
    }

    public int j() {
        return this.f5140a.length;
    }

    public g k() {
        byte[] bArr = this.f5140a;
        if (64 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + bArr.length + ")");
        }
        if (64 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[64];
        System.arraycopy(bArr, 0, bArr2, 0, 64);
        return new g(bArr2);
    }

    public g l() {
        int i5 = 0;
        while (true) {
            byte[] bArr = this.f5140a;
            if (i5 >= bArr.length) {
                return this;
            }
            byte b6 = bArr[i5];
            if (b6 >= 65 && b6 <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i5] = (byte) (b6 + 32);
                for (int i6 = i5 + 1; i6 < bArr2.length; i6++) {
                    byte b7 = bArr2[i6];
                    if (b7 >= 65 && b7 <= 90) {
                        bArr2[i6] = (byte) (b7 + 32);
                    }
                }
                return new g(bArr2);
            }
            i5++;
        }
    }

    public String m() {
        String str = this.f5142d;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f5140a, z.f5182a);
        this.f5142d = str2;
        return str2;
    }

    public void n(d dVar) {
        byte[] bArr = this.f5140a;
        dVar.y(0, bArr.length, bArr);
    }

    public String a() {
        byte[] bArr = c.a.f1941i0;
        byte[] bArr2 = this.f5140a;
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int i7 = i5 + 1;
            bArr3[i5] = bArr[(bArr2[i6] & 255) >> 2];
            int i8 = i7 + 1;
            int i9 = i6 + 1;
            bArr3[i7] = bArr[((bArr2[i6] & 3) << 4) | ((bArr2[i9] & 255) >> 4)];
            int i10 = i8 + 1;
            int i11 = (bArr2[i9] & 15) << 2;
            int i12 = i6 + 2;
            bArr3[i8] = bArr[i11 | ((bArr2[i12] & 255) >> 6)];
            i5 = i10 + 1;
            bArr3[i10] = bArr[bArr2[i12] & 63];
        }
        int length2 = bArr2.length % 3;
        if (length2 == 1) {
            int i13 = i5 + 1;
            bArr3[i5] = bArr[(bArr2[length] & 255) >> 2];
            int i14 = i13 + 1;
            bArr3[i13] = bArr[(bArr2[length] & 3) << 4];
            bArr3[i14] = 61;
            bArr3[i14 + 1] = 61;
        } else if (length2 == 2) {
            int i15 = i5 + 1;
            bArr3[i5] = bArr[(bArr2[length] & 255) >> 2];
            int i16 = i15 + 1;
            int i17 = (bArr2[length] & 3) << 4;
            int i18 = length + 1;
            bArr3[i15] = bArr[((bArr2[i18] & 255) >> 4) | i17];
            bArr3[i16] = bArr[(bArr2[i18] & 15) << 2];
            bArr3[i16 + 1] = 61;
        }
        try {
            return new String(bArr3, "US-ASCII");
        } catch (UnsupportedEncodingException e5) {
            throw new AssertionError(e5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compareTo(g gVar) {
        g gVar2 = gVar;
        int iJ = j();
        int iJ2 = gVar2.j();
        int iMin = Math.min(iJ, iJ2);
        for (int i5 = 0; i5 < iMin; i5++) {
            int iE = e(i5) & 255;
            int iE2 = gVar2.e(i5) & 255;
            if (iE != iE2) {
                return iE < iE2 ? -1 : 1;
            }
        }
        if (iJ == iJ2) {
            return 0;
        }
        if (iJ < iJ2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r4 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        byte[] bArr = this.f5140a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        String strM = m();
        int length = strM.length();
        int length2 = 0;
        int i5 = 0;
        while (true) {
            if (length2 >= length) {
                length2 = strM.length();
                break;
            }
            if (i5 != 64) {
                int iCodePointAt = strM.codePointAt(length2);
                if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                    break;
                }
                i5++;
                length2 += Character.charCount(iCodePointAt);
            } else {
                break;
            }
        }
        if (length2 != -1) {
            String strReplace = strM.substring(0, length2).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (length2 >= strM.length()) {
                return androidx.activity.b.l("[text=", strReplace, "]");
            }
            return "[size=" + bArr.length + " text=" + strReplace + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + f() + "]";
        }
        return "[size=" + bArr.length + " hex=" + k().f() + "…]";
    }
}
