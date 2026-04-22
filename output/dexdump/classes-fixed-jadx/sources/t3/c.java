package t3;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3.e f4975a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4977d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4978e = false;
    public boolean f = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f4976c = new byte[2048];

    public c(n nVar) {
        this.f4975a = nVar;
    }

    public final void a() {
        int i5 = this.f4977d;
        if (i5 > 0) {
            String hexString = Integer.toHexString(i5);
            u3.e eVar = this.f4975a;
            eVar.a(hexString);
            eVar.write(this.f4976c, 0, this.f4977d);
            eVar.a(GcodePreprocessorUtils.EMPTY);
            this.f4977d = 0;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        a();
        this.f4975a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i5) throws IOException {
        if (this.f) {
            throw new IOException("Attempted write to closed stream.");
        }
        int i6 = this.f4977d;
        byte[] bArr = this.f4976c;
        bArr[i6] = (byte) i5;
        int i7 = i6 + 1;
        this.f4977d = i7;
        if (i7 == bArr.length) {
            a();
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) throws IOException {
        if (this.f) {
            throw new IOException("Attempted write to closed stream.");
        }
        byte[] bArr2 = this.f4976c;
        int length = bArr2.length;
        int i7 = this.f4977d;
        if (i6 < length - i7) {
            System.arraycopy(bArr, i5, bArr2, i7, i6);
            this.f4977d += i6;
            return;
        }
        String hexString = Integer.toHexString(i7 + i6);
        u3.e eVar = this.f4975a;
        eVar.a(hexString);
        eVar.write(bArr2, 0, this.f4977d);
        eVar.write(bArr, i5, i6);
        eVar.a(GcodePreprocessorUtils.EMPTY);
        this.f4977d = 0;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f) {
            return;
        }
        this.f = true;
        boolean z5 = this.f4978e;
        u3.e eVar = this.f4975a;
        if (!z5) {
            a();
            eVar.a("0");
            eVar.a(GcodePreprocessorUtils.EMPTY);
            this.f4978e = true;
        }
        eVar.flush();
    }
}
