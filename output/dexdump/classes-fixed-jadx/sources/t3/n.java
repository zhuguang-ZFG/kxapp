package t3;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n implements u3.e, u3.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f5007g = {13, 10};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f5008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a4.a f5009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharsetEncoder f5011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OutputStream f5012e;
    public ByteBuffer f;

    public n(c.a aVar, int i5, int i6, CharsetEncoder charsetEncoder) {
        c.a.e0(i5, "Buffer size");
        this.f5008a = aVar;
        this.f5009b = new a4.a(i5);
        this.f5010c = i6 < 0 ? 0 : i6;
        this.f5011d = charsetEncoder;
    }

    public final void d(CoderResult coderResult) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f.flip();
        while (this.f.hasRemaining()) {
            write(this.f.get());
        }
        this.f.compact();
    }

    public final void e(CharBuffer charBuffer) throws IOException {
        if (charBuffer.hasRemaining()) {
            if (this.f == null) {
                this.f = ByteBuffer.allocate(1024);
            }
            CharsetEncoder charsetEncoder = this.f5011d;
            charsetEncoder.reset();
            while (charBuffer.hasRemaining()) {
                d(charsetEncoder.encode(charBuffer, this.f, true));
            }
            d(charsetEncoder.flush(this.f));
            this.f.clear();
        }
    }

    @Override // u3.a
    public final int length() {
        return this.f5009b.f67c;
    }

    @Override // u3.e
    public final void write(int i5) throws IOException {
        if (this.f5010c <= 0) {
            c();
            this.f5012e.write(i5);
            return;
        }
        a4.a aVar = this.f5009b;
        if (aVar.f67c == aVar.f66a.length) {
            c();
        }
        int i6 = aVar.f67c + 1;
        if (i6 > aVar.f66a.length) {
            aVar.b(i6);
        }
        aVar.f66a[aVar.f67c] = (byte) i5;
        aVar.f67c = i6;
    }

    @Override // u3.e
    public final void a(String str) throws IOException {
        if (str == null) {
            return;
        }
        if (str.length() > 0) {
            if (this.f5011d == null) {
                for (int i5 = 0; i5 < str.length(); i5++) {
                    write(str.charAt(i5));
                }
            } else {
                e(CharBuffer.wrap(str));
            }
        }
        write(f5007g, 0, 2);
    }

    @Override // u3.e
    public final void b(a4.b bVar) throws IOException {
        char[] cArr;
        int i5;
        if (bVar == null) {
            return;
        }
        if (this.f5011d == null) {
            int i6 = bVar.f69c;
            int i7 = 0;
            while (i6 > 0) {
                a4.a aVar = this.f5009b;
                int iMin = Math.min(aVar.f66a.length - aVar.f67c, i6);
                if (iMin > 0 && (cArr = bVar.f68a) != null) {
                    if (i7 < 0 || i7 > cArr.length || iMin < 0 || (i5 = i7 + iMin) < 0 || i5 > cArr.length) {
                        throw new IndexOutOfBoundsException("off: " + i7 + " len: " + iMin + " b.length: " + cArr.length);
                    }
                    if (iMin != 0) {
                        int i8 = aVar.f67c;
                        int i9 = iMin + i8;
                        if (i9 > aVar.f66a.length) {
                            aVar.b(i9);
                        }
                        int i10 = i7;
                        while (i8 < i9) {
                            aVar.f66a[i8] = (byte) cArr[i10];
                            i10++;
                            i8++;
                        }
                        aVar.f67c = i9;
                    }
                }
                if (aVar.f67c == aVar.f66a.length) {
                    c();
                }
                i7 += iMin;
                i6 -= iMin;
            }
        } else {
            e(CharBuffer.wrap(bVar.f68a, 0, bVar.f69c));
        }
        write(f5007g, 0, 2);
    }

    public final void c() throws IOException {
        a4.a aVar = this.f5009b;
        int i5 = aVar.f67c;
        if (i5 > 0) {
            byte[] bArr = aVar.f66a;
            c.a.a0(this.f5012e, "Output stream");
            this.f5012e.write(bArr, 0, i5);
            aVar.f67c = 0;
            this.f5008a.getClass();
        }
    }

    @Override // u3.e
    public final void flush() throws IOException {
        c();
        OutputStream outputStream = this.f5012e;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    @Override // u3.e
    public final void write(byte[] bArr, int i5, int i6) throws IOException {
        if (bArr == null) {
            return;
        }
        if (i6 <= this.f5010c) {
            a4.a aVar = this.f5009b;
            byte[] bArr2 = aVar.f66a;
            if (i6 <= bArr2.length) {
                if (i6 > bArr2.length - aVar.f67c) {
                    c();
                }
                aVar.a(i5, i6, bArr);
                return;
            }
        }
        c();
        c.a.a0(this.f5012e, "Output stream");
        this.f5012e.write(bArr, i5, i6);
        this.f5008a.getClass();
    }
}
