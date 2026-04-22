package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.SavedStateHandleController;
import androidx.savedstate.Recreator;
import k.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"RestrictedApi"})
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f1892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Recreator.a f1894d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.b<String, b> f1891a = new k.b<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1895e = true;

    /* JADX INFO: renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0015a {
        void a(c cVar);
    }

    public interface b {
        Bundle a();
    }

    public final Bundle a(String str) {
        if (!this.f1893c) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f1892b;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        this.f1892b.remove(str);
        if (this.f1892b.isEmpty()) {
            this.f1892b = null;
        }
        return bundle2;
    }

    public final void b(String str, b bVar) {
        b bVar2;
        k.b<String, b> bVar3 = this.f1891a;
        b.c<String, b> cVarA = bVar3.a(str);
        if (cVarA != null) {
            bVar2 = cVarA.f3536c;
        } else {
            b.c<K, V> cVar = new b.c<>(str, bVar);
            bVar3.f3534e++;
            b.c cVar2 = bVar3.f3532c;
            if (cVar2 == null) {
                bVar3.f3531a = cVar;
            } else {
                cVar2.f3537d = cVar;
                cVar.f3538e = cVar2;
            }
            bVar3.f3532c = cVar;
            bVar2 = null;
        }
        if (bVar2 != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void c() {
        if (!this.f1895e) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f1894d == null) {
            this.f1894d = new Recreator.a(this);
        }
        try {
            SavedStateHandleController.a.class.getDeclaredConstructor(new Class[0]);
            this.f1894d.f1889a.add(SavedStateHandleController.a.class.getName());
        } catch (NoSuchMethodException e5) {
            throw new IllegalArgumentException("Class" + SavedStateHandleController.a.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e5);
        }
    }
}
