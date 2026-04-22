package v3;

import java.io.Serializable;
import t2.b0;
import t2.d0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k implements d0, Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f5347a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5349d;

    public k(String str, String str2, b0 b0Var) {
        c.a.Z(str, "Method");
        this.f5348c = str;
        c.a.Z(str2, "URI");
        this.f5349d = str2;
        c.a.Z(b0Var, "Version");
        this.f5347a = b0Var;
    }

    @Override // t2.d0
    public final b0 a() {
        return this.f5347a;
    }

    @Override // t2.d0
    public final String b() {
        return this.f5349d;
    }

    @Override // t2.d0
    public final String c() {
        return this.f5348c;
    }

    public final Object clone() {
        return super.clone();
    }

    public final String toString() {
        return v.a.f.g(null, this).toString();
    }
}
