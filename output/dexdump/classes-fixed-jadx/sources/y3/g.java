package y3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import t2.a0;
import t2.b0;
import t2.j;
import t2.k;
import t2.p;
import t2.q;
import t2.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements q {
    @Override // t2.q
    public final void a(p pVar, c cVar) throws a0 {
        if (pVar instanceof k) {
            if (pVar.F("Transfer-Encoding")) {
                throw new a0("Transfer-encoding header already present");
            }
            if (pVar.F(HttpHeaders.CONTENT_LENGTH)) {
                throw new a0("Content-Length header already present");
            }
            b0 b0VarA = pVar.u().a();
            j jVarE = ((k) pVar).e();
            if (jVarE == null) {
                pVar.r(HttpHeaders.CONTENT_LENGTH, "0");
                return;
            }
            if (!jVarE.isChunked() && jVarE.getContentLength() >= 0) {
                pVar.r(HttpHeaders.CONTENT_LENGTH, Long.toString(jVarE.getContentLength()));
            } else {
                if (b0VarA.b(u.f)) {
                    throw new a0("Chunked transfer encoding not allowed for " + b0VarA);
                }
                pVar.r("Transfer-Encoding", "chunked");
            }
            if (jVarE.getContentType() != null && !pVar.F(HttpHeaders.CONTENT_TYPE)) {
                pVar.z(jVarE.getContentType());
            }
            if (jVarE.getContentEncoding() == null || pVar.F(HttpHeaders.CONTENT_ENCODING)) {
                return;
            }
            pVar.z(jVarE.getContentEncoding());
        }
    }
}
