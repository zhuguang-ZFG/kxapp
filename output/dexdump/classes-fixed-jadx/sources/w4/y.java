package w4;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y implements g0, Cloneable, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k0 f5986e = new k0(30837);
    public static final k0 f = new k0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f5987g = BigInteger.valueOf(1000);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5988a = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f5989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f5990d;

    public static byte[] h(byte[] bArr) {
        if (bArr == null) {
            return bArr;
        }
        int length = bArr.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length && bArr[i6] == 0; i6++) {
            i5++;
        }
        int iMax = Math.max(1, bArr.length - i5);
        byte[] bArr2 = new byte[iMax];
        int length2 = iMax - (bArr.length - i5);
        System.arraycopy(bArr, i5, bArr2, length2, iMax - length2);
        return bArr2;
    }

    @Override // w4.g0
    public final k0 a() {
        return f5986e;
    }

    @Override // w4.g0
    public final k0 b() {
        return new k0(h(this.f5989c.toByteArray()).length + 3 + h(this.f5990d.toByteArray()).length);
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) {
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // w4.g0
    public final byte[] e() {
        return new byte[0];
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f5988a == yVar.f5988a && this.f5989c.equals(yVar.f5989c) && this.f5990d.equals(yVar.f5990d);
    }

    @Override // w4.g0
    public final k0 f() {
        return f;
    }

    @Override // w4.g0
    public final byte[] g() {
        byte[] byteArray = this.f5989c.toByteArray();
        byte[] byteArray2 = this.f5990d.toByteArray();
        byte[] bArrH = h(byteArray);
        byte[] bArrH2 = h(byteArray2);
        byte[] bArr = new byte[bArrH.length + 3 + bArrH2.length];
        l0.d(bArrH);
        l0.d(bArrH2);
        bArr[0] = l0.f(this.f5988a);
        bArr[1] = l0.f(bArrH.length);
        System.arraycopy(bArrH, 0, bArr, 2, bArrH.length);
        int length = bArrH.length + 2;
        bArr[length] = l0.f(bArrH2.length);
        System.arraycopy(bArrH2, 0, bArr, length + 1, bArrH2.length);
        return bArr;
    }

    public final int hashCode() {
        return (Integer.rotateLeft(this.f5989c.hashCode(), 16) ^ (this.f5988a * (-1234567))) ^ this.f5990d.hashCode();
    }

    public final String toString() {
        return "0x7875 Zip Extra Field: UID=" + this.f5989c + " GID=" + this.f5990d;
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) {
        BigInteger bigInteger = f5987g;
        this.f5989c = bigInteger;
        this.f5990d = bigInteger;
        int i7 = i5 + 1;
        int i8 = bArr[i5];
        byte[] bArr2 = l0.f5949a;
        if (i8 < 0) {
            i8 += 256;
        }
        this.f5988a = i8;
        int i9 = i7 + 1;
        int i10 = bArr[i7];
        if (i10 < 0) {
            i10 += 256;
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr, i9, bArr3, 0, i10);
        int i11 = i9 + i10;
        l0.d(bArr3);
        this.f5989c = new BigInteger(1, bArr3);
        int i12 = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            i13 += 256;
        }
        byte[] bArr4 = new byte[i13];
        System.arraycopy(bArr, i12, bArr4, 0, i13);
        l0.d(bArr4);
        this.f5990d = new BigInteger(1, bArr4);
    }

    public y() {
        BigInteger bigInteger = f5987g;
        this.f5989c = bigInteger;
        this.f5990d = bigInteger;
    }
}
