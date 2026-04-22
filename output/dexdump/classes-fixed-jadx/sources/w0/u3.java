package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s3 f5741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a4[] f5743c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double[] f5744d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f5745e;
    public final double f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f5746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5749j;

    public u3(double d5, s3 s3Var, boolean z5) {
        this.f5741a = s3Var;
        double d6 = s3Var.f5731c;
        this.f = d6 - d5;
        this.f5746g = d6 + d5;
        this.f5742b = 0;
        this.f5747h = z5;
        this.f5745e = d5 * d5;
        this.f5748i = d5 != 0.0d;
        this.f5749j = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(v vVar) {
        boolean z5;
        int i5;
        boolean z6 = this.f5747h;
        s3 s3Var = this.f5741a;
        boolean z7 = this.f5748i;
        if (!z7 && ((z6 && s3Var.f(vVar.I())) || s3Var.f(vVar.H()))) {
            this.f5749j = true;
            return;
        }
        double d5 = vVar.f5803e;
        if (d5 == s3Var.f5731c && d5 == vVar.f5804g) {
            if (!z6 || z7) {
                return;
            }
            double dMin = Math.min(vVar.f5802d, vVar.f);
            double dMax = Math.max(vVar.f5802d, vVar.f);
            double d6 = s3Var.f5730a;
            if (d6 <= dMin || d6 >= dMax) {
                return;
            }
            this.f5749j = true;
            return;
        }
        double dMax2 = Math.max(vVar.f5802d, vVar.f);
        double d7 = s3Var.f5730a;
        if (d7 > dMax2) {
            z5 = true;
        } else {
            z5 = false;
            if (d7 >= Math.min(vVar.f5802d, vVar.f) && vVar.L(true, s3Var.f5731c, this.f5744d, null) > 0 && this.f5744d[0] <= s3Var.f5730a) {
            }
        }
        if (z5) {
            double d8 = s3Var.f5731c;
            double d9 = vVar.I().f5731c;
            double d10 = s3Var.f5731c;
            double d11 = vVar.H().f5731c;
            if (d8 == d9) {
                if (d10 < d11) {
                    return;
                }
            } else if (d10 == d11 && s3Var.f5731c < vVar.I().f5731c) {
                return;
            }
            int i6 = this.f5742b;
            if (z6) {
                i5 = i6 ^ 1;
            } else {
                i5 = i6 + (vVar.I().f5731c <= vVar.H().f5731c ? -1 : 1);
            }
            this.f5742b = i5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(v3 v3Var, s3 s3Var, double d5) {
        boolean z5;
        boolean z6;
        boolean z7;
        if (v3Var.o()) {
            return 0;
        }
        o oVar = new o();
        v3Var.f5750d.s(oVar);
        oVar.e(d5, d5);
        if (!oVar.d(s3Var)) {
            return 0;
        }
        v3Var.f5750d.getClass();
        if (v3Var.f5750d.f5760u == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        u3 u3Var = new u3(d5, s3Var, z5);
        x xVar = v3Var.f5750d;
        xVar.getClass();
        c4 c4Var = new c4(xVar);
        while (c4Var.f()) {
            while (c4Var.e()) {
                v vVarG = c4Var.g();
                n nVarO = vVarG.O(0, 1);
                if (nVarO.f5644a <= u3Var.f5746g && nVarO.f5645c >= u3Var.f) {
                    boolean z8 = u3Var.f5748i;
                    s3 s3Var2 = u3Var.f5741a;
                    if (z8) {
                        if (s3.i(vVarG.F(vVarG.X(s3Var2)), s3Var2) <= u3Var.f5745e) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (!z7) {
                        }
                        z6 = true;
                    } else {
                        double d6 = nVarO.f5644a;
                        double d7 = s3Var2.f5731c;
                        if (d6 <= d7 && nVarO.f5645c >= d7) {
                            if (u3Var.f5743c == null) {
                                u3Var.f5743c = new a4[5];
                            }
                            if (u3Var.f5744d == null) {
                                u3Var.f5744d = new double[3];
                            }
                            u3Var.a(vVarG);
                            if (u3Var.f5749j) {
                                z6 = true;
                            }
                        }
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                if (z6) {
                    return -1;
                }
            }
        }
        if (u3Var.f5742b == 0) {
            return 0;
        }
        return 1;
    }
}
