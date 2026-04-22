package okhttp3.internal.publicsuffix;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import u4.k;
import u4.n;
import u4.p;
import u4.s;
import u4.y;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f4168e = {42};
    public static final String[] f = new String[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f4169g = {"*"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PublicSuffixDatabase f4170h = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f4171a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f4172b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f4173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f4174d;

    public static String a(byte[] bArr, byte[][] bArr2, int i5) {
        int i6;
        boolean z5;
        int i7;
        int i8;
        int length = bArr.length;
        int i9 = 0;
        while (i9 < length) {
            int i10 = (i9 + length) / 2;
            while (i10 > -1 && bArr[i10] != 10) {
                i10--;
            }
            int i11 = i10 + 1;
            int i12 = 1;
            while (true) {
                i6 = i11 + i12;
                if (bArr[i6] == 10) {
                    break;
                }
                i12++;
            }
            int i13 = i6 - i11;
            int i14 = i5;
            boolean z6 = false;
            int i15 = 0;
            int i16 = 0;
            while (true) {
                if (z6) {
                    i7 = 46;
                    z5 = false;
                } else {
                    z5 = z6;
                    i7 = bArr2[i14][i15] & 255;
                }
                i8 = i7 - (bArr[i11 + i16] & 255);
                if (i8 == 0) {
                    i16++;
                    i15++;
                    if (i16 == i13) {
                        break;
                    }
                    if (bArr2[i14].length != i15) {
                        z6 = z5;
                    } else {
                        if (i14 == bArr2.length - 1) {
                            break;
                        }
                        i14++;
                        z6 = true;
                        i15 = -1;
                    }
                } else {
                    break;
                }
            }
            if (i8 >= 0) {
                if (i8 <= 0) {
                    int i17 = i13 - i16;
                    int length2 = bArr2[i14].length - i15;
                    while (true) {
                        i14++;
                        if (i14 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i14].length;
                    }
                    if (length2 >= i17) {
                        if (length2 <= i17) {
                            return new String(bArr, i11, i13, StandardCharsets.UTF_8);
                        }
                    }
                }
                i9 = i6 + 1;
            }
            length = i11 - 1;
        }
        return null;
    }

    public final void b() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        Logger logger = p.f5157a;
        s sVar = new s(new k(new n(resourceAsStream, new y())));
        try {
            byte[] bArr = new byte[sVar.readInt()];
            sVar.b(bArr);
            byte[] bArr2 = new byte[sVar.readInt()];
            sVar.b(bArr2);
            sVar.close();
            synchronized (this) {
                this.f4173c = bArr;
                this.f4174d = bArr2;
            }
            this.f4172b.countDown();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    sVar.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
