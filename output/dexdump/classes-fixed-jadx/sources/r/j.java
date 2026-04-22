package r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j extends p {
    @Override // r.p
    public final void f() {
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
        f fVar = this.f4732h;
        if (fVar.f4705c && !fVar.f4711j) {
            fVar.d((int) ((((f) fVar.f4713l.get(0)).f4708g * ((q.f) this.f4727b).f4435m0) + 0.5f));
        }
    }

    @Override // r.p
    public final void d() {
        p pVar;
        q.d dVar = this.f4727b;
        q.f fVar = (q.f) dVar;
        int i5 = fVar.n0;
        int i6 = fVar.f4436o0;
        int i7 = fVar.f4438q0;
        f fVar2 = this.f4732h;
        if (i7 == 1) {
            if (i5 != -1) {
                fVar2.f4713l.add(dVar.Q.f4396d.f4732h);
                this.f4727b.Q.f4396d.f4732h.f4712k.add(fVar2);
                fVar2.f = i5;
            } else if (i6 != -1) {
                fVar2.f4713l.add(dVar.Q.f4396d.f4733i);
                this.f4727b.Q.f4396d.f4733i.f4712k.add(fVar2);
                fVar2.f = -i6;
            } else {
                fVar2.f4704b = true;
                fVar2.f4713l.add(dVar.Q.f4396d.f4733i);
                this.f4727b.Q.f4396d.f4733i.f4712k.add(fVar2);
            }
            m(this.f4727b.f4396d.f4732h);
            pVar = this.f4727b.f4396d;
        } else {
            if (i5 != -1) {
                fVar2.f4713l.add(dVar.Q.f4398e.f4732h);
                this.f4727b.Q.f4398e.f4732h.f4712k.add(fVar2);
                fVar2.f = i5;
            } else if (i6 != -1) {
                fVar2.f4713l.add(dVar.Q.f4398e.f4733i);
                this.f4727b.Q.f4398e.f4733i.f4712k.add(fVar2);
                fVar2.f = -i6;
            } else {
                fVar2.f4704b = true;
                fVar2.f4713l.add(dVar.Q.f4398e.f4733i);
                this.f4727b.Q.f4398e.f4733i.f4712k.add(fVar2);
            }
            m(this.f4727b.f4398e.f4732h);
            pVar = this.f4727b.f4398e;
        }
        m(pVar.f4733i);
    }

    @Override // r.p
    public final void e() {
        q.d dVar = this.f4727b;
        int i5 = ((q.f) dVar).f4438q0;
        f fVar = this.f4732h;
        if (i5 == 1) {
            dVar.V = fVar.f4708g;
        } else {
            dVar.W = fVar.f4708g;
        }
    }

    public j(q.d dVar) {
        super(dVar);
        dVar.f4396d.f();
        dVar.f4398e.f();
        this.f = ((q.f) dVar).f4438q0;
    }
}
