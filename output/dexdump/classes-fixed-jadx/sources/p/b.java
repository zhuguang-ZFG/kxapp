package p;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import p.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b implements c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f4187d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f4184a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4185b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<g> f4186c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4188e = false;

    public interface a {
        float a(int i5);

        float b(b bVar, boolean z5);

        float c(g gVar, boolean z5);

        void clear();

        void d(g gVar, float f);

        boolean e(g gVar);

        void f(g gVar, float f, boolean z5);

        int g();

        g h(int i5);

        float i(g gVar);

        void j(float f);

        void k();
    }

    public b() {
    }

    public b(u.a aVar) {
        this.f4187d = new p.a(this, aVar);
    }

    @Override // p.c.a
    public g a(boolean[] zArr) {
        return f(zArr, null);
    }

    public final void b(c cVar, int i5) {
        this.f4187d.d(cVar.k(i5), 1.0f);
        this.f4187d.d(cVar.k(i5), -1.0f);
    }

    public final void c(g gVar, g gVar2, g gVar3, int i5) {
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z5 = true;
            }
            this.f4185b = i5;
        }
        if (z5) {
            this.f4187d.d(gVar, 1.0f);
            this.f4187d.d(gVar2, -1.0f);
            this.f4187d.d(gVar3, -1.0f);
        } else {
            this.f4187d.d(gVar, -1.0f);
            this.f4187d.d(gVar2, 1.0f);
            this.f4187d.d(gVar3, 1.0f);
        }
    }

    public final void d(g gVar, g gVar2, g gVar3, int i5) {
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z5 = true;
            }
            this.f4185b = i5;
        }
        if (z5) {
            this.f4187d.d(gVar, 1.0f);
            this.f4187d.d(gVar2, -1.0f);
            this.f4187d.d(gVar3, 1.0f);
        } else {
            this.f4187d.d(gVar, -1.0f);
            this.f4187d.d(gVar2, 1.0f);
            this.f4187d.d(gVar3, -1.0f);
        }
    }

    public boolean e() {
        return this.f4184a == null && this.f4185b == 0.0f && this.f4187d.g() == 0;
    }

    public final g f(boolean[] zArr, g gVar) {
        int i5;
        int iG = this.f4187d.g();
        g gVar2 = null;
        float f = 0.0f;
        for (int i6 = 0; i6 < iG; i6++) {
            float fA = this.f4187d.a(i6);
            if (fA < 0.0f) {
                g gVarH = this.f4187d.h(i6);
                if ((zArr == null || !zArr[gVarH.f4213b]) && gVarH != gVar && (((i5 = gVarH.f4219i) == 3 || i5 == 4) && fA < f)) {
                    f = fA;
                    gVar2 = gVarH;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.f4184a;
        if (gVar2 != null) {
            this.f4187d.d(gVar2, -1.0f);
            this.f4184a.f4214c = -1;
            this.f4184a = null;
        }
        float fC = this.f4187d.c(gVar, true) * (-1.0f);
        this.f4184a = gVar;
        if (fC == 1.0f) {
            return;
        }
        this.f4185b /= fC;
        this.f4187d.j(fC);
    }

    public final void h(c cVar, g gVar, boolean z5) {
        if (gVar.f) {
            float fI = this.f4187d.i(gVar);
            this.f4185b = (gVar.f4216e * fI) + this.f4185b;
            this.f4187d.c(gVar, z5);
            if (z5) {
                gVar.b(this);
            }
            if (this.f4187d.g() == 0) {
                this.f4188e = true;
                cVar.f4191a = true;
            }
        }
    }

    public void i(c cVar, b bVar, boolean z5) {
        float fB = this.f4187d.b(bVar, z5);
        this.f4185b = (bVar.f4185b * fB) + this.f4185b;
        if (z5) {
            bVar.f4184a.b(this);
        }
        if (this.f4184a == null || this.f4187d.g() != 0) {
            return;
        }
        this.f4188e = true;
        cVar.f4191a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z5;
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String strC = f.c(this.f4184a == null ? "0" : GcodePreprocessorUtils.EMPTY + this.f4184a, " = ");
        if (this.f4185b != 0.0f) {
            strC = strC + this.f4185b;
            z5 = true;
        } else {
            z5 = false;
        }
        int iG = this.f4187d.g();
        for (int i5 = 0; i5 < iG; i5++) {
            g gVarH = this.f4187d.h(i5);
            if (gVarH != null) {
                float fA = this.f4187d.a(i5);
                if (fA != 0.0f) {
                    String string = gVarH.toString();
                    if (z5) {
                        sb = new StringBuilder();
                        sb.append(strC);
                        if (fA > 0.0f) {
                            sb.append(" + ");
                            strC = sb.toString();
                            if (fA == 1.0f) {
                            }
                            strC = androidx.activity.b.m(sb2, strC, string);
                            z5 = true;
                        } else {
                            str = " - ";
                            sb.append(str);
                            strC = sb.toString();
                            fA *= -1.0f;
                            if (fA == 1.0f) {
                            }
                            strC = androidx.activity.b.m(sb2, strC, string);
                            z5 = true;
                        }
                    } else {
                        if (fA < 0.0f) {
                            sb = new StringBuilder();
                            sb.append(strC);
                            str = "- ";
                            sb.append(str);
                            strC = sb.toString();
                            fA *= -1.0f;
                        }
                        if (fA == 1.0f) {
                            sb2 = new StringBuilder();
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append(strC);
                            sb2.append(fA);
                            strC = " ";
                        }
                        strC = androidx.activity.b.m(sb2, strC, string);
                        z5 = true;
                    }
                }
            }
        }
        return !z5 ? f.c(strC, "0.0") : strC;
    }
}
