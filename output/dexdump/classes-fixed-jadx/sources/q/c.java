package q;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.o;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f4377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4378e;
    public c f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p.g f4381i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<c> f4374a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4379g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4380h = -1;

    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public c(d dVar, a aVar) {
        this.f4377d = dVar;
        this.f4378e = aVar;
    }

    public final void b(int i5, o oVar, ArrayList arrayList) {
        HashSet<c> hashSet = this.f4374a;
        if (hashSet != null) {
            Iterator<c> it = hashSet.iterator();
            while (it.hasNext()) {
                r.i.a(it.next().f4377d, i5, arrayList, oVar);
            }
        }
    }

    public final int c() {
        if (this.f4376c) {
            return this.f4375b;
        }
        return 0;
    }

    public final boolean f() {
        return this.f != null;
    }

    public final void g() {
        HashSet<c> hashSet;
        c cVar = this.f;
        if (cVar != null && (hashSet = cVar.f4374a) != null) {
            hashSet.remove(this);
            if (this.f.f4374a.size() == 0) {
                this.f.f4374a = null;
            }
        }
        this.f4374a = null;
        this.f = null;
        this.f4379g = 0;
        this.f4380h = -1;
        this.f4376c = false;
        this.f4375b = 0;
    }

    public final void h() {
        p.g gVar = this.f4381i;
        if (gVar == null) {
            this.f4381i = new p.g(1);
        } else {
            gVar.c();
        }
    }

    public final void i(int i5) {
        this.f4375b = i5;
        this.f4376c = true;
    }

    public final void a(c cVar, int i5, int i6) {
        if (cVar == null) {
            g();
            return;
        }
        this.f = cVar;
        if (cVar.f4374a == null) {
            cVar.f4374a = new HashSet<>();
        }
        HashSet<c> hashSet = this.f.f4374a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i5 > 0) {
            this.f4379g = i5;
        } else {
            this.f4379g = 0;
        }
        this.f4380h = i6;
    }

    public final int d() {
        c cVar;
        if (this.f4377d.f4397d0 == 8) {
            return 0;
        }
        int i5 = this.f4380h;
        return (i5 <= -1 || (cVar = this.f) == null || cVar.f4377d.f4397d0 != 8) ? this.f4379g : i5;
    }

    public final boolean e() {
        c cVar;
        HashSet<c> hashSet = this.f4374a;
        if (hashSet == null) {
            return false;
        }
        for (c cVar2 : hashSet) {
            a aVar = cVar2.f4378e;
            int iOrdinal = aVar.ordinal();
            d dVar = cVar2.f4377d;
            switch (iOrdinal) {
                case 0:
                case 5:
                case 6:
                case 7:
                case 8:
                    cVar = null;
                    break;
                case 1:
                    cVar = dVar.G;
                    break;
                case 2:
                    cVar = dVar.H;
                    break;
                case 3:
                    cVar = dVar.E;
                    break;
                case 4:
                    cVar = dVar.F;
                    break;
                default:
                    throw new AssertionError(aVar.name());
            }
            if (cVar.f()) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f4377d.f4399e0 + ":" + this.f4378e.toString();
    }
}
