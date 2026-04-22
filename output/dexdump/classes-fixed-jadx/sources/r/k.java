package r;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends p {
    public k(q.d dVar) {
        super(dVar);
    }

    @Override // r.p
    public final void f() {
        this.f4728c = null;
        this.f4732h.c();
    }

    @Override // r.p
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f4732h;
        fVar2.f4712k.add(fVar);
        fVar.f4713l.add(fVar2);
    }

    @Override // r.p, r.d
    public final void a(d dVar) {
        q.a aVar = (q.a) this.f4727b;
        int i5 = aVar.f4356o0;
        f fVar = this.f4732h;
        Iterator it = fVar.f4713l.iterator();
        int i6 = 0;
        int i7 = -1;
        while (it.hasNext()) {
            int i8 = ((f) it.next()).f4708g;
            if (i7 == -1 || i8 < i7) {
                i7 = i8;
            }
            if (i6 < i8) {
                i6 = i8;
            }
        }
        if (i5 == 0 || i5 == 2) {
            fVar.d(i7 + aVar.f4358q0);
        } else {
            fVar.d(i6 + aVar.f4358q0);
        }
    }

    @Override // r.p
    public final void d() {
        p pVar;
        q.d dVar = this.f4727b;
        if (dVar instanceof q.a) {
            f fVar = this.f4732h;
            fVar.f4704b = true;
            q.a aVar = (q.a) dVar;
            int i5 = aVar.f4356o0;
            boolean z5 = aVar.f4357p0;
            ArrayList arrayList = fVar.f4713l;
            int i6 = 0;
            if (i5 == 0) {
                fVar.f4707e = 4;
                while (i6 < aVar.n0) {
                    q.d dVar2 = aVar.f4439m0[i6];
                    if (z5 || dVar2.f4397d0 != 8) {
                        f fVar2 = dVar2.f4396d.f4732h;
                        fVar2.f4712k.add(fVar);
                        arrayList.add(fVar2);
                    }
                    i6++;
                }
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        fVar.f4707e = 6;
                        while (i6 < aVar.n0) {
                            q.d dVar3 = aVar.f4439m0[i6];
                            if (z5 || dVar3.f4397d0 != 8) {
                                f fVar3 = dVar3.f4398e.f4732h;
                                fVar3.f4712k.add(fVar);
                                arrayList.add(fVar3);
                            }
                            i6++;
                        }
                    } else {
                        if (i5 != 3) {
                            return;
                        }
                        fVar.f4707e = 7;
                        while (i6 < aVar.n0) {
                            q.d dVar4 = aVar.f4439m0[i6];
                            if (z5 || dVar4.f4397d0 != 8) {
                                f fVar4 = dVar4.f4398e.f4733i;
                                fVar4.f4712k.add(fVar);
                                arrayList.add(fVar4);
                            }
                            i6++;
                        }
                    }
                    m(this.f4727b.f4398e.f4732h);
                    pVar = this.f4727b.f4398e;
                    m(pVar.f4733i);
                }
                fVar.f4707e = 5;
                while (i6 < aVar.n0) {
                    q.d dVar5 = aVar.f4439m0[i6];
                    if (z5 || dVar5.f4397d0 != 8) {
                        f fVar5 = dVar5.f4396d.f4733i;
                        fVar5.f4712k.add(fVar);
                        arrayList.add(fVar5);
                    }
                    i6++;
                }
            }
            m(this.f4727b.f4396d.f4732h);
            pVar = this.f4727b.f4396d;
            m(pVar.f4733i);
        }
    }

    @Override // r.p
    public final void e() {
        q.d dVar = this.f4727b;
        if (dVar instanceof q.a) {
            int i5 = ((q.a) dVar).f4356o0;
            f fVar = this.f4732h;
            if (i5 == 0 || i5 == 1) {
                dVar.V = fVar.f4708g;
            } else {
                dVar.W = fVar.f4708g;
            }
        }
    }
}
