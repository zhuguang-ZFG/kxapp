package d2;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.TreeMap;
import t2.a0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements r, cz.msebera.android.httpclient.entity.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2910a = new b();

    @Override // d2.r
    public Object e() {
        return new TreeMap();
    }

    @Override // cz.msebera.android.httpclient.entity.d
    public long b(t2.o oVar) throws a0 {
        c.a.Z(oVar, "HTTP message");
        t2.e eVarJ = oVar.J("Transfer-Encoding");
        if (eVarJ != null) {
            String value = eVarJ.getValue();
            if (!"chunked".equalsIgnoreCase(value)) {
                if ("identity".equalsIgnoreCase(value)) {
                    return -1L;
                }
                throw new a0(androidx.activity.b.k("Unsupported transfer encoding: ", value));
            }
            if (!oVar.a().b(t2.u.f)) {
                return -2L;
            }
            throw new a0("Chunked transfer encoding not allowed for " + oVar.a());
        }
        t2.e eVarJ2 = oVar.J(HttpHeaders.CONTENT_LENGTH);
        if (eVarJ2 == null) {
            return -1;
        }
        String value2 = eVarJ2.getValue();
        try {
            long j5 = Long.parseLong(value2);
            if (j5 >= 0) {
                return j5;
            }
            throw new a0("Negative content length: " + value2);
        } catch (NumberFormatException unused) {
            throw new a0(androidx.activity.b.k("Invalid content length: ", value2));
        }
    }
}
