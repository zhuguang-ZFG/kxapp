package cz.msebera.android.httpclient.entity;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import t2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2846a;

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final InputStream getContent() {
        byte[] bArr = this.f2846a;
        return bArr != null ? new ByteArrayInputStream(bArr) : super.getContent();
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final long getContentLength() {
        return this.f2846a != null ? r0.length : super.getContentLength();
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final boolean isChunked() {
        return this.f2846a == null && super.isChunked();
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final boolean isRepeatable() {
        return true;
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final boolean isStreaming() {
        return this.f2846a == null && super.isStreaming();
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final void writeTo(OutputStream outputStream) throws IOException {
        c.a.Z(outputStream, "Output stream");
        byte[] bArr = this.f2846a;
        if (bArr != null) {
            outputStream.write(bArr);
        } else {
            super.writeTo(outputStream);
        }
    }

    public c(j jVar) throws IOException {
        InputStream content;
        boolean z5;
        byte[] bArr;
        super(jVar);
        if ((jVar.isRepeatable() && jVar.getContentLength() >= 0) || (content = jVar.getContent()) == null) {
            bArr = null;
        } else {
            try {
                if (jVar.getContentLength() <= 2147483647L) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c.a.n("HTTP entity too large to be buffered in memory", z5);
                int contentLength = (int) jVar.getContentLength();
                a4.a aVar = new a4.a(contentLength < 0 ? 4096 : contentLength);
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int i5 = content.read(bArr2);
                    if (i5 == -1) {
                        break;
                    } else {
                        aVar.a(0, i5, bArr2);
                    }
                }
                int i6 = aVar.f67c;
                byte[] bArr3 = new byte[i6];
                if (i6 > 0) {
                    System.arraycopy(aVar.f66a, 0, bArr3, 0, i6);
                }
                content.close();
                bArr = bArr3;
            } catch (Throwable th) {
                content.close();
                throw th;
            }
        }
        this.f2846a = bArr;
    }
}
