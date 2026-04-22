package c5;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f2001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f2002b;

    static {
        byte[] bArr = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
        byte[] bArr2 = new byte[256];
        byte[] bArr3 = new byte[256];
        for (int i5 = 0; i5 < 256; i5++) {
            bArr2[i5] = bArr[i5 >>> 4];
            bArr3[i5] = bArr[i5 & 15];
        }
        f2001a = bArr2;
        f2002b = bArr3;
    }
}
