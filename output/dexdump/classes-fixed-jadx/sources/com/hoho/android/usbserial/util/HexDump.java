package com.hoho.android.usbserial.util;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class HexDump {
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String dumpHexString(byte[] bArr) {
        return dumpHexString(bArr, 0, bArr.length);
    }

    public static String dumpHexString(byte[] bArr, int i5, int i6) {
        StringBuilder sb = new StringBuilder("\n0x");
        byte[] bArr2 = new byte[16];
        sb.append(toHexString(i5));
        int i7 = i5;
        int i8 = 0;
        while (i7 < i5 + i6) {
            if (i8 == 16) {
                sb.append(" ");
                for (int i9 = 0; i9 < 16; i9++) {
                    byte b6 = bArr2[i9];
                    if (b6 <= 32 || b6 >= 126) {
                        sb.append(".");
                    } else {
                        sb.append(new String(bArr2, i9, 1));
                    }
                }
                sb.append("\n0x");
                sb.append(toHexString(i7));
                i8 = 0;
            }
            byte b7 = bArr[i7];
            sb.append(" ");
            char[] cArr = HEX_DIGITS;
            sb.append(cArr[(b7 >>> 4) & 15]);
            sb.append(cArr[b7 & 15]);
            bArr2[i8] = b7;
            i7++;
            i8++;
        }
        if (i8 != 16) {
            int i10 = ((16 - i8) * 3) + 1;
            for (int i11 = 0; i11 < i10; i11++) {
                sb.append(" ");
            }
            for (int i12 = 0; i12 < i8; i12++) {
                byte b8 = bArr2[i12];
                if (b8 <= 32 || b8 >= 126) {
                    sb.append(".");
                } else {
                    sb.append(new String(bArr2, i12, 1));
                }
            }
        }
        return sb.toString();
    }

    public static byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i5 = 0; i5 < length; i5 += 2) {
            bArr[i5 / 2] = (byte) ((toByte(str.charAt(i5)) << 4) | toByte(str.charAt(i5 + 1)));
        }
        return bArr;
    }

    private static int toByte(char c6) {
        if (c6 >= '0' && c6 <= '9') {
            return c6 - '0';
        }
        char c7 = 'A';
        if (c6 < 'A' || c6 > 'F') {
            c7 = 'a';
            if (c6 < 'a' || c6 > 'f') {
                throw new RuntimeException("Invalid hex char '" + c6 + "'");
            }
        }
        return (c6 - c7) + 10;
    }

    public static byte[] toByteArray(byte b6) {
        return new byte[]{b6};
    }

    public static byte[] toByteArray(int i5) {
        return new byte[]{(byte) ((i5 >> 24) & 255), (byte) ((i5 >> 16) & 255), (byte) ((i5 >> 8) & 255), (byte) (i5 & 255)};
    }

    public static byte[] toByteArray(short s5) {
        return new byte[]{(byte) ((s5 >> 8) & 255), (byte) (s5 & 255)};
    }

    public static String toHexString(byte b6) {
        return toHexString(toByteArray(b6));
    }

    public static String toHexString(int i5) {
        return toHexString(toByteArray(i5));
    }

    public static String toHexString(short s5) {
        return toHexString(toByteArray(s5));
    }

    public static String toHexString(byte[] bArr) {
        return toHexString(bArr, 0, bArr.length);
    }

    public static String toHexString(byte[] bArr, int i5, int i6) {
        char[] cArr = new char[i6 * 2];
        int i7 = 0;
        for (int i8 = i5; i8 < i5 + i6; i8++) {
            byte b6 = bArr[i8];
            int i9 = i7 + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i7] = cArr2[(b6 >>> 4) & 15];
            i7 = i9 + 1;
            cArr[i9] = cArr2[b6 & 15];
        }
        return new String(cArr);
    }
}
