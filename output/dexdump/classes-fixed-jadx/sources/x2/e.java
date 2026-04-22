package x2;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends cz.msebera.android.httpclient.entity.a implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f6006e;

    public final Object clone() {
        return super.clone();
    }

    @Override // t2.j
    public final InputStream getContent() {
        return new ByteArrayInputStream(this.f6006e);
    }

    @Override // t2.j
    public final long getContentLength() {
        return this.f6006e.length;
    }

    @Override // t2.j
    public final /* bridge */ /* synthetic */ boolean isRepeatable() {
        return true;
    }

    @Override // t2.j
    public final /* bridge */ /* synthetic */ boolean isStreaming() {
        return false;
    }

    public e(List list, Charset charset) {
        String strB = a3.c.b(list, charset != null ? charset : y3.b.f6129a);
        cz.msebera.android.httpclient.entity.e eVarA = cz.msebera.android.httpclient.entity.e.a("application/x-www-form-urlencoded", charset);
        c.a.Z(strB, "Source string");
        Charset charset2 = eVarA.f2849c;
        this.f6006e = strB.getBytes(charset2 == null ? y3.b.f6129a : charset2);
        this.f2842a = new v3.b(HttpHeaders.CONTENT_TYPE, eVarA.toString());
    }

    @Override // t2.j
    public final void writeTo(OutputStream outputStream) throws IOException {
        c.a.Z(outputStream, "Output stream");
        outputStream.write(this.f6006e);
        outputStream.flush();
    }
}
