package e2;

import b2.u;
import b2.v;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h extends u<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3064b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.i f3065a;

    public class a implements v {
        @Override // b2.v
        public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
            if (aVar.f3364a == Object.class) {
                return new h(iVar);
            }
            return null;
        }
    }

    public h(b2.i iVar) {
        this.f3065a = iVar;
    }

    @Override // b2.u
    public final Object a(i2.a aVar) {
        int iD = p.f.d(aVar.Y());
        if (iD == 0) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.u()) {
                arrayList.add(a(aVar));
            }
            aVar.h();
            return arrayList;
        }
        if (iD == 2) {
            d2.q qVar = new d2.q();
            aVar.b();
            while (aVar.u()) {
                qVar.put(aVar.F(), a(aVar));
            }
            aVar.k();
            return qVar;
        }
        if (iD == 5) {
            return aVar.P();
        }
        if (iD == 6) {
            return Double.valueOf(aVar.A());
        }
        if (iD == 7) {
            return Boolean.valueOf(aVar.z());
        }
        if (iD != 8) {
            throw new IllegalStateException();
        }
        aVar.K();
        return null;
    }

    @Override // b2.u
    public final void b(i2.b bVar, Object obj) throws IOException {
        if (obj == null) {
            bVar.u();
            return;
        }
        Class<?> cls = obj.getClass();
        b2.i iVar = this.f3065a;
        iVar.getClass();
        u uVarF = iVar.f(new h2.a(cls));
        if (!(uVarF instanceof h)) {
            uVarF.b(bVar, obj);
        } else {
            bVar.d();
            bVar.k();
        }
    }
}
