package w4;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f5880a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f5881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5883e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.lifecycle.n f5884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.lifecycle.n f5885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.lifecycle.n f5886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f5887j = new d();

    public e(int i5, int i6, BufferedInputStream bufferedInputStream) {
        if (i5 != 4096 && i5 != 8192) {
            throw new IllegalArgumentException("The dictionary size must be 4096 or 8192");
        }
        if (i6 != 2 && i6 != 3) {
            throw new IllegalArgumentException("The number of trees must be 2 or 3");
        }
        this.f5882d = i5;
        this.f5883e = i6;
        this.f = i6;
        this.f5880a = bufferedInputStream;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        d dVar = this.f5887j;
        boolean z5 = dVar.f5876b != dVar.f5877c;
        byte[] bArr = dVar.f5875a;
        if (!z5) {
            if (this.f5881c == null) {
                int i5 = this.f5883e;
                InputStream inputStream = this.f5880a;
                if (i5 == 3) {
                    this.f5884g = androidx.lifecycle.n.c(inputStream, 256);
                }
                this.f5885h = androidx.lifecycle.n.c(inputStream, 64);
                this.f5886i = androidx.lifecycle.n.c(inputStream, 64);
                this.f5881c = new c(inputStream);
            }
            int iA = (int) this.f5881c.a(1);
            if (iA == 1) {
                androidx.lifecycle.n nVar = this.f5884g;
                int iE = nVar != null ? nVar.e(this.f5881c) : (int) this.f5881c.a(8);
                if (iE != -1) {
                    int i6 = dVar.f5877c;
                    bArr[i6] = (byte) iE;
                    dVar.f5877c = (i6 + 1) % 32768;
                }
            } else if (iA == 0) {
                int i7 = this.f5882d == 4096 ? 6 : 7;
                int iA2 = (int) this.f5881c.a(i7);
                int iE2 = this.f5886i.e(this.f5881c);
                if (iE2 != -1 || iA2 > 0) {
                    int i8 = (iE2 << i7) | iA2;
                    int iE3 = this.f5885h.e(this.f5881c);
                    if (iE3 == 63) {
                        iE3 = (int) (this.f5881c.a(8) + ((long) iE3));
                    }
                    int i9 = iE3 + this.f;
                    int i10 = dVar.f5877c - (i8 + 1);
                    int i11 = i9 + i10;
                    while (i10 < i11) {
                        int i12 = dVar.f5877c;
                        bArr[i12] = bArr[(i10 + 32768) % 32768];
                        dVar.f5877c = (i12 + 1) % 32768;
                        i10++;
                    }
                }
            }
        }
        int i13 = dVar.f5876b;
        if (!(i13 != dVar.f5877c)) {
            return -1;
        }
        byte b6 = bArr[i13];
        dVar.f5876b = (i13 + 1) % 32768;
        return b6 & 255;
    }
}
