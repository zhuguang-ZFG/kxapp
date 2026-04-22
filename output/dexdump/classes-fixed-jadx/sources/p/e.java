package p;

import java.util.Arrays;
import java.util.Comparator;
import p.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends p.b {
    public g[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g[] f4206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f4208i;

    public class a implements Comparator<g> {
        @Override // java.util.Comparator
        public final int compare(g gVar, g gVar2) {
            return gVar.f4213b - gVar2.f4213b;
        }
    }

    public class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f4209a;

        public b() {
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f4209a.f4213b - ((g) obj).f4213b;
        }

        public final String toString() {
            String str = "[ ";
            if (this.f4209a != null) {
                for (int i5 = 0; i5 < 9; i5++) {
                    str = str + this.f4209a.f4218h[i5] + " ";
                }
            }
            return str + "] " + this.f4209a;
        }
    }

    public e(u.a aVar) {
        super(aVar);
        this.f = new g[128];
        this.f4206g = new g[128];
        this.f4207h = 0;
        this.f4208i = new b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    @Override // p.b, p.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g a(boolean[] zArr) {
        int i5 = -1;
        for (int i6 = 0; i6 < this.f4207h; i6++) {
            g[] gVarArr = this.f;
            g gVar = gVarArr[i6];
            if (!zArr[gVar.f4213b]) {
                b bVar = this.f4208i;
                bVar.f4209a = gVar;
                boolean z5 = true;
                int i7 = 8;
                if (i5 == -1) {
                    while (i7 >= 0) {
                        float f = bVar.f4209a.f4218h[i7];
                        if (f > 0.0f) {
                            break;
                        }
                        if (f < 0.0f) {
                            break;
                        }
                        i7--;
                    }
                    z5 = false;
                    if (z5) {
                        i5 = i6;
                    }
                } else {
                    g gVar2 = gVarArr[i5];
                    while (true) {
                        if (i7 < 0) {
                            break;
                        }
                        float f5 = gVar2.f4218h[i7];
                        float f6 = bVar.f4209a.f4218h[i7];
                        if (f6 == f5) {
                            i7--;
                        } else if (f6 >= f5) {
                            break;
                        }
                    }
                    if (z5) {
                    }
                }
            }
        }
        if (i5 == -1) {
            return null;
        }
        return this.f[i5];
    }

    @Override // p.b
    public final boolean e() {
        return this.f4207h == 0;
    }

    public final void j(g gVar) {
        int i5;
        int i6 = this.f4207h + 1;
        g[] gVarArr = this.f;
        if (i6 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f = gVarArr2;
            this.f4206g = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.f;
        int i7 = this.f4207h;
        gVarArr3[i7] = gVar;
        int i8 = i7 + 1;
        this.f4207h = i8;
        if (i8 > 1 && gVarArr3[i8 - 1].f4213b > gVar.f4213b) {
            int i9 = 0;
            while (true) {
                i5 = this.f4207h;
                if (i9 >= i5) {
                    break;
                }
                this.f4206g[i9] = this.f[i9];
                i9++;
            }
            Arrays.sort(this.f4206g, 0, i5, new a());
            for (int i10 = 0; i10 < this.f4207h; i10++) {
                this.f[i10] = this.f4206g[i10];
            }
        }
        gVar.f4212a = true;
        gVar.a(this);
    }

    public final void k(g gVar) {
        int i5 = 0;
        while (i5 < this.f4207h) {
            if (this.f[i5] == gVar) {
                while (true) {
                    int i6 = this.f4207h;
                    if (i5 >= i6 - 1) {
                        this.f4207h = i6 - 1;
                        gVar.f4212a = false;
                        return;
                    } else {
                        g[] gVarArr = this.f;
                        int i7 = i5 + 1;
                        gVarArr[i5] = gVarArr[i7];
                        i5 = i7;
                    }
                }
            } else {
                i5++;
            }
        }
    }

    @Override // p.b
    public final void i(c cVar, p.b bVar, boolean z5) {
        boolean z6;
        g gVar = bVar.f4184a;
        if (gVar == null) {
            return;
        }
        b.a aVar = bVar.f4187d;
        int iG = aVar.g();
        for (int i5 = 0; i5 < iG; i5++) {
            g gVarH = aVar.h(i5);
            float fA = aVar.a(i5);
            b bVar2 = this.f4208i;
            bVar2.f4209a = gVarH;
            boolean z7 = gVarH.f4212a;
            float[] fArr = gVar.f4218h;
            if (z7) {
                boolean z8 = true;
                for (int i6 = 0; i6 < 9; i6++) {
                    float[] fArr2 = bVar2.f4209a.f4218h;
                    float f = (fArr[i6] * fA) + fArr2[i6];
                    fArr2[i6] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        bVar2.f4209a.f4218h[i6] = 0.0f;
                    } else {
                        z8 = false;
                    }
                }
                if (z8) {
                    e.this.k(bVar2.f4209a);
                }
                z6 = false;
            } else {
                for (int i7 = 0; i7 < 9; i7++) {
                    float f5 = fArr[i7];
                    if (f5 != 0.0f) {
                        float f6 = f5 * fA;
                        if (Math.abs(f6) < 1.0E-4f) {
                            f6 = 0.0f;
                        }
                        bVar2.f4209a.f4218h[i7] = f6;
                    } else {
                        bVar2.f4209a.f4218h[i7] = 0.0f;
                    }
                }
                z6 = true;
            }
            if (z6) {
                j(gVarH);
            }
            this.f4185b = (bVar.f4185b * fA) + this.f4185b;
        }
        k(gVar);
    }

    @Override // p.b
    public final String toString() {
        String str = " goal -> (" + this.f4185b + ") : ";
        for (int i5 = 0; i5 < this.f4207h; i5++) {
            g gVar = this.f[i5];
            b bVar = this.f4208i;
            bVar.f4209a = gVar;
            str = str + bVar + " ";
        }
        return str;
    }
}
