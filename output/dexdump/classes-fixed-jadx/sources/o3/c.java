package o3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements v2.d, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeSet<i3.c> f4126a = new TreeSet<>(new i3.e());

    @Override // v2.d
    public final synchronized ArrayList a() {
        return new ArrayList(this.f4126a);
    }

    @Override // v2.d
    public final synchronized boolean b(Date date) {
        boolean z5;
        Iterator<i3.c> it = this.f4126a.iterator();
        z5 = false;
        while (it.hasNext()) {
            if (it.next().d(date)) {
                it.remove();
                z5 = true;
            }
        }
        return z5;
    }

    @Override // v2.d
    public final synchronized void c(i3.c cVar) {
        if (cVar != null) {
            this.f4126a.remove(cVar);
            if (!cVar.d(new Date())) {
                this.f4126a.add(cVar);
            }
        }
    }

    public final synchronized String toString() {
        return this.f4126a.toString();
    }
}
