package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h4 f5737a = new h4(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h4 f5738b = new h4(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5739c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5740d = true;

    public final int f(int i5) {
        return this.f5737a.d(i5, 0);
    }

    public final int g(int i5) {
        return this.f5738b.d(i5, 0);
    }

    public final int h(int i5) {
        return f(g(i5));
    }

    public final int i(int i5) {
        return this.f5737a.d(i5, 1);
    }

    public final int a(int i5, int i6) {
        h4 h4Var = this.f5738b;
        h4Var.d(i5, 0);
        int iD = h4Var.d(i5, 1);
        h4 h4Var2 = this.f5737a;
        int iF = h4Var2.f();
        if (iD != -1) {
            h4Var2.h(iD, 1, iF);
        } else {
            h4Var.h(i5, 0, iF);
        }
        h4Var.h(i5, 1, iF);
        h4Var2.h(iF, 0, i6);
        return iF;
    }

    public final void b(int i5, int i6) {
        h4 h4Var = this.f5738b;
        int iD = h4Var.d(i5, 1);
        int iD2 = h4Var.d(i6, 0);
        if (iD2 != -1) {
            if (iD != -1) {
                this.f5737a.h(iD, 1, iD2);
            } else {
                h4Var.h(i5, 0, iD2);
            }
            h4Var.h(i5, 1, h4Var.d(i6, 1));
        }
        if (this.f5740d) {
            int iD3 = h4Var.d(i6, 2);
            int iD4 = h4Var.d(i6, 3);
            if (iD3 != -1) {
                h4Var.h(iD3, 3, iD4);
            } else {
                this.f5739c = iD4;
            }
            if (iD4 != -1) {
                h4Var.h(iD4, 2, iD3);
            }
        }
        h4Var.b(i6);
    }

    public final int c() {
        h4 h4Var = this.f5738b;
        int iF = h4Var.f();
        if (this.f5740d) {
            h4Var.h(iF, 3, this.f5739c);
            int i5 = this.f5739c;
            if (i5 != -1) {
                h4Var.h(i5, 2, iF);
            }
            this.f5739c = iF;
        }
        return iF;
    }

    public final void d(int i5, int i6, int i7) {
        h4 h4Var = this.f5737a;
        h4 h4Var2 = this.f5738b;
        if (i6 != -1) {
            h4Var.h(i6, 1, h4Var.d(i7, 1));
            if (h4Var2.d(i5, 1) == i7) {
                h4Var2.h(i5, 1, i6);
            }
        } else {
            h4Var2.h(i5, 0, h4Var.d(i7, 1));
            if (h4Var2.d(i5, 1) == i7) {
                h4Var2.h(i5, 1, -1);
            }
        }
        h4Var.b(i7);
    }

    public final void e(int i5) {
        int iG = g(i5);
        while (iG != -1) {
            int i6 = i(iG);
            this.f5737a.b(iG);
            iG = i6;
        }
        boolean z5 = this.f5740d;
        h4 h4Var = this.f5738b;
        if (z5) {
            int iD = h4Var.d(i5, 2);
            int iD2 = h4Var.d(i5, 3);
            if (iD != -1) {
                h4Var.h(iD, 3, iD2);
            } else {
                this.f5739c = iD2;
            }
            if (iD2 != -1) {
                h4Var.h(iD2, 2, iD);
            }
        }
        h4Var.b(i5);
    }
}
