package cz.msebera.android.httpclient.entity;

import t2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t2.e f2842a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t2.e f2843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2844d;

    @Override // t2.j
    @Deprecated
    public final void consumeContent() {
    }

    @Override // t2.j
    public final t2.e getContentEncoding() {
        return this.f2843c;
    }

    @Override // t2.j
    public final t2.e getContentType() {
        return this.f2842a;
    }

    @Override // t2.j
    public final boolean isChunked() {
        return this.f2844d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (this.f2842a != null) {
            sb.append("Content-Type: ");
            sb.append(this.f2842a.getValue());
            sb.append(',');
        }
        if (this.f2843c != null) {
            sb.append("Content-Encoding: ");
            sb.append(this.f2843c.getValue());
            sb.append(',');
        }
        long contentLength = getContentLength();
        if (contentLength >= 0) {
            sb.append("Content-Length: ");
            sb.append(contentLength);
            sb.append(',');
        }
        sb.append("Chunked: ");
        sb.append(this.f2844d);
        sb.append(']');
        return sb.toString();
    }
}
