package g3;

import com.hoho.android.usbserial.driver.FtdiSerialDriver;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3270e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char[] f3271g;

    public e(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f3266a = name;
        this.f3267b = name.length();
    }

    public final int b(int i5) {
        int i6;
        int i7;
        int i8 = i5 + 1;
        int i9 = this.f3267b;
        String str = this.f3266a;
        if (i8 >= i9) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.f3271g;
        char c6 = cArr[i5];
        if (c6 >= '0' && c6 <= '9') {
            i6 = c6 - '0';
        } else if (c6 >= 'a' && c6 <= 'f') {
            i6 = c6 - 'W';
        } else {
            if (c6 < 'A' || c6 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i6 = c6 - '7';
        }
        char c7 = cArr[i8];
        if (c7 >= '0' && c7 <= '9') {
            i7 = c7 - '0';
        } else if (c7 >= 'a' && c7 <= 'f') {
            i7 = c7 - 'W';
        } else {
            if (c7 < 'A' || c7 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i7 = c7 - '7';
        }
        return (i6 << 4) + i7;
    }

    public final String d() {
        int i5;
        int i6;
        char c6;
        int i7;
        char c7;
        char c8;
        while (true) {
            i5 = this.f3268c;
            i6 = this.f3267b;
            if (i5 >= i6 || this.f3271g[i5] != ' ') {
                break;
            }
            this.f3268c = i5 + 1;
        }
        if (i5 == i6) {
            return null;
        }
        this.f3269d = i5;
        do {
            this.f3268c = i5 + 1;
            i5 = this.f3268c;
            if (i5 >= i6 || (c8 = this.f3271g[i5]) == '=') {
                break;
            }
        } while (c8 != ' ');
        String str = this.f3266a;
        if (i5 >= i6) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.f3270e = i5;
        if (this.f3271g[i5] == ' ') {
            while (true) {
                i7 = this.f3268c;
                if (i7 >= i6 || (c7 = this.f3271g[i7]) == '=' || c7 != ' ') {
                    break;
                }
                this.f3268c = i7 + 1;
            }
            if (this.f3271g[i7] != '=' || i7 == i6) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        int i8 = this.f3268c;
        do {
            this.f3268c = i8 + 1;
            i8 = this.f3268c;
            if (i8 >= i6) {
                break;
            }
        } while (this.f3271g[i8] == ' ');
        int i9 = this.f3270e;
        int i10 = this.f3269d;
        if (i9 - i10 > 4) {
            char[] cArr = this.f3271g;
            if (cArr[i10 + 3] == '.' && (((c6 = cArr[i10]) == 'O' || c6 == 'o') && ((cArr[i10 + 1] == 'I' || cArr[i10 + 1] == 'i') && (cArr[i10 + 2] == 'D' || cArr[i10 + 2] == 'd')))) {
                this.f3269d = i10 + 4;
            }
        }
        char[] cArr2 = this.f3271g;
        int i11 = this.f3269d;
        return new String(cArr2, i11, i9 - i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        r8 = r16.f3269d;
        r5 = new java.lang.String(r7, r8, r16.f3270e - r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0105, code lost:
    
        r16.f3270e = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() {
        String str;
        char[] cArr;
        char c6;
        int i5;
        char c7;
        this.f3268c = 0;
        this.f3269d = 0;
        this.f3270e = 0;
        this.f = 0;
        String str2 = this.f3266a;
        this.f3271g = str2.toCharArray();
        String strD = d();
        if (strD == null) {
            return null;
        }
        do {
            int i6 = this.f3268c;
            int i7 = this.f3267b;
            if (i6 == i7) {
                return null;
            }
            char c8 = this.f3271g[i6];
            if (c8 == '\"') {
                int i8 = i6 + 1;
                this.f3268c = i8;
                this.f3269d = i8;
                while (true) {
                    this.f3270e = i8;
                    int i9 = this.f3268c;
                    if (i9 == i7) {
                        throw new IllegalStateException("Unexpected end of DN: ".concat(str2));
                    }
                    char[] cArr2 = this.f3271g;
                    char c9 = cArr2[i9];
                    if (c9 == '\"') {
                        do {
                            i9++;
                            this.f3268c = i9;
                            if (i9 >= i7) {
                                break;
                            }
                        } while (this.f3271g[i9] == ' ');
                        char[] cArr3 = this.f3271g;
                        int i10 = this.f3269d;
                        str = new String(cArr3, i10, this.f3270e - i10);
                    } else {
                        if (c9 == '\\') {
                            cArr2[i8] = c();
                        } else {
                            cArr2[i8] = c9;
                        }
                        this.f3268c++;
                        i8 = this.f3270e + 1;
                    }
                }
            } else if (c8 == '#') {
                if (i6 + 4 >= i7) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str2));
                }
                this.f3269d = i6;
                while (true) {
                    i6++;
                    this.f3268c = i6;
                    if (i6 == i7 || (c6 = (cArr = this.f3271g)[i6]) == '+' || c6 == ',' || c6 == ';') {
                        break;
                    }
                    if (c6 == ' ') {
                        this.f3270e = i6;
                        do {
                            i6++;
                            this.f3268c = i6;
                            if (i6 >= i7) {
                                break;
                            }
                        } while (this.f3271g[i6] == ' ');
                    } else if (c6 >= 'A' && c6 <= 'F') {
                        cArr[i6] = (char) (c6 + ' ');
                    }
                }
                int i11 = this.f3270e;
                int i12 = this.f3269d;
                int i13 = i11 - i12;
                if (i13 < 5 || (i13 & 1) == 0) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str2));
                }
                int i14 = i13 / 2;
                byte[] bArr = new byte[i14];
                int i15 = i12 + 1;
                for (int i16 = 0; i16 < i14; i16++) {
                    bArr[i16] = (byte) b(i15);
                    i15 += 2;
                }
                str = new String(this.f3271g, this.f3269d, i13);
            } else if (c8 == '+' || c8 == ',' || c8 == ';') {
                str = GcodePreprocessorUtils.EMPTY;
            } else {
                this.f3269d = i6;
                this.f3270e = i6;
                while (true) {
                    int i17 = this.f3268c;
                    if (i17 >= i7) {
                        char[] cArr4 = this.f3271g;
                        int i18 = this.f3269d;
                        str = new String(cArr4, i18, this.f3270e - i18);
                        break;
                    }
                    char[] cArr5 = this.f3271g;
                    char c10 = cArr5[i17];
                    if (c10 == ' ') {
                        int i19 = this.f3270e;
                        this.f = i19;
                        this.f3268c = i17 + 1;
                        this.f3270e = i19 + 1;
                        cArr5[i19] = ' ';
                        while (true) {
                            i5 = this.f3268c;
                            if (i5 >= i7) {
                                break;
                            }
                            char[] cArr6 = this.f3271g;
                            if (cArr6[i5] != ' ') {
                                break;
                            }
                            int i20 = this.f3270e;
                            this.f3270e = i20 + 1;
                            cArr6[i20] = ' ';
                            this.f3268c = i5 + 1;
                        }
                        if (i5 == i7 || (c7 = this.f3271g[i5]) == ',' || c7 == '+' || c7 == ';') {
                            break;
                        }
                    } else {
                        if (c10 == ';') {
                            break;
                        }
                        if (c10 == '\\') {
                            int i21 = this.f3270e;
                            this.f3270e = i21 + 1;
                            cArr5[i21] = c();
                            i17 = this.f3268c;
                        } else {
                            if (c10 == '+' || c10 == ',') {
                                break;
                            }
                            int i22 = this.f3270e;
                            this.f3270e = i22 + 1;
                            cArr5[i22] = c10;
                        }
                        this.f3268c = i17 + 1;
                    }
                }
                char[] cArr7 = this.f3271g;
                int i23 = this.f3269d;
                str = new String(cArr7, i23, this.f - i23);
            }
            if ("cn".equalsIgnoreCase(strD)) {
                return str;
            }
            int i24 = this.f3268c;
            if (i24 >= i7) {
                return null;
            }
            char c11 = this.f3271g[i24];
            if (c11 != ',' && c11 != ';' && c11 != '+') {
                throw new IllegalStateException("Malformed DN: ".concat(str2));
            }
            this.f3268c = i24 + 1;
            strD = d();
        } while (strD != null);
        throw new IllegalStateException("Malformed DN: ".concat(str2));
    }

    public final char c() {
        int i5;
        int i6 = this.f3268c + 1;
        this.f3268c = i6;
        int i7 = this.f3267b;
        if (i6 == i7) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f3266a);
        }
        char c6 = this.f3271g[i6];
        if (c6 != ' ' && c6 != '%' && c6 != '\\' && c6 != '_' && c6 != '\"' && c6 != '#') {
            switch (c6) {
                default:
                    switch (c6) {
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            int iB = b(i6);
                            this.f3268c++;
                            if (iB >= 128) {
                                if (iB >= 192 && iB <= 247) {
                                    if (iB <= 223) {
                                        iB &= 31;
                                        i5 = 1;
                                    } else if (iB <= 239) {
                                        iB &= 15;
                                        i5 = 2;
                                    } else {
                                        iB &= 7;
                                        i5 = 3;
                                    }
                                    for (int i8 = 0; i8 < i5; i8++) {
                                        int i9 = this.f3268c + 1;
                                        this.f3268c = i9;
                                        if (i9 != i7 && this.f3271g[i9] == '\\') {
                                            int i10 = i9 + 1;
                                            this.f3268c = i10;
                                            int iB2 = b(i10);
                                            this.f3268c++;
                                            if ((iB2 & FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE) == 128) {
                                                iB = (iB << 6) + (iB2 & 63);
                                            }
                                        }
                                    }
                                }
                                return '?';
                            }
                            return (char) iB;
                    }
                case '*':
                case '+':
                case ',':
                    return c6;
            }
        }
        return c6;
    }
}
