package i2;

import b2.q;
import d2.w;
import e2.e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final char[] f3417q = ")]}'\n".toCharArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Reader f3418a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f3425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f3427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f3428m;
    public String[] o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f3430p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3419c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f3420d = new char[1024];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3421e = 0;
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3422g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3423h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3424i = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3429n = 1;

    /* JADX INFO: renamed from: i2.a$a, reason: collision with other inner class name */
    public class C0047a extends w {
        public final void k(a aVar) throws IOException {
            int i5;
            if (aVar instanceof e) {
                e eVar = (e) aVar;
                eVar.f0(5);
                Map.Entry entry = (Map.Entry) ((Iterator) eVar.g0()).next();
                eVar.i0(entry.getValue());
                eVar.i0(new q((String) entry.getKey()));
                return;
            }
            int iE = aVar.f3424i;
            if (iE == 0) {
                iE = aVar.e();
            }
            if (iE == 13) {
                i5 = 9;
            } else if (iE == 12) {
                i5 = 8;
            } else {
                if (iE != 14) {
                    throw new IllegalStateException("Expected a name but was " + androidx.activity.b.t(aVar.Y()) + aVar.y());
                }
                i5 = 10;
            }
            aVar.f3424i = i5;
        }
    }

    static {
        w.f2957a = new C0047a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f3428m = iArr;
        iArr[0] = 6;
        this.o = new String[32];
        this.f3430p = new int[32];
        this.f3418a = reader;
    }

    public double A() throws IOException {
        String strL;
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            this.f3424i = 0;
            int[] iArr = this.f3430p;
            int i5 = this.f3429n - 1;
            iArr[i5] = iArr[i5] + 1;
            return this.f3425j;
        }
        if (iE == 16) {
            this.f3427l = new String(this.f3420d, this.f3421e, this.f3426k);
            this.f3421e += this.f3426k;
        } else {
            if (iE == 8 || iE == 9) {
                strL = L(iE == 8 ? '\'' : '\"');
            } else if (iE == 10) {
                strL = S();
            } else if (iE != 11) {
                throw new IllegalStateException("Expected a double but was " + androidx.activity.b.t(Y()) + y());
            }
            this.f3427l = strL;
        }
        this.f3424i = 11;
        double d5 = Double.parseDouble(this.f3427l);
        if (!this.f3419c && (Double.isNaN(d5) || Double.isInfinite(d5))) {
            throw new c("JSON forbids NaN and infinities: " + d5 + y());
        }
        this.f3427l = null;
        this.f3424i = 0;
        int[] iArr2 = this.f3430p;
        int i6 = this.f3429n - 1;
        iArr2[i6] = iArr2[i6] + 1;
        return d5;
    }

    public int B() {
        String strL;
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            long j5 = this.f3425j;
            int i5 = (int) j5;
            if (j5 != i5) {
                throw new NumberFormatException("Expected an int but was " + this.f3425j + y());
            }
            this.f3424i = 0;
            int[] iArr = this.f3430p;
            int i6 = this.f3429n - 1;
            iArr[i6] = iArr[i6] + 1;
            return i5;
        }
        if (iE == 16) {
            this.f3427l = new String(this.f3420d, this.f3421e, this.f3426k);
            this.f3421e += this.f3426k;
        } else {
            if (iE != 8 && iE != 9 && iE != 10) {
                throw new IllegalStateException("Expected an int but was " + androidx.activity.b.t(Y()) + y());
            }
            if (iE == 10) {
                strL = S();
            } else {
                strL = L(iE == 8 ? '\'' : '\"');
            }
            this.f3427l = strL;
            try {
                int i7 = Integer.parseInt(this.f3427l);
                this.f3424i = 0;
                int[] iArr2 = this.f3430p;
                int i8 = this.f3429n - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return i7;
            } catch (NumberFormatException unused) {
            }
        }
        this.f3424i = 11;
        double d5 = Double.parseDouble(this.f3427l);
        int i9 = (int) d5;
        if (i9 != d5) {
            throw new NumberFormatException("Expected an int but was " + this.f3427l + y());
        }
        this.f3427l = null;
        this.f3424i = 0;
        int[] iArr3 = this.f3430p;
        int i10 = this.f3429n - 1;
        iArr3[i10] = iArr3[i10] + 1;
        return i9;
    }

    public long E() throws IOException {
        String strL;
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            this.f3424i = 0;
            int[] iArr = this.f3430p;
            int i5 = this.f3429n - 1;
            iArr[i5] = iArr[i5] + 1;
            return this.f3425j;
        }
        if (iE == 16) {
            this.f3427l = new String(this.f3420d, this.f3421e, this.f3426k);
            this.f3421e += this.f3426k;
        } else {
            if (iE != 8 && iE != 9 && iE != 10) {
                throw new IllegalStateException("Expected a long but was " + androidx.activity.b.t(Y()) + y());
            }
            if (iE == 10) {
                strL = S();
            } else {
                strL = L(iE == 8 ? '\'' : '\"');
            }
            this.f3427l = strL;
            try {
                long j5 = Long.parseLong(this.f3427l);
                this.f3424i = 0;
                int[] iArr2 = this.f3430p;
                int i6 = this.f3429n - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return j5;
            } catch (NumberFormatException unused) {
            }
        }
        this.f3424i = 11;
        double d5 = Double.parseDouble(this.f3427l);
        long j6 = (long) d5;
        if (j6 != d5) {
            throw new NumberFormatException("Expected a long but was " + this.f3427l + y());
        }
        this.f3427l = null;
        this.f3424i = 0;
        int[] iArr3 = this.f3430p;
        int i7 = this.f3429n - 1;
        iArr3[i7] = iArr3[i7] + 1;
        return j6;
    }

    public String F() {
        char c6;
        String strL;
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 14) {
            strL = S();
        } else {
            if (iE == 12) {
                c6 = '\'';
            } else {
                if (iE != 13) {
                    throw new IllegalStateException("Expected a name but was " + androidx.activity.b.t(Y()) + y());
                }
                c6 = '\"';
            }
            strL = L(c6);
        }
        this.f3424i = 0;
        this.o[this.f3429n - 1] = strL;
        return strL;
    }

    public void K() {
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE != 7) {
            throw new IllegalStateException("Expected null but was " + androidx.activity.b.t(Y()) + y());
        }
        this.f3424i = 0;
        int[] iArr = this.f3430p;
        int i5 = this.f3429n - 1;
        iArr[i5] = iArr[i5] + 1;
    }

    public final String L(char c6) throws c {
        StringBuilder sb = null;
        while (true) {
            int i5 = this.f3421e;
            int i6 = this.f;
            int i7 = i5;
            while (true) {
                char[] cArr = this.f3420d;
                if (i7 < i6) {
                    int i8 = i7 + 1;
                    char c7 = cArr[i7];
                    if (c7 == c6) {
                        this.f3421e = i8;
                        int i9 = (i8 - i5) - 1;
                        if (sb == null) {
                            return new String(cArr, i5, i9);
                        }
                        sb.append(cArr, i5, i9);
                        return sb.toString();
                    }
                    if (c7 == '\\') {
                        this.f3421e = i8;
                        int i10 = (i8 - i5) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i10 + 1) * 2, 16));
                        }
                        sb.append(cArr, i5, i10);
                        sb.append(a0());
                    } else {
                        if (c7 == '\n') {
                            this.f3422g++;
                            this.f3423h = i8;
                        }
                        i7 = i8;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i7 - i5) * 2, 16));
                    }
                    sb.append(cArr, i5, i7 - i5);
                    this.f3421e = i7;
                    if (!o(1)) {
                        e0("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    public String P() {
        String str;
        char c6;
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 10) {
            str = S();
        } else {
            if (iE == 8) {
                c6 = '\'';
            } else if (iE == 9) {
                c6 = '\"';
            } else if (iE == 11) {
                str = this.f3427l;
                this.f3427l = null;
            } else if (iE == 15) {
                str = Long.toString(this.f3425j);
            } else {
                if (iE != 16) {
                    throw new IllegalStateException("Expected a string but was " + androidx.activity.b.t(Y()) + y());
                }
                str = new String(this.f3420d, this.f3421e, this.f3426k);
                this.f3421e += this.f3426k;
            }
            str = L(c6);
        }
        this.f3424i = 0;
        int[] iArr = this.f3430p;
        int i5 = this.f3429n - 1;
        iArr[i5] = iArr[i5] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        d();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String S() throws c {
        char[] cArr;
        String string;
        StringBuilder sb = null;
        int i5 = 0;
        do {
            int i6 = 0;
            while (true) {
                int i7 = this.f3421e;
                int i8 = i7 + i6;
                int i9 = this.f;
                cArr = this.f3420d;
                if (i8 < i9) {
                    char c6 = cArr[i7 + i6];
                    if (c6 != '\t' && c6 != '\n' && c6 != '\f' && c6 != '\r' && c6 != ' ') {
                        if (c6 != '#') {
                            if (c6 != ',') {
                                if (c6 != '/' && c6 != '=') {
                                    if (c6 != '{' && c6 != '}' && c6 != ':') {
                                        if (c6 != ';') {
                                            switch (c6) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i6++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i6 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i6, 16));
                    }
                    sb.append(cArr, this.f3421e, i6);
                    this.f3421e += i6;
                } else if (o(i6 + 1)) {
                }
            }
            i5 = i6;
            if (sb != null) {
                string = new String(cArr, this.f3421e, i5);
            } else {
                sb.append(cArr, this.f3421e, i5);
                string = sb.toString();
            }
            this.f3421e += i5;
            return string;
        } while (o(1));
        if (sb != null) {
        }
        this.f3421e += i5;
        return string;
    }

    public int Y() {
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        switch (iE) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void Z(int i5) {
        int i6 = this.f3429n;
        int[] iArr = this.f3428m;
        if (i6 == iArr.length) {
            int i7 = i6 * 2;
            this.f3428m = Arrays.copyOf(iArr, i7);
            this.f3430p = Arrays.copyOf(this.f3430p, i7);
            this.o = (String[]) Arrays.copyOf(this.o, i7);
        }
        int[] iArr2 = this.f3428m;
        int i8 = this.f3429n;
        this.f3429n = i8 + 1;
        iArr2[i8] = i5;
    }

    public void a() {
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 3) {
            Z(1);
            this.f3430p[this.f3429n - 1] = 0;
            this.f3424i = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + androidx.activity.b.t(Y()) + y());
        }
    }

    public final char a0() throws c {
        int i5;
        int i6;
        if (this.f3421e == this.f && !o(1)) {
            e0("Unterminated escape sequence");
            throw null;
        }
        int i7 = this.f3421e;
        int i8 = i7 + 1;
        this.f3421e = i8;
        char[] cArr = this.f3420d;
        char c6 = cArr[i7];
        if (c6 == '\n') {
            this.f3422g++;
            this.f3423h = i8;
        } else if (c6 != '\"' && c6 != '\'' && c6 != '/' && c6 != '\\') {
            if (c6 == 'b') {
                return '\b';
            }
            if (c6 == 'f') {
                return '\f';
            }
            if (c6 == 'n') {
                return '\n';
            }
            if (c6 == 'r') {
                return '\r';
            }
            if (c6 == 't') {
                return '\t';
            }
            if (c6 != 'u') {
                e0("Invalid escape sequence");
                throw null;
            }
            if (i8 + 4 > this.f && !o(4)) {
                e0("Unterminated escape sequence");
                throw null;
            }
            int i9 = this.f3421e;
            int i10 = i9 + 4;
            char c7 = 0;
            while (i9 < i10) {
                char c8 = cArr[i9];
                char c9 = (char) (c7 << 4);
                if (c8 < '0' || c8 > '9') {
                    if (c8 >= 'a' && c8 <= 'f') {
                        i5 = c8 - 'a';
                    } else {
                        if (c8 < 'A' || c8 > 'F') {
                            throw new NumberFormatException("\\u".concat(new String(cArr, this.f3421e, 4)));
                        }
                        i5 = c8 - 'A';
                    }
                    i6 = i5 + 10;
                } else {
                    i6 = c8 - '0';
                }
                c7 = (char) (i6 + c9);
                i9++;
            }
            this.f3421e += 4;
            return c7;
        }
        return c6;
    }

    public void b() {
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 1) {
            Z(3);
            this.f3424i = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + androidx.activity.b.t(Y()) + y());
        }
    }

    public final void b0(char c6) throws c {
        while (true) {
            int i5 = this.f3421e;
            int i6 = this.f;
            while (true) {
                if (i5 < i6) {
                    int i7 = i5 + 1;
                    char c7 = this.f3420d[i5];
                    if (c7 == c6) {
                        this.f3421e = i7;
                        return;
                    }
                    if (c7 == '\\') {
                        this.f3421e = i7;
                        a0();
                        break;
                    } else {
                        if (c7 == '\n') {
                            this.f3422g++;
                            this.f3423h = i7;
                        }
                        i5 = i7;
                    }
                } else {
                    this.f3421e = i5;
                    if (!o(1)) {
                        e0("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    public final void c0() {
        char c6;
        do {
            if (this.f3421e >= this.f && !o(1)) {
                return;
            }
            int i5 = this.f3421e;
            int i6 = i5 + 1;
            this.f3421e = i6;
            c6 = this.f3420d[i5];
            if (c6 == '\n') {
                this.f3422g++;
                this.f3423h = i6;
                return;
            }
        } while (c6 != '\r');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3424i = 0;
        this.f3428m[0] = 8;
        this.f3429n = 1;
        this.f3418a.close();
    }

    public final void d() throws c {
        if (this.f3419c) {
            return;
        }
        e0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0099, code lost:
    
        d();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x0093. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d0() throws IOException {
        char c6;
        int i5 = 0;
        do {
            int iE = this.f3424i;
            if (iE == 0) {
                iE = e();
            }
            if (iE == 3) {
                Z(1);
            } else if (iE == 1) {
                Z(3);
            } else {
                if (iE == 4 || iE == 2) {
                    this.f3429n--;
                    i5--;
                } else if (iE == 14 || iE == 10) {
                    do {
                        int i6 = 0;
                        while (true) {
                            int i7 = this.f3421e + i6;
                            if (i7 < this.f) {
                                char c7 = this.f3420d[i7];
                                if (c7 != '\t' && c7 != '\n' && c7 != '\f' && c7 != '\r' && c7 != ' ') {
                                    if (c7 != '#') {
                                        if (c7 != ',') {
                                            if (c7 != '/' && c7 != '=') {
                                                if (c7 != '{' && c7 != '}' && c7 != ':') {
                                                    if (c7 != ';') {
                                                        switch (c7) {
                                                            case '[':
                                                            case ']':
                                                                break;
                                                            case '\\':
                                                                break;
                                                            default:
                                                                i6++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                this.f3421e = i7;
                            }
                        }
                        this.f3421e += i6;
                    } while (o(1));
                } else {
                    if (iE == 8 || iE == 12) {
                        c6 = '\'';
                    } else if (iE == 9 || iE == 13) {
                        c6 = '\"';
                    } else if (iE == 16) {
                        this.f3421e += this.f3426k;
                    }
                    b0(c6);
                }
                this.f3424i = 0;
            }
            i5++;
            this.f3424i = 0;
        } while (i5 != 0);
        int[] iArr = this.f3430p;
        int i8 = this.f3429n;
        int i9 = i8 - 1;
        iArr[i9] = iArr[i9] + 1;
        this.o[i8 - 1] = "null";
    }

    public final void e0(String str) throws c {
        throw new c(str + y());
    }

    public void h() {
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + androidx.activity.b.t(Y()) + y());
        }
        int i5 = this.f3429n - 1;
        this.f3429n = i5;
        int[] iArr = this.f3430p;
        int i6 = i5 - 1;
        iArr[i6] = iArr[i6] + 1;
        this.f3424i = 0;
    }

    public void k() {
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + androidx.activity.b.t(Y()) + y());
        }
        int i5 = this.f3429n - 1;
        this.f3429n = i5;
        this.o[i5] = null;
        int[] iArr = this.f3430p;
        int i6 = i5 - 1;
        iArr[i6] = iArr[i6] + 1;
        this.f3424i = 0;
    }

    public final boolean o(int i5) throws IOException {
        int i6;
        int i7;
        int i8 = this.f3423h;
        int i9 = this.f3421e;
        this.f3423h = i8 - i9;
        int i10 = this.f;
        char[] cArr = this.f3420d;
        if (i10 != i9) {
            int i11 = i10 - i9;
            this.f = i11;
            System.arraycopy(cArr, i9, cArr, 0, i11);
        } else {
            this.f = 0;
        }
        this.f3421e = 0;
        do {
            int i12 = this.f;
            int i13 = this.f3418a.read(cArr, i12, cArr.length - i12);
            if (i13 == -1) {
                return false;
            }
            i6 = this.f + i13;
            this.f = i6;
            if (this.f3422g == 0 && (i7 = this.f3423h) == 0 && i6 > 0 && cArr[0] == 65279) {
                this.f3421e++;
                this.f3423h = i7 + 1;
                i5++;
            }
        } while (i6 < i5);
        return true;
    }

    public String r() {
        StringBuilder sb = new StringBuilder("$");
        int i5 = this.f3429n;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = this.f3428m[i6];
            if (i7 == 1 || i7 == 2) {
                sb.append('[');
                sb.append(this.f3430p[i6]);
                sb.append(']');
            } else if (i7 == 3 || i7 == 4 || i7 == 5) {
                sb.append('.');
                String str = this.o[i6];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public String toString() {
        return getClass().getSimpleName() + y();
    }

    public boolean u() throws IOException {
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        return (iE == 2 || iE == 4) ? false : true;
    }

    public final boolean v(char c6) throws c {
        if (c6 == '\t' || c6 == '\n' || c6 == '\f' || c6 == '\r' || c6 == ' ') {
            return false;
        }
        if (c6 != '#') {
            if (c6 == ',') {
                return false;
            }
            if (c6 != '/' && c6 != '=') {
                if (c6 == '{' || c6 == '}' || c6 == ':') {
                    return false;
                }
                if (c6 != ';') {
                    switch (c6) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        d();
        return false;
    }

    public final String y() {
        return " at line " + (this.f3422g + 1) + " column " + ((this.f3421e - this.f3423h) + 1) + " path " + r();
    }

    public boolean z() {
        int iE = this.f3424i;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 5) {
            this.f3424i = 0;
            int[] iArr = this.f3430p;
            int i5 = this.f3429n - 1;
            iArr[i5] = iArr[i5] + 1;
            return true;
        }
        if (iE != 6) {
            throw new IllegalStateException("Expected a boolean but was " + androidx.activity.b.t(Y()) + y());
        }
        this.f3424i = 0;
        int[] iArr2 = this.f3430p;
        int i6 = this.f3429n - 1;
        iArr2[i6] = iArr2[i6] + 1;
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r0 != '/') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        r9.f3421e = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        if (r3 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        r9.f3421e = r3 - 1;
        r1 = o(2);
        r9.f3421e++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        if (r1 != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        d();
        r1 = r9.f3421e;
        r3 = r4[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (r3 == '*') goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0074, code lost:
    
        if (r3 == '/') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        r9.f3421e = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007c, code lost:
    
        r9.f3421e = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0086, code lost:
    
        if ((r9.f3421e + 2) <= r9.f) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        if (o(2) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
    
        r0 = r9.f3421e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0095, code lost:
    
        if (r4[r0] != '\n') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0097, code lost:
    
        r9.f3422g++;
        r9.f3423h = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
    
        if (r3 >= 2) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ae, code lost:
    
        if (r4[r9.f3421e + r3] == "*\/".charAt(r3)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b0, code lost:
    
        r9.f3421e++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b6, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b9, code lost:
    
        if (r2 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c0, code lost:
    
        e0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c6, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c7, code lost:
    
        r9.f3421e = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cb, code lost:
    
        if (r0 != '#') goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cd, code lost:
    
        d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d5, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int J(boolean z5) throws IOException {
        while (true) {
            int i5 = this.f3421e;
            while (true) {
                int i6 = this.f;
                while (true) {
                    boolean z6 = true;
                    if (i5 == i6) {
                        this.f3421e = i5;
                        if (!o(1)) {
                            if (!z5) {
                                return -1;
                            }
                            throw new EOFException("End of input" + y());
                        }
                        i5 = this.f3421e;
                        i6 = this.f;
                    }
                    int i7 = i5 + 1;
                    char[] cArr = this.f3420d;
                    char c6 = cArr[i5];
                    if (c6 != '\n') {
                        if (c6 != ' ' && c6 != '\r' && c6 != '\t') {
                            break;
                        }
                    } else {
                        this.f3422g++;
                        this.f3423h = i7;
                    }
                    i5 = i7;
                }
                i5 = this.f3421e + 2;
            }
            c0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0201, code lost:
    
        if (v(r1) != false) goto L199;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x026d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e() throws IOException {
        int i5;
        int iJ;
        int iJ2;
        int i6;
        String str;
        String str2;
        int i7;
        char c6;
        char c7;
        long j5;
        int i8;
        int[] iArr = this.f3428m;
        int i9 = this.f3429n;
        int i10 = iArr[i9 - 1];
        char[] cArr = this.f3420d;
        boolean z5 = true;
        if (i10 == 1) {
            iArr[i9 - 1] = 2;
        } else {
            if (i10 != 2) {
                if (i10 == 3 || i10 == 5) {
                    iArr[i9 - 1] = 4;
                    if (i10 == 5 && (iJ = J(true)) != 44) {
                        if (iJ != 59) {
                            if (iJ == 125) {
                                this.f3424i = 2;
                                return 2;
                            }
                            e0("Unterminated object");
                            throw null;
                        }
                        d();
                    }
                    int iJ3 = J(true);
                    if (iJ3 == 34) {
                        i5 = 13;
                    } else if (iJ3 == 39) {
                        d();
                        i5 = 12;
                    } else {
                        if (iJ3 == 125) {
                            if (i10 != 5) {
                                this.f3424i = 2;
                                return 2;
                            }
                            e0("Expected name");
                            throw null;
                        }
                        d();
                        this.f3421e--;
                        if (!v((char) iJ3)) {
                            e0("Expected name");
                            throw null;
                        }
                        i5 = 14;
                    }
                } else if (i10 == 4) {
                    iArr[i9 - 1] = 5;
                    int iJ4 = J(true);
                    if (iJ4 != 58) {
                        if (iJ4 != 61) {
                            e0("Expected ':'");
                            throw null;
                        }
                        d();
                        if (this.f3421e < this.f || o(1)) {
                            int i11 = this.f3421e;
                            if (cArr[i11] == '>') {
                                this.f3421e = i11 + 1;
                            }
                        }
                    }
                } else if (i10 == 6) {
                    if (this.f3419c) {
                        J(true);
                        int i12 = this.f3421e - 1;
                        this.f3421e = i12;
                        char[] cArr2 = f3417q;
                        if (i12 + cArr2.length <= this.f || o(cArr2.length)) {
                            int i13 = 0;
                            while (true) {
                                if (i13 >= cArr2.length) {
                                    this.f3421e += cArr2.length;
                                    break;
                                }
                                if (cArr[this.f3421e + i13] != cArr2[i13]) {
                                    break;
                                }
                                i13++;
                            }
                        }
                    }
                    this.f3428m[this.f3429n - 1] = 7;
                } else if (i10 != 7) {
                    if (i10 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                    iJ2 = J(true);
                    if (iJ2 == 34) {
                    }
                } else if (J(false) == -1) {
                    i5 = 17;
                } else {
                    d();
                    this.f3421e--;
                    iJ2 = J(true);
                    if (iJ2 == 34) {
                        i5 = 9;
                    } else if (iJ2 != 39) {
                        if (iJ2 == 44 || iJ2 == 59) {
                            i6 = 1;
                        } else if (iJ2 == 91) {
                            i5 = 3;
                        } else if (iJ2 == 93) {
                            i6 = 1;
                            if (i10 == 1) {
                                i5 = 4;
                            }
                        } else {
                            if (iJ2 == 123) {
                                this.f3424i = 1;
                                return 1;
                            }
                            int i14 = this.f3421e - 1;
                            this.f3421e = i14;
                            char c8 = cArr[i14];
                            if (c8 == 't' || c8 == 'T') {
                                str = "true";
                                str2 = "TRUE";
                                i7 = 5;
                            } else if (c8 == 'f' || c8 == 'F') {
                                str = "false";
                                str2 = "FALSE";
                                i7 = 6;
                            } else {
                                if (c8 == 'n' || c8 == 'N') {
                                    str = "null";
                                    str2 = "NULL";
                                    i7 = 7;
                                }
                                i7 = 0;
                                if (i7 == 0) {
                                    return i7;
                                }
                                int i15 = this.f3421e;
                                int i16 = this.f;
                                long j6 = 0;
                                long j7 = 0;
                                int i17 = 0;
                                char c9 = 0;
                                boolean z6 = false;
                                boolean z7 = true;
                                while (true) {
                                    if (i15 + i17 == i16) {
                                        if (i17 == cArr.length) {
                                            break;
                                        }
                                        if (!o(i17 + 1)) {
                                            break;
                                        }
                                        int i18 = this.f3421e;
                                        i16 = this.f;
                                        i15 = i18;
                                        c7 = cArr[i15 + i17];
                                        if (c7 == '+') {
                                        }
                                    } else {
                                        c7 = cArr[i15 + i17];
                                        if (c7 == '+') {
                                            if (c7 == 'E' || c7 == 'e') {
                                                j5 = j6;
                                                if (c9 != 2 && c9 != 4) {
                                                    break;
                                                }
                                                c9 = 5;
                                                i17++;
                                                j6 = j5;
                                                z5 = true;
                                            } else if (c7 == '-') {
                                                j5 = j6;
                                                if (c9 == 0) {
                                                    c9 = 1;
                                                    z6 = true;
                                                    i17++;
                                                    j6 = j5;
                                                    z5 = true;
                                                } else {
                                                    if (c9 != 5) {
                                                        break;
                                                    }
                                                    c9 = 6;
                                                    i17++;
                                                    j6 = j5;
                                                    z5 = true;
                                                }
                                            } else if (c7 == '.') {
                                                j5 = j6;
                                                if (c9 != 2) {
                                                    break;
                                                }
                                                c9 = 3;
                                                i17++;
                                                j6 = j5;
                                                z5 = true;
                                            } else {
                                                if (c7 < '0' || c7 > '9') {
                                                    break;
                                                }
                                                if (c9 == z5 || c9 == 0) {
                                                    j7 = -(c7 - '0');
                                                    c9 = 2;
                                                } else if (c9 == 2) {
                                                    if (j7 == j6) {
                                                        break;
                                                    }
                                                    long j8 = (10 * j7) - ((long) (c7 - '0'));
                                                    z7 = (j7 > -922337203685477580L || (j7 == -922337203685477580L && j8 < j7)) & z7;
                                                    j7 = j8;
                                                } else if (c9 == 3) {
                                                    c9 = 4;
                                                } else if (c9 == 5 || c9 == 6) {
                                                    c9 = 7;
                                                }
                                                j5 = 0;
                                                i17++;
                                                j6 = j5;
                                                z5 = true;
                                            }
                                            if (i8 != 0) {
                                                return i8;
                                            }
                                            if (!v(cArr[this.f3421e])) {
                                                e0("Expected value");
                                                throw null;
                                            }
                                            d();
                                            i5 = 10;
                                        } else {
                                            j5 = j6;
                                            if (c9 != 5) {
                                                break;
                                            }
                                            c9 = 6;
                                            i17++;
                                            j6 = j5;
                                            z5 = true;
                                        }
                                    }
                                }
                                if (c9 == 2 && z7 && ((j7 != Long.MIN_VALUE || z6) && (j7 != 0 || !z6))) {
                                    if (!z6) {
                                        j7 = -j7;
                                    }
                                    this.f3425j = j7;
                                    this.f3421e += i17;
                                    i8 = 15;
                                } else {
                                    if (c9 == 2 || c9 == 4 || c9 == 7) {
                                        this.f3426k = i17;
                                        i8 = 16;
                                    }
                                    i8 = 0;
                                    if (i8 != 0) {
                                    }
                                }
                                this.f3424i = i8;
                                if (i8 != 0) {
                                }
                            }
                            int length = str.length();
                            int i19 = 1;
                            while (true) {
                                if (i19 < length) {
                                    if ((this.f3421e + i19 >= this.f && !o(i19 + 1)) || ((c6 = cArr[this.f3421e + i19]) != str.charAt(i19) && c6 != str2.charAt(i19))) {
                                        break;
                                    }
                                    i19++;
                                } else {
                                    if ((this.f3421e + length < this.f || o(length + 1)) && v(cArr[this.f3421e + length])) {
                                        break;
                                    }
                                    this.f3421e += length;
                                    this.f3424i = i7;
                                }
                            }
                            i7 = 0;
                            if (i7 == 0) {
                            }
                        }
                        if (i10 != i6 && i10 != 2) {
                            e0("Unexpected value");
                            throw null;
                        }
                        d();
                        this.f3421e -= i6;
                        i5 = 7;
                    } else {
                        d();
                        i5 = 8;
                    }
                }
                this.f3424i = i5;
                return i5;
            }
            int iJ5 = J(true);
            if (iJ5 != 44) {
                if (iJ5 != 59) {
                    if (iJ5 == 93) {
                        this.f3424i = 4;
                        return 4;
                    }
                    e0("Unterminated array");
                    throw null;
                }
                d();
            }
        }
        iJ2 = J(true);
        if (iJ2 == 34) {
        }
        this.f3424i = i5;
        return i5;
    }
}
