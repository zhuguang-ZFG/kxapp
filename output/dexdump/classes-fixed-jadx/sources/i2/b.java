package i2;

import com.kvenjoy.kdraw.R;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b implements Closeable, Flushable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f3431j = new String[128];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f3432k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Writer f3433a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f3434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3436e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3439i;

    static {
        for (int i5 = 0; i5 <= 31; i5++) {
            f3431j[i5] = String.format("\\u%04x", Integer.valueOf(i5));
        }
        String[] strArr = f3431j;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f3432k = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public void A(Boolean bool) throws IOException {
        if (bool == null) {
            u();
            return;
        }
        J();
        a();
        this.f3433a.write(bool.booleanValue() ? "true" : "false");
    }

    public void B(Number number) throws IOException {
        if (number == null) {
            u();
            return;
        }
        J();
        String string = number.toString();
        if (this.f || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            a();
            this.f3433a.append((CharSequence) string);
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
    }

    public void E(String str) throws IOException {
        if (str == null) {
            u();
            return;
        }
        J();
        a();
        y(str);
    }

    public void F(boolean z5) throws IOException {
        J();
        a();
        this.f3433a.write(z5 ? "true" : "false");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3433a.close();
        int i5 = this.f3435d;
        if (i5 > 1 || (i5 == 1 && this.f3434c[i5 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f3435d = 0;
    }

    public final void e(int i5, int i6, char c6) throws IOException {
        int iV = v();
        if (iV != i6 && iV != i5) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f3438h != null) {
            throw new IllegalStateException("Dangling name: " + this.f3438h);
        }
        this.f3435d--;
        if (iV == i6) {
            r();
        }
        this.f3433a.write(c6);
    }

    public void flush() throws IOException {
        if (this.f3435d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f3433a.flush();
    }

    public void h() throws IOException {
        e(1, 2, ']');
    }

    public void k() throws IOException {
        e(3, 5, '}');
    }

    public void o(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f3438h != null) {
            throw new IllegalStateException();
        }
        if (this.f3435d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f3438h = str;
    }

    public final void r() {
    }

    public b u() throws IOException {
        if (this.f3438h != null) {
            if (!this.f3439i) {
                this.f3438h = null;
                return this;
            }
            J();
        }
        a();
        this.f3433a.write("null");
        return this;
    }

    public final int v() {
        int i5 = this.f3435d;
        if (i5 != 0) {
            return this.f3434c[i5 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(String str) throws IOException {
        String str2;
        String[] strArr = this.f3437g ? f3432k : f3431j;
        Writer writer = this.f3433a;
        writer.write(34);
        int length = str.length();
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i5 < i6) {
                        writer.write(str, i5, i6 - i5);
                    }
                    writer.write(str2);
                    i5 = i6 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i5 < i6) {
                }
                writer.write(str2);
                i5 = i6 + 1;
            }
        }
        if (i5 < length) {
            writer.write(str, i5, length - i5);
        }
        writer.write(34);
    }

    public void z(long j5) throws IOException {
        J();
        a();
        this.f3433a.write(Long.toString(j5));
    }

    public final void J() throws IOException {
        if (this.f3438h != null) {
            int iV = v();
            if (iV == 5) {
                this.f3433a.write(44);
            } else if (iV != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            r();
            this.f3434c[this.f3435d - 1] = 4;
            y(this.f3438h);
            this.f3438h = null;
        }
    }

    public b(Writer writer) {
        int[] iArr = new int[32];
        this.f3434c = iArr;
        this.f3435d = 0;
        if (iArr.length == 0) {
            this.f3434c = Arrays.copyOf(iArr, 0 * 2);
        }
        int[] iArr2 = this.f3434c;
        int i5 = this.f3435d;
        this.f3435d = i5 + 1;
        iArr2[i5] = 6;
        this.f3436e = ":";
        this.f3439i = true;
        if (writer != null) {
            this.f3433a = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    public final void a() throws IOException {
        int iV = v();
        if (iV != 1) {
            Writer writer = this.f3433a;
            if (iV != 2) {
                if (iV != 4) {
                    if (iV != 6) {
                        if (iV == 7) {
                            if (!this.f) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    this.f3434c[this.f3435d - 1] = 7;
                    return;
                }
                writer.append((CharSequence) this.f3436e);
                this.f3434c[this.f3435d - 1] = 5;
                return;
            }
            writer.append(',');
        } else {
            this.f3434c[this.f3435d - 1] = 2;
        }
        r();
    }

    public void b() throws IOException {
        J();
        a();
        int i5 = this.f3435d;
        int[] iArr = this.f3434c;
        if (i5 == iArr.length) {
            this.f3434c = Arrays.copyOf(iArr, i5 * 2);
        }
        int[] iArr2 = this.f3434c;
        int i6 = this.f3435d;
        this.f3435d = i6 + 1;
        iArr2[i6] = 1;
        this.f3433a.write(91);
    }

    public void d() throws IOException {
        J();
        a();
        int i5 = this.f3435d;
        int[] iArr = this.f3434c;
        if (i5 == iArr.length) {
            this.f3434c = Arrays.copyOf(iArr, i5 * 2);
        }
        int[] iArr2 = this.f3434c;
        int i6 = this.f3435d;
        this.f3435d = i6 + 1;
        iArr2[i6] = 3;
        this.f3433a.write(R.styleable.AppCompatTheme_windowFixedWidthMinor);
    }
}
