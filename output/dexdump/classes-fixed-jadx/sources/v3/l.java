package v3;

import java.io.Serializable;
import t2.b0;
import t2.e0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l implements e0, Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f5350a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5352d;

    public l(b0 b0Var, int i5, String str) {
        c.a.Z(b0Var, "Version");
        this.f5350a = b0Var;
        c.a.X(i5, "Status code");
        this.f5351c = i5;
        this.f5352d = str;
    }

    @Override // t2.e0
    public final b0 a() {
        return this.f5350a;
    }

    @Override // t2.e0
    public final int b() {
        return this.f5351c;
    }

    public final Object clone() {
        return super.clone();
    }

    public final String toString() {
        a4.b bVar = new a4.b(64);
        b0 b0Var = this.f5350a;
        int length = b0Var.f4949a.length() + 4 + 1 + 3 + 1;
        String str = this.f5352d;
        if (str != null) {
            length += str.length();
        }
        bVar.e(length);
        v.a.b(bVar, b0Var);
        bVar.a(' ');
        bVar.c(Integer.toString(this.f5351c));
        bVar.a(' ');
        if (str != null) {
            bVar.c(str);
        }
        return bVar.toString();
    }
}
