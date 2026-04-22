package cz.msebera.android.httpclient.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import t3.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InputStream f2845e;
    public long f = -1;

    @Override // t2.j
    public final InputStream getContent() {
        c.a.o("Content has not been provided", this.f2845e != null);
        return this.f2845e;
    }

    @Override // t2.j
    public final long getContentLength() {
        return this.f;
    }

    @Override // t2.j
    public final boolean isRepeatable() {
        return false;
    }

    @Override // t2.j
    public final boolean isStreaming() {
        InputStream inputStream = this.f2845e;
        return (inputStream == null || inputStream == j.f4993a) ? false : true;
    }

    @Override // t2.j
    public final void writeTo(OutputStream outputStream) throws IOException {
        c.a.Z(outputStream, "Output stream");
        InputStream content = getContent();
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i5 = content.read(bArr);
                if (i5 == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, i5);
                }
            }
        } finally {
            content.close();
        }
    }
}
