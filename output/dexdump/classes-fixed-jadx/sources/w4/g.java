package w4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5894a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5895c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5896d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5897e = false;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5898g;

    public final void a(byte[] bArr, int i5) {
        k0.d((this.f5895c ? 8 : 0) | (this.f5894a ? 2048 : 0) | (this.f5896d ? 1 : 0) | (this.f5897e ? 64 : 0), i5, bArr);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException("GeneralPurposeBit is not Cloneable?", e5);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return gVar.f5896d == this.f5896d && gVar.f5897e == this.f5897e && gVar.f5894a == this.f5894a && gVar.f5895c == this.f5895c;
    }

    public final int hashCode() {
        return (((((((this.f5896d ? 1 : 0) * 17) + (this.f5897e ? 1 : 0)) * 13) + (this.f5894a ? 1 : 0)) * 7) + (this.f5895c ? 1 : 0)) * 3;
    }
}
