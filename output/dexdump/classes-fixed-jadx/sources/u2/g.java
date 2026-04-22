package u2;

import java.io.Serializable;
import java.security.Principal;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements Principal, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5123a;

    public g(String str) {
        c.a.Z(str, "User name");
        this.f5123a = str;
    }

    @Override // java.security.Principal
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && c.a.z(this.f5123a, ((g) obj).f5123a);
    }

    @Override // java.security.Principal
    public final String getName() {
        return this.f5123a;
    }

    @Override // java.security.Principal
    public final int hashCode() {
        return c.a.O(17, this.f5123a);
    }

    @Override // java.security.Principal
    public final String toString() {
        return androidx.activity.b.m(new StringBuilder("[principal: "), this.f5123a, "]");
    }
}
