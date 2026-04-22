package v3;

import t2.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements t2.f, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5321a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x[] f5323d;

    public c(String str, String str2, x[] xVarArr) {
        c.a.Z(str, "Name");
        this.f5321a = str;
        this.f5322c = str2;
        if (xVarArr != null) {
            this.f5323d = xVarArr;
        } else {
            this.f5323d = new x[0];
        }
    }

    @Override // t2.f
    public final x a(String str) {
        for (x xVar : this.f5323d) {
            if (xVar.getName().equalsIgnoreCase(str)) {
                return xVar;
            }
        }
        return null;
    }

    @Override // t2.f
    public final x[] b() {
        return (x[]) this.f5323d.clone();
    }

    public final Object clone() {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2.f)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f5321a.equals(cVar.f5321a) && c.a.z(this.f5322c, cVar.f5322c) && c.a.A(this.f5323d, cVar.f5323d);
    }

    @Override // t2.f
    public final String getName() {
        return this.f5321a;
    }

    @Override // t2.f
    public final String getValue() {
        return this.f5322c;
    }

    public final int hashCode() {
        int iO = c.a.O(c.a.O(17, this.f5321a), this.f5322c);
        for (x xVar : this.f5323d) {
            iO = c.a.O(iO, xVar);
        }
        return iO;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5321a);
        String str = this.f5322c;
        if (str != null) {
            sb.append("=");
            sb.append(str);
        }
        for (x xVar : this.f5323d) {
            sb.append("; ");
            sb.append(xVar);
        }
        return sb.toString();
    }
}
