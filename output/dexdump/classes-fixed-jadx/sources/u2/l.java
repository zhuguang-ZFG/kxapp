package u2;

import java.io.Serializable;
import java.security.Principal;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l implements i, Serializable {
    @Override // u2.i
    public final String a() {
        return null;
    }

    @Override // u2.i
    public final Principal b() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        lVar.getClass();
        if (!c.a.z(null, null)) {
            return false;
        }
        lVar.getClass();
        return c.a.z(null, null);
    }

    public final int hashCode() {
        return c.a.O(c.a.O(17, null), null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[principal: ");
        sb.append((Object) null);
        sb.append("][workstation: ");
        return androidx.activity.b.m(sb, null, "]");
    }
}
