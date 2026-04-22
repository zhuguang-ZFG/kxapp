package androidx.fragment.app;

import androidx.lifecycle.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l0 implements androidx.savedstate.c, androidx.lifecycle.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.y f1338a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.lifecycle.k f1339c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.savedstate.b f1340d = null;

    public l0(androidx.lifecycle.y yVar) {
        this.f1338a = yVar;
    }

    public final void a(f.b bVar) {
        this.f1339c.e(bVar);
    }

    @Override // androidx.lifecycle.j
    public final androidx.lifecycle.f getLifecycle() {
        b();
        return this.f1339c;
    }

    @Override // androidx.lifecycle.z
    public final androidx.lifecycle.y getViewModelStore() {
        b();
        return this.f1338a;
    }

    public final void b() {
        if (this.f1339c == null) {
            this.f1339c = new androidx.lifecycle.k(this);
            this.f1340d = new androidx.savedstate.b(this);
        }
    }

    @Override // androidx.savedstate.c
    public final androidx.savedstate.a getSavedStateRegistry() {
        b();
        return this.f1340d.f1897b;
    }
}
