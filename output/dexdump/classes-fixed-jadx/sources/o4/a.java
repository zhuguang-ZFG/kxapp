package o4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import k4.k;
import k4.p;
import k4.q;
import k4.r;
import k4.s;
import k4.x;
import k4.y;
import k4.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f4149a;

    public a(k kVar) {
        this.f4149a = kVar;
    }

    @Override // k4.r
    public final z intercept(r.a aVar) {
        boolean z5;
        f fVar = (f) aVar;
        x xVar = fVar.f4156e;
        xVar.getClass();
        x.a aVar2 = new x.a(xVar);
        y yVar = xVar.f3760d;
        if (yVar != null) {
            s sVarContentType = yVar.contentType();
            if (sVarContentType != null) {
                aVar2.f3764c.c(HttpHeaders.CONTENT_TYPE, sVarContentType.f3685a);
            }
            long jContentLength = yVar.contentLength();
            if (jContentLength != -1) {
                aVar2.f3764c.c(HttpHeaders.CONTENT_LENGTH, Long.toString(jContentLength));
                aVar2.c("Transfer-Encoding");
            } else {
                aVar2.f3764c.c("Transfer-Encoding", "chunked");
                aVar2.c(HttpHeaders.CONTENT_LENGTH);
            }
        }
        String strA = xVar.a(HttpHeaders.HOST);
        q qVar = xVar.f3757a;
        if (strA == null) {
            aVar2.f3764c.c(HttpHeaders.HOST, l4.e.l(qVar, false));
        }
        if (xVar.a("Connection") == null) {
            aVar2.f3764c.c("Connection", "Keep-Alive");
        }
        if (xVar.a("Accept-Encoding") == null && xVar.a(HttpHeaders.RANGE) == null) {
            aVar2.f3764c.c("Accept-Encoding", "gzip");
            z5 = true;
        } else {
            z5 = false;
        }
        k kVar = this.f4149a;
        List<k4.j> listLoadForRequest = kVar.loadForRequest(qVar);
        if (!listLoadForRequest.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = listLoadForRequest.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (i5 > 0) {
                    sb.append("; ");
                }
                k4.j jVar = listLoadForRequest.get(i5);
                sb.append(jVar.f3638a);
                sb.append('=');
                sb.append(jVar.f3639b);
            }
            aVar2.f3764c.c("Cookie", sb.toString());
        }
        if (xVar.a(HttpHeaders.USER_AGENT) == null) {
            aVar2.f3764c.c(HttpHeaders.USER_AGENT, "okhttp/3.14.9");
        }
        z zVarA = fVar.a(aVar2.a());
        p pVar = zVarA.f3779g;
        e.d(kVar, qVar, pVar);
        z.a aVar3 = new z.a(zVarA);
        aVar3.f3787a = xVar;
        if (z5 && "gzip".equalsIgnoreCase(zVarA.a(HttpHeaders.CONTENT_ENCODING)) && e.b(zVarA)) {
            u4.k kVar2 = new u4.k(zVarA.f3780h.source());
            p.a aVarE = pVar.e();
            aVarE.b(HttpHeaders.CONTENT_ENCODING);
            aVarE.b(HttpHeaders.CONTENT_LENGTH);
            ArrayList arrayList = aVarE.f3667a;
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            p.a aVar4 = new p.a();
            Collections.addAll(aVar4.f3667a, strArr);
            aVar3.f = aVar4;
            String strA2 = zVarA.a(HttpHeaders.CONTENT_TYPE);
            Logger logger = u4.p.f5157a;
            aVar3.f3792g = new g(strA2, -1L, new u4.s(kVar2));
        }
        return aVar3.a();
    }
}
