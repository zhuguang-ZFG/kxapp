package j3;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends a {
    public final List<b> f;

    public f(String str, List list) {
        super(str);
        this.f = list;
    }

    @Override // j3.a
    public final List<b> d() {
        return this.f;
    }

    @Override // j3.a
    public final void c(b bVar, OutputStream outputStream) throws IOException {
        Iterator<i> it = bVar.f3500a.iterator();
        while (it.hasNext()) {
            a.f(it.next(), h.f3508b, outputStream);
        }
    }
}
