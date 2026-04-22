package r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q.d f4727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f4728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f4730e = new g(this);
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4731g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f4732h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f4733i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4734j = 1;

    public p(q.d dVar) {
        this.f4727b = dVar;
    }

    public static void b(f fVar, f fVar2, int i5) {
        fVar.f4713l.add(fVar2);
        fVar.f = i5;
        fVar2.f4712k.add(fVar);
    }

    public static f h(q.c cVar) {
        p pVar;
        p pVar2;
        q.c cVar2 = cVar.f;
        if (cVar2 == null) {
            return null;
        }
        int iOrdinal = cVar2.f4378e.ordinal();
        q.d dVar = cVar2.f4377d;
        if (iOrdinal == 1) {
            pVar = dVar.f4396d;
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    pVar2 = dVar.f4396d;
                } else {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            return null;
                        }
                        return dVar.f4398e.f4719k;
                    }
                    pVar2 = dVar.f4398e;
                }
                return pVar2.f4733i;
            }
            pVar = dVar.f4398e;
        }
        return pVar.f4732h;
    }

    public static f i(q.c cVar, int i5) {
        q.c cVar2 = cVar.f;
        if (cVar2 == null) {
            return null;
        }
        q.d dVar = cVar2.f4377d;
        p pVar = i5 == 0 ? dVar.f4396d : dVar.f4398e;
        int iOrdinal = cVar2.f4378e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return pVar.f4732h;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return pVar.f4733i;
        }
        return null;
    }

    @Override // r.d
    public void a(d dVar) {
    }

    public final void c(f fVar, f fVar2, int i5, g gVar) {
        fVar.f4713l.add(fVar2);
        fVar.f4713l.add(this.f4730e);
        fVar.f4709h = i5;
        fVar.f4710i = gVar;
        fVar2.f4712k.add(fVar);
        gVar.f4712k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i5, int i6) {
        int iMax;
        if (i6 == 0) {
            q.d dVar = this.f4727b;
            int i7 = dVar.f4416q;
            iMax = Math.max(dVar.f4415p, i5);
            if (i7 > 0) {
                iMax = Math.min(i7, i5);
            }
            if (iMax == i5) {
                return i5;
            }
        } else {
            q.d dVar2 = this.f4727b;
            int i8 = dVar2.t;
            iMax = Math.max(dVar2.f4418s, i5);
            if (i8 > 0) {
                iMax = Math.min(i8, i5);
            }
            if (iMax == i5) {
                return i5;
            }
        }
        return iMax;
    }

    public long j() {
        if (this.f4730e.f4711j) {
            return r0.f4708g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(q.c cVar, q.c cVar2, int i5) {
        float f;
        int i6;
        int iG;
        p pVar;
        float f5;
        f fVarH = h(cVar);
        f fVarH2 = h(cVar2);
        if (fVarH.f4711j && fVarH2.f4711j) {
            int iD = cVar.d() + fVarH.f4708g;
            int iD2 = fVarH2.f4708g - cVar2.d();
            int i7 = iD2 - iD;
            g gVar = this.f4730e;
            if (!gVar.f4711j && this.f4729d == 3) {
                int i8 = this.f4726a;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 == 3) {
                                q.d dVar = this.f4727b;
                                p pVar2 = dVar.f4396d;
                                if (pVar2.f4729d == 3 && pVar2.f4726a == 3) {
                                    n nVar = dVar.f4398e;
                                    if (nVar.f4729d != 3 || nVar.f4726a != 3) {
                                    }
                                } else {
                                    if (i5 == 0) {
                                        pVar2 = dVar.f4398e;
                                    }
                                    if (pVar2.f4730e.f4711j) {
                                        float f6 = dVar.T;
                                        if (i5 == 1) {
                                            iG = (int) ((r6.f4708g / f6) + 0.5f);
                                        } else {
                                            iG = (int) ((f6 * r6.f4708g) + 0.5f);
                                        }
                                    }
                                }
                            }
                        } else {
                            q.d dVar2 = this.f4727b;
                            q.d dVar3 = dVar2.Q;
                            if (dVar3 != null) {
                                if (i5 == 0) {
                                    pVar = dVar3.f4396d;
                                } else {
                                    pVar = dVar3.f4398e;
                                }
                                if (pVar.f4730e.f4711j) {
                                    if (i5 == 0) {
                                        f5 = dVar2.f4417r;
                                    } else {
                                        f5 = dVar2.f4419u;
                                    }
                                    i6 = (int) ((r6.f4708g * f5) + 0.5f);
                                }
                            }
                        }
                    } else {
                        iG = Math.min(g(gVar.f4714m, i5), i7);
                    }
                    gVar.d(iG);
                } else {
                    i6 = i7;
                }
                iG = g(i6, i5);
                gVar.d(iG);
            }
            if (!gVar.f4711j) {
                return;
            }
            int i9 = gVar.f4708g;
            f fVar = this.f4733i;
            f fVar2 = this.f4732h;
            if (i9 == i7) {
                fVar2.d(iD);
                fVar.d(iD2);
                return;
            }
            q.d dVar4 = this.f4727b;
            if (i5 == 0) {
                f = dVar4.f4391a0;
            } else {
                f = dVar4.f4393b0;
            }
            if (fVarH == fVarH2) {
                iD = fVarH.f4708g;
                iD2 = fVarH2.f4708g;
                f = 0.5f;
            }
            fVar2.d((int) ((((iD2 - iD) - i9) * f) + iD + 0.5f));
            fVar.d(fVar2.f4708g + gVar.f4708g);
        }
    }
}
