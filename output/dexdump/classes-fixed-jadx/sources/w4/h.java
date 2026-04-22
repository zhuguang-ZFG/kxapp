package w4;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f5899a = new k0(51966);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k0 f5900c = new k0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f5901d = new byte[0];

    static {
        new h();
    }

    @Override // w4.g0
    public final k0 a() {
        return f5899a;
    }

    @Override // w4.g0
    public final k0 b() {
        return f5900c;
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) throws ZipException {
        d(i5, i6, bArr);
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) throws ZipException {
        if (i6 != 0) {
            throw new ZipException("JarMarker doesn't expect any data");
        }
    }

    @Override // w4.g0
    public final byte[] e() {
        return f5901d;
    }

    @Override // w4.g0
    public final k0 f() {
        return f5900c;
    }

    @Override // w4.g0
    public final byte[] g() {
        return f5901d;
    }
}
