package t2;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b0 implements Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4949a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4951d;

    public b0(String str, int i5, int i6) {
        c.a.Z(str, "Protocol name");
        this.f4949a = str;
        c.a.X(i5, "Protocol minor version");
        this.f4950c = i5;
        c.a.X(i6, "Protocol minor version");
        this.f4951d = i6;
    }

    public b0 a(int i5, int i6) {
        return (i5 == this.f4950c && i6 == this.f4951d) ? this : new b0(this.f4949a, i5, i6);
    }

    public final Object clone() {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f4949a.equals(b0Var.f4949a) && this.f4950c == b0Var.f4950c && this.f4951d == b0Var.f4951d;
    }

    public final int hashCode() {
        return (this.f4949a.hashCode() ^ (this.f4950c * 100000)) ^ this.f4951d;
    }

    public final String toString() {
        return this.f4949a + '/' + Integer.toString(this.f4950c) + '.' + Integer.toString(this.f4951d);
    }

    public final boolean b(u uVar) {
        String str = this.f4949a;
        if (uVar != null && str.equals(uVar.f4949a)) {
            c.a.Z(uVar, "Protocol version");
            Object[] objArr = {this, uVar};
            if (!str.equals(uVar.f4949a)) {
                throw new IllegalArgumentException(String.format("Versions for different protocols cannot be compared: %s %s", objArr));
            }
            int i5 = this.f4950c - uVar.f4950c;
            if (i5 == 0) {
                i5 = this.f4951d - uVar.f4951d;
            }
            if (i5 <= 0) {
                return true;
            }
        }
        return false;
    }
}
