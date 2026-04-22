package v3;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements t2.e, Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5319a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5320c;

    public b(String str, String str2) {
        this.f5319a = str;
        this.f5320c = str2;
    }

    @Override // t2.e
    public final t2.f[] b() {
        String str = this.f5320c;
        if (str == null) {
            return new t2.f[0];
        }
        e eVar = e.f5328a;
        a4.b bVar = new a4.b(str.length());
        bVar.c(str);
        return e.f5328a.b(bVar, new l2.a(0, str.length()));
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // t2.e
    public final String getName() {
        return this.f5319a;
    }

    @Override // t2.e
    public final String getValue() {
        return this.f5320c;
    }

    public final String toString() {
        return v.a.f.e(null, this).toString();
    }
}
