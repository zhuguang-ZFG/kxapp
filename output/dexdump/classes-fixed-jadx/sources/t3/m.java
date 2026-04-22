package t3;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import t2.w;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m implements u3.d, u3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a4.a f5000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c3.c f5002e;
    public final CharsetDecoder f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputStream f5003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharBuffer f5006j;

    public m(c.a aVar, int i5, c3.c cVar, CharsetDecoder charsetDecoder) {
        c.a.e0(i5, "Buffer size");
        this.f4998a = aVar;
        this.f4999b = new byte[i5];
        this.f5004h = 0;
        this.f5005i = 0;
        this.f5001d = 512;
        this.f5002e = cVar;
        this.f5000c = new a4.a(i5);
        this.f = charsetDecoder;
    }

    public final int b(a4.b bVar, ByteBuffer byteBuffer) {
        int iD = 0;
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.f5006j == null) {
            this.f5006j = CharBuffer.allocate(1024);
        }
        CharsetDecoder charsetDecoder = this.f;
        charsetDecoder.reset();
        while (byteBuffer.hasRemaining()) {
            iD += d(charsetDecoder.decode(byteBuffer, this.f5006j, true), bVar);
        }
        int iD2 = d(charsetDecoder.flush(this.f5006j), bVar) + iD;
        this.f5006j.clear();
        return iD2;
    }

    public final int d(CoderResult coderResult, a4.b bVar) throws CharacterCodingException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.f5006j.flip();
        int iRemaining = this.f5006j.remaining();
        while (this.f5006j.hasRemaining()) {
            bVar.a(this.f5006j.get());
        }
        this.f5006j.compact();
        return iRemaining;
    }

    public final boolean e() {
        return this.f5004h < this.f5005i;
    }

    @Override // u3.a
    public final int length() {
        return this.f5005i - this.f5004h;
    }

    @Override // u3.d
    public final int read() {
        while (!e()) {
            if (c() == -1) {
                return -1;
            }
        }
        int i5 = this.f5004h;
        this.f5004h = i5 + 1;
        return this.f4999b[i5] & 255;
    }

    @Override // u3.d
    public final int read(byte[] bArr, int i5, int i6) throws IOException {
        if (bArr == null) {
            return 0;
        }
        if (!e()) {
            if (i6 > this.f5001d) {
                c.a.a0(this.f5003g, "Input stream");
                int i7 = this.f5003g.read(bArr, i5, i6);
                if (i7 > 0) {
                    this.f4998a.getClass();
                }
                return i7;
            }
            while (!e()) {
                if (c() == -1) {
                    return -1;
                }
            }
        }
        int iMin = Math.min(i6, this.f5005i - this.f5004h);
        System.arraycopy(this.f4999b, this.f5004h, bArr, i5, iMin);
        this.f5004h += iMin;
        return iMin;
    }

    @Override // u3.d
    public final int a(a4.b bVar) throws IOException {
        int i5;
        byte[] bArr;
        c.a.Z(bVar, "Char array buffer");
        int i6 = this.f5002e.f1983a;
        boolean z5 = true;
        int iC = 0;
        while (true) {
            CharsetDecoder charsetDecoder = this.f;
            a4.a aVar = this.f5000c;
            if (!z5) {
                if (iC == -1) {
                    if (aVar.f67c == 0) {
                        return -1;
                    }
                }
                int iB = aVar.f67c;
                if (iB > 0) {
                    int i7 = iB - 1;
                    byte[] bArr2 = aVar.f66a;
                    if (bArr2[i7] == 10) {
                        iB = i7;
                    }
                    if (iB > 0) {
                        int i8 = iB - 1;
                        if (bArr2[i8] == 13) {
                            iB = i8;
                        }
                    }
                }
                if (charsetDecoder == null) {
                    bVar.b(0, iB, aVar.f66a);
                } else {
                    iB = b(bVar, ByteBuffer.wrap(aVar.f66a, 0, iB));
                }
                aVar.f67c = 0;
                return iB;
            }
            int i9 = this.f5004h;
            while (true) {
                i5 = this.f5005i;
                bArr = this.f4999b;
                if (i9 >= i5) {
                    i9 = -1;
                    break;
                }
                if (bArr[i9] == 10) {
                    break;
                }
                i9++;
            }
            if (i6 > 0) {
                int i10 = aVar.f67c;
                if (i9 > 0) {
                    i5 = i9;
                }
                if ((i10 + i5) - this.f5004h >= i6) {
                    throw new w("Maximum line length limit exceeded");
                }
            }
            if (i9 != -1) {
                if (aVar.f67c == 0) {
                    int i11 = this.f5004h;
                    this.f5004h = i9 + 1;
                    if (i9 > i11) {
                        int i12 = i9 - 1;
                        if (bArr[i12] == 13) {
                            i9 = i12;
                        }
                    }
                    int i13 = i9 - i11;
                    if (charsetDecoder != null) {
                        return b(bVar, ByteBuffer.wrap(bArr, i11, i13));
                    }
                    bVar.b(i11, i13, bArr);
                    return i13;
                }
                int i14 = i9 + 1;
                int i15 = this.f5004h;
                aVar.a(i15, i14 - i15, bArr);
                this.f5004h = i14;
            } else {
                if (e()) {
                    int i16 = this.f5005i;
                    int i17 = this.f5004h;
                    aVar.a(i17, i16 - i17, bArr);
                    this.f5004h = this.f5005i;
                }
                iC = c();
                if (iC == -1) {
                }
            }
            z5 = false;
        }
    }

    public final int c() throws IOException {
        int i5 = this.f5004h;
        byte[] bArr = this.f4999b;
        if (i5 > 0) {
            int i6 = this.f5005i - i5;
            if (i6 > 0) {
                System.arraycopy(bArr, i5, bArr, 0, i6);
            }
            this.f5004h = 0;
            this.f5005i = i6;
        }
        int i7 = this.f5005i;
        int length = bArr.length - i7;
        c.a.a0(this.f5003g, "Input stream");
        int i8 = this.f5003g.read(bArr, i7, length);
        if (i8 == -1) {
            return -1;
        }
        this.f5005i = i7 + i8;
        this.f4998a.getClass();
        return i8;
    }
}
