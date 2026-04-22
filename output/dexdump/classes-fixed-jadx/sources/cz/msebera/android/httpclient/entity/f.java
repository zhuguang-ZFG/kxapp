package cz.msebera.android.httpclient.entity;

import java.io.InputStream;
import java.io.OutputStream;
import t2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class f implements j {
    protected j wrappedEntity;

    public f(j jVar) {
        c.a.Z(jVar, "Wrapped entity");
        this.wrappedEntity = jVar;
    }

    @Override // t2.j
    @Deprecated
    public void consumeContent() {
        this.wrappedEntity.consumeContent();
    }

    @Override // t2.j
    public InputStream getContent() {
        return this.wrappedEntity.getContent();
    }

    @Override // t2.j
    public t2.e getContentEncoding() {
        return this.wrappedEntity.getContentEncoding();
    }

    @Override // t2.j
    public long getContentLength() {
        return this.wrappedEntity.getContentLength();
    }

    @Override // t2.j
    public t2.e getContentType() {
        return this.wrappedEntity.getContentType();
    }

    @Override // t2.j
    public boolean isChunked() {
        return this.wrappedEntity.isChunked();
    }

    @Override // t2.j
    public boolean isRepeatable() {
        return this.wrappedEntity.isRepeatable();
    }

    @Override // t2.j
    public boolean isStreaming() {
        return this.wrappedEntity.isStreaming();
    }

    @Override // t2.j
    public void writeTo(OutputStream outputStream) {
        this.wrappedEntity.writeTo(outputStream);
    }
}
