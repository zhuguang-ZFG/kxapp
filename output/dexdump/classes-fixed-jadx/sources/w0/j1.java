package w0;

import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j1 extends d2.w {
    public static void l(y yVar, f4 f4Var, androidx.appcompat.widget.x xVar) {
        boolean zN = yVar.n(1);
        boolean zN2 = yVar.n(2);
        xVar.j();
        if (zN) {
            xVar.a("hasZ");
        }
        if (zN2) {
            xVar.a("hasM");
        }
        xVar.i(64);
        xVar.e("points");
        ((StringBuilder) xVar.f942a).append(":");
        ((StringBuilder) xVar.f942a).append('[');
        ((e) xVar.f943b).m(3);
        if (!yVar.o()) {
            z zVar = yVar.f5779d;
            b bVar = zN ? (b) zVar.F(1) : null;
            b bVar2 = zN2 ? (b) zVar.F(2) : null;
            s3 s3Var = new s3();
            int i5 = zVar.f;
            for (int i6 = 0; i6 < i5; i6++) {
                zVar.I(i6, s3Var);
                xVar.i(2);
                ((StringBuilder) xVar.f942a).append('[');
                ((e) xVar.f943b).m(3);
                xVar.d(s3Var.f5730a);
                xVar.d(s3Var.f5731c);
                if (zN) {
                    xVar.d(bVar.f5404a[i6]);
                }
                if (zN2) {
                    xVar.d(bVar2.f5404a[i6]);
                }
                xVar.f();
            }
        }
        xVar.f();
        if (f4Var != null) {
            o(f4Var, xVar);
        }
        xVar.g();
    }

    public static void m(t3 t3Var, f4 f4Var, androidx.appcompat.widget.x xVar) {
        boolean zN = t3Var.n(1);
        boolean zN2 = t3Var.n(2);
        xVar.j();
        if (t3Var.w()) {
            xVar.c("x");
            xVar.c("y");
            if (zN) {
                xVar.c("z");
            }
            if (zN2) {
                xVar.c("m");
            }
        } else {
            xVar.b("x", t3Var.f5735d);
            xVar.b("y", t3Var.f5736e);
            if (zN) {
                xVar.b("z", t3Var.n(1) ? t3Var.f[0] : o4.f5670i[1]);
            }
            if (zN2) {
                xVar.b("m", t3Var.u(2, 0));
            }
        }
        if (f4Var != null) {
            o(f4Var, xVar);
        }
        xVar.g();
    }

    public static void k(p pVar, f4 f4Var, androidx.appcompat.widget.x xVar) {
        boolean zN = pVar.n(1);
        boolean zN2 = pVar.n(2);
        xVar.j();
        if (pVar.o()) {
            xVar.c("xmin");
            xVar.c("ymin");
            xVar.c("xmax");
            xVar.c("ymax");
            if (zN) {
                xVar.c("zmin");
                xVar.c("zmax");
            }
            if (zN2) {
                xVar.c("mmin");
                xVar.c("mmax");
            }
        } else {
            o oVar = pVar.f5681d;
            xVar.b("xmin", oVar.f5666a);
            xVar.b("ymin", oVar.f5667c);
            xVar.b("xmax", oVar.f5668d);
            xVar.b("ymax", oVar.f5669e);
            if (zN) {
                n nVarY = pVar.y(1, 0);
                xVar.b("zmin", nVarY.f5644a);
                xVar.b("zmax", nVarY.f5645c);
            }
            if (zN2) {
                n nVarY2 = pVar.y(2, 0);
                xVar.b("mmin", nVarY2.f5644a);
                xVar.b("mmax", nVarY2.f5645c);
            }
        }
        if (f4Var != null) {
            o(f4Var, xVar);
        }
        xVar.g();
    }

    public static void n(w wVar, String str, f4 f4Var, androidx.appcompat.widget.x xVar) {
        b bVar;
        boolean z5;
        androidx.appcompat.widget.x xVar2 = xVar;
        boolean zN = wVar.n(1);
        int i5 = 2;
        boolean zN2 = wVar.n(2);
        xVar.j();
        if (zN) {
            xVar2.a("hasZ");
        }
        if (zN2) {
            xVar2.a("hasM");
        }
        xVar2.i(64);
        xVar2.e(str);
        ((StringBuilder) xVar2.f942a).append(":");
        char c6 = '[';
        ((StringBuilder) xVar2.f942a).append('[');
        int i6 = 3;
        ((e) xVar2.f943b).m(3);
        if (!wVar.o()) {
            int iY = wVar.f5750d.Y();
            x xVar3 = wVar.f5750d;
            b bVar2 = zN ? (b) xVar3.F(1) : null;
            b bVar3 = zN2 ? (b) xVar3.F(2) : null;
            boolean z6 = wVar instanceof v3;
            s3 s3Var = new s3();
            int i7 = 0;
            w wVar2 = wVar;
            androidx.appcompat.widget.x xVar4 = xVar2;
            while (i7 < iY) {
                xVar2.i(i5);
                ((StringBuilder) xVar2.f942a).append(c6);
                ((e) xVar2.f943b).m(i6);
                int iC0 = wVar2.f5750d.c0(i7);
                int iB0 = wVar2.f5750d.b0(i7);
                boolean zD0 = wVar2.f5750d.d0(i7);
                double d5 = 0.0d;
                int i8 = iC0;
                double d6 = Double.NaN;
                double d7 = Double.NaN;
                double d8 = Double.NaN;
                double d9 = Double.NaN;
                double d10 = 0.0d;
                while (i8 < iC0 + iB0) {
                    wVar2.f5750d.I(i8, s3Var);
                    xVar2.i(2);
                    ((StringBuilder) xVar2.f942a).append('[');
                    ((e) xVar2.f943b).m(3);
                    boolean z7 = zN2;
                    xVar4.d(s3Var.f5730a);
                    xVar4.d(s3Var.f5731c);
                    if (zN) {
                        bVar = bVar2;
                        z5 = zN;
                        double d11 = bVar2.f5404a[i8];
                        xVar2.d(d11);
                        xVar4 = xVar2;
                        d7 = d11;
                    } else {
                        bVar = bVar2;
                        z5 = zN;
                    }
                    if (z7) {
                        double d12 = bVar3.f5404a[i8];
                        xVar4.d(d12);
                        d8 = d12;
                    }
                    if (i8 == iC0 && zD0) {
                        double d13 = s3Var.f5730a;
                        d10 = s3Var.f5731c;
                        d5 = d13;
                        d6 = d7;
                        d9 = d8;
                    }
                    xVar.f();
                    i8++;
                    xVar2 = xVar;
                    xVar4 = xVar2;
                    zN = z5;
                    zN2 = z7;
                    bVar2 = bVar;
                    wVar2 = wVar;
                }
                if (zD0 && (d5 != s3Var.f5730a || d10 != s3Var.f5731c || ((zN && ((!Double.isNaN(d6) || !Double.isNaN(d7)) && d6 != d7)) || (zN2 && ((!Double.isNaN(d9) || !Double.isNaN(d8)) && d9 != d8))))) {
                    wVar2.f5750d.I(iC0, s3Var);
                    xVar2.i(2);
                    ((StringBuilder) xVar2.f942a).append('[');
                    ((e) xVar2.f943b).m(3);
                    xVar4.d(s3Var.f5730a);
                    xVar4.d(s3Var.f5731c);
                    if (zN) {
                        xVar4.d(bVar2.f5404a[iC0]);
                    }
                    if (zN2) {
                        xVar4.d(bVar3.f5404a[iC0]);
                    }
                    xVar.f();
                }
                xVar.f();
                i7++;
                i5 = 2;
                c6 = '[';
                i6 = 3;
            }
        }
        xVar.f();
        if (f4Var != null) {
            o(f4Var, xVar);
        }
        xVar.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006e A[PHI: r5
  0x006e: PHI (r5v9 int) = (r5v2 int), (r5v5 int) binds: [B:14:0x006c, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0009 A[PHI: r1
  0x0009: PHI (r1v8 int) = (r1v0 int), (r1v3 int) binds: [B:3:0x0007, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o(f4 f4Var, androidx.appcompat.widget.x xVar) {
        g4 g4Var = (g4) f4Var;
        int i5 = g4Var.f5495a;
        int iIntValue = g4Var.f5497d;
        if (iIntValue != -1) {
            i5 = iIntValue;
        } else {
            HashMap<Integer, Integer> map = q4.f;
            iIntValue = map.containsKey(Integer.valueOf(i5)) ? map.get(Integer.valueOf(i5)).intValue() : i5;
            g4Var.f5497d = iIntValue;
            if (iIntValue != -1) {
            }
        }
        if (i5 > 0) {
            xVar.i(64);
            xVar.e("spatialReference");
            ((StringBuilder) xVar.f942a).append(":");
            ((StringBuilder) xVar.f942a).append('{');
            ((e) xVar.f943b).m(2);
            xVar.i(64);
            xVar.e("wkid");
            ((StringBuilder) xVar.f942a).append(":");
            ((StringBuilder) xVar.f942a).append(i5);
            int i6 = g4Var.f5495a;
            int iIntValue2 = g4Var.f5496c;
            if (iIntValue2 != -1) {
                i6 = iIntValue2;
            } else {
                HashMap<Integer, Integer> map2 = q4.f5694e;
                iIntValue2 = map2.containsKey(Integer.valueOf(i6)) ? map2.get(Integer.valueOf(i6)).intValue() : i6;
                g4Var.f5496c = iIntValue2;
                if (iIntValue2 != -1) {
                }
            }
            if (i6 > 0 && i6 != i5) {
                xVar.i(64);
                xVar.e("latestWkid");
                ((StringBuilder) xVar.f942a).append(":");
                ((StringBuilder) xVar.f942a).append(i6);
            }
            xVar.g();
        }
    }
}
