package androidx.lifecycle;

import androidx.lifecycle.b;
import androidx.lifecycle.f;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class ReflectiveGenericLifecycleObserver implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a f1456b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1455a = obj;
        this.f1456b = b.f1463c.b(obj.getClass());
    }

    @Override // androidx.lifecycle.h
    public final void a(j jVar, f.b bVar) {
        HashMap map = this.f1456b.f1466a;
        List list = (List) map.get(bVar);
        Object obj = this.f1455a;
        b.a.a(list, jVar, bVar, obj);
        b.a.a((List) map.get(f.b.ON_ANY), jVar, bVar, obj);
    }
}
