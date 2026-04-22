package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5661b = 124234251;
    public boolean f = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5664e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5660a = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h4 f5663d = new h4(7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f5662c = null;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5665a = false;

        public a() {
        }

        public a(int i5) {
        }

        public abstract int a(n4 n4Var, int i5, int i6);

        public void b(int i5) {
        }

        public void c(int i5) {
        }

        public void d(int i5) {
        }
    }

    public static abstract class b {
        public abstract int a(n4 n4Var, int i5);
    }

    public final int b(int i5) {
        if (this.f5660a == -1) {
            this.f5660a = g();
        }
        return d(i5, 0, this.f5660a);
    }

    public final void e(int i5, int i6, int i7) {
        int iD;
        h4 h4Var = this.f5663d;
        if (i5 != -1) {
            iD = m(i5);
            h4Var.h(i5, 5, i6);
        } else {
            iD = i7 == -1 ? -1 : h4Var.d(i7, 2);
        }
        h4Var.h(i6, 5, iD);
        if (iD != -1) {
            h4Var.h(iD, 6, i6);
        }
        h4Var.h(i6, 6, i5);
        if (i5 == (i7 == -1 ? -1 : h4Var.d(i7, 1))) {
            h4Var.h(i7, 1, i6);
        }
        if (i5 == -1) {
            h4Var.h(i7, 2, i6);
        }
        h4Var.h(i7, 4, (i7 == -1 ? 0 : h4Var.d(i7, 4)) + 1);
    }

    public final int i(int i5) {
        return this.f5663d.d(i5, 3);
    }

    public final int j(int i5) {
        return this.f5663d.d(i5, 0);
    }

    public final int k(int i5) {
        return this.f5663d.d(i5, 6);
    }

    public final int l(int i5) {
        return this.f5663d.d(i5, 2);
    }

    public final int m(int i5) {
        return this.f5663d.d(i5, 5);
    }

    public final int n(int i5) {
        return this.f5663d.d(i5, 1);
    }

    public final int o(int i5) {
        if (i5 == -1) {
            return -1;
        }
        return this.f5663d.d(i5, 0);
    }

    public final void r(int i5) {
        int iN = n(i5);
        w(iN, l(i5));
        w(i5, iN);
        int iJ = j(iN);
        x(i5, iJ);
        if (iJ != -1) {
            w(iJ, i5);
        }
        v(iN, i5);
        int iL = l(iN);
        if (iL != -1) {
            if (j(iL) == i5) {
                v(iL, iN);
            } else {
                x(iL, iN);
            }
        }
    }

    public final void s(int i5) {
        int iL = l(i5);
        w(i5, l(iL));
        w(iL, i5);
        int iN = n(i5);
        v(iL, iN);
        if (iN != -1) {
            w(iN, iL);
        }
        x(i5, iL);
        int iL2 = l(i5);
        if (iL2 != -1) {
            if (j(iL2) == iL) {
                v(iL2, i5);
            } else {
                x(iL2, i5);
            }
        }
    }

    public final void v(int i5, int i6) {
        this.f5663d.h(i5, 0, i6);
    }

    public final void w(int i5, int i6) {
        this.f5663d.h(i5, 2, i6);
    }

    public final void x(int i5, int i6) {
        this.f5663d.h(i5, 1, i6);
    }

    public final void y(int i5, int i6) {
        this.f5663d.h(i6, 0, i5);
    }

    public final int a(int i5) {
        if (this.f5660a == -1) {
            this.f5660a = g();
        }
        int i6 = this.f5660a;
        if (o(i6) == -1) {
            int iP = p(i5);
            y(iP, i6);
            e(-1, iP, i6);
            return iP;
        }
        int iD = i6 == -1 ? -1 : this.f5663d.d(i6, 2);
        int iP2 = p(i5);
        x(iD, iP2);
        w(iP2, iD);
        f(iP2);
        if (l(iP2) == -1) {
            y(iP2, i6);
        }
        e(-1, iP2, i6);
        return iP2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0059 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(int i5, int i6, int i7) {
        boolean z5;
        int iN;
        int iP;
        if (this.f5660a == -1) {
            this.f5660a = g();
        }
        int i8 = this.f5660a;
        if (o(i8) == -1) {
            int iP2 = p(i7);
            y(iP2, i8);
            e(-1, iP2, i8);
            return iP2;
        }
        int iA = i6 != -1 ? this.f5662c.a(this, i7, i6) : -1;
        boolean z6 = true;
        int iA2 = i5 != -1 ? this.f5662c.a(this, i7, i5) : 1;
        if (iA == 0 || iA2 == 0) {
            a aVar = this.f5662c;
            if (aVar.f5665a) {
                aVar.b(i7);
            }
            if (iA == 0) {
                i5 = i6;
            }
            this.f5663d.h(i8, 3, i5);
            return -1;
        }
        if (i6 == -1 || i5 == -1) {
            z5 = i6 != -1;
        } else {
            int i9 = this.f5661b;
            if (i9 > ((((1103515245 * i9) + 12345) & Integer.MAX_VALUE) >> 1)) {
            }
        }
        if (z5) {
            i5 = i6;
        } else {
            iA = iA2;
        }
        while (true) {
            if (iA >= 0) {
                iN = n(i5);
                if (iN == -1) {
                    int iK = k(i5);
                    int iP3 = p(i7);
                    x(i5, iP3);
                    w(iP3, i5);
                    i5 = iK;
                    iP = iP3;
                    break;
                }
                i5 = iN;
                if (!z6) {
                    iA *= -1;
                    z6 = false;
                }
            } else {
                iN = j(i5);
                if (iN == -1) {
                    iP = p(i7);
                    v(i5, iP);
                    w(iP, i5);
                    break;
                }
                i5 = iN;
                if (!z6) {
                }
            }
        }
        f(iP);
        if (l(iP) == -1) {
            y(iP, i8);
        }
        e(i5, iP, i8);
        return iP;
    }

    public final void f(int i5) {
        if (!this.f) {
            return;
        }
        h4 h4Var = this.f5663d;
        int iD = h4Var.d(i5, 4);
        while (true) {
            int iL = l(i5);
            if (iL == -1 || h4Var.d(iL, 4) <= iD) {
                return;
            }
            if (j(iL) == i5) {
                s(i5);
            } else {
                r(iL);
            }
        }
    }

    public final int g() {
        h4 h4Var = this.f5663d;
        int iF = h4Var.f();
        h4Var.h(iF, 4, 0);
        h4Var.h(iF, 5, -1);
        return iF;
    }

    public final void h(int i5) {
        int iJ;
        int iN;
        int iK;
        int i6 = this.f5664e;
        if (i6 >= 0) {
            this.f5664e = i6 - Integer.MAX_VALUE;
        }
        a aVar = this.f5662c;
        if (aVar != null && aVar.f5665a) {
            aVar.c(i(i5));
        }
        int i7 = this.f5660a;
        boolean z5 = this.f;
        h4 h4Var = this.f5663d;
        if (z5) {
            h4Var.h(i5, 4, Integer.MAX_VALUE);
            int iO = o(i7);
            boolean z6 = iO == i5;
            if (z6) {
                iJ = j(iO);
                iN = n(iO);
                if (iJ == -1 && iN == -1) {
                    q(iO, i7);
                    if (iO != -1) {
                        h4Var.b(iO);
                    }
                    y(-1, i7);
                    return;
                }
            } else {
                iJ = -1;
                iN = -1;
            }
            int iJ2 = j(i5);
            int iN2 = n(i5);
            int iD = h4Var.d(i5, 4);
            while (true) {
                if (iJ2 == -1 && iN2 == -1) {
                    break;
                }
                int iD2 = iJ2 != -1 ? h4Var.d(iJ2, 4) : Integer.MAX_VALUE;
                int iD3 = iN2 != -1 ? h4Var.d(iN2, 4) : Integer.MAX_VALUE;
                if (iD <= Math.min(iD2, iD3)) {
                    break;
                }
                if (iD2 <= iD3) {
                    s(iJ2);
                } else {
                    r(i5);
                }
                iJ2 = j(i5);
                iN2 = n(i5);
            }
            int iL = l(i5);
            if (iL != -1) {
                if (j(iL) == i5) {
                    v(iL, -1);
                } else {
                    x(iL, -1);
                }
            }
            q(i5, i7);
            if (i5 != -1) {
                h4Var.b(i5);
            }
            if (z6) {
                if (iJ == -1 || l(iJ) != -1) {
                    iJ = iN;
                }
                y(iJ, i7);
                return;
            }
            return;
        }
        q(i5, i7);
        int iJ3 = j(i5);
        int iN3 = n(i5);
        int iL2 = l(i5);
        if (iJ3 == -1 || iN3 == -1) {
            iK = i5;
        } else {
            int i8 = Integer.MAX_VALUE & ((this.f5661b * 1103515245) + 12345);
            this.f5661b = i8;
            iK = i8 > 1073741823 ? k(i5) : m(i5);
            boolean z7 = l(iK) == i5;
            h4Var.i(i5, iK, 0);
            h4Var.i(i5, iK, 1);
            h4Var.i(i5, iK, 2);
            if (iL2 == -1) {
                y(iK, i7);
            } else if (j(iL2) == i5) {
                v(iL2, iK);
            } else {
                x(iL2, iK);
            }
            if (z7) {
                if (iJ3 == iK) {
                    v(iK, i5);
                    w(iN3, iK);
                } else if (iN3 == iK) {
                    x(iK, i5);
                    w(iJ3, iK);
                }
                w(i5, iK);
                iL2 = iK;
                iK = i5;
            } else {
                w(iJ3, iK);
                w(iN3, iK);
                iL2 = l(i5);
            }
            iJ3 = j(i5);
            iN3 = n(i5);
            if (iJ3 != -1) {
                w(iJ3, i5);
            }
            if (iN3 != -1) {
                w(iN3, i5);
            }
        }
        if (iJ3 == -1) {
            iJ3 = iN3;
        }
        if (iL2 == -1) {
            y(iJ3, i7);
        } else if (j(iL2) == iK) {
            v(iL2, iJ3);
        } else {
            x(iL2, iJ3);
        }
        if (iJ3 != -1) {
            w(iJ3, iL2);
        }
        if (i5 == -1) {
            return;
        }
        h4Var.b(i5);
    }

    public final int p(int i5) {
        int i6 = this.f5664e;
        if (i6 >= 0) {
            this.f5664e = i6 - Integer.MAX_VALUE;
        }
        h4 h4Var = this.f5663d;
        int iF = h4Var.f();
        int i7 = ((this.f5661b * 1103515245) + 12345) & Integer.MAX_VALUE;
        this.f5661b = i7;
        h4Var.h(iF, 4, i7 & 1073741823);
        int i8 = this.f5664e;
        if (i8 >= 0) {
            this.f5664e = i8 - Integer.MAX_VALUE;
        }
        h4Var.h(iF, 3, i5);
        return iF;
    }

    public final int t(b bVar) {
        int iO = o(this.f5660a);
        int i5 = -1;
        while (iO != -1) {
            int iA = bVar.a(this, iO);
            if (iA == 0) {
                return iO;
            }
            if (iA < 0) {
                i5 = iO;
                iO = j(iO);
            } else {
                iO = n(iO);
            }
        }
        return i5;
    }

    public final void u(int i5, int i6) {
        a aVar = this.f5662c;
        if (aVar != null && aVar.f5665a) {
            aVar.d(i(i5));
        }
        int i7 = this.f5664e;
        if (i7 >= 0) {
            this.f5664e = i7 - Integer.MAX_VALUE;
        }
        this.f5663d.h(i5, 3, i6);
    }

    public final int d(int i5, int i6, int i7) {
        int iA;
        int iN;
        int iP;
        if (o(i7) == -1) {
            int iP2 = p(i5);
            y(iP2, i7);
            e(-1, iP2, i7);
            return iP2;
        }
        int iO = o(i7);
        while (true) {
            if (i6 == -1) {
                iA = 1;
            } else {
                iA = this.f5662c.a(this, i5, iO);
            }
            if (iA < 0) {
                iN = j(iO);
                if (iN != -1) {
                    iO = iN;
                } else {
                    iP = p(i5);
                    v(iO, iP);
                    w(iP, iO);
                    break;
                }
            } else {
                if (i6 == 1 && iA == 0) {
                    a aVar = this.f5662c;
                    if (aVar.f5665a) {
                        aVar.b(i5);
                    }
                    this.f5663d.h(i7, 3, iO);
                    return -1;
                }
                iN = n(iO);
                if (iN != -1) {
                    iO = iN;
                } else {
                    int iK = k(iO);
                    iP = p(i5);
                    x(iO, iP);
                    w(iP, iO);
                    iO = iK;
                    break;
                }
            }
        }
        f(iP);
        if (l(iP) == -1) {
            y(iP, i7);
        }
        e(iO, iP, i7);
        return iP;
    }

    public final void q(int i5, int i6) {
        int iD;
        int iM = m(i5);
        int iK = k(i5);
        h4 h4Var = this.f5663d;
        if (iM != -1) {
            h4Var.h(iM, 6, iK);
        } else {
            h4Var.h(i6, 1, iK);
        }
        if (iK != -1) {
            h4Var.h(iK, 5, iM);
        } else {
            h4Var.h(i6, 2, iM);
        }
        if (i6 == -1) {
            iD = 0;
        } else {
            iD = h4Var.d(i6, 4);
        }
        h4Var.h(i6, 4, iD - 1);
    }
}
