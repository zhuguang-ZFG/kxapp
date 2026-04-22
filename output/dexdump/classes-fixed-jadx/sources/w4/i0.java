package w4;

import com.kvenjoy.kdraw.machine.machines.GrblMachine;
import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i0 implements Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5933a;

    public i0(byte[] bArr, int i5) {
        this.f5933a = b(bArr, i5);
    }

    public static byte[] a(long j5) {
        byte[] bArr = new byte[4];
        c(j5, bArr, 0);
        return bArr;
    }

    public static long b(byte[] bArr, int i5) {
        return (((long) (bArr[i5 + 3] << GrblMachine.RESET_COMMAND)) & 4278190080L) + ((long) ((bArr[i5 + 2] << 16) & 16711680)) + ((long) ((bArr[i5 + 1] << 8) & 65280)) + ((long) (bArr[i5] & 255));
    }

    public static void c(long j5, byte[] bArr, int i5) {
        int i6 = i5 + 1;
        bArr[i5] = (byte) (255 & j5);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((65280 & j5) >> 8);
        bArr[i7] = (byte) ((16711680 & j5) >> 16);
        bArr[i7 + 1] = (byte) ((j5 & 4278190080L) >> 24);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final boolean equals(Object obj) {
        return obj != null && (obj instanceof i0) && this.f5933a == ((i0) obj).f5933a;
    }

    public final int hashCode() {
        return (int) this.f5933a;
    }

    public final String toString() {
        return "ZipLong value: " + this.f5933a;
    }
}
