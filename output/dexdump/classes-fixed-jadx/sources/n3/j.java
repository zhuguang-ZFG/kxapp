package n3;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import l3.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f3952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f3953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SecureRandom f3954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f3955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f3956e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f3960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f3961e;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f3965j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f3966k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public byte[] f3967l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte[] f3968m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public byte[] f3969n = null;
        public byte[] o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public byte[] f3970p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public byte[] f3971q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public byte[] f3972r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public byte[] f3973s = null;
        public byte[] t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public byte[] f3974u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public byte[] f3975v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public byte[] f3976w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public byte[] f3977x = null;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public byte[] f3978y = null;
        public byte[] f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte[] f3962g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte[] f3963h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f3964i = null;

        public a(String str, String str2, String str3, byte[] bArr, byte[] bArr2) {
            this.f3957a = str;
            this.f3958b = str2;
            this.f3959c = str3;
            this.f3960d = bArr;
            this.f3961e = bArr2;
        }

        public final byte[] a() throws i {
            if (this.t == null) {
                if (this.f == null) {
                    SecureRandom secureRandom = j.f3954c;
                    if (secureRandom == null) {
                        throw new i("Random generator not available");
                    }
                    byte[] bArr = new byte[8];
                    synchronized (secureRandom) {
                        secureRandom.nextBytes(bArr);
                    }
                    this.f = bArr;
                }
                byte[] bArr2 = this.f;
                byte[] bArr3 = new byte[24];
                this.t = bArr3;
                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                byte[] bArr4 = this.t;
                Arrays.fill(bArr4, bArr2.length, bArr4.length, (byte) 0);
            }
            return this.t;
        }

        public final byte[] b() throws i {
            if (this.f3965j == null) {
                String str = this.f3959c;
                Charset charset = j.f3952a;
                try {
                    String upperCase = str.toUpperCase(Locale.ROOT);
                    Charset charset2 = t2.c.f4953b;
                    byte[] bytes = upperCase.getBytes(charset2);
                    byte[] bArr = new byte[14];
                    System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 14));
                    SecretKeySpec secretKeySpecC = j.c(bArr, 0);
                    SecretKeySpec secretKeySpecC2 = j.c(bArr, 7);
                    byte[] bytes2 = "KGS!@#$%".getBytes(charset2);
                    Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher.init(1, secretKeySpecC);
                    byte[] bArrDoFinal = cipher.doFinal(bytes2);
                    cipher.init(1, secretKeySpecC2);
                    byte[] bArrDoFinal2 = cipher.doFinal(bytes2);
                    byte[] bArr2 = new byte[16];
                    System.arraycopy(bArrDoFinal, 0, bArr2, 0, 8);
                    System.arraycopy(bArrDoFinal2, 0, bArr2, 8, 8);
                    this.f3965j = bArr2;
                } catch (Exception e5) {
                    throw new i(e5.getMessage(), e5);
                }
            }
            return this.f3965j;
        }

        public final byte[] c() {
            if (this.f3966k == null) {
                this.f3966k = j.d(b(), this.f3960d);
            }
            return this.f3966k;
        }

        public final byte[] d() throws i {
            if (this.f3970p == null) {
                if (this.o == null) {
                    byte[] bArrH = h();
                    Charset charset = j.f3952a;
                    if (charset == null) {
                        throw new i("Unicode not supported");
                    }
                    b bVar = new b(bArrH);
                    Locale locale = Locale.ROOT;
                    bVar.b(this.f3958b.toUpperCase(locale).getBytes(charset));
                    String str = this.f3957a;
                    if (str != null) {
                        bVar.b(str.toUpperCase(locale).getBytes(charset));
                    }
                    this.o = bVar.a();
                }
                byte[] bArr = this.o;
                byte[] bArr2 = this.f3960d;
                if (this.f == null) {
                    SecureRandom secureRandom = j.f3954c;
                    if (secureRandom == null) {
                        throw new i("Random generator not available");
                    }
                    byte[] bArr3 = new byte[8];
                    synchronized (secureRandom) {
                        secureRandom.nextBytes(bArr3);
                    }
                    this.f = bArr3;
                }
                this.f3970p = j.b(bArr, bArr2, this.f);
            }
            return this.f3970p;
        }

        public final byte[] e() throws i {
            if (this.f3978y == null) {
                try {
                    byte[] bArr = new byte[14];
                    System.arraycopy(b(), 0, bArr, 0, 8);
                    Arrays.fill(bArr, 8, 14, (byte) -67);
                    SecretKeySpec secretKeySpecC = j.c(bArr, 0);
                    SecretKeySpec secretKeySpecC2 = j.c(bArr, 7);
                    byte[] bArr2 = new byte[8];
                    System.arraycopy(c(), 0, bArr2, 0, 8);
                    Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher.init(1, secretKeySpecC);
                    byte[] bArrDoFinal = cipher.doFinal(bArr2);
                    Cipher cipher2 = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher2.init(1, secretKeySpecC2);
                    byte[] bArrDoFinal2 = cipher2.doFinal(bArr2);
                    byte[] bArr3 = new byte[16];
                    this.f3978y = bArr3;
                    System.arraycopy(bArrDoFinal, 0, bArr3, 0, bArrDoFinal.length);
                    System.arraycopy(bArrDoFinal2, 0, this.f3978y, bArrDoFinal.length, bArrDoFinal2.length);
                } catch (Exception e5) {
                    throw new i(e5.getMessage(), e5);
                }
            }
            return this.f3978y;
        }

        public final byte[] f() throws i {
            if (this.f3973s == null) {
                byte[] bArrH = h();
                byte[] bArr = this.f3960d;
                if (this.f == null) {
                    SecureRandom secureRandom = j.f3954c;
                    if (secureRandom == null) {
                        throw new i("Random generator not available");
                    }
                    byte[] bArr2 = new byte[8];
                    synchronized (secureRandom) {
                        secureRandom.nextBytes(bArr2);
                    }
                    this.f = bArr2;
                }
                byte[] bArr3 = this.f;
                Charset charset = j.f3952a;
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(bArr);
                    messageDigest.update(bArr3);
                    byte[] bArr4 = new byte[8];
                    System.arraycopy(messageDigest.digest(), 0, bArr4, 0, 8);
                    this.f3973s = j.d(bArrH, bArr4);
                } catch (Exception e5) {
                    if (e5 instanceof i) {
                        throw ((i) e5);
                    }
                    throw new i(e5.getMessage(), e5);
                }
            }
            return this.f3973s;
        }

        public final byte[] g() throws i {
            if (this.f3977x == null) {
                byte[] bArrA = a();
                byte[] bArr = this.f3960d;
                byte[] bArr2 = new byte[bArr.length + bArrA.length];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                System.arraycopy(bArrA, 0, bArr2, bArr.length, bArrA.length);
                if (this.f3975v == null) {
                    c cVar = new c();
                    cVar.b(h());
                    this.f3975v = cVar.a();
                }
                byte[] bArr3 = this.f3975v;
                Charset charset = j.f3952a;
                b bVar = new b(bArr3);
                bVar.b(bArr2);
                this.f3977x = bVar.a();
            }
            return this.f3977x;
        }

        public final byte[] h() throws i {
            if (this.f3967l == null) {
                Charset charset = j.f3952a;
                if (charset == null) {
                    throw new i("Unicode not supported");
                }
                byte[] bytes = this.f3959c.getBytes(charset);
                c cVar = new c();
                cVar.b(bytes);
                this.f3967l = cVar.a();
            }
            return this.f3967l;
        }

        public final byte[] i() throws i {
            if (this.f3969n == null) {
                byte[] bArrH = h();
                Charset charset = j.f3952a;
                if (charset == null) {
                    throw new i("Unicode not supported");
                }
                b bVar = new b(bArrH);
                bVar.b(this.f3958b.toUpperCase(Locale.ROOT).getBytes(charset));
                String str = this.f3957a;
                if (str != null) {
                    bVar.b(str.getBytes(charset));
                }
                this.f3969n = bVar.a();
            }
            return this.f3969n;
        }

        public final byte[] j() throws i {
            if (this.f3972r == null) {
                byte[] bArrI = i();
                if (this.f3971q == null) {
                    if (this.f3962g == null) {
                        SecureRandom secureRandom = j.f3954c;
                        if (secureRandom == null) {
                            throw new i("Random generator not available");
                        }
                        byte[] bArr = new byte[8];
                        synchronized (secureRandom) {
                            secureRandom.nextBytes(bArr);
                        }
                        this.f3962g = bArr;
                    }
                    byte[] bArr2 = this.f3962g;
                    if (this.f3964i == null) {
                        long jCurrentTimeMillis = (System.currentTimeMillis() + 11644473600000L) * 10000;
                        this.f3964i = new byte[8];
                        for (int i5 = 0; i5 < 8; i5++) {
                            this.f3964i[i5] = (byte) jCurrentTimeMillis;
                            jCurrentTimeMillis >>>= 8;
                        }
                    }
                    byte[] bArr3 = this.f3964i;
                    Charset charset = j.f3952a;
                    int length = bArr3.length + 8 + 8 + 4;
                    byte[] bArr4 = this.f3961e;
                    byte[] bArr5 = new byte[length + bArr4.length + 4];
                    System.arraycopy(new byte[]{1, 1, 0, 0}, 0, bArr5, 0, 4);
                    System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr5, 4, 4);
                    System.arraycopy(bArr3, 0, bArr5, 8, bArr3.length);
                    int length2 = bArr3.length + 8;
                    System.arraycopy(bArr2, 0, bArr5, length2, 8);
                    int i6 = length2 + 8;
                    System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr5, i6, 4);
                    int i7 = i6 + 4;
                    System.arraycopy(bArr4, 0, bArr5, i7, bArr4.length);
                    System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr5, i7 + bArr4.length, 4);
                    this.f3971q = bArr5;
                }
                this.f3972r = j.b(bArrI, this.f3960d, this.f3971q);
            }
            return this.f3972r;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f3979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f3980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final MessageDigest f3981c;

        public b(byte[] bArr) throws i {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                this.f3981c = messageDigest;
                this.f3979a = new byte[64];
                this.f3980b = new byte[64];
                int length = bArr.length;
                if (length > 64) {
                    messageDigest.update(bArr);
                    bArr = messageDigest.digest();
                    length = bArr.length;
                }
                int i5 = 0;
                while (i5 < length) {
                    this.f3979a[i5] = (byte) (54 ^ bArr[i5]);
                    this.f3980b[i5] = (byte) (92 ^ bArr[i5]);
                    i5++;
                }
                while (i5 < 64) {
                    this.f3979a[i5] = 54;
                    this.f3980b[i5] = 92;
                    i5++;
                }
                this.f3981c.reset();
                this.f3981c.update(this.f3979a);
            } catch (Exception e5) {
                throw new i("Error getting md5 message digest implementation: " + e5.getMessage(), e5);
            }
        }

        public final byte[] a() {
            MessageDigest messageDigest = this.f3981c;
            byte[] bArrDigest = messageDigest.digest();
            messageDigest.update(this.f3980b);
            return messageDigest.digest(bArrDigest);
        }

        public final void b(byte[] bArr) {
            this.f3981c.update(bArr);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3982a = 1732584193;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3983b = -271733879;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3984c = -1732584194;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3985d = 271733878;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3986e = 0;
        public final byte[] f = new byte[64];

        public final byte[] a() {
            int i5 = (int) (this.f3986e & 63);
            int i6 = i5 < 56 ? 56 - i5 : 120 - i5;
            byte[] bArr = new byte[i6 + 8];
            bArr[0] = -128;
            for (int i7 = 0; i7 < 8; i7++) {
                bArr[i6 + i7] = (byte) ((this.f3986e * 8) >>> (i7 * 8));
            }
            b(bArr);
            byte[] bArr2 = new byte[16];
            j.g(this.f3982a, 0, bArr2);
            j.g(this.f3983b, 4, bArr2);
            j.g(this.f3984c, 8, bArr2);
            j.g(this.f3985d, 12, bArr2);
            return bArr2;
        }

        public final void b(byte[] bArr) {
            byte[] bArr2;
            int i5 = (int) (this.f3986e & 63);
            char c6 = 0;
            int i6 = 0;
            while (true) {
                int length = (bArr.length - i6) + i5;
                bArr2 = this.f;
                if (length < bArr2.length) {
                    break;
                }
                int length2 = bArr2.length - i5;
                System.arraycopy(bArr, i6, bArr2, i5, length2);
                this.f3986e += (long) length2;
                i6 += length2;
                int[] iArr = new int[16];
                for (int i7 = 0; i7 < 16; i7++) {
                    int i8 = i7 * 4;
                    iArr[i7] = (bArr2[i8] & 255) + ((bArr2[i8 + 1] & 255) << 8) + ((bArr2[i8 + 2] & 255) << 16) + ((bArr2[i8 + 3] & 255) << 24);
                }
                int i9 = this.f3982a;
                int i10 = this.f3983b;
                int i11 = this.f3984c;
                int i12 = this.f3985d;
                int iF = j.f(((i11 & i10) | ((~i10) & i12)) + i9 + iArr[c6], 3);
                this.f3982a = iF;
                int iF2 = j.f(this.f3985d + (((~iF) & this.f3984c) | (this.f3983b & iF)) + iArr[1], 7);
                this.f3985d = iF2;
                int iF3 = j.f(this.f3984c + (((~iF2) & this.f3983b) | (this.f3982a & iF2)) + iArr[2], 11);
                this.f3984c = iF3;
                int iF4 = j.f(this.f3983b + (((~iF3) & this.f3982a) | (this.f3985d & iF3)) + iArr[3], 19);
                this.f3983b = iF4;
                int iF5 = j.f(this.f3982a + (((~iF4) & this.f3985d) | (this.f3984c & iF4)) + iArr[4], 3);
                this.f3982a = iF5;
                int iF6 = j.f(this.f3985d + (((~iF5) & this.f3984c) | (this.f3983b & iF5)) + iArr[5], 7);
                this.f3985d = iF6;
                int iF7 = j.f(this.f3984c + (((~iF6) & this.f3983b) | (this.f3982a & iF6)) + iArr[6], 11);
                this.f3984c = iF7;
                int iF8 = j.f(this.f3983b + (((~iF7) & this.f3982a) | (this.f3985d & iF7)) + iArr[7], 19);
                this.f3983b = iF8;
                int iF9 = j.f(this.f3982a + (((~iF8) & this.f3985d) | (this.f3984c & iF8)) + iArr[8], 3);
                this.f3982a = iF9;
                int iF10 = j.f(this.f3985d + (((~iF9) & this.f3984c) | (this.f3983b & iF9)) + iArr[9], 7);
                this.f3985d = iF10;
                int iF11 = j.f(this.f3984c + (((~iF10) & this.f3983b) | (this.f3982a & iF10)) + iArr[10], 11);
                this.f3984c = iF11;
                int iF12 = j.f(this.f3983b + (((~iF11) & this.f3982a) | (this.f3985d & iF11)) + iArr[11], 19);
                this.f3983b = iF12;
                int iF13 = j.f(this.f3982a + (((~iF12) & this.f3985d) | (this.f3984c & iF12)) + iArr[12], 3);
                this.f3982a = iF13;
                int iF14 = j.f(this.f3985d + (((~iF13) & this.f3984c) | (this.f3983b & iF13)) + iArr[13], 7);
                this.f3985d = iF14;
                int iF15 = j.f(this.f3984c + (((~iF14) & this.f3983b) | (this.f3982a & iF14)) + iArr[14], 11);
                this.f3984c = iF15;
                int iF16 = j.f(this.f3983b + (((~iF15) & this.f3982a) | (this.f3985d & iF15)) + iArr[15], 19);
                this.f3983b = iF16;
                int iH = androidx.activity.b.h(j.a(iF16, this.f3984c, this.f3985d) + this.f3982a, iArr[0], 1518500249, 3);
                this.f3982a = iH;
                int iH2 = androidx.activity.b.h(j.a(iH, this.f3983b, this.f3984c) + this.f3985d, iArr[4], 1518500249, 5);
                this.f3985d = iH2;
                int iH3 = androidx.activity.b.h(j.a(iH2, this.f3982a, this.f3983b) + this.f3984c, iArr[8], 1518500249, 9);
                this.f3984c = iH3;
                int iH4 = androidx.activity.b.h(j.a(iH3, this.f3985d, this.f3982a) + this.f3983b, iArr[12], 1518500249, 13);
                this.f3983b = iH4;
                int iH5 = androidx.activity.b.h(j.a(iH4, this.f3984c, this.f3985d) + this.f3982a, iArr[1], 1518500249, 3);
                this.f3982a = iH5;
                int iH6 = androidx.activity.b.h(j.a(iH5, this.f3983b, this.f3984c) + this.f3985d, iArr[5], 1518500249, 5);
                this.f3985d = iH6;
                int iH7 = androidx.activity.b.h(j.a(iH6, this.f3982a, this.f3983b) + this.f3984c, iArr[9], 1518500249, 9);
                this.f3984c = iH7;
                int iH8 = androidx.activity.b.h(j.a(iH7, this.f3985d, this.f3982a) + this.f3983b, iArr[13], 1518500249, 13);
                this.f3983b = iH8;
                int iH9 = androidx.activity.b.h(j.a(iH8, this.f3984c, this.f3985d) + this.f3982a, iArr[2], 1518500249, 3);
                this.f3982a = iH9;
                int iH10 = androidx.activity.b.h(j.a(iH9, this.f3983b, this.f3984c) + this.f3985d, iArr[6], 1518500249, 5);
                this.f3985d = iH10;
                int iH11 = androidx.activity.b.h(j.a(iH10, this.f3982a, this.f3983b) + this.f3984c, iArr[10], 1518500249, 9);
                this.f3984c = iH11;
                int iH12 = androidx.activity.b.h(j.a(iH11, this.f3985d, this.f3982a) + this.f3983b, iArr[14], 1518500249, 13);
                this.f3983b = iH12;
                int iH13 = androidx.activity.b.h(j.a(iH12, this.f3984c, this.f3985d) + this.f3982a, iArr[3], 1518500249, 3);
                this.f3982a = iH13;
                int iH14 = androidx.activity.b.h(j.a(iH13, this.f3983b, this.f3984c) + this.f3985d, iArr[7], 1518500249, 5);
                this.f3985d = iH14;
                int iH15 = androidx.activity.b.h(j.a(iH14, this.f3982a, this.f3983b) + this.f3984c, iArr[11], 1518500249, 9);
                this.f3984c = iH15;
                int iH16 = androidx.activity.b.h(j.a(iH15, this.f3985d, this.f3982a) + this.f3983b, iArr[15], 1518500249, 13);
                this.f3983b = iH16;
                int iH17 = androidx.activity.b.h(this.f3982a + ((iH16 ^ this.f3984c) ^ this.f3985d), iArr[0], 1859775393, 3);
                this.f3982a = iH17;
                int iH18 = androidx.activity.b.h(this.f3985d + ((iH17 ^ this.f3983b) ^ this.f3984c), iArr[8], 1859775393, 9);
                this.f3985d = iH18;
                int iH19 = androidx.activity.b.h(this.f3984c + ((iH18 ^ this.f3982a) ^ this.f3983b), iArr[4], 1859775393, 11);
                this.f3984c = iH19;
                int iH20 = androidx.activity.b.h(this.f3983b + ((iH19 ^ this.f3985d) ^ this.f3982a), iArr[12], 1859775393, 15);
                this.f3983b = iH20;
                int iH21 = androidx.activity.b.h(this.f3982a + ((iH20 ^ this.f3984c) ^ this.f3985d), iArr[2], 1859775393, 3);
                this.f3982a = iH21;
                int iH22 = androidx.activity.b.h(this.f3985d + ((iH21 ^ this.f3983b) ^ this.f3984c), iArr[10], 1859775393, 9);
                this.f3985d = iH22;
                int iH23 = androidx.activity.b.h(this.f3984c + ((iH22 ^ this.f3982a) ^ this.f3983b), iArr[6], 1859775393, 11);
                this.f3984c = iH23;
                int iH24 = androidx.activity.b.h(this.f3983b + ((iH23 ^ this.f3985d) ^ this.f3982a), iArr[14], 1859775393, 15);
                this.f3983b = iH24;
                int iH25 = androidx.activity.b.h(this.f3982a + ((iH24 ^ this.f3984c) ^ this.f3985d), iArr[1], 1859775393, 3);
                this.f3982a = iH25;
                int iH26 = androidx.activity.b.h(this.f3985d + ((iH25 ^ this.f3983b) ^ this.f3984c), iArr[9], 1859775393, 9);
                this.f3985d = iH26;
                int iH27 = androidx.activity.b.h(this.f3984c + ((iH26 ^ this.f3982a) ^ this.f3983b), iArr[5], 1859775393, 11);
                this.f3984c = iH27;
                int iH28 = androidx.activity.b.h(this.f3983b + ((iH27 ^ this.f3985d) ^ this.f3982a), iArr[13], 1859775393, 15);
                this.f3983b = iH28;
                int iH29 = androidx.activity.b.h(this.f3982a + ((iH28 ^ this.f3984c) ^ this.f3985d), iArr[3], 1859775393, 3);
                this.f3982a = iH29;
                int iH30 = androidx.activity.b.h(this.f3985d + ((iH29 ^ this.f3983b) ^ this.f3984c), iArr[11], 1859775393, 9);
                this.f3985d = iH30;
                int iH31 = androidx.activity.b.h(this.f3984c + ((iH30 ^ this.f3982a) ^ this.f3983b), iArr[7], 1859775393, 11);
                this.f3984c = iH31;
                int iH32 = androidx.activity.b.h(this.f3983b + ((iH31 ^ this.f3985d) ^ this.f3982a), iArr[15], 1859775393, 15);
                this.f3982a += i9;
                this.f3983b = iH32 + i10;
                this.f3984c += i11;
                this.f3985d += i12;
                c6 = 0;
                i5 = 0;
            }
            if (i6 < bArr.length) {
                int length3 = bArr.length - i6;
                System.arraycopy(bArr, i6, bArr2, i5, length3);
                this.f3986e += (long) length3;
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f3987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3988b;

        public d() {
            this.f3987a = null;
            this.f3988b = 0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x00ee, code lost:
        
            if (r9 == 1) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00f1, code lost:
        
            if (r9 == 2) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00f3, code lost:
        
            if (r9 == 3) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00f5, code lost:
        
            if (r9 == 4) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00f8, code lost:
        
            r1 = r11 + 1;
            r6[r11] = (byte) (r10 >> 10);
            r11 = r1 + 1;
            r6[r1] = (byte) (r10 >> 2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0108, code lost:
        
            r6[r11] = (byte) (r10 >> 4);
            r11 = r11 + 1;
         */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x017d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public d(String str) throws i {
            boolean z5;
            this.f3987a = null;
            this.f3988b = 0;
            byte[] bytes = str.getBytes(j.f3953b);
            int length = bytes.length;
            int i5 = (length * 3) / 4;
            byte[] bArr = new byte[i5];
            int[] iArr = a.b.f3815a;
            int i6 = length + 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                z5 = true;
                if (i7 >= i6) {
                    break;
                }
                if (i8 == 0) {
                    while (true) {
                        int i11 = i7 + 4;
                        if (i11 > i6) {
                            break;
                        }
                        i9 = iArr[bytes[i7 + 3] & 255] | (iArr[bytes[i7 + 1] & 255] << 12) | (iArr[bytes[i7] & 255] << 18) | (iArr[bytes[i7 + 2] & 255] << 6);
                        if (i9 < 0) {
                            break;
                        }
                        bArr[i10 + 2] = (byte) i9;
                        bArr[i10 + 1] = (byte) (i9 >> 8);
                        bArr[i10] = (byte) (i9 >> 16);
                        i10 += 3;
                        i7 = i11;
                    }
                    if (i7 >= i6) {
                        break;
                    }
                }
                int i12 = i7 + 1;
                int i13 = iArr[bytes[i7] & 255];
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            if (i13 < 0) {
                                if (i13 == -2) {
                                    bArr[i10] = (byte) (i9 >> 4);
                                    i10++;
                                    i8 = 4;
                                } else if (i13 != -1) {
                                    break;
                                }
                            }
                            i13 |= i9 << 6;
                            i8++;
                            i9 = i13;
                        } else if (i8 != 3) {
                            if (i8 != 4) {
                                if (i8 == 5 && i13 != -1) {
                                    break;
                                }
                            } else if (i13 == -2) {
                                i8++;
                            } else if (i13 != -1) {
                                break;
                            }
                        } else if (i13 >= 0) {
                            int i14 = i13 | (i9 << 6);
                            bArr[i10 + 2] = (byte) i14;
                            bArr[i10 + 1] = (byte) (i14 >> 8);
                            bArr[i10] = (byte) (i14 >> 16);
                            i10 += 3;
                            i9 = i14;
                            i8 = 0;
                        } else if (i13 == -2) {
                            bArr[i10 + 1] = (byte) (i9 >> 2);
                            bArr[i10] = (byte) (i9 >> 10);
                            i10 += 2;
                            i8 = 5;
                        } else if (i13 != -1) {
                            break;
                        }
                        if (z5) {
                            throw new IllegalArgumentException("bad base-64");
                        }
                        if (i10 != i5) {
                            byte[] bArr2 = new byte[i10];
                            System.arraycopy(bArr, 0, bArr2, 0, i10);
                            bArr = bArr2;
                        }
                        this.f3987a = bArr;
                        if (bArr.length < j.f3955d.length) {
                            throw new i("NTLM message decoding error - packet too short");
                        }
                        int i15 = 0;
                        while (true) {
                            byte[] bArr3 = j.f3955d;
                            if (i15 >= bArr3.length) {
                                int iE = j.e(this.f3987a, bArr3.length);
                                if (iE == 2) {
                                    this.f3988b = this.f3987a.length;
                                    return;
                                }
                                throw new i("NTLM type " + Integer.toString(2) + " message expected - instead got type " + Integer.toString(iE));
                            }
                            if (this.f3987a[i15] != bArr3[i15]) {
                                throw new i("NTLM message expected - instead got unrecognized bytes");
                            }
                            i15++;
                        }
                    } else {
                        if (i13 < 0) {
                            if (i13 != -1) {
                                break;
                            }
                        }
                        i13 |= i9 << 6;
                        i8++;
                        i9 = i13;
                    }
                    i7 = i12;
                } else {
                    if (i13 >= 0) {
                        i8++;
                        i9 = i13;
                    } else if (i13 != -1) {
                        break;
                    }
                    i7 = i12;
                }
            }
            i10 = 0;
            z5 = false;
            if (z5) {
            }
        }

        public final void a(byte b6) {
            byte[] bArr = this.f3987a;
            int i5 = this.f3988b;
            bArr[i5] = b6;
            this.f3988b = i5 + 1;
        }

        public final void b(byte[] bArr) {
            if (bArr == null) {
                return;
            }
            for (byte b6 : bArr) {
                byte[] bArr2 = this.f3987a;
                int i5 = this.f3988b;
                bArr2[i5] = b6;
                this.f3988b = i5 + 1;
            }
        }

        public final void c(int i5) {
            a((byte) (i5 & 255));
            a((byte) ((i5 >> 8) & 255));
            a((byte) ((i5 >> 16) & 255));
            a((byte) ((i5 >> 24) & 255));
        }

        public final void d(int i5) {
            a((byte) (i5 & 255));
            a((byte) ((i5 >> 8) & 255));
        }

        public final byte[] e(int i5) throws i {
            byte[] bArr = this.f3987a;
            Charset charset = j.f3952a;
            if (bArr.length < i5 + 2) {
                throw new i("NTLM authentication - buffer too small for WORD");
            }
            int i6 = (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8);
            int iE = j.e(bArr, i5 + 4);
            if (bArr.length < iE + i6) {
                throw new i("NTLM authentication - buffer too small for data item");
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, iE, bArr2, 0, i6);
            return bArr2;
        }
    }

    public static class e extends d {
        public final String f() {
            this.f3987a = new byte[40];
            this.f3988b = 0;
            b(j.f3955d);
            c(1);
            c(-1576500735);
            d(0);
            d(0);
            c(40);
            d(0);
            d(0);
            c(40);
            d(261);
            c(2600);
            d(3840);
            byte[] bArr = this.f3987a;
            int length = bArr.length;
            int i5 = this.f3988b;
            if (length > i5) {
                byte[] bArr2 = new byte[i5];
                System.arraycopy(bArr, 0, bArr2, 0, i5);
                bArr = bArr2;
            }
            byte[] bArrA = l3.a.a(bArr);
            return new String(bArrA, 0, bArrA.length, t2.c.f4953b);
        }
    }

    public static class g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f3993d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f3994e;
        public final byte[] f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f3995g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final byte[] f3996h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final byte[] f3997i;

        public g(String str, String str2, String str3, String str4, byte[] bArr, int i5, String str5, byte[] bArr2) throws i {
            byte[] bArrE;
            String strSubstring = str;
            String strSubstring2 = str2;
            this.f3992c = i5;
            if (strSubstring2 == null) {
                strSubstring2 = null;
            } else {
                int iIndexOf = str2.indexOf(".");
                if (iIndexOf != -1) {
                    strSubstring2 = str2.substring(0, iIndexOf);
                }
            }
            if (strSubstring == null) {
                strSubstring = null;
            } else {
                int iIndexOf2 = str.indexOf(".");
                if (iIndexOf2 != -1) {
                    strSubstring = str.substring(0, iIndexOf2);
                }
            }
            a aVar = new a(strSubstring, str3, str4, bArr, bArr2);
            try {
                if ((8388608 & i5) != 0 && bArr2 != null && str5 != null) {
                    this.f3996h = aVar.j();
                    this.f3995g = aVar.d();
                    if ((i5 & 128) == 0) {
                        if (aVar.f3976w == null) {
                            byte[] bArrI = aVar.i();
                            byte[] bArr3 = new byte[16];
                            System.arraycopy(aVar.j(), 0, bArr3, 0, 16);
                            b bVar = new b(bArrI);
                            bVar.b(bArr3);
                            aVar.f3976w = bVar.a();
                        }
                        bArrE = aVar.f3976w;
                    }
                } else if ((524288 & i5) != 0) {
                    this.f3996h = aVar.f();
                    this.f3995g = aVar.a();
                    bArrE = (i5 & 128) != 0 ? aVar.e() : aVar.g();
                } else {
                    if (aVar.f3968m == null) {
                        aVar.f3968m = j.d(aVar.h(), bArr);
                    }
                    this.f3996h = aVar.f3968m;
                    this.f3995g = aVar.c();
                    if ((i5 & 128) == 0) {
                        if (aVar.f3975v == null) {
                            c cVar = new c();
                            cVar.b(aVar.h());
                            aVar.f3975v = cVar.a();
                        }
                        bArrE = aVar.f3975v;
                    }
                }
            } catch (i unused) {
                this.f3996h = new byte[0];
                this.f3995g = aVar.c();
                if ((i5 & 128) != 0) {
                    bArrE = aVar.e();
                } else {
                    if (aVar.f3974u == null) {
                        aVar.f3974u = new byte[16];
                        System.arraycopy(aVar.b(), 0, aVar.f3974u, 0, 8);
                        Arrays.fill(aVar.f3974u, 8, 16, (byte) 0);
                    }
                    bArrE = aVar.f3974u;
                }
            }
            if ((i5 & 16) == 0) {
                this.f3997i = null;
            } else if ((i5 & 1073741824) != 0) {
                if (aVar.f3963h == null) {
                    SecureRandom secureRandom = j.f3954c;
                    if (secureRandom == null) {
                        throw new i("Random generator not available");
                    }
                    byte[] bArr4 = new byte[16];
                    synchronized (secureRandom) {
                        secureRandom.nextBytes(bArr4);
                    }
                    aVar.f3963h = bArr4;
                }
                byte[] bArr5 = aVar.f3963h;
                try {
                    Cipher cipher = Cipher.getInstance("RC4");
                    cipher.init(1, new SecretKeySpec(bArrE, "RC4"));
                    this.f3997i = cipher.doFinal(bArr5);
                } catch (Exception e5) {
                    throw new i(e5.getMessage(), e5);
                }
            } else {
                this.f3997i = bArrE;
            }
            Charset charset = j.f3952a;
            if (charset == null) {
                throw new i("Unicode not supported");
            }
            this.f3994e = strSubstring2 != null ? strSubstring2.getBytes(charset) : null;
            this.f3993d = strSubstring != null ? strSubstring.toUpperCase(Locale.ROOT).getBytes(charset) : null;
            this.f = str3.getBytes(charset);
        }

        public final String f() {
            int i5;
            byte[] bArr = this.f3996h;
            int length = bArr.length;
            byte[] bArr2 = this.f3995g;
            int length2 = bArr2.length;
            byte[] bArr3 = this.f3993d;
            int length3 = bArr3 != null ? bArr3.length : 0;
            byte[] bArr4 = this.f3994e;
            int length4 = bArr4 != null ? bArr4.length : 0;
            byte[] bArr5 = this.f;
            int length5 = bArr5.length;
            byte[] bArr6 = this.f3997i;
            int length6 = bArr6 != null ? bArr6.length : 0;
            int i6 = length2 + 72;
            int i7 = i6 + length;
            int i8 = i7 + length3;
            int i9 = i8 + length5;
            int i10 = i9 + length4;
            this.f3987a = new byte[i10 + length6];
            this.f3988b = 0;
            b(j.f3955d);
            c(3);
            d(length2);
            d(length2);
            c(72);
            d(length);
            d(length);
            c(i6);
            d(length3);
            d(length3);
            c(i7);
            d(length5);
            d(length5);
            c(i8);
            d(length4);
            d(length4);
            c(i9);
            d(length6);
            d(length6);
            c(i10);
            int i11 = this.f3992c;
            c((i11 & 4) | (i11 & 128) | (i11 & 512) | (524288 & i11) | 33554432 | (32768 & i11) | (i11 & 32) | (i11 & 16) | (536870912 & i11) | (Integer.MIN_VALUE & i11) | (1073741824 & i11) | (8388608 & i11) | (i11 & 1));
            d(261);
            c(2600);
            d(3840);
            b(bArr2);
            b(bArr);
            b(bArr3);
            b(bArr5);
            b(bArr4);
            if (bArr6 != null) {
                b(bArr6);
            }
            byte[] bArr7 = this.f3987a;
            int length7 = bArr7.length;
            int i12 = this.f3988b;
            if (length7 > i12) {
                byte[] bArr8 = new byte[i12];
                i5 = 0;
                System.arraycopy(bArr7, 0, bArr8, 0, i12);
                bArr7 = bArr8;
            } else {
                i5 = 0;
            }
            byte[] bArrA = l3.a.a(bArr7);
            return new String(bArrA, i5, bArrA.length, t2.c.f4953b);
        }
    }

    public static int a(int i5, int i6, int i7) {
        return (i5 & i7) | (i5 & i6) | (i6 & i7);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        b bVar = new b(bArr);
        bVar.b(bArr2);
        bVar.b(bArr3);
        byte[] bArrA = bVar.a();
        byte[] bArr4 = new byte[bArrA.length + bArr3.length];
        System.arraycopy(bArrA, 0, bArr4, 0, bArrA.length);
        System.arraycopy(bArr3, 0, bArr4, bArrA.length, bArr3.length);
        return bArr4;
    }

    public static SecretKeySpec c(byte[] bArr, int i5) {
        byte[] bArr2 = new byte[7];
        System.arraycopy(bArr, i5, bArr2, 0, 7);
        byte[] bArr3 = new byte[8];
        bArr3[0] = bArr2[0];
        bArr3[1] = (byte) ((bArr2[0] << 7) | ((bArr2[1] & 255) >>> 1));
        bArr3[2] = (byte) ((bArr2[1] << 6) | ((bArr2[2] & 255) >>> 2));
        bArr3[3] = (byte) ((bArr2[2] << 5) | ((bArr2[3] & 255) >>> 3));
        bArr3[4] = (byte) ((bArr2[3] << 4) | ((bArr2[4] & 255) >>> 4));
        bArr3[5] = (byte) ((bArr2[4] << 3) | ((bArr2[5] & 255) >>> 5));
        bArr3[6] = (byte) ((bArr2[5] << 2) | ((bArr2[6] & 255) >>> 6));
        bArr3[7] = (byte) (bArr2[6] << 1);
        for (int i6 = 0; i6 < 8; i6++) {
            byte b6 = bArr3[i6];
            if (((((((((b6 >>> 7) ^ (b6 >>> 6)) ^ (b6 >>> 5)) ^ (b6 >>> 4)) ^ (b6 >>> 3)) ^ (b6 >>> 2)) ^ (b6 >>> 1)) & 1) == 0) {
                bArr3[i6] = (byte) (b6 | 1);
            } else {
                bArr3[i6] = (byte) (b6 & (-2));
            }
        }
        return new SecretKeySpec(bArr3, "DES");
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) throws i {
        try {
            byte[] bArr3 = new byte[21];
            System.arraycopy(bArr, 0, bArr3, 0, 16);
            SecretKeySpec secretKeySpecC = c(bArr3, 0);
            SecretKeySpec secretKeySpecC2 = c(bArr3, 7);
            SecretKeySpec secretKeySpecC3 = c(bArr3, 14);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, secretKeySpecC);
            byte[] bArrDoFinal = cipher.doFinal(bArr2);
            cipher.init(1, secretKeySpecC2);
            byte[] bArrDoFinal2 = cipher.doFinal(bArr2);
            cipher.init(1, secretKeySpecC3);
            byte[] bArrDoFinal3 = cipher.doFinal(bArr2);
            byte[] bArr4 = new byte[24];
            System.arraycopy(bArrDoFinal, 0, bArr4, 0, 8);
            System.arraycopy(bArrDoFinal2, 0, bArr4, 8, 8);
            System.arraycopy(bArrDoFinal3, 0, bArr4, 16, 8);
            return bArr4;
        } catch (Exception e5) {
            throw new i(e5.getMessage(), e5);
        }
    }

    public static int e(byte[] bArr, int i5) throws i {
        if (bArr.length < i5 + 4) {
            throw new i("NTLM authentication - buffer too small for DWORD");
        }
        return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
    }

    public static int f(int i5, int i6) {
        return (i5 >>> (32 - i6)) | (i5 << i6);
    }

    public static void g(int i5, int i6, byte[] bArr) {
        bArr[i6] = (byte) (i5 & 255);
        bArr[i6 + 1] = (byte) ((i5 >> 8) & 255);
        bArr[i6 + 2] = (byte) ((i5 >> 16) & 255);
        bArr[i6 + 3] = (byte) ((i5 >> 24) & 255);
    }

    public static class f extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f3989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f3991e;
        public final int f;

        public f(String str) throws i {
            super(str);
            byte[] bArr = new byte[8];
            this.f3989c = bArr;
            byte[] bArr2 = this.f3987a;
            if (bArr2.length >= 32) {
                System.arraycopy(bArr2, 24, bArr, 0, 8);
                int iE = j.e(this.f3987a, 20);
                this.f = iE;
                if ((iE & 1) != 0) {
                    this.f3990d = null;
                    if (this.f3988b >= 20) {
                        byte[] bArrE = e(12);
                        if (bArrE.length != 0) {
                            try {
                                this.f3990d = new String(bArrE, "UnicodeLittleUnmarked");
                            } catch (UnsupportedEncodingException e5) {
                                throw new i(e5.getMessage(), e5);
                            }
                        }
                    }
                    this.f3991e = null;
                    if (this.f3988b >= 48) {
                        byte[] bArrE2 = e(40);
                        if (bArrE2.length != 0) {
                            this.f3991e = bArrE2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new i("NTLM type 2 message indicates no support for Unicode. Flags are: " + Integer.toString(iE));
            }
            throw new i("NTLM: Message too short");
        }
    }

    static {
        Charset charsetForName;
        SecureRandom secureRandom = null;
        try {
            charsetForName = Charset.forName("UnicodeLittleUnmarked");
        } catch (UnsupportedCharsetException unused) {
            charsetForName = null;
        }
        f3952a = charsetForName;
        f3953b = t2.c.f4953b;
        try {
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
        } catch (Exception unused2) {
        }
        f3954c = secureRandom;
        byte[] bytes = "NTLMSSP".getBytes(t2.c.f4953b);
        byte[] bArr = new byte[bytes.length + 1];
        f3955d = bArr;
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        bArr[bytes.length] = 0;
        f3956e = new e();
    }
}
