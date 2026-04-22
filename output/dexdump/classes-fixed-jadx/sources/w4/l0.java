package w4;

import java.io.IOException;
import java.util.Calendar;
import java.util.Map;
import java.util.zip.CRC32;
import w4.q;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f5949a = i0.a(8448);

    public static byte[] b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public static String c(a aVar, byte[] bArr) {
        byte[] bArr2;
        if (aVar != null) {
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            if (crc32.getValue() == aVar.f5830a) {
                try {
                    androidx.appcompat.app.u uVar = f0.f5891c;
                    byte[] bArr3 = aVar.f5831c;
                    if (bArr3 != null) {
                        int length = bArr3.length;
                        bArr2 = new byte[length];
                        System.arraycopy(bArr3, 0, bArr2, 0, length);
                    } else {
                        bArr2 = null;
                    }
                    return uVar.a(bArr2);
                } catch (IOException unused) {
                }
            }
        }
        return null;
    }

    public static void d(byte[] bArr) {
        int length = bArr.length - 1;
        for (int i5 = 0; i5 < bArr.length / 2; i5++) {
            byte b6 = bArr[i5];
            int i6 = length - i5;
            bArr[i5] = bArr[i6];
            bArr[i6] = b6;
        }
    }

    public static void e(Calendar calendar, long j5, byte[] bArr, int i5) {
        calendar.setTimeInMillis(j5);
        if (calendar.get(1) < 1980) {
            byte[] bArr2 = f5949a;
            System.arraycopy(bArr2, 0, bArr, i5, bArr2.length);
        } else {
            i0.c((calendar.get(13) >> 1) | ((r5 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5), bArr, i5);
        }
    }

    public static byte f(int i5) {
        if (i5 <= 255 && i5 >= 0) {
            return i5 < 128 ? (byte) i5 : (byte) (i5 - 256);
        }
        throw new IllegalArgumentException("Can only convert non-negative integers between [0,255] to byte: [" + i5 + "]");
    }

    public static void a(b0 b0Var) throws q {
        boolean z5 = true;
        if (!(!b0Var.f5848j.f5896d)) {
            throw new q(q.a.f5968b, b0Var);
        }
        int i5 = b0Var.f5841a;
        if (i5 != 0) {
            Map<Integer, j0> map = j0.f5938c;
            if (i5 != 1 && i5 != 6 && i5 != 8 && i5 != 12) {
                z5 = false;
            }
        }
        if (z5) {
            return;
        }
        j0 j0Var = j0.f5938c.get(Integer.valueOf(i5));
        if (j0Var != null) {
            throw new q(j0Var, b0Var);
        }
        throw new q(q.a.f5969c, b0Var);
    }
}
