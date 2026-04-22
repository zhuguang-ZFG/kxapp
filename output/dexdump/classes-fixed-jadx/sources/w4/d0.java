package w4;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d0 implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f5878c = new d0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f5879a;

    public d0(long j5) {
        this.f5879a = BigInteger.valueOf(j5);
    }

    public d0(byte[] bArr, int i5) {
        this.f5879a = d(bArr, i5);
    }

    public static byte[] b(long j5) {
        return c(BigInteger.valueOf(j5));
    }

    public static byte[] c(BigInteger bigInteger) {
        long jLongValue = bigInteger.longValue();
        byte[] bArr = {(byte) (255 & jLongValue), (byte) ((65280 & jLongValue) >> 8), (byte) ((16711680 & jLongValue) >> 16), (byte) ((4278190080L & jLongValue) >> 24), (byte) ((1095216660480L & jLongValue) >> 32), (byte) ((280375465082880L & jLongValue) >> 40), (byte) ((71776119061217280L & jLongValue) >> 48), (byte) ((jLongValue & 9151314442816847872L) >> 56)};
        if (bigInteger.testBit(63)) {
            bArr[7] = (byte) (bArr[7] | (-128));
        }
        return bArr;
    }

    public static BigInteger d(byte[] bArr, int i5) {
        int i6 = i5 + 7;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(((((long) bArr[i6]) << 56) & 9151314442816847872L) + ((((long) bArr[i5 + 6]) << 48) & 71776119061217280L) + ((((long) bArr[i5 + 5]) << 40) & 280375465082880L) + ((((long) bArr[i5 + 4]) << 32) & 1095216660480L) + ((((long) bArr[i5 + 3]) << 24) & 4278190080L) + ((((long) bArr[i5 + 2]) << 16) & 16711680) + ((((long) bArr[i5 + 1]) << 8) & 65280) + (((long) bArr[i5]) & 255));
        return (bArr[i6] & (-128)) == -128 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public final byte[] a() {
        return c(this.f5879a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof d0)) {
            return false;
        }
        return this.f5879a.equals(((d0) obj).f5879a);
    }

    public final int hashCode() {
        return this.f5879a.hashCode();
    }

    public final String toString() {
        return "ZipEightByteInteger value: " + this.f5879a;
    }
}
