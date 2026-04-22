package u2;

import java.io.Serializable;
import java.security.Principal;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m implements i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5124a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5125c;

    public m(String str) {
        String strSubstring;
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            this.f5124a = new g(str.substring(0, iIndexOf));
            strSubstring = str.substring(iIndexOf + 1);
        } else {
            this.f5124a = new g(str);
            strSubstring = null;
        }
        this.f5125c = strSubstring;
    }

    @Override // u2.i
    public final String a() {
        return this.f5125c;
    }

    @Override // u2.i
    public final Principal b() {
        return this.f5124a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && c.a.z(this.f5124a, ((m) obj).f5124a);
    }

    public final int hashCode() {
        return this.f5124a.hashCode();
    }

    public final String toString() {
        return this.f5124a.toString();
    }
}
