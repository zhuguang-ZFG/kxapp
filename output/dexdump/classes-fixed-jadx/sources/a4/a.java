package a4;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f66a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67c;

    public a(int i5) {
        c.a.X(i5, "Buffer capacity");
        this.f66a = new byte[i5];
    }

    public final void a(int i5, int i6, byte[] bArr) {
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
        int i8 = this.f67c + i6;
        if (i8 > this.f66a.length) {
            b(i8);
        }
        System.arraycopy(bArr, i5, this.f66a, this.f67c, i6);
        this.f67c = i8;
    }

    public final void b(int i5) {
        byte[] bArr = new byte[Math.max(this.f66a.length << 1, i5)];
        System.arraycopy(this.f66a, 0, bArr, 0, this.f67c);
        this.f66a = bArr;
    }
}
