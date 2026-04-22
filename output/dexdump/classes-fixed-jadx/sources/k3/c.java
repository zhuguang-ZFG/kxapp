package k3;

import cz.msebera.android.httpclient.entity.e;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f3560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3561c;

    public c(File file, e eVar, String str) {
        super(eVar);
        c.a.Z(file, "File");
        this.f3560b = file;
        this.f3561c = str;
    }

    @Override // k3.b
    public final String a() {
        return "binary";
    }

    @Override // k3.b
    public final String b() {
        return this.f3561c;
    }

    @Override // k3.b
    public final long getContentLength() {
        return this.f3560b.length();
    }

    @Override // k3.b
    public final void writeTo(OutputStream outputStream) throws IOException {
        c.a.Z(outputStream, "Output stream");
        FileInputStream fileInputStream = new FileInputStream(this.f3560b);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i5 = fileInputStream.read(bArr);
                if (i5 == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, i5);
            }
        } finally {
            fileInputStream.close();
        }
    }
}
