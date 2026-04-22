package b5;

import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends OutputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f1919g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1920a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f1923e;
    public int f;

    public a() {
        synchronized (this) {
            a(1024);
        }
    }

    public final void a(int i5) {
        int length;
        int i6 = this.f1921c;
        ArrayList arrayList = this.f1920a;
        if (i6 < arrayList.size() - 1) {
            this.f1922d += this.f1923e.length;
            int i7 = this.f1921c + 1;
            this.f1921c = i7;
            this.f1923e = (byte[]) arrayList.get(i7);
            return;
        }
        byte[] bArr = this.f1923e;
        if (bArr == null) {
            length = 0;
        } else {
            i5 = Math.max(bArr.length << 1, i5 - this.f1922d);
            length = this.f1922d + this.f1923e.length;
        }
        this.f1922d = length;
        this.f1921c++;
        byte[] bArr2 = new byte[i5];
        this.f1923e = bArr2;
        arrayList.add(bArr2);
    }

    public final synchronized byte[] b() {
        int i5 = this.f;
        if (i5 == 0) {
            return f1919g;
        }
        byte[] bArr = new byte[i5];
        int i6 = 0;
        for (byte[] bArr2 : this.f1920a) {
            int iMin = Math.min(bArr2.length, i5);
            System.arraycopy(bArr2, 0, bArr, i6, iMin);
            i6 += iMin;
            i5 -= iMin;
            if (i5 == 0) {
                break;
            }
        }
        return bArr;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Deprecated
    public final String toString() {
        return new String(b(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i5) {
        int i6 = this.f;
        int i7 = i6 - this.f1922d;
        if (i7 == this.f1923e.length) {
            a(i6 + 1);
            i7 = 0;
        }
        this.f1923e[i7] = (byte) i5;
        this.f++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        int i7;
        if (i5 < 0 || i5 > bArr.length || i6 < 0 || (i7 = i5 + i6) > bArr.length || i7 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i6 == 0) {
            return;
        }
        synchronized (this) {
            int i8 = this.f;
            int i9 = i8 + i6;
            int i10 = i8 - this.f1922d;
            while (i6 > 0) {
                int iMin = Math.min(i6, this.f1923e.length - i10);
                System.arraycopy(bArr, i7 - i6, this.f1923e, i10, iMin);
                i6 -= iMin;
                if (i6 > 0) {
                    a(i9);
                    i10 = 0;
                }
            }
            this.f = i9;
        }
    }
}
