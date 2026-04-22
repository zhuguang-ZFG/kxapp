package com.kvenjoy.kdraw.svg;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class IntegerParser {
    boolean isNegative;
    int pos;
    long value;

    public IntegerParser(boolean z5, long j5, int i5) {
        this.isNegative = z5;
        this.value = j5;
        this.pos = i5;
    }

    public static IntegerParser parseHex(String str) {
        return parseHex(str, 0, str.length());
    }

    public static IntegerParser parseHex(String str, int i5, int i6) {
        long j5;
        int i7;
        if (i5 >= i6) {
            return null;
        }
        long j6 = 0;
        int i8 = i5;
        while (i8 < i6) {
            char cCharAt = str.charAt(i8);
            if (cCharAt < '0' || cCharAt > '9') {
                if (cCharAt >= 'A' && cCharAt <= 'F') {
                    j5 = j6 * 16;
                    i7 = cCharAt - 'A';
                } else {
                    if (cCharAt < 'a' || cCharAt > 'f') {
                        break;
                    }
                    j5 = j6 * 16;
                    i7 = cCharAt - 'a';
                }
                j6 = j5 + ((long) i7) + 10;
            } else {
                j6 = (j6 * 16) + ((long) (cCharAt - '0'));
            }
            if (j6 > 4294967295L) {
                return null;
            }
            i8++;
        }
        if (i8 == i5) {
            return null;
        }
        return new IntegerParser(false, j6, i8);
    }

    public static IntegerParser parseInt(String str) {
        return parseInt(str, 0, str.length());
    }

    public static IntegerParser parseInt(String str, int i5, int i6) {
        if (i5 >= i6) {
            return null;
        }
        char cCharAt = str.charAt(i5);
        boolean z5 = false;
        if (cCharAt == '+') {
            i5++;
        } else if (cCharAt == '-') {
            z5 = true;
            i5++;
        }
        long j5 = 0;
        int i7 = i5;
        while (i7 < i6) {
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            long j6 = j5 * 10;
            long j7 = cCharAt2 - '0';
            if (z5) {
                j5 = j6 - j7;
                if (j5 < -2147483648L) {
                    return null;
                }
            } else {
                j5 = j6 + j7;
                if (j5 > 2147483647L) {
                    return null;
                }
            }
            i7++;
        }
        if (i7 == i5) {
            return null;
        }
        return new IntegerParser(z5, j5, i7);
    }

    public int getEndPos() {
        return this.pos;
    }

    public int value() {
        return (int) this.value;
    }
}
