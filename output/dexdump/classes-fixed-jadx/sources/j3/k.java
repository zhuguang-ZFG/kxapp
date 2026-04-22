package j3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k implements t2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3514a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v3.b f3515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3516d;

    public k(a aVar, cz.msebera.android.httpclient.entity.e eVar, long j5) {
        this.f3514a = aVar;
        this.f3515c = new v3.b(HttpHeaders.CONTENT_TYPE, eVar.toString());
        this.f3516d = j5;
    }

    @Override // t2.j
    public final void consumeContent() {
        if (isStreaming()) {
            throw new UnsupportedOperationException("Streaming entity does not implement #consumeContent()");
        }
    }

    @Override // t2.j
    public final InputStream getContent() {
        throw new UnsupportedOperationException("Multipart form entity does not implement #getContent()");
    }

    @Override // t2.j
    public final t2.e getContentEncoding() {
        return null;
    }

    @Override // t2.j
    public final long getContentLength() {
        return this.f3516d;
    }

    @Override // t2.j
    public final t2.e getContentType() {
        return this.f3515c;
    }

    @Override // t2.j
    public final boolean isChunked() {
        return !isRepeatable();
    }

    @Override // t2.j
    public final boolean isRepeatable() {
        return this.f3516d != -1;
    }

    @Override // t2.j
    public final boolean isStreaming() {
        return !isRepeatable();
    }

    @Override // t2.j
    public final void writeTo(OutputStream outputStream) throws IOException {
        this.f3514a.a(outputStream, true);
    }
}
