package o2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4113d;

    public i() {
    }

    public i(float f, float f5, float f6, float f7) {
        this.f4110a = f;
        this.f4111b = f5;
        this.f4112c = f6;
        this.f4113d = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f4110a == iVar.f4110a && this.f4111b == iVar.f4111b && this.f4112c == iVar.f4112c && this.f4113d == iVar.f4113d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        float f = this.f4110a;
        int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
        float f5 = this.f4111b;
        int iFloatToIntBits2 = (iFloatToIntBits + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
        float f6 = this.f4112c;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
        float f7 = this.f4113d;
        return iFloatToIntBits3 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0);
    }

    public final String toString() {
        return "RectF(" + this.f4110a + ", " + this.f4111b + ", " + this.f4112c + ", " + this.f4113d + ")";
    }
}
