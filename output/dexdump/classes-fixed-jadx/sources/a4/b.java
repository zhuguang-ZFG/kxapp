package a4;

import java.io.Serializable;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements CharSequence, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f68a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69c;

    public b(int i5) {
        c.a.X(i5, "Buffer capacity");
        this.f68a = new char[i5];
    }

    public final void a(char c6) {
        int i5 = this.f69c + 1;
        if (i5 > this.f68a.length) {
            f(i5);
        }
        this.f68a[this.f69c] = c6;
        this.f69c = i5;
    }

    public final void b(int i5, int i6, byte[] bArr) {
        int i7;
        if (bArr == null) {
            return;
        }
        if (i5 < 0 || i5 > bArr.length || i6 < 0 || (i7 = i5 + i6) < 0 || i7 > bArr.length) {
            throw new IndexOutOfBoundsException("off: " + i5 + " len: " + i6 + " b.length: " + bArr.length);
        }
        if (i6 == 0) {
            return;
        }
        int i8 = this.f69c;
        int i9 = i6 + i8;
        if (i9 > this.f68a.length) {
            f(i9);
        }
        while (i8 < i9) {
            this.f68a[i8] = (char) (bArr[i5] & 255);
            i5++;
            i8++;
        }
        this.f69c = i9;
    }

    public final void c(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i5 = this.f69c + length;
        if (i5 > this.f68a.length) {
            f(i5);
        }
        str.getChars(0, length, this.f68a, this.f69c);
        this.f69c = i5;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i5) {
        return this.f68a[i5];
    }

    public final void d(char[] cArr, int i5, int i6) {
        int i7;
        if (cArr == null) {
            return;
        }
        if (i5 < 0 || i5 > cArr.length || i6 < 0 || (i7 = i5 + i6) < 0 || i7 > cArr.length) {
            throw new IndexOutOfBoundsException("off: " + i5 + " len: " + i6 + " b.length: " + cArr.length);
        }
        if (i6 == 0) {
            return;
        }
        int i8 = this.f69c + i6;
        if (i8 > this.f68a.length) {
            f(i8);
        }
        System.arraycopy(cArr, i5, this.f68a, this.f69c, i6);
        this.f69c = i8;
    }

    public final void e(int i5) {
        if (i5 <= 0) {
            return;
        }
        int length = this.f68a.length;
        int i6 = this.f69c;
        if (i5 > length - i6) {
            f(i6 + i5);
        }
    }

    public final void f(int i5) {
        char[] cArr = new char[Math.max(this.f68a.length << 1, i5)];
        System.arraycopy(this.f68a, 0, cArr, 0, this.f69c);
        this.f68a = cArr;
    }

    public final int g(int i5, int i6, int i7) {
        if (i6 < 0) {
            i6 = 0;
        }
        int i8 = this.f69c;
        if (i7 > i8) {
            i7 = i8;
        }
        if (i6 > i7) {
            return -1;
        }
        while (i6 < i7) {
            if (this.f68a[i6] == i5) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f69c;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return new String(this.f68a, 0, this.f69c);
    }

    public final String h(int i5, int i6) {
        if (i5 < 0) {
            throw new IndexOutOfBoundsException(androidx.activity.b.i("Negative beginIndex: ", i5));
        }
        if (i6 > this.f69c) {
            throw new IndexOutOfBoundsException("endIndex: " + i6 + " > length: " + this.f69c);
        }
        if (i5 <= i6) {
            return new String(this.f68a, i5, i6 - i5);
        }
        throw new IndexOutOfBoundsException("beginIndex: " + i5 + " > endIndex: " + i6);
    }

    public final String i(int i5, int i6) {
        if (i5 < 0) {
            throw new IndexOutOfBoundsException(androidx.activity.b.i("Negative beginIndex: ", i5));
        }
        if (i6 > this.f69c) {
            throw new IndexOutOfBoundsException("endIndex: " + i6 + " > length: " + this.f69c);
        }
        if (i5 > i6) {
            throw new IndexOutOfBoundsException("beginIndex: " + i5 + " > endIndex: " + i6);
        }
        while (i5 < i6 && y3.b.a(this.f68a[i5])) {
            i5++;
        }
        while (i6 > i5 && y3.b.a(this.f68a[i6 - 1])) {
            i6--;
        }
        return new String(this.f68a, i5, i6 - i5);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i5, int i6) {
        if (i5 < 0) {
            throw new IndexOutOfBoundsException(androidx.activity.b.i("Negative beginIndex: ", i5));
        }
        if (i6 > this.f69c) {
            throw new IndexOutOfBoundsException("endIndex: " + i6 + " > length: " + this.f69c);
        }
        if (i5 <= i6) {
            return CharBuffer.wrap(this.f68a, i5, i6);
        }
        throw new IndexOutOfBoundsException("beginIndex: " + i5 + " > endIndex: " + i6);
    }
}
