package v4;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5361a = new byte[1];

    @Override // java.io.OutputStream
    public final void write(int i5) throws IOException {
        byte[] bArr = this.f5361a;
        bArr[0] = (byte) (i5 & 255);
        write(bArr, 0, 1);
    }
}
