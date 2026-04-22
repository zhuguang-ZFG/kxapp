package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.os.Looper;
import androidx.lifecycle.f;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import k.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<j> f1480c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.a<i, a> f1478a = new k.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1481d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1482e = false;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<f.c> f1483g = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f.c f1479b = f.c.INITIALIZED;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1484h = true;

    public k(j jVar) {
        this.f1480c = new WeakReference<>(jVar);
    }

    @Override // androidx.lifecycle.f
    public final void b(i iVar) {
        d("removeObserver");
        this.f1478a.b(iVar);
    }

    public final void e(f.b bVar) {
        d("handleLifecycleEvent");
        f(bVar.a());
    }

    public final void f(f.c cVar) {
        if (this.f1479b == cVar) {
            return;
        }
        this.f1479b = cVar;
        if (this.f1482e || this.f1481d != 0) {
            this.f = true;
            return;
        }
        this.f1482e = true;
        g();
        this.f1482e = false;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f.c f1485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h f1486b;

        public a(i iVar, f.c cVar) {
            h reflectiveGenericLifecycleObserver;
            HashMap map = m.f1487a;
            boolean z5 = iVar instanceof h;
            boolean z6 = iVar instanceof d;
            if (z5 && z6) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((d) iVar, (h) iVar);
            } else if (z6) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((d) iVar, null);
            } else if (z5) {
                reflectiveGenericLifecycleObserver = (h) iVar;
            } else {
                Class<?> cls = iVar.getClass();
                if (m.c(cls) == 2) {
                    List list = (List) m.f1488b.get(cls);
                    if (list.size() == 1) {
                        reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(m.a((Constructor) list.get(0), iVar));
                    } else {
                        e[] eVarArr = new e[list.size()];
                        for (int i5 = 0; i5 < list.size(); i5++) {
                            eVarArr[i5] = m.a((Constructor) list.get(i5), iVar);
                        }
                        reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(eVarArr);
                    }
                } else {
                    reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(iVar);
                }
            }
            this.f1486b = reflectiveGenericLifecycleObserver;
            this.f1485a = cVar;
        }

        public final void a(j jVar, f.b bVar) {
            f.c cVarA = bVar.a();
            f.c cVar = this.f1485a;
            if (cVarA.compareTo(cVar) < 0) {
                cVar = cVarA;
            }
            this.f1485a = cVar;
            this.f1486b.a(jVar, bVar);
            this.f1485a = cVarA;
        }
    }

    @Override // androidx.lifecycle.f
    public final void a(i iVar) {
        j jVar;
        d("addObserver");
        f.c cVar = this.f1479b;
        f.c cVar2 = f.c.DESTROYED;
        if (cVar != cVar2) {
            cVar2 = f.c.INITIALIZED;
        }
        a aVar = new a(iVar, cVar2);
        k.a<i, a> aVar2 = this.f1478a;
        if (aVar2.c(iVar, aVar) == null && (jVar = this.f1480c.get()) != null) {
            boolean z5 = this.f1481d != 0 || this.f1482e;
            f.c cVarC = c(iVar);
            this.f1481d++;
            while (aVar.f1485a.compareTo(cVarC) < 0 && aVar2.f.containsKey(iVar)) {
                f.c cVar3 = aVar.f1485a;
                ArrayList<f.c> arrayList = this.f1483g;
                arrayList.add(cVar3);
                int iOrdinal = aVar.f1485a.ordinal();
                f.b bVar = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : f.b.ON_RESUME : f.b.ON_START : f.b.ON_CREATE;
                if (bVar == null) {
                    throw new IllegalStateException("no event up from " + aVar.f1485a);
                }
                aVar.a(jVar, bVar);
                arrayList.remove(arrayList.size() - 1);
                cVarC = c(iVar);
            }
            if (!z5) {
                g();
            }
            this.f1481d--;
        }
    }

    public final f.c c(i iVar) {
        k.a<i, a> aVar = this.f1478a;
        b.c<i, a> cVar = aVar.f.containsKey(iVar) ? aVar.f.get(iVar).f3538e : null;
        f.c cVar2 = cVar != null ? cVar.f3536c.f1485a : null;
        ArrayList<f.c> arrayList = this.f1483g;
        f.c cVar3 = arrayList.isEmpty() ? null : arrayList.get(arrayList.size() - 1);
        f.c cVar4 = this.f1479b;
        if (cVar2 == null || cVar2.compareTo(cVar4) >= 0) {
            cVar2 = cVar4;
        }
        return (cVar3 == null || cVar3.compareTo(cVar2) >= 0) ? cVar2 : cVar3;
    }

    @SuppressLint({"RestrictedApi"})
    public final void d(String str) {
        if (this.f1484h) {
            j.a.k().f3447b.getClass();
            if (!(Looper.getMainLooper().getThread() == Thread.currentThread())) {
                throw new IllegalStateException(androidx.activity.b.l("Method ", str, " must be called on the main thread"));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        boolean z5;
        j jVar = this.f1480c.get();
        if (jVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            k.a<i, a> aVar = this.f1478a;
            if (aVar.f3534e == 0) {
                z5 = true;
            } else {
                f.c cVar = aVar.f3531a.f3536c.f1485a;
                f.c cVar2 = aVar.f3532c.f3536c.f1485a;
                if (cVar != cVar2 || this.f1479b != cVar2) {
                    z5 = false;
                }
            }
            this.f = false;
            if (z5) {
                return;
            }
            int iCompareTo = this.f1479b.compareTo(aVar.f3531a.f3536c.f1485a);
            ArrayList<f.c> arrayList = this.f1483g;
            HashMap<i, b.c<i, a>> map = aVar.f;
            WeakHashMap<b.f<K, V>, Boolean> weakHashMap = aVar.f3533d;
            if (iCompareTo < 0) {
                b.C0050b c0050b = new b.C0050b(aVar.f3532c, aVar.f3531a);
                weakHashMap.put(c0050b, Boolean.FALSE);
                while (c0050b.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) c0050b.next();
                    a aVar2 = (a) entry.getValue();
                    while (aVar2.f1485a.compareTo(this.f1479b) > 0 && !this.f && map.containsKey(entry.getKey())) {
                        int iOrdinal = aVar2.f1485a.ordinal();
                        f.b bVar = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? null : f.b.ON_PAUSE : f.b.ON_STOP : f.b.ON_DESTROY;
                        if (bVar == null) {
                            throw new IllegalStateException("no event down from " + aVar2.f1485a);
                        }
                        arrayList.add(bVar.a());
                        aVar2.a(jVar, bVar);
                        arrayList.remove(arrayList.size() - 1);
                    }
                }
            }
            b.c<i, a> cVar3 = aVar.f3532c;
            if (!this.f && cVar3 != null && this.f1479b.compareTo(cVar3.f3536c.f1485a) > 0) {
                b.d dVar = new b.d();
                weakHashMap.put(dVar, Boolean.FALSE);
                while (dVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) dVar.next();
                    a aVar3 = (a) entry2.getValue();
                    while (aVar3.f1485a.compareTo(this.f1479b) < 0 && !this.f && map.containsKey(entry2.getKey())) {
                        arrayList.add(aVar3.f1485a);
                        int iOrdinal2 = aVar3.f1485a.ordinal();
                        f.b bVar2 = iOrdinal2 != 1 ? iOrdinal2 != 2 ? iOrdinal2 != 3 ? null : f.b.ON_RESUME : f.b.ON_START : f.b.ON_CREATE;
                        if (bVar2 == null) {
                            throw new IllegalStateException("no event up from " + aVar3.f1485a);
                        }
                        aVar3.a(jVar, bVar2);
                        arrayList.remove(arrayList.size() - 1);
                    }
                }
            }
        }
    }
}
