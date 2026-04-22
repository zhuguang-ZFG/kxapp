package j3;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends a {
    public final List<b> f;

    public g(String str, List list) {
        super(str);
        this.f = list;
    }

    @Override // j3.a
    public final List<b> d() {
        return this.f;
    }

    @Override // j3.a
    public final void c(b bVar, OutputStream outputStream) throws IOException {
        for (i iVar : bVar.f3500a) {
            String str = iVar.f3509a;
            Charset charset = h.f3507a;
            a4.a aVarB = a.b(str, charset);
            outputStream.write(aVarB.f66a, 0, aVarB.f67c);
            a.e(a.f3495c, outputStream);
            a4.a aVarB2 = a.b(iVar.f3510b, charset);
            outputStream.write(aVarB2.f66a, 0, aVarB2.f67c);
            a.e(a.f3496d, outputStream);
        }
    }
}
