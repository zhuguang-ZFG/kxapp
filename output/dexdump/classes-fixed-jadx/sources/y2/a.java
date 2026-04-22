package y2;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import t2.p;
import v3.o;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a extends v3.a implements d, Cloneable, p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f6116d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<b3.a> f6117e = new AtomicReference<>(null);

    public Object clone() {
        a aVar = (a) super.clone();
        aVar.f5317a = (o) c.a.u(this.f5317a);
        aVar.f5318c = (w3.c) c.a.u(this.f5318c);
        return aVar;
    }

    @Override // y2.d
    public final boolean d() {
        return this.f6116d.get();
    }

    @Override // y2.d
    public final void f(b3.a aVar) {
        if (this.f6116d.get()) {
            return;
        }
        this.f6117e.set(aVar);
    }
}
