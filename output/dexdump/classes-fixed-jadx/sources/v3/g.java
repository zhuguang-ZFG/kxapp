package v3;

import java.util.Locale;
import t2.b0;
import t2.c0;
import t2.e0;
import t2.u;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends a implements t2.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e0 f5333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f5334e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t2.j f5336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c0 f5337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Locale f5338j;

    public g(l lVar, c0 c0Var, Locale locale) {
        this.f5333d = lVar;
        this.f5334e = lVar.f5350a;
        this.f = lVar.f5351c;
        this.f5335g = lVar.f5352d;
        this.f5337i = c0Var;
        this.f5338j = locale;
    }

    @Override // t2.o
    public final b0 a() {
        return this.f5334e;
    }

    @Override // t2.r
    public final void b(t2.j jVar) {
        this.f5336h = jVar;
    }

    @Override // t2.r
    public final t2.j e() {
        return this.f5336h;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(S());
        sb.append(' ');
        sb.append(this.f5317a);
        if (this.f5336h != null) {
            sb.append(' ');
            sb.append(this.f5336h);
        }
        return sb.toString();
    }

    @Override // t2.r
    public final e0 S() {
        if (this.f5333d == null) {
            b0 b0Var = this.f5334e;
            if (b0Var == null) {
                b0Var = u.f4960g;
            }
            int i5 = this.f;
            String strA = this.f5335g;
            if (strA == null) {
                c0 c0Var = this.f5337i;
                if (c0Var != null) {
                    if (this.f5338j == null) {
                        Locale.getDefault();
                    }
                    strA = c0Var.a(i5);
                } else {
                    strA = null;
                }
            }
            this.f5333d = new l(b0Var, i5, strA);
        }
        return this.f5333d;
    }
}
