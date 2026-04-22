package com.kvenjoy.kdraw.svg;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NumberParser {
    static long TOO_BIG = 922337203685477580L;
    int pos;
    private static final float[] positivePowersOf10 = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f, 9.9999998E10f, 1.0E12f, 9.9999998E12f, 1.0E14f, 9.9999999E14f, 1.00000003E16f, 9.9999998E16f, 9.9999998E17f, 1.0E19f, 1.0E20f, 1.0E21f, 1.0E22f, 1.0E23f, 1.0E24f, 1.0E25f, 1.0E26f, 1.0E27f, 1.0E28f, 1.0E29f, 1.0E30f, 1.0E31f, 1.0E32f, 1.0E33f, 1.0E34f, 1.0E35f, 1.0E36f, 1.0E37f, 1.0E38f};
    private static final float[] negativePowersOf10 = {1.0f, 0.1f, 0.01f, 0.001f, 1.0E-4f, 1.0E-5f, 1.0E-6f, 1.0E-7f, 1.0E-8f, 1.0E-9f, 1.0E-10f, 1.0E-11f, 1.0E-12f, 1.0E-13f, 1.0E-14f, 1.0E-15f, 1.0E-16f, 1.0E-17f, 1.0E-18f, 1.0E-19f, 1.0E-20f, 1.0E-21f, 1.0E-22f, 1.0E-23f, 1.0E-24f, 1.0E-25f, 1.0E-26f, 1.0E-27f, 1.0E-28f, 1.0E-29f, 1.0E-30f, 1.0E-31f, 1.0E-32f, 1.0E-33f, 1.0E-34f, 1.0E-35f, 1.0E-36f, 1.0E-37f, 1.0E-38f};

    public int getEndPos() {
        return this.pos;
    }

    public float parseNumber(String str) {
        return parseNumber(str, 0, str.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00fe, code lost:
    
        if (r22.pos != r8) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0100, code lost:
    
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0101, code lost:
    
        if (r6 == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0103, code lost:
    
        r13 = r13 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0105, code lost:
    
        r13 = r13 + r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0085 A[EDGE_INSN: B:109:0x0085->B:40:0x0085 BREAK  A[LOOP:0: B:13:0x0032->B:39:0x007b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float parseNumber(String str, int i5, int i6) {
        boolean z5;
        int i7;
        int i8;
        boolean z6;
        int i9;
        int i10;
        int i11;
        float f;
        char cCharAt;
        int i12;
        boolean z7;
        boolean z8;
        char cCharAt2;
        this.pos = i5;
        if (i5 >= i6) {
            return Float.NaN;
        }
        char cCharAt3 = str.charAt(i5);
        if (cCharAt3 == '+') {
            z5 = false;
        } else {
            if (cCharAt3 != '-') {
                z5 = false;
                int i13 = this.pos;
                long j5 = 0;
                i7 = 0;
                i8 = 0;
                int i14 = 0;
                z6 = false;
                int i15 = 0;
                while (true) {
                    i9 = this.pos;
                    if (i9 >= i6) {
                        break;
                    }
                    char cCharAt4 = str.charAt(i9);
                    if (cCharAt4 == '0') {
                        if (i7 == 0) {
                            i14++;
                        } else {
                            i8++;
                        }
                    } else if (cCharAt4 >= '1' && cCharAt4 <= '9') {
                        int i16 = i7 + i8;
                        while (true) {
                            long j6 = TOO_BIG;
                            if (i8 > 0) {
                                if (j5 > j6) {
                                    return Float.NaN;
                                }
                                j5 *= 10;
                                i8--;
                            } else {
                                if (j5 > j6) {
                                    return Float.NaN;
                                }
                                j5 = (j5 * 10) + ((long) (cCharAt4 - '0'));
                                i7 = i16 + 1;
                                if (j5 < 0) {
                                    return Float.NaN;
                                }
                            }
                        }
                    } else {
                        if (cCharAt4 != '.' || z6) {
                            break;
                        }
                        i15 = this.pos - i13;
                        z6 = true;
                    }
                    this.pos++;
                }
                if (!z6 && this.pos == i15 + 1) {
                    return Float.NaN;
                }
                if (i7 == 0) {
                    if (i14 == 0) {
                        return Float.NaN;
                    }
                    i7 = 1;
                }
                if (z6) {
                    i8 = (i15 - i14) - i7;
                }
                i10 = this.pos;
                if (i10 < i6 && ((cCharAt = str.charAt(i10)) == 'E' || cCharAt == 'e')) {
                    i12 = this.pos + 1;
                    this.pos = i12;
                    if (i12 != i6) {
                        return Float.NaN;
                    }
                    char cCharAt5 = str.charAt(i12);
                    if (cCharAt5 == '+') {
                        z7 = false;
                    } else if (cCharAt5 != '-') {
                        switch (cCharAt5) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                z7 = false;
                                z8 = false;
                                break;
                            default:
                                this.pos--;
                                z7 = false;
                                z8 = true;
                                break;
                        }
                        if (!z8) {
                            int i17 = this.pos;
                            int i18 = 0;
                            while (true) {
                                int i19 = this.pos;
                                if (i19 < i6 && (cCharAt2 = str.charAt(i19)) >= '0' && cCharAt2 <= '9') {
                                    if (i18 > TOO_BIG) {
                                        return Float.NaN;
                                    }
                                    i18 = (i18 * 10) + (cCharAt2 - '0');
                                    this.pos++;
                                }
                            }
                        }
                    } else {
                        z7 = true;
                    }
                    this.pos++;
                    z8 = false;
                    if (!z8) {
                    }
                }
                i11 = i7 + i8;
                if (i11 <= 39 || i11 < -44) {
                    return Float.NaN;
                }
                long j7 = j5;
                float f5 = j7;
                if (j7 != 0) {
                    if (i8 > 0) {
                        f = positivePowersOf10[i8];
                    } else if (i8 < 0) {
                        if (i8 < -38) {
                            f5 = (float) (((double) f5) * 1.0E-20d);
                            i8 += 20;
                        }
                        f = negativePowersOf10[-i8];
                    }
                    f5 *= f;
                }
                return z5 ? -f5 : f5;
            }
            z5 = true;
        }
        this.pos++;
        int i132 = this.pos;
        long j52 = 0;
        i7 = 0;
        i8 = 0;
        int i142 = 0;
        z6 = false;
        int i152 = 0;
        while (true) {
            i9 = this.pos;
            if (i9 >= i6) {
            }
            this.pos++;
        }
        if (!z6) {
        }
        if (i7 == 0) {
        }
        if (z6) {
        }
        i10 = this.pos;
        if (i10 < i6) {
            i12 = this.pos + 1;
            this.pos = i12;
            if (i12 != i6) {
            }
        }
        i11 = i7 + i8;
        if (i11 <= 39) {
        }
        return Float.NaN;
    }
}
