package q;

import java.util.ArrayList;
import q.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends d {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f4435m0 = -1.0f;
    public int n0 = -1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f4436o0 = -1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public c f4437p0 = this.F;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f4438q0 = 0;
    public boolean r0;

    public f() {
        this.N.clear();
        this.N.add(this.f4437p0);
        int length = this.M.length;
        for (int i5 = 0; i5 < length; i5++) {
            this.M[i5] = this.f4437p0;
        }
    }

    public final void F(int i5) {
        if (this.f4438q0 == i5) {
            return;
        }
        this.f4438q0 = i5;
        ArrayList<c> arrayList = this.N;
        arrayList.clear();
        this.f4437p0 = this.f4438q0 == 1 ? this.E : this.F;
        arrayList.add(this.f4437p0);
        c[] cVarArr = this.M;
        int length = cVarArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            cVarArr[i6] = this.f4437p0;
        }
    }

    @Override // q.d
    public final boolean c() {
        return true;
    }

    @Override // q.d
    public final c g(c.a aVar) {
        switch (aVar) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
            case RIGHT:
                if (this.f4438q0 == 1) {
                    return this.f4437p0;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.f4438q0 == 0) {
                    return this.f4437p0;
                }
                break;
        }
        throw new AssertionError(aVar.name());
    }

    @Override // q.d
    public final boolean t() {
        return this.r0;
    }

    @Override // q.d
    public final boolean u() {
        return this.r0;
    }

    @Override // q.d
    public final void E(p.c cVar, boolean z5) {
        if (this.Q == null) {
            return;
        }
        c cVar2 = this.f4437p0;
        cVar.getClass();
        int iO = p.c.o(cVar2);
        if (this.f4438q0 == 1) {
            this.V = iO;
            this.W = 0;
            z(this.Q.i());
            C(0);
            return;
        }
        this.V = 0;
        this.W = iO;
        C(this.Q.k());
        z(0);
    }

    @Override // q.d
    public final void b(p.c cVar, boolean z5) {
        e eVar = (e) this.Q;
        if (eVar == null) {
            return;
        }
        Object objG = eVar.g(c.a.LEFT);
        Object objG2 = eVar.g(c.a.RIGHT);
        d dVar = this.Q;
        boolean z6 = dVar != null && dVar.P[0] == 2;
        if (this.f4438q0 == 0) {
            objG = eVar.g(c.a.TOP);
            objG2 = eVar.g(c.a.BOTTOM);
            d dVar2 = this.Q;
            z6 = dVar2 != null && dVar2.P[1] == 2;
        }
        if (this.r0) {
            c cVar2 = this.f4437p0;
            if (cVar2.f4376c) {
                p.g gVarL = cVar.l(cVar2);
                cVar.d(gVarL, this.f4437p0.c());
                if (this.n0 != -1) {
                    if (z6) {
                        cVar.f(cVar.l(objG2), gVarL, 0, 5);
                    }
                } else if (this.f4436o0 != -1 && z6) {
                    p.g gVarL2 = cVar.l(objG2);
                    cVar.f(gVarL, cVar.l(objG), 0, 5);
                    cVar.f(gVarL2, gVarL, 0, 5);
                }
                this.r0 = false;
                return;
            }
        }
        if (this.n0 != -1) {
            p.g gVarL3 = cVar.l(this.f4437p0);
            cVar.e(gVarL3, cVar.l(objG), this.n0, 8);
            if (z6) {
                cVar.f(cVar.l(objG2), gVarL3, 0, 5);
                return;
            }
            return;
        }
        if (this.f4436o0 != -1) {
            p.g gVarL4 = cVar.l(this.f4437p0);
            p.g gVarL5 = cVar.l(objG2);
            cVar.e(gVarL4, gVarL5, -this.f4436o0, 8);
            if (z6) {
                cVar.f(gVarL4, cVar.l(objG), 0, 5);
                cVar.f(gVarL5, gVarL4, 0, 5);
                return;
            }
            return;
        }
        if (this.f4435m0 != -1.0f) {
            p.g gVarL6 = cVar.l(this.f4437p0);
            p.g gVarL7 = cVar.l(objG2);
            float f = this.f4435m0;
            p.b bVarM = cVar.m();
            bVarM.f4187d.d(gVarL6, -1.0f);
            bVarM.f4187d.d(gVarL7, f);
            cVar.c(bVarM);
        }
    }
}
