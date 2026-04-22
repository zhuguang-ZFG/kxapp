package androidx.lifecycle;

import androidx.lifecycle.f;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class CompositeGeneratedAdaptersObserver implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e[] f1438a;

    public CompositeGeneratedAdaptersObserver(e[] eVarArr) {
        this.f1438a = eVarArr;
    }

    @Override // androidx.lifecycle.h
    public final void a(j jVar, f.b bVar) {
        new HashMap();
        e[] eVarArr = this.f1438a;
        for (e eVar : eVarArr) {
            eVar.a();
        }
        for (e eVar2 : eVarArr) {
            eVar2.a();
        }
    }
}
