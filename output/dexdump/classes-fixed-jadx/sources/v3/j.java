package v3;

import java.io.Serializable;
import t2.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j implements x, Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5345a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5346c;

    public j(String str, String str2) {
        c.a.Z(str, "Name");
        this.f5345a = str;
        this.f5346c = str2;
    }

    public final Object clone() {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f5345a.equals(jVar.f5345a) && c.a.z(this.f5346c, jVar.f5346c);
    }

    @Override // t2.x
    public final String getName() {
        return this.f5345a;
    }

    @Override // t2.x
    public final String getValue() {
        return this.f5346c;
    }

    public final int hashCode() {
        return c.a.O(c.a.O(17, this.f5345a), this.f5346c);
    }

    public final String toString() {
        String str = this.f5345a;
        String str2 = this.f5346c;
        if (str2 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 1);
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }
}
