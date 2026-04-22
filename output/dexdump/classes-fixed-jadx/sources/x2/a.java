package x2;

import cz.msebera.android.httpclient.entity.f;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import t2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5999a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f6000c;

    public a(j jVar, c cVar) {
        super(jVar);
        this.f5999a = cVar;
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final t2.e getContentEncoding() {
        return null;
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final long getContentLength() {
        return -1L;
    }

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final void writeTo(OutputStream outputStream) throws IOException {
        c.a.Z(outputStream, "Output stream");
        InputStream content = getContent();
        try {
            byte[] bArr = new byte[2048];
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

    @Override // cz.msebera.android.httpclient.entity.f, t2.j
    public final InputStream getContent() {
        boolean zIsStreaming = this.wrappedEntity.isStreaming();
        c cVar = this.f5999a;
        if (!zIsStreaming) {
            return new d(this.wrappedEntity.getContent(), cVar);
        }
        if (this.f6000c == null) {
            this.f6000c = new d(this.wrappedEntity.getContent(), cVar);
        }
        return this.f6000c;
    }
}
