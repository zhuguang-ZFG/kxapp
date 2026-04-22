package v3;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a implements t2.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f5317a = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public w3.c f5318c = null;

    @Override // t2.o
    @Deprecated
    public w3.c k() {
        if (this.f5318c == null) {
            this.f5318c = new w3.b();
        }
        return this.f5318c;
    }

    @Override // t2.o
    public final void A(String str) {
        i iVar = new i(null, this.f5317a.f5360a);
        while (iVar.hasNext()) {
            if (str.equalsIgnoreCase(iVar.b().getName())) {
                iVar.remove();
            }
        }
    }

    @Override // t2.o
    public final void B(t2.e[] eVarArr) {
        ArrayList arrayList = this.f5317a.f5360a;
        arrayList.clear();
        if (eVarArr == null) {
            return;
        }
        Collections.addAll(arrayList, eVarArr);
    }

    @Override // t2.o
    public final boolean F(String str) {
        o oVar = this.f5317a;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = oVar.f5360a;
            if (i5 >= arrayList.size()) {
                return false;
            }
            if (((t2.e) arrayList.get(i5)).getName().equalsIgnoreCase(str)) {
                return true;
            }
            i5++;
        }
    }

    @Override // t2.o
    public final t2.e J(String str) {
        o oVar = this.f5317a;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = oVar.f5360a;
            if (i5 >= arrayList.size()) {
                return null;
            }
            t2.e eVar = (t2.e) arrayList.get(i5);
            if (eVar.getName().equalsIgnoreCase(str)) {
                return eVar;
            }
            i5++;
        }
    }

    @Override // t2.o
    public final t2.e[] K() {
        ArrayList arrayList = this.f5317a.f5360a;
        return (t2.e[]) arrayList.toArray(new t2.e[arrayList.size()]);
    }

    @Override // t2.o
    public final t2.g L() {
        return new i(null, this.f5317a.f5360a);
    }

    @Override // t2.o
    public final t2.e[] P(String str) {
        o oVar = this.f5317a;
        oVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = oVar.f5360a;
            if (i5 >= arrayList2.size()) {
                return (t2.e[]) arrayList.toArray(new t2.e[arrayList.size()]);
            }
            t2.e eVar = (t2.e) arrayList2.get(i5);
            if (eVar.getName().equalsIgnoreCase(str)) {
                arrayList.add(eVar);
            }
            i5++;
        }
    }

    @Override // t2.o
    public final void o() {
        o oVar = this.f5317a;
        b bVar = new b("Proxy-Connection", "Keep-Alive");
        int i5 = 0;
        while (true) {
            ArrayList arrayList = oVar.f5360a;
            if (i5 >= arrayList.size()) {
                arrayList.add(bVar);
                return;
            } else {
                if (((t2.e) arrayList.get(i5)).getName().equalsIgnoreCase(bVar.f5319a)) {
                    arrayList.set(i5, bVar);
                    return;
                }
                i5++;
            }
        }
    }

    @Override // t2.o
    public final void r(String str, String str2) {
        o oVar = this.f5317a;
        oVar.f5360a.add(new b(str, str2));
    }

    @Override // t2.o
    public final t2.g y(String str) {
        return new i(str, this.f5317a.f5360a);
    }

    @Override // t2.o
    public final void z(t2.e eVar) {
        o oVar = this.f5317a;
        if (eVar == null) {
            oVar.getClass();
        } else {
            oVar.f5360a.add(eVar);
        }
    }
}
