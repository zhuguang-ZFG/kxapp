package j3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends a {
    public final List<b> f;

    public e(String str, List list) {
        super(str);
        this.f = list;
    }

    @Override // j3.a
    public final List<b> d() {
        return this.f;
    }

    @Override // j3.a
    public final void c(b bVar, OutputStream outputStream) throws IOException {
        d dVar = bVar.f3500a;
        i iVarB = dVar.b(HttpHeaders.CONTENT_DISPOSITION);
        Charset charset = this.f3498a;
        a.f(iVarB, charset, outputStream);
        if (bVar.f3501b.b() != null) {
            a.f(dVar.b(HttpHeaders.CONTENT_TYPE), charset, outputStream);
        }
    }
}
