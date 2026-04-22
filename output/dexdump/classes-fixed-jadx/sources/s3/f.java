package s3;

import java.io.InputStream;
import java.io.OutputStream;
import t2.j;
import t2.k;
import t2.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f4846a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4847c = false;

    public f(j jVar) {
        this.f4846a = jVar;
    }

    @Override // t2.j
    @Deprecated
    public final void consumeContent() {
        this.f4847c = true;
        this.f4846a.consumeContent();
    }

    @Override // t2.j
    public final InputStream getContent() {
        return this.f4846a.getContent();
    }

    @Override // t2.j
    public final t2.e getContentEncoding() {
        return this.f4846a.getContentEncoding();
    }

    @Override // t2.j
    public final long getContentLength() {
        return this.f4846a.getContentLength();
    }

    @Override // t2.j
    public final t2.e getContentType() {
        return this.f4846a.getContentType();
    }

    @Override // t2.j
    public final boolean isChunked() {
        return this.f4846a.isChunked();
    }

    @Override // t2.j
    public final boolean isRepeatable() {
        return this.f4846a.isRepeatable();
    }

    @Override // t2.j
    public final boolean isStreaming() {
        return this.f4846a.isStreaming();
    }

    public final String toString() {
        return "RequestEntityProxy{" + this.f4846a + '}';
    }

    @Override // t2.j
    public final void writeTo(OutputStream outputStream) {
        this.f4847c = true;
        this.f4846a.writeTo(outputStream);
    }

    public static boolean a(p pVar) {
        j jVarE;
        if (!(pVar instanceof k) || (jVarE = ((k) pVar).e()) == null) {
            return true;
        }
        if (!(jVarE instanceof f) || ((f) jVarE).f4847c) {
            return jVarE.isRepeatable();
        }
        return true;
    }
}
