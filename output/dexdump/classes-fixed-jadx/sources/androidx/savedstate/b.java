package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.f;
import androidx.lifecycle.h;
import androidx.lifecycle.j;
import androidx.lifecycle.k;
import androidx.savedstate.a;
import java.util.Map;
import k.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1897b = new a();

    public b(c cVar) {
        this.f1896a = cVar;
    }

    public final void a(Bundle bundle) {
        c cVar = this.f1896a;
        f lifecycle = cVar.getLifecycle();
        if (((k) lifecycle).f1479b != f.c.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(cVar));
        final a aVar = this.f1897b;
        if (aVar.f1893c) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            aVar.f1892b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        lifecycle.a(new h() { // from class: androidx.savedstate.SavedStateRegistry$1
            @Override // androidx.lifecycle.h
            public final void a(j jVar, f.b bVar) {
                boolean z5;
                if (bVar == f.b.ON_START) {
                    z5 = true;
                } else if (bVar != f.b.ON_STOP) {
                    return;
                } else {
                    z5 = false;
                }
                aVar.f1895e = z5;
            }
        });
        aVar.f1893c = true;
    }

    public final void b(Bundle bundle) {
        a aVar = this.f1897b;
        aVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f1892b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        k.b<String, a.b> bVar = aVar.f1891a;
        bVar.getClass();
        b.d dVar = new b.d();
        bVar.f3533d.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((a.b) entry.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
