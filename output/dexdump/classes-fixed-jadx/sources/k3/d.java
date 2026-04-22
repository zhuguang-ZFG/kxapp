package k3;

import cz.msebera.android.httpclient.entity.e;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3562b;

    public d(String str, e eVar) {
        super(eVar);
        c.a.Z(str, "Text");
        Charset charset = eVar.f2849c;
        this.f3562b = str.getBytes(charset == null ? t2.c.f4953b : charset);
    }

    @Override // k3.b
    public final String a() {
        return "8bit";
    }

    @Override // k3.b
    public final String b() {
        return null;
    }

    @Override // k3.b
    public final long getContentLength() {
        return this.f3562b.length;
    }

    @Override // k3.b
    public final void writeTo(OutputStream outputStream) throws IOException {
        c.a.Z(outputStream, "Output stream");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.f3562b);
        byte[] bArr = new byte[4096];
        while (true) {
            int i5 = byteArrayInputStream.read(bArr);
            if (i5 == -1) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, i5);
        }
    }
}
