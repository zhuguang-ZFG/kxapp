package z2;

import androidx.appcompat.app.u;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.InputStream;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import t2.j;
import t2.l;
import t2.t;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f6221b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6222c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c3.b<x2.c> f6223a;

    public static class a implements x2.c {
        @Override // x2.c
        public final InputStream a(InputStream inputStream) {
            return new GZIPInputStream(inputStream);
        }
    }

    public static class b implements x2.c {
        @Override // x2.c
        public final InputStream a(InputStream inputStream) {
            return new x2.b(inputStream);
        }
    }

    @Override // t2.t
    public final void b(s3.c cVar, y3.c cVar2) throws l {
        t2.e contentEncoding;
        j jVarE = cVar.e();
        if (!z2.a.d(cVar2).e().f5828q || jVarE == null || jVarE.getContentLength() == 0 || (contentEncoding = jVarE.getContentEncoding()) == null) {
            return;
        }
        for (t2.f fVar : contentEncoding.b()) {
            String lowerCase = fVar.getName().toLowerCase(Locale.ROOT);
            x2.c cVarA = this.f6223a.a(lowerCase);
            if (cVarA != null) {
                cVar.b(new x2.a(cVar.e(), cVarA));
                cVar.A(HttpHeaders.CONTENT_LENGTH);
                cVar.A(HttpHeaders.CONTENT_ENCODING);
                cVar.A(HttpHeaders.CONTENT_MD5);
            } else if (!"identity".equals(lowerCase)) {
                throw new l("Unsupported Content-Coding: " + fVar.getName());
            }
        }
    }

    public f() {
        u uVar = new u(1);
        a aVar = f6221b;
        uVar.d(aVar, "gzip");
        uVar.d(aVar, "x-gzip");
        uVar.d(f6222c, "deflate");
        this.f6223a = new c3.d((Map) uVar.f276b);
    }
}
