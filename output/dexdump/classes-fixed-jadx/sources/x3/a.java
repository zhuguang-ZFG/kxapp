package x3;

import d3.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p3.l;
import x3.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a<T, C, E extends d<T, C>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f6007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c<T, C> f6008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f6009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f6010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedList<E> f6011e;
    public final LinkedList<e<E>> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f6012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f6013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f6014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile int f6015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile int f6016k;

    /* JADX INFO: renamed from: x3.a$a, reason: collision with other inner class name */
    public class C0074a extends f<T, C, E> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f6017e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0074a(Object obj, Object obj2) {
            super(obj);
            this.f6017e = obj2;
        }

        @Override // x3.f
        public final p3.b a(Object obj) {
            p3.a aVar = (p3.a) a.this;
            aVar.getClass();
            e3.a aVar2 = (e3.a) this.f6017e;
            j jVar = (j) obj;
            return new p3.b(aVar.f4297l, Long.toString(p3.a.o.getAndIncrement()), aVar2, jVar, aVar.f4298m, aVar.f4299n);
        }
    }

    public a(l.b bVar) {
        this.f6008b = bVar;
        c.a.e0(2, "Max per route value");
        this.f6014i = 2;
        c.a.e0(20, "Max total value");
        this.f6015j = 20;
        this.f6007a = new ReentrantLock();
        this.f6009c = new HashMap();
        this.f6010d = new HashSet();
        this.f6011e = new LinkedList<>();
        this.f = new LinkedList<>();
        this.f6012g = new HashMap();
    }

    public final f<T, C, E> a(T t) {
        HashMap map = this.f6009c;
        f<T, C, E> fVar = (f) map.get(t);
        if (fVar != null) {
            return fVar;
        }
        C0074a c0074a = new C0074a(t, t);
        map.put(t, c0074a);
        return c0074a;
    }

    public final void c() {
        if (this.f6013h) {
            return;
        }
        this.f6013h = true;
        this.f6007a.lock();
        try {
            Iterator<E> it = this.f6011e.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            Iterator it2 = this.f6010d.iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).a();
            }
            Iterator it3 = this.f6009c.values().iterator();
            while (it3.hasNext()) {
                ((f) it3.next()).e();
            }
            this.f6009c.clear();
            this.f6010d.clear();
            this.f6011e.clear();
        } finally {
            this.f6007a.unlock();
        }
    }

    public final String toString() {
        return "[leased: " + this.f6010d + "][available: " + this.f6011e + "][pending: " + this.f + "]";
    }

    public final void b(p3.b bVar, boolean z5) {
        this.f6007a.lock();
        try {
            if (this.f6010d.remove(bVar)) {
                f<T, C, E> fVarA = a(bVar.f6022b);
                fVarA.b(bVar, z5);
                if (!z5 || this.f6013h) {
                    bVar.a();
                } else {
                    this.f6011e.addFirst(bVar);
                }
                e<E> eVarPoll = fVarA.f6034d.poll();
                if (eVarPoll != null) {
                    this.f.remove(eVarPoll);
                } else {
                    eVarPoll = this.f.poll();
                }
                if (eVarPoll != null) {
                    Lock lock = eVarPoll.f6027a;
                    lock.lock();
                    try {
                        eVarPoll.f6028c.signalAll();
                        lock.unlock();
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                }
            }
        } finally {
            this.f6007a.unlock();
        }
    }
}
