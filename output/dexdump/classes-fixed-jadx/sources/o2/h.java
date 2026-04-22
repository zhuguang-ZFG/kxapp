package o2;

import java.util.Random;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h extends Random {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4108a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4109c;

    public h() {
        setSeed(new Random().nextLong());
    }

    @Override // java.util.Random
    public final int next(int i5) {
        return (int) (nextLong() & ((1 << i5) - 1));
    }

    @Override // java.util.Random
    public final boolean nextBoolean() {
        return (nextLong() & 1) != 0;
    }

    @Override // java.util.Random
    public final void nextBytes(byte[] bArr) {
        int length = bArr.length;
        while (length != 0) {
            int i5 = length < 8 ? length : 8;
            long jNextLong = nextLong();
            while (true) {
                int i6 = i5 - 1;
                if (i5 == 0) {
                    break;
                }
                length--;
                bArr[length] = (byte) jNextLong;
                jNextLong >>= 8;
                i5 = i6;
            }
        }
    }

    @Override // java.util.Random
    public final double nextDouble() {
        return (nextLong() >>> 11) * 1.1102230246251565E-16d;
    }

    @Override // java.util.Random
    public final float nextFloat() {
        return (float) ((nextLong() >>> 40) * 5.9604644775390625E-8d);
    }

    @Override // java.util.Random
    public final int nextInt() {
        return (int) nextLong();
    }

    @Override // java.util.Random
    public final int nextInt(int i5) {
        long jNextLong;
        long j5;
        long j6 = i5;
        if (j6 <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }
        do {
            jNextLong = nextLong() >>> 1;
            j5 = jNextLong % j6;
        } while ((j6 - 1) + (jNextLong - j5) < 0);
        return (int) j5;
    }

    @Override // java.util.Random
    public final long nextLong() {
        long j5 = this.f4108a;
        long j6 = this.f4109c;
        this.f4108a = j6;
        long j7 = j5 ^ (j5 << 23);
        long j8 = ((j7 >>> 17) ^ (j7 ^ j6)) ^ (j6 >>> 26);
        this.f4109c = j8;
        return j8 + j6;
    }

    @Override // java.util.Random
    public final void setSeed(long j5) {
        if (j5 == 0) {
            j5 = Long.MIN_VALUE;
        }
        long j6 = (j5 ^ (j5 >>> 33)) * (-49064778989728563L);
        long j7 = (j6 ^ (j6 >>> 33)) * (-4265267296055464877L);
        long j8 = j7 ^ (j7 >>> 33);
        long j9 = ((j8 >>> 33) ^ j8) * (-49064778989728563L);
        long j10 = ((j9 >>> 33) ^ j9) * (-4265267296055464877L);
        this.f4108a = j8;
        this.f4109c = j10 ^ (j10 >>> 33);
    }
}
