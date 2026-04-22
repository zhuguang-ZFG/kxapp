package androidx.lifecycle;

import androidx.lifecycle.f;
import androidx.savedstate.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class SavedStateHandleController implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1458b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f1459c;

    public static final class a implements a.InterfaceC0015a {
        @Override // androidx.savedstate.a.InterfaceC0015a
        public final void a(androidx.savedstate.c cVar) {
            HashMap<String, w> map;
            if (!(cVar instanceof z)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
            }
            y viewModelStore = ((z) cVar).getViewModelStore();
            androidx.savedstate.a savedStateRegistry = cVar.getSavedStateRegistry();
            viewModelStore.getClass();
            Iterator it = new HashSet(viewModelStore.f1521a.keySet()).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = viewModelStore.f1521a;
                if (!zHasNext) {
                    break;
                } else {
                    SavedStateHandleController.h(map.get((String) it.next()), savedStateRegistry, cVar.getLifecycle());
                }
            }
            if (new HashSet(map.keySet()).isEmpty()) {
                return;
            }
            savedStateRegistry.c();
        }
    }

    public SavedStateHandleController(String str, u uVar) {
        this.f1457a = str;
        this.f1459c = uVar;
    }

    public static void i(final f fVar, final androidx.savedstate.a aVar) {
        f.c cVar = ((k) fVar).f1479b;
        if (cVar == f.c.INITIALIZED || cVar.a(f.c.STARTED)) {
            aVar.c();
        } else {
            fVar.a(new h() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.h
                public final void a(j jVar, f.b bVar) {
                    if (bVar == f.b.ON_START) {
                        fVar.b(this);
                        aVar.c();
                    }
                }
            });
        }
    }

    @Override // androidx.lifecycle.h
    public final void a(j jVar, f.b bVar) {
        if (bVar == f.b.ON_DESTROY) {
            this.f1458b = false;
            jVar.getLifecycle().b(this);
        }
    }

    public static void h(w wVar, androidx.savedstate.a aVar, f fVar) {
        Object obj;
        boolean z5;
        HashMap map = wVar.f1514a;
        if (map == null) {
            obj = null;
        } else {
            synchronized (map) {
                obj = wVar.f1514a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController == null || (z5 = savedStateHandleController.f1458b)) {
            return;
        }
        if (z5) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        savedStateHandleController.f1458b = true;
        fVar.a(savedStateHandleController);
        aVar.b(savedStateHandleController.f1457a, savedStateHandleController.f1459c.f1506d);
        i(fVar, aVar);
    }
}
