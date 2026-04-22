package w4;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k0 implements Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5947a;

    public k0(int i5) {
        this.f5947a = i5;
    }

    public k0(byte[] bArr, int i5) {
        this.f5947a = c(bArr, i5);
    }

    public static byte[] b(int i5) {
        byte[] bArr = new byte[2];
        d(i5, 0, bArr);
        return bArr;
    }

    public static int c(byte[] bArr, int i5) {
        return ((bArr[i5 + 1] << 8) & 65280) + (bArr[i5] & 255);
    }

    public static void d(int i5, int i6, byte[] bArr) {
        bArr[i6] = (byte) (i5 & 255);
        bArr[i6 + 1] = (byte) ((i5 & 65280) >> 8);
    }

    public final byte[] a() {
        int i5 = this.f5947a;
        return new byte[]{(byte) (i5 & 255), (byte) ((i5 & 65280) >> 8)};
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final boolean equals(Object obj) {
        return obj != null && (obj instanceof k0) && this.f5947a == ((k0) obj).f5947a;
    }

    public final int hashCode() {
        return this.f5947a;
    }

    public final String toString() {
        return "ZipShort value: " + this.f5947a;
    }
}
