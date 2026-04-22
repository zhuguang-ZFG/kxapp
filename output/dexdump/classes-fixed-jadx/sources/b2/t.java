package b2;

import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t extends u<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f1917a;

    public t(u uVar) {
        this.f1917a = uVar;
    }

    @Override // b2.u
    public final Object a(i2.a aVar) {
        if (aVar.Y() != 9) {
            return this.f1917a.a(aVar);
        }
        aVar.K();
        return null;
    }

    @Override // b2.u
    public final void b(i2.b bVar, Object obj) throws IOException {
        if (obj == null) {
            bVar.u();
        } else {
            this.f1917a.b(bVar, obj);
        }
    }
}
