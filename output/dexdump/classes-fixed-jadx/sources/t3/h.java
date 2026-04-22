package t3;

import java.util.Locale;
import t2.r;
import t2.s;
import t2.y;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h extends a<r> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f4988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a4.b f4989h;

    public h(m mVar, v3.r rVar, s sVar, c3.c cVar) {
        super(mVar, rVar, cVar);
        this.f4988g = sVar == null ? m3.b.f3882b : sVar;
        this.f4989h = new a4.b(128);
    }

    @Override // t3.a
    public final v3.g a(u3.d dVar) throws y {
        a4.b bVar = this.f4989h;
        bVar.f69c = 0;
        if (dVar.a(bVar) == -1) {
            throw new y("The target server failed to respond");
        }
        v3.l lVarB = ((v3.h) this.f4965d).b(bVar, new l2.a(0, bVar.f69c));
        m3.b bVar2 = (m3.b) this.f4988g;
        bVar2.getClass();
        return new v3.g(lVarB, bVar2.f3883a, Locale.getDefault());
    }
}
