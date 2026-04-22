package p;

import java.util.ArrayList;
import java.util.Arrays;
import p.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f4189p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f4190q = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f4193c;
    public b[] f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u.a f4201l;
    public b o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4191a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4192b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4194d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4195e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4196g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f4197h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4198i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4199j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4200k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g[] f4202m = new g[f4190q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4203n = 0;

    public interface a {
        g a(boolean[] zArr);
    }

    public c() {
        this.f = null;
        this.f = new b[32];
        t();
        u.a aVar = new u.a(0);
        this.f4201l = aVar;
        this.f4193c = new e(aVar);
        this.o = new b(aVar);
    }

    public final void b(g gVar, g gVar2, int i5, float f, g gVar3, g gVar4, int i6, int i7) {
        int i8;
        float f5;
        b bVarM = m();
        if (gVar2 == gVar3) {
            bVarM.f4187d.d(gVar, 1.0f);
            bVarM.f4187d.d(gVar4, 1.0f);
            bVarM.f4187d.d(gVar2, -2.0f);
        } else {
            if (f == 0.5f) {
                bVarM.f4187d.d(gVar, 1.0f);
                bVarM.f4187d.d(gVar2, -1.0f);
                bVarM.f4187d.d(gVar3, -1.0f);
                bVarM.f4187d.d(gVar4, 1.0f);
                if (i5 > 0 || i6 > 0) {
                    i8 = (-i5) + i6;
                    f5 = i8;
                }
            } else if (f <= 0.0f) {
                bVarM.f4187d.d(gVar, -1.0f);
                bVarM.f4187d.d(gVar2, 1.0f);
                f5 = i5;
            } else if (f >= 1.0f) {
                bVarM.f4187d.d(gVar4, -1.0f);
                bVarM.f4187d.d(gVar3, 1.0f);
                i8 = -i6;
                f5 = i8;
            } else {
                float f6 = 1.0f - f;
                bVarM.f4187d.d(gVar, f6 * 1.0f);
                bVarM.f4187d.d(gVar2, f6 * (-1.0f));
                bVarM.f4187d.d(gVar3, (-1.0f) * f);
                bVarM.f4187d.d(gVar4, 1.0f * f);
                if (i5 > 0 || i6 > 0) {
                    bVarM.f4185b = (i6 * f) + ((-i5) * f6);
                }
            }
            bVarM.f4185b = f5;
        }
        if (i7 != 8) {
            bVarM.b(this, i7);
        }
        c(bVarM);
    }

    public final void j() {
        for (int i5 = 0; i5 < this.f4199j; i5++) {
            b bVar = this.f[i5];
            bVar.f4184a.f4216e = bVar.f4185b;
        }
    }

    public final g l(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f4198i + 1 >= this.f4195e) {
            p();
        }
        if (obj instanceof q.c) {
            q.c cVar = (q.c) obj;
            gVar = cVar.f4381i;
            if (gVar == null) {
                cVar.h();
                gVar = cVar.f4381i;
            }
            int i5 = gVar.f4213b;
            u.a aVar = this.f4201l;
            if (i5 == -1 || i5 > this.f4192b || ((g[]) aVar.f5019d)[i5] == null) {
                if (i5 != -1) {
                    gVar.c();
                }
                int i6 = this.f4192b + 1;
                this.f4192b = i6;
                this.f4198i++;
                gVar.f4213b = i6;
                gVar.f4219i = 1;
                ((g[]) aVar.f5019d)[i6] = gVar;
            }
        }
        return gVar;
    }

    public final g n() {
        if (this.f4198i + 1 >= this.f4195e) {
            p();
        }
        g gVarA = a(3);
        int i5 = this.f4192b + 1;
        this.f4192b = i5;
        this.f4198i++;
        gVarA.f4213b = i5;
        ((g[]) this.f4201l.f5019d)[i5] = gVarA;
        return gVarA;
    }

    public final void p() {
        int i5 = this.f4194d * 2;
        this.f4194d = i5;
        this.f = (b[]) Arrays.copyOf(this.f, i5);
        u.a aVar = this.f4201l;
        aVar.f5019d = (g[]) Arrays.copyOf((g[]) aVar.f5019d, this.f4194d);
        int i6 = this.f4194d;
        this.f4197h = new boolean[i6];
        this.f4195e = i6;
        this.f4200k = i6;
    }

    public final void q() {
        e eVar = this.f4193c;
        if (eVar.e()) {
            j();
            return;
        }
        if (this.f4196g) {
            boolean z5 = false;
            int i5 = 0;
            while (true) {
                if (i5 >= this.f4199j) {
                    z5 = true;
                    break;
                } else if (!this.f[i5].f4188e) {
                    break;
                } else {
                    i5++;
                }
            }
            if (z5) {
                j();
                return;
            }
        }
        r(eVar);
    }

    public final void s(b bVar) {
        for (int i5 = 0; i5 < this.f4198i; i5++) {
            this.f4197h[i5] = false;
        }
        boolean z5 = false;
        int i6 = 0;
        while (!z5) {
            i6++;
            if (i6 >= this.f4198i * 2) {
                return;
            }
            g gVar = bVar.f4184a;
            if (gVar != null) {
                this.f4197h[gVar.f4213b] = true;
            }
            g gVarA = bVar.a(this.f4197h);
            if (gVarA != null) {
                boolean[] zArr = this.f4197h;
                int i7 = gVarA.f4213b;
                if (zArr[i7]) {
                    return;
                } else {
                    zArr[i7] = true;
                }
            }
            if (gVarA != null) {
                float f = Float.MAX_VALUE;
                int i8 = -1;
                for (int i9 = 0; i9 < this.f4199j; i9++) {
                    b bVar2 = this.f[i9];
                    if (bVar2.f4184a.f4219i != 1 && !bVar2.f4188e && bVar2.f4187d.e(gVarA)) {
                        float fI = bVar2.f4187d.i(gVarA);
                        if (fI < 0.0f) {
                            float f5 = (-bVar2.f4185b) / fI;
                            if (f5 < f) {
                                i8 = i9;
                                f = f5;
                            }
                        }
                    }
                }
                if (i8 > -1) {
                    b bVar3 = this.f[i8];
                    bVar3.f4184a.f4214c = -1;
                    bVar3.g(gVarA);
                    g gVar2 = bVar3.f4184a;
                    gVar2.f4214c = i8;
                    gVar2.e(this, bVar3);
                }
            } else {
                z5 = true;
            }
        }
    }

    public final void t() {
        for (int i5 = 0; i5 < this.f4199j; i5++) {
            b[] bVarArr = this.f;
            b bVar = bVarArr[i5];
            if (bVar != null) {
                d dVar = (d) this.f4201l.f5017b;
                int i6 = dVar.f4205b;
                Object[] objArr = dVar.f4204a;
                if (i6 < objArr.length) {
                    objArr[i6] = bVar;
                    dVar.f4205b = i6 + 1;
                }
            }
            bVarArr[i5] = null;
        }
    }

    public final void u() {
        u.a aVar;
        int i5 = 0;
        while (true) {
            aVar = this.f4201l;
            g[] gVarArr = (g[]) aVar.f5019d;
            if (i5 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i5];
            if (gVar != null) {
                gVar.c();
            }
            i5++;
        }
        d dVar = (d) aVar.f5018c;
        g[] gVarArr2 = this.f4202m;
        int length = this.f4203n;
        dVar.getClass();
        if (length > gVarArr2.length) {
            length = gVarArr2.length;
        }
        for (int i6 = 0; i6 < length; i6++) {
            g gVar2 = gVarArr2[i6];
            int i7 = dVar.f4205b;
            Object[] objArr = dVar.f4204a;
            if (i7 < objArr.length) {
                objArr[i7] = gVar2;
                dVar.f4205b = i7 + 1;
            }
        }
        this.f4203n = 0;
        Arrays.fill((g[]) aVar.f5019d, (Object) null);
        this.f4192b = 0;
        e eVar = this.f4193c;
        eVar.f4207h = 0;
        eVar.f4185b = 0.0f;
        this.f4198i = 1;
        for (int i8 = 0; i8 < this.f4199j; i8++) {
            b bVar = this.f[i8];
        }
        t();
        this.f4199j = 0;
        this.o = new b(aVar);
    }

    public static int o(q.c cVar) {
        g gVar = cVar.f4381i;
        if (gVar != null) {
            return (int) (gVar.f4216e + 0.5f);
        }
        return 0;
    }

    public final g a(int i5) {
        d dVar = (d) this.f4201l.f5018c;
        int i6 = dVar.f4205b;
        Object obj = null;
        if (i6 > 0) {
            int i7 = i6 - 1;
            Object[] objArr = dVar.f4204a;
            Object obj2 = objArr[i7];
            objArr[i7] = null;
            dVar.f4205b = i7;
            obj = obj2;
        }
        g gVar = (g) obj;
        if (gVar == null) {
            gVar = new g(i5);
        } else {
            gVar.c();
        }
        gVar.f4219i = i5;
        int i8 = this.f4203n;
        int i9 = f4190q;
        if (i8 >= i9) {
            int i10 = i9 * 2;
            f4190q = i10;
            this.f4202m = (g[]) Arrays.copyOf(this.f4202m, i10);
        }
        g[] gVarArr = this.f4202m;
        int i11 = this.f4203n;
        this.f4203n = i11 + 1;
        gVarArr[i11] = gVar;
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(b bVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        g gVar;
        g gVarF;
        ArrayList<g> arrayList;
        boolean z8 = true;
        if (this.f4199j + 1 >= this.f4200k || this.f4198i + 1 >= this.f4195e) {
            p();
        }
        if (bVar.f4188e) {
            z5 = false;
        } else {
            if (this.f.length != 0) {
                boolean z9 = false;
                while (!z9) {
                    int iG = bVar.f4187d.g();
                    int i5 = 0;
                    while (true) {
                        arrayList = bVar.f4186c;
                        if (i5 >= iG) {
                            break;
                        }
                        g gVarH = bVar.f4187d.h(i5);
                        if (gVarH.f4214c != -1 || gVarH.f) {
                            arrayList.add(gVarH);
                        }
                        i5++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i6 = 0; i6 < size; i6++) {
                            g gVar2 = arrayList.get(i6);
                            if (gVar2.f) {
                                bVar.h(this, gVar2, true);
                            } else {
                                bVar.i(this, this.f[gVar2.f4214c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z9 = true;
                    }
                }
                if (bVar.f4184a != null && bVar.f4187d.g() == 0) {
                    bVar.f4188e = true;
                    this.f4191a = true;
                }
            }
            if (bVar.e()) {
                return;
            }
            float f = bVar.f4185b;
            if (f < 0.0f) {
                bVar.f4185b = f * (-1.0f);
                bVar.f4187d.k();
            }
            int iG2 = bVar.f4187d.g();
            g gVar3 = null;
            g gVar4 = null;
            float f5 = 0.0f;
            boolean z10 = false;
            float f6 = 0.0f;
            boolean z11 = false;
            for (int i7 = 0; i7 < iG2; i7++) {
                float fA = bVar.f4187d.a(i7);
                g gVarH2 = bVar.f4187d.h(i7);
                if (gVarH2.f4219i == 1) {
                    if (gVar3 == null) {
                        z10 = gVarH2.f4222l <= 1;
                    } else if (f5 > fA) {
                        if (gVarH2.f4222l <= 1) {
                        }
                    } else if (!z10) {
                        if (gVarH2.f4222l <= 1) {
                            gVar3 = gVarH2;
                            f5 = fA;
                            z10 = true;
                        }
                    }
                    gVar3 = gVarH2;
                    f5 = fA;
                } else if (gVar3 == null && fA < 0.0f) {
                    if (gVar4 == null) {
                        z11 = gVarH2.f4222l <= 1;
                    } else if (f6 > fA) {
                        if (gVarH2.f4222l <= 1) {
                        }
                    } else if (!z11) {
                        if (gVarH2.f4222l <= 1) {
                            gVar4 = gVarH2;
                            f6 = fA;
                            z11 = true;
                        }
                    }
                    gVar4 = gVarH2;
                    f6 = fA;
                }
            }
            if (gVar3 == null) {
                gVar3 = gVar4;
            }
            if (gVar3 == null) {
                z6 = true;
            } else {
                bVar.g(gVar3);
                z6 = false;
            }
            if (bVar.f4187d.g() == 0) {
                bVar.f4188e = true;
            }
            if (z6) {
                if (this.f4198i + 1 >= this.f4195e) {
                    p();
                }
                g gVarA = a(3);
                int i8 = this.f4192b + 1;
                this.f4192b = i8;
                this.f4198i++;
                gVarA.f4213b = i8;
                u.a aVar = this.f4201l;
                ((g[]) aVar.f5019d)[i8] = gVarA;
                bVar.f4184a = gVarA;
                int i9 = this.f4199j;
                i(bVar);
                if (this.f4199j == i9 + 1) {
                    b bVar2 = this.o;
                    bVar2.getClass();
                    bVar2.f4184a = null;
                    bVar2.f4187d.clear();
                    for (int i10 = 0; i10 < bVar.f4187d.g(); i10++) {
                        bVar2.f4187d.f(bVar.f4187d.h(i10), bVar.f4187d.a(i10), true);
                    }
                    s(this.o);
                    if (gVarA.f4214c == -1) {
                        if (bVar.f4184a == gVarA && (gVarF = bVar.f(null, gVarA)) != null) {
                            bVar.g(gVarF);
                        }
                        if (!bVar.f4188e) {
                            bVar.f4184a.e(this, bVar);
                        }
                        d dVar = (d) aVar.f5017b;
                        int i11 = dVar.f4205b;
                        Object[] objArr = dVar.f4204a;
                        if (i11 < objArr.length) {
                            objArr[i11] = bVar;
                            dVar.f4205b = i11 + 1;
                        }
                        this.f4199j--;
                    }
                    z7 = true;
                }
                gVar = bVar.f4184a;
                if (gVar != null) {
                    z8 = false;
                    if (z8) {
                    }
                }
            } else {
                z7 = false;
                gVar = bVar.f4184a;
                if (gVar != null || (gVar.f4219i != 1 && bVar.f4185b < 0.0f)) {
                    z8 = false;
                }
                if (z8) {
                    return;
                } else {
                    z5 = z7;
                }
            }
        }
        if (z5) {
            return;
        }
        i(bVar);
    }

    public final void d(g gVar, int i5) {
        b bVarM;
        b.a aVar;
        float f;
        int i6 = gVar.f4214c;
        if (i6 == -1) {
            gVar.d(this, i5);
            for (int i7 = 0; i7 < this.f4192b + 1; i7++) {
                g gVar2 = ((g[]) this.f4201l.f5019d)[i7];
            }
            return;
        }
        if (i6 != -1) {
            b bVar = this.f[i6];
            if (!bVar.f4188e) {
                if (bVar.f4187d.g() == 0) {
                    bVar.f4188e = true;
                } else {
                    bVarM = m();
                    if (i5 < 0) {
                        bVarM.f4185b = i5 * (-1);
                        aVar = bVarM.f4187d;
                        f = 1.0f;
                    } else {
                        bVarM.f4185b = i5;
                        aVar = bVarM.f4187d;
                        f = -1.0f;
                    }
                    aVar.d(gVar, f);
                }
            }
            bVar.f4185b = i5;
            return;
        }
        bVarM = m();
        bVarM.f4184a = gVar;
        float f5 = i5;
        gVar.f4216e = f5;
        bVarM.f4185b = f5;
        bVarM.f4188e = true;
        c(bVarM);
    }

    public final void e(g gVar, g gVar2, int i5, int i6) {
        if (i6 == 8 && gVar2.f && gVar.f4214c == -1) {
            gVar.d(this, gVar2.f4216e + i5);
            return;
        }
        b bVarM = m();
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z5 = true;
            }
            bVarM.f4185b = i5;
        }
        if (z5) {
            bVarM.f4187d.d(gVar, 1.0f);
            bVarM.f4187d.d(gVar2, -1.0f);
        } else {
            bVarM.f4187d.d(gVar, -1.0f);
            bVarM.f4187d.d(gVar2, 1.0f);
        }
        if (i6 != 8) {
            bVarM.b(this, i6);
        }
        c(bVarM);
    }

    public final void i(b bVar) {
        int i5;
        if (bVar.f4188e) {
            bVar.f4184a.d(this, bVar.f4185b);
        } else {
            b[] bVarArr = this.f;
            int i6 = this.f4199j;
            bVarArr[i6] = bVar;
            g gVar = bVar.f4184a;
            gVar.f4214c = i6;
            this.f4199j = i6 + 1;
            gVar.e(this, bVar);
        }
        if (this.f4191a) {
            int i7 = 0;
            while (i7 < this.f4199j) {
                if (this.f[i7] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f[i7];
                if (bVar2 != null && bVar2.f4188e) {
                    bVar2.f4184a.d(this, bVar2.f4185b);
                    d dVar = (d) this.f4201l.f5017b;
                    int i8 = dVar.f4205b;
                    Object[] objArr = dVar.f4204a;
                    if (i8 < objArr.length) {
                        objArr[i8] = bVar2;
                        dVar.f4205b = i8 + 1;
                    }
                    this.f[i7] = null;
                    int i9 = i7 + 1;
                    int i10 = i9;
                    while (true) {
                        i5 = this.f4199j;
                        if (i9 >= i5) {
                            break;
                        }
                        b[] bVarArr2 = this.f;
                        int i11 = i9 - 1;
                        b bVar3 = bVarArr2[i9];
                        bVarArr2[i11] = bVar3;
                        g gVar2 = bVar3.f4184a;
                        if (gVar2.f4214c == i9) {
                            gVar2.f4214c = i11;
                        }
                        i10 = i9;
                        i9++;
                    }
                    if (i10 < i5) {
                        this.f[i10] = null;
                    }
                    this.f4199j = i5 - 1;
                    i7--;
                }
                i7++;
            }
            this.f4191a = false;
        }
    }

    public final g k(int i5) {
        if (this.f4198i + 1 >= this.f4195e) {
            p();
        }
        g gVarA = a(4);
        int i6 = this.f4192b + 1;
        this.f4192b = i6;
        this.f4198i++;
        gVarA.f4213b = i6;
        gVarA.f4215d = i5;
        ((g[]) this.f4201l.f5019d)[i6] = gVarA;
        e eVar = this.f4193c;
        eVar.f4208i.f4209a = gVarA;
        float[] fArr = gVarA.f4218h;
        Arrays.fill(fArr, 0.0f);
        fArr[gVarA.f4215d] = 1.0f;
        eVar.j(gVarA);
        return gVarA;
    }

    public final b m() {
        Object obj;
        u.a aVar = this.f4201l;
        d dVar = (d) aVar.f5017b;
        int i5 = dVar.f4205b;
        if (i5 > 0) {
            int i6 = i5 - 1;
            Object[] objArr = dVar.f4204a;
            obj = objArr[i6];
            objArr[i6] = null;
            dVar.f4205b = i6;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(aVar);
        }
        bVar.f4184a = null;
        bVar.f4187d.clear();
        bVar.f4185b = 0.0f;
        bVar.f4188e = false;
        return bVar;
    }

    public final void r(e eVar) {
        float f;
        int i5;
        boolean z5;
        int i6 = 0;
        while (true) {
            f = 0.0f;
            i5 = 1;
            if (i6 >= this.f4199j) {
                z5 = false;
                break;
            }
            b bVar = this.f[i6];
            if (bVar.f4184a.f4219i != 1 && bVar.f4185b < 0.0f) {
                z5 = true;
                break;
            }
            i6++;
        }
        if (z5) {
            boolean z6 = false;
            int i7 = 0;
            while (!z6) {
                i7 += i5;
                float f5 = Float.MAX_VALUE;
                int i8 = 0;
                int i9 = -1;
                int i10 = -1;
                int i11 = 0;
                while (i8 < this.f4199j) {
                    b bVar2 = this.f[i8];
                    if (bVar2.f4184a.f4219i != i5 && !bVar2.f4188e && bVar2.f4185b < f) {
                        int iG = bVar2.f4187d.g();
                        int i12 = 0;
                        while (i12 < iG) {
                            g gVarH = bVar2.f4187d.h(i12);
                            float fI = bVar2.f4187d.i(gVarH);
                            if (fI > f) {
                                for (int i13 = 0; i13 < 9; i13++) {
                                    float f6 = gVarH.f4217g[i13] / fI;
                                    if ((f6 < f5 && i13 == i11) || i13 > i11) {
                                        i10 = gVarH.f4213b;
                                        i11 = i13;
                                        f5 = f6;
                                        i9 = i8;
                                    }
                                }
                            }
                            i12++;
                            f = 0.0f;
                        }
                    }
                    i8++;
                    f = 0.0f;
                    i5 = 1;
                }
                if (i9 != -1) {
                    b bVar3 = this.f[i9];
                    bVar3.f4184a.f4214c = -1;
                    bVar3.g(((g[]) this.f4201l.f5019d)[i10]);
                    g gVar = bVar3.f4184a;
                    gVar.f4214c = i9;
                    gVar.e(this, bVar3);
                } else {
                    z6 = true;
                }
                if (i7 > this.f4198i / 2) {
                    z6 = true;
                }
                f = 0.0f;
                i5 = 1;
            }
        }
        s(eVar);
        j();
    }

    public final void f(g gVar, g gVar2, int i5, int i6) {
        b bVarM = m();
        g gVarN = n();
        gVarN.f4215d = 0;
        bVarM.c(gVar, gVar2, gVarN, i5);
        if (i6 != 8) {
            bVarM.f4187d.d(k(i6), (int) (bVarM.f4187d.i(gVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public final void g(g gVar, g gVar2, int i5, int i6) {
        b bVarM = m();
        g gVarN = n();
        gVarN.f4215d = 0;
        bVarM.d(gVar, gVar2, gVarN, i5);
        if (i6 != 8) {
            bVarM.f4187d.d(k(i6), (int) (bVarM.f4187d.i(gVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public final void h(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        b bVarM = m();
        bVarM.f4187d.d(gVar, -1.0f);
        bVarM.f4187d.d(gVar2, 1.0f);
        bVarM.f4187d.d(gVar3, f);
        bVarM.f4187d.d(gVar4, -f);
        c(bVarM);
    }
}
