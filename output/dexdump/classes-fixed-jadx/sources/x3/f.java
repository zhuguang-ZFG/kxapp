package x3;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import x3.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class f<T, C, E extends d<T, C>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f6031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f6032b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList<E> f6033c = new LinkedList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedList<e<E>> f6034d = new LinkedList<>();

    public f(T t) {
        this.f6031a = t;
    }

    public abstract p3.b a(Object obj);

    public final void d(d dVar) {
        if (this.f6033c.remove(dVar)) {
            return;
        }
        this.f6032b.remove(dVar);
    }

    public final void e() {
        LinkedList<e<E>> linkedList = this.f6034d;
        Iterator<e<E>> it = linkedList.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
        linkedList.clear();
        LinkedList<E> linkedList2 = this.f6033c;
        Iterator<E> it2 = linkedList2.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        linkedList2.clear();
        HashSet hashSet = this.f6032b;
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            ((d) it3.next()).a();
        }
        hashSet.clear();
    }

    public final String toString() {
        return "[route: " + this.f6031a + "][leased: " + this.f6032b.size() + "][available: " + this.f6033c.size() + "][pending: " + this.f6034d.size() + "]";
    }

    public final void b(E e5, boolean z5) {
        if (!this.f6032b.remove(e5)) {
            throw new IllegalStateException(String.format("Entry %s has not been leased from this pool", e5));
        }
        if (z5) {
            this.f6033c.addFirst(e5);
        }
    }

    public final E c(Object obj) {
        if (this.f6033c.isEmpty()) {
            return null;
        }
        if (obj != null) {
            Iterator<E> it = this.f6033c.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (obj.equals(next.f6026g)) {
                    it.remove();
                    this.f6032b.add(next);
                    return next;
                }
            }
        }
        Iterator<E> it2 = this.f6033c.iterator();
        while (it2.hasNext()) {
            E next2 = it2.next();
            if (next2.f6026g == null) {
                it2.remove();
                this.f6032b.add(next2);
                return next2;
            }
        }
        return null;
    }
}
