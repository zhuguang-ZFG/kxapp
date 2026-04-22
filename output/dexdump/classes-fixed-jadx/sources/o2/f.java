package o2;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements Serializable {
    public static final f f = new f(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f4103g = new f(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4104a = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4105c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4106d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4107e = 1.0f;

    public f() {
    }

    public final void a(f fVar) {
        float f5 = fVar.f4107e;
        float f6 = this.f4104a;
        float f7 = fVar.f4104a;
        float f8 = this.f4107e;
        float f9 = fVar.f4105c;
        float f10 = this.f4106d;
        float f11 = (f9 * f10) + (f7 * f8) + (f5 * f6);
        float f12 = fVar.f4106d;
        float f13 = this.f4105c;
        float f14 = ((f12 * f6) + ((f9 * f8) + (f5 * f13))) - (f7 * f10);
        this.f4104a = f11 - (f12 * f13);
        this.f4105c = f14;
        this.f4106d = ((f7 * f13) + ((f12 * f8) + (f5 * f10))) - (f9 * f6);
        this.f4107e = (((f5 * f8) - (f7 * f6)) - (f9 * f13)) - (f12 * f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.floatToRawIntBits(this.f4107e) == Float.floatToRawIntBits(fVar.f4107e) && Float.floatToRawIntBits(this.f4104a) == Float.floatToRawIntBits(fVar.f4104a) && Float.floatToRawIntBits(this.f4105c) == Float.floatToRawIntBits(fVar.f4105c) && Float.floatToRawIntBits(this.f4106d) == Float.floatToRawIntBits(fVar.f4106d);
    }

    public final String toString() {
        return "[" + this.f4104a + "|" + this.f4105c + "|" + this.f4106d + "|" + this.f4107e + "]";
    }

    public f(int i5) {
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f4106d) + ((Float.floatToRawIntBits(this.f4105c) + ((Float.floatToRawIntBits(this.f4104a) + ((Float.floatToRawIntBits(this.f4107e) + 31) * 31)) * 31)) * 31);
    }

    public final f b(float f5, float f6, float f7, float f8) {
        float f9;
        boolean z5;
        float fLen = k.len(f5, f6, f7);
        if (fLen == 0.0f) {
            this.f4104a = 0.0f;
            this.f4105c = 0.0f;
            this.f4106d = 0.0f;
            this.f4107e = 1.0f;
            return this;
        }
        float f10 = 1.0f / fLen;
        if (f8 < 0.0f) {
            f9 = 6.2831855f - ((-f8) % 6.2831855f);
        } else {
            f9 = f8 % 6.2831855f;
        }
        double d5 = f9 / 2.0f;
        float fSin = (float) Math.sin(d5);
        float fCos = (float) Math.cos(d5);
        float f11 = f5 * f10 * fSin;
        float f12 = f6 * f10 * fSin;
        float f13 = f10 * f7 * fSin;
        this.f4104a = f11;
        this.f4105c = f12;
        this.f4106d = f13;
        this.f4107e = fCos;
        float f14 = fCos * fCos;
        float f15 = f14 + (f13 * f13) + (f12 * f12) + (f11 * f11);
        if (f15 != 0.0f) {
            h hVar = d.f4101a;
            if (Math.abs(f15 - 1.0f) <= 1.0E-6f) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                float fSqrt = (float) Math.sqrt(f15);
                this.f4107e /= fSqrt;
                this.f4104a /= fSqrt;
                this.f4105c /= fSqrt;
                this.f4106d /= fSqrt;
            }
        }
        return this;
    }
}
