package n3;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class m extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4001c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Charset f4002d;

    public m(Charset charset) {
        this.f4002d = charset == null ? t2.c.f4953b : charset;
    }

    @Override // u2.b
    public final String c() {
        return h("realm");
    }

    public final String h(String str) {
        return (String) this.f4001c.get(str.toLowerCase(Locale.ROOT));
    }

    @Override // n3.a
    public final void g(a4.b bVar, int i5, int i6) {
        t2.f[] fVarArrB = v3.e.f5328a.b(bVar, new l2.a(i5, bVar.f69c));
        HashMap map = this.f4001c;
        map.clear();
        for (t2.f fVar : fVarArrB) {
            map.put(fVar.getName().toLowerCase(Locale.ROOT), fVar.getValue());
        }
    }
}
