package w0;

import w0.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f5598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f5599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n4 f5600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i4 f5601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5602e = true;

    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        int i5;
        boolean z5;
        int i6;
        int i7;
        int i8;
        int iK;
        int iB;
        int i9;
        if (this.f5600c == null) {
            this.f5600c = new n4();
        }
        int i10 = 0;
        e eVar = new e(0);
        boolean z6 = true;
        eVar.r(this.f5598a.f5608a + 1);
        m.b bVarO = this.f5598a.O();
        int iA = bVarO.a();
        while (true) {
            i5 = -1;
            if (iA == -1) {
                break;
            }
            eVar.m(iA);
            iA = bVarO.a();
            i10 = 0;
            z6 = true;
        }
        this.f5598a.q0(eVar.f5460c, eVar);
        eVar.m(-1);
        int iJ = this.f5598a.j();
        int iJ2 = this.f5598a.j();
        i4 i4Var = new i4(this.f5598a, this.f5599b, this.f5602e ^ z6);
        this.f5601d = i4Var;
        this.f5600c.f5662c = i4Var;
        e eVar2 = new e(i10);
        e eVar3 = new e(i10);
        s3 s3Var = new s3();
        int i11 = eVar.f5459a[i10];
        int i12 = 1;
        boolean z7 = false;
        while (i11 != i5) {
            this.f5598a.G(i11, s3Var);
            while (true) {
                int iU = this.f5598a.u(i11);
                int iB2 = this.f5598a.B(i11);
                if (iU != i5 && this.f5598a.f(i11, iU) < 0) {
                    eVar3.m(i11);
                    eVar3.m(iU);
                }
                if (iB2 != i5 && this.f5598a.f(i11, iB2) < 0) {
                    eVar3.m(iB2);
                    eVar3.m(iB2);
                }
                int iE = this.f5598a.E(i11, iJ);
                if (iE != i5) {
                    eVar2.m(iE);
                    this.f5598a.n0(i11, iJ, i5);
                }
                int iE2 = this.f5598a.E(i11, iJ2);
                if (iE2 != i5) {
                    eVar2.m(iE2);
                    this.f5598a.n0(i11, iJ2, i5);
                }
                i6 = i12 + 1;
                i7 = eVar.f5459a[i12];
                if (i7 == i5 || !this.f5598a.M(i7, s3Var)) {
                    break;
                }
                i12 = i6;
                i11 = i7;
            }
            int i13 = eVar2.f5460c;
            boolean z8 = i13 == z6 && eVar3.f5460c == 2;
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (true) {
                if (i14 >= i13) {
                    i8 = i15;
                    iK = i16;
                    break;
                }
                int i17 = eVar2.f5459a[i14];
                int iM = this.f5600c.m(i17);
                if (iM != i5) {
                    int i18 = eVar2.f5460c;
                    i9 = i15;
                    int i19 = 0;
                    while (true) {
                        if (i19 >= i18) {
                            i19 = -1;
                            break;
                        }
                        int i20 = i18;
                        if (eVar2.f5459a[i19] == iM) {
                            break;
                        }
                        i19++;
                        i18 = i20;
                    }
                    if (!(i19 >= 0)) {
                        i15 = iM;
                    }
                    iK = this.f5600c.k(i17);
                    if (iK == -1) {
                        int i21 = eVar2.f5460c;
                        int i22 = 0;
                        while (true) {
                            if (i22 >= i21) {
                                i22 = -1;
                                break;
                            }
                            int i23 = i21;
                            if (eVar2.f5459a[i22] == iK) {
                                break;
                            }
                            i22++;
                            i21 = i23;
                        }
                        if (i22 >= 0) {
                            iK = i16;
                        }
                        if (i15 != -1 && iK != -1) {
                            i8 = i15;
                            break;
                        }
                        i14++;
                        z7 = z7;
                        i6 = i6;
                        i5 = -1;
                        i16 = iK;
                    }
                } else {
                    i9 = i15;
                }
                i15 = i9;
                iK = this.f5600c.k(i17);
                if (iK == -1) {
                }
            }
            i4 i4Var2 = this.f5601d;
            double d5 = s3Var.f5731c;
            boolean z9 = z7;
            int i24 = i6;
            double d6 = s3Var.f5730a;
            i4Var2.o = d5;
            i4Var2.f5528p = d6;
            int i25 = -1;
            i4Var2.f = -1;
            i4Var2.f5520g = -1;
            i4Var2.f5521h = -1;
            i4Var2.f5522i = -1;
            int i26 = eVar2.f5460c;
            int i27 = 0;
            while (i27 < i26) {
                this.f5600c.h(eVar2.f5459a[i27]);
                i27++;
                i25 = -1;
            }
            eVar2.t();
            if (!z8 && i8 != i25 && iK != i25) {
                this.f5601d.a(this.f5600c, this.f5600c.i(i8), iK);
                i4 i4Var3 = this.f5601d;
                boolean z10 = i4Var3.f5517c;
                i4Var3.f5517c = false;
                if (z10) {
                    z5 = true;
                    break;
                }
            }
            int i28 = eVar3.f5460c;
            int i29 = 0;
            while (true) {
                if (i29 >= i28) {
                    z7 = z9;
                    break;
                }
                int[] iArr = eVar3.f5459a;
                int i30 = iArr[i29];
                int i31 = iArr[i29 + 1];
                n4 n4Var = this.f5600c;
                if (z8) {
                    iB = n4Var.c(i8, iK, i30);
                    z8 = false;
                } else {
                    iB = n4Var.b(i30);
                }
                if (this.f5601d.f5517c) {
                    z7 = true;
                    break;
                }
                if (this.f5598a.E(i31, iJ) == -1) {
                    this.f5598a.n0(i31, iJ, iB);
                } else {
                    this.f5598a.n0(i31, iJ2, iB);
                }
                i29 += 2;
            }
            if (z7) {
                break;
            }
            eVar3.t();
            i11 = i7;
            i12 = i24;
            z6 = true;
            i5 = -1;
        }
        z5 = z7;
        this.f5598a.R(iJ);
        this.f5598a.R(iJ2);
        return z5;
    }
}
