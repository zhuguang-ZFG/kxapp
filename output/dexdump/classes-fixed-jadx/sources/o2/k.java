package o2;

import com.kvenjoy.drawsoft.lib.match.Matrix4;
import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class k implements Serializable, l<k> {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f4116x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f4117y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f4118z;
    public static final k X = new k(1.0f, 0.0f, 0.0f);
    public static final k Y = new k(0.0f, 1.0f, 0.0f);
    public static final k Z = new k(0.0f, 0.0f, 1.0f);
    public static final k Zero = new k(0.0f, 0.0f, 0.0f);
    private static final Matrix4 tmpMat = new Matrix4();

    public k() {
    }

    public k(float f, float f5, float f6) {
        set(f, f5, f6);
    }

    public k(j jVar, float f) {
        set(jVar.f4114a, jVar.f4115c, f);
    }

    public k(k kVar) {
        set(kVar);
    }

    public k(float[] fArr) {
        set(fArr[0], fArr[1], fArr[2]);
    }

    public static float dot(float f, float f5, float f6, float f7, float f8, float f9) {
        return (f6 * f9) + (f5 * f8) + (f * f7);
    }

    public static float dst(float f, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f7 - f;
        float f11 = f8 - f5;
        float f12 = f9 - f6;
        return (float) Math.sqrt((f12 * f12) + (f11 * f11) + (f10 * f10));
    }

    public static float dst2(float f, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f7 - f;
        float f11 = f8 - f5;
        float f12 = f9 - f6;
        return (f12 * f12) + (f11 * f11) + (f10 * f10);
    }

    public static float len(float f, float f5, float f6) {
        return (float) Math.sqrt((f6 * f6) + (f5 * f5) + (f * f));
    }

    public static float len2(float f, float f5, float f6) {
        return (f6 * f6) + (f5 * f5) + (f * f);
    }

    public k add(float f) {
        return set(this.f4116x + f, this.f4117y + f, this.f4118z + f);
    }

    public k add(float f, float f5, float f6) {
        return set(this.f4116x + f, this.f4117y + f5, this.f4118z + f6);
    }

    @Override // o2.l
    public k add(k kVar) {
        return add(kVar.f4116x, kVar.f4117y, kVar.f4118z);
    }

    /* JADX INFO: renamed from: clamp, reason: merged with bridge method [inline-methods] */
    public k m7clamp(float f, float f5) {
        double d5;
        float fLen2 = len2();
        if (fLen2 == 0.0f) {
            return this;
        }
        float f6 = f5 * f5;
        if (fLen2 > f6) {
            d5 = f6 / fLen2;
        } else {
            float f7 = f * f;
            if (fLen2 >= f7) {
                return this;
            }
            d5 = f7 / fLen2;
        }
        return scl((float) Math.sqrt(d5));
    }

    @Override // o2.l
    public k cpy() {
        return new k(this);
    }

    public k crs(float f, float f5, float f6) {
        float f7 = this.f4117y;
        float f8 = this.f4118z;
        float f9 = (f7 * f6) - (f8 * f5);
        float f10 = this.f4116x;
        return set(f9, (f8 * f) - (f6 * f10), (f10 * f5) - (f7 * f));
    }

    public k crs(k kVar) {
        float f = this.f4117y;
        float f5 = kVar.f4118z;
        float f6 = this.f4118z;
        float f7 = kVar.f4117y;
        float f8 = (f * f5) - (f6 * f7);
        float f9 = kVar.f4116x;
        float f10 = this.f4116x;
        return set(f8, (f6 * f9) - (f5 * f10), (f10 * f7) - (f * f9));
    }

    public float dot(float f, float f5, float f6) {
        return (this.f4118z * f6) + (this.f4117y * f5) + (this.f4116x * f);
    }

    public float dot(k kVar) {
        return (this.f4118z * kVar.f4118z) + (this.f4117y * kVar.f4117y) + (this.f4116x * kVar.f4116x);
    }

    public float dst(float f, float f5, float f6) {
        float f7 = f - this.f4116x;
        float f8 = f5 - this.f4117y;
        float f9 = f6 - this.f4118z;
        return (float) Math.sqrt((f9 * f9) + (f8 * f8) + (f7 * f7));
    }

    @Override // o2.l
    public float dst(k kVar) {
        float f = kVar.f4116x - this.f4116x;
        float f5 = kVar.f4117y - this.f4117y;
        float f6 = kVar.f4118z - this.f4118z;
        return (float) Math.sqrt((f6 * f6) + (f5 * f5) + (f * f));
    }

    public float dst2(float f, float f5, float f6) {
        float f7 = f - this.f4116x;
        float f8 = f5 - this.f4117y;
        float f9 = f6 - this.f4118z;
        return (f9 * f9) + (f8 * f8) + (f7 * f7);
    }

    public float dst2(k kVar) {
        float f = kVar.f4116x - this.f4116x;
        float f5 = kVar.f4117y - this.f4117y;
        float f6 = kVar.f4118z - this.f4118z;
        return (f6 * f6) + (f5 * f5) + (f * f);
    }

    public boolean epsilonEquals(float f, float f5, float f6, float f7) {
        return Math.abs(f - this.f4116x) <= f7 && Math.abs(f5 - this.f4117y) <= f7 && Math.abs(f6 - this.f4118z) <= f7;
    }

    public boolean epsilonEquals(k kVar, float f) {
        return kVar != null && Math.abs(kVar.f4116x - this.f4116x) <= f && Math.abs(kVar.f4117y - this.f4117y) <= f && Math.abs(kVar.f4118z - this.f4118z) <= f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return Float.floatToIntBits(this.f4116x) == Float.floatToIntBits(kVar.f4116x) && Float.floatToIntBits(this.f4117y) == Float.floatToIntBits(kVar.f4117y) && Float.floatToIntBits(this.f4118z) == Float.floatToIntBits(kVar.f4118z);
    }

    public boolean hasOppositeDirection(k kVar) {
        return dot(kVar) < 0.0f;
    }

    public boolean hasSameDirection(k kVar) {
        return dot(kVar) > 0.0f;
    }

    public boolean idt(k kVar) {
        return this.f4116x == kVar.f4116x && this.f4117y == kVar.f4117y && this.f4118z == kVar.f4118z;
    }

    public k interpolate(k kVar, float f, c cVar) {
        throw null;
    }

    public boolean isCollinear(k kVar) {
        return isOnLine(kVar) && hasSameDirection(kVar);
    }

    public boolean isCollinear(k kVar, float f) {
        return isOnLine(kVar, f) && hasSameDirection(kVar);
    }

    public boolean isCollinearOpposite(k kVar) {
        return isOnLine(kVar) && hasOppositeDirection(kVar);
    }

    public boolean isCollinearOpposite(k kVar, float f) {
        return isOnLine(kVar, f) && hasOppositeDirection(kVar);
    }

    public boolean isOnLine(k kVar) {
        float f = this.f4117y;
        float f5 = kVar.f4118z;
        float f6 = this.f4118z;
        float f7 = kVar.f4117y;
        float f8 = (f * f5) - (f6 * f7);
        float f9 = kVar.f4116x;
        float f10 = this.f4116x;
        return len2(f8, (f6 * f9) - (f5 * f10), (f10 * f7) - (f * f9)) <= 1.0E-6f;
    }

    public boolean isOnLine(k kVar, float f) {
        float f5 = this.f4117y;
        float f6 = kVar.f4118z;
        float f7 = this.f4118z;
        float f8 = kVar.f4117y;
        float f9 = (f5 * f6) - (f7 * f8);
        float f10 = kVar.f4116x;
        float f11 = this.f4116x;
        return len2(f9, (f7 * f10) - (f6 * f11), (f11 * f8) - (f5 * f10)) <= f;
    }

    public boolean isPerpendicular(k kVar) {
        float fDot = dot(kVar);
        h hVar = d.f4101a;
        return Math.abs(fDot) <= 1.0E-6f;
    }

    public boolean isUnit() {
        return isUnit(1.0E-9f);
    }

    public boolean isUnit(float f) {
        return Math.abs(len2() - 1.0f) < f;
    }

    public boolean isZero() {
        return this.f4116x == 0.0f && this.f4117y == 0.0f && this.f4118z == 0.0f;
    }

    public boolean isZero(float f) {
        return len2() < f;
    }

    public float len() {
        float f = this.f4116x;
        float f5 = this.f4117y;
        float f6 = (f5 * f5) + (f * f);
        float f7 = this.f4118z;
        return (float) Math.sqrt((f7 * f7) + f6);
    }

    public float len2() {
        float f = this.f4116x;
        float f5 = this.f4117y;
        float f6 = (f5 * f5) + (f * f);
        float f7 = this.f4118z;
        return (f7 * f7) + f6;
    }

    public k lerp(k kVar, float f) {
        scl(1.0f - f);
        add(kVar.f4116x * f, kVar.f4117y * f, kVar.f4118z * f);
        return this;
    }

    /* JADX INFO: renamed from: limit, reason: merged with bridge method [inline-methods] */
    public k m8limit(float f) {
        return m9limit2(f * f);
    }

    /* JADX INFO: renamed from: limit2, reason: merged with bridge method [inline-methods] */
    public k m9limit2(float f) {
        float fLen2 = len2();
        if (fLen2 > f) {
            scl(f / fLen2);
        }
        return this;
    }

    public k mul(Matrix4 matrix4) {
        float[] fArr = matrix4.f2547a;
        float f = this.f4116x;
        float f5 = fArr[0] * f;
        float f6 = this.f4117y;
        float f7 = (fArr[4] * f6) + f5;
        float f8 = this.f4118z;
        return set((fArr[8] * f8) + f7 + fArr[12], (fArr[9] * f8) + (fArr[5] * f6) + (fArr[1] * f) + fArr[13], (f8 * fArr[10]) + (f6 * fArr[6]) + (f * fArr[2]) + fArr[14]);
    }

    public k mul(e eVar) {
        throw null;
    }

    public k mul(f fVar) {
        fVar.getClass();
        f fVar2 = f.f4103g;
        fVar2.getClass();
        float f = fVar.f4104a;
        float f5 = fVar.f4105c;
        float f6 = fVar.f4106d;
        fVar2.f4107e = fVar.f4107e;
        fVar2.f4104a = -f;
        fVar2.f4105c = -f5;
        fVar2.f4106d = -f6;
        float f7 = this.f4116x;
        float f8 = this.f4117y;
        float f9 = this.f4118z;
        f fVar3 = f.f;
        fVar3.f4104a = f7;
        fVar3.f4105c = f8;
        fVar3.f4106d = f9;
        fVar3.f4107e = 0.0f;
        fVar2.a(fVar3);
        fVar2.a(fVar);
        this.f4116x = fVar2.f4104a;
        this.f4117y = fVar2.f4105c;
        this.f4118z = fVar2.f4106d;
        return this;
    }

    public k mul4x3(float[] fArr) {
        float f = this.f4116x;
        float f5 = fArr[0] * f;
        float f6 = this.f4117y;
        float f7 = (fArr[3] * f6) + f5;
        float f8 = this.f4118z;
        return set((fArr[6] * f8) + f7 + fArr[9], (fArr[7] * f8) + (fArr[4] * f6) + (fArr[1] * f) + fArr[10], (f8 * fArr[8]) + (f6 * fArr[5]) + (f * fArr[2]) + fArr[11]);
    }

    public k mulAdd(k kVar, float f) {
        this.f4116x = (kVar.f4116x * f) + this.f4116x;
        this.f4117y = (kVar.f4117y * f) + this.f4117y;
        this.f4118z = (kVar.f4118z * f) + this.f4118z;
        return this;
    }

    public k mulAdd(k kVar, k kVar2) {
        this.f4116x = (kVar.f4116x * kVar2.f4116x) + this.f4116x;
        this.f4117y = (kVar.f4117y * kVar2.f4117y) + this.f4117y;
        this.f4118z = (kVar.f4118z * kVar2.f4118z) + this.f4118z;
        return this;
    }

    /* JADX INFO: renamed from: nor, reason: merged with bridge method [inline-methods] */
    public k m10nor() {
        float fLen2 = len2();
        return (fLen2 == 0.0f || fLen2 == 1.0f) ? this : scl(1.0f / ((float) Math.sqrt(fLen2)));
    }

    public k prj(Matrix4 matrix4) {
        float[] fArr = matrix4.f2547a;
        float f = this.f4116x;
        float f5 = fArr[3] * f;
        float f6 = this.f4117y;
        float f7 = (fArr[7] * f6) + f5;
        float f8 = this.f4118z;
        float f9 = 1.0f / (((fArr[11] * f8) + f7) + fArr[15]);
        return set(((fArr[8] * f8) + (fArr[4] * f6) + (fArr[0] * f) + fArr[12]) * f9, ((fArr[9] * f8) + (fArr[5] * f6) + (fArr[1] * f) + fArr[13]) * f9, ((f8 * fArr[10]) + (f6 * fArr[6]) + (f * fArr[2]) + fArr[14]) * f9);
    }

    public k rot(Matrix4 matrix4) {
        float[] fArr = matrix4.f2547a;
        float f = this.f4116x;
        float f5 = fArr[0] * f;
        float f6 = this.f4117y;
        float f7 = (fArr[4] * f6) + f5;
        float f8 = this.f4118z;
        return set((fArr[8] * f8) + f7, (fArr[9] * f8) + (fArr[5] * f6) + (fArr[1] * f), (f8 * fArr[10]) + (f6 * fArr[6]) + (f * fArr[2]));
    }

    public k rotate(float f, float f5, float f6, float f7) {
        Matrix4 matrix4 = tmpMat;
        if (f == 0.0f) {
            matrix4.a();
        } else {
            matrix4.getClass();
            matrix4.b(Matrix4.f2546c.b(f5, f6, f7, f * 0.017453292f));
        }
        return mul(matrix4);
    }

    public k rotateRad(float f, float f5, float f6, float f7) {
        Matrix4 matrix4 = tmpMat;
        if (f == 0.0f) {
            matrix4.a();
        } else {
            matrix4.getClass();
            f fVar = Matrix4.f2546c;
            fVar.b(f5, f6, f7, f);
            matrix4.b(fVar);
        }
        return mul(matrix4);
    }

    @Override // o2.l
    public k scl(float f) {
        return set(this.f4116x * f, this.f4117y * f, this.f4118z * f);
    }

    public k scl(float f, float f5, float f6) {
        return set(this.f4116x * f, this.f4117y * f5, this.f4118z * f6);
    }

    public k scl(k kVar) {
        return set(this.f4116x * kVar.f4116x, this.f4117y * kVar.f4117y, this.f4118z * kVar.f4118z);
    }

    public k set(float f, float f5, float f6) {
        this.f4116x = f;
        this.f4117y = f5;
        this.f4118z = f6;
        return this;
    }

    public k set(j jVar, float f) {
        return set(jVar.f4114a, jVar.f4115c, f);
    }

    @Override // o2.l
    public k set(k kVar) {
        return set(kVar.f4116x, kVar.f4117y, kVar.f4118z);
    }

    public k set(float[] fArr) {
        return set(fArr[0], fArr[1], fArr[2]);
    }

    /* JADX INFO: renamed from: setLength, reason: merged with bridge method [inline-methods] */
    public k m11setLength(float f) {
        return m12setLength2(f * f);
    }

    /* JADX INFO: renamed from: setLength2, reason: merged with bridge method [inline-methods] */
    public k m12setLength2(float f) {
        float fLen2 = len2();
        return (fLen2 == 0.0f || fLen2 == f) ? this : scl((float) Math.sqrt(f / fLen2));
    }

    /* JADX INFO: renamed from: setZero, reason: merged with bridge method [inline-methods] */
    public k m13setZero() {
        this.f4116x = 0.0f;
        this.f4117y = 0.0f;
        this.f4118z = 0.0f;
        return this;
    }

    public k slerp(k kVar, float f) {
        float fDot = dot(kVar);
        double d5 = fDot;
        if (d5 > 0.9995d || d5 < -0.9995d) {
            return lerp(kVar, f);
        }
        double dAcos = ((float) Math.acos(d5)) * f;
        float fSin = (float) Math.sin(dAcos);
        float f5 = kVar.f4116x - (this.f4116x * fDot);
        float f6 = kVar.f4117y - (this.f4117y * fDot);
        float f7 = kVar.f4118z - (this.f4118z * fDot);
        float f8 = (f7 * f7) + (f6 * f6) + (f5 * f5);
        float fSqrt = fSin * (f8 >= 1.0E-4f ? 1.0f / ((float) Math.sqrt(f8)) : 1.0f);
        return scl((float) Math.cos(dAcos)).add(f5 * fSqrt, f6 * fSqrt, f7 * fSqrt).m10nor();
    }

    public k sub(float f) {
        return set(this.f4116x - f, this.f4117y - f, this.f4118z - f);
    }

    public k sub(float f, float f5, float f6) {
        return set(this.f4116x - f, this.f4117y - f5, this.f4118z - f6);
    }

    public k sub(k kVar) {
        return sub(kVar.f4116x, kVar.f4117y, kVar.f4118z);
    }

    public String toString() {
        return "[" + this.f4116x + ", " + this.f4117y + ", " + this.f4118z + "]";
    }

    public k traMul(Matrix4 matrix4) {
        float[] fArr = matrix4.f2547a;
        float f = this.f4116x;
        float f5 = fArr[0] * f;
        float f6 = this.f4117y;
        float f7 = (fArr[1] * f6) + f5;
        float f8 = this.f4118z;
        return set((fArr[2] * f8) + f7 + fArr[3], (fArr[6] * f8) + (fArr[5] * f6) + (fArr[4] * f) + fArr[7], (f8 * fArr[10]) + (f6 * fArr[9]) + (f * fArr[8]) + fArr[11]);
    }

    public k traMul(e eVar) {
        throw null;
    }

    public k unrotate(Matrix4 matrix4) {
        float[] fArr = matrix4.f2547a;
        float f = this.f4116x;
        float f5 = fArr[0] * f;
        float f6 = this.f4117y;
        float f7 = (fArr[1] * f6) + f5;
        float f8 = this.f4118z;
        return set((fArr[2] * f8) + f7, (fArr[6] * f8) + (fArr[5] * f6) + (fArr[4] * f), (f8 * fArr[10]) + (f6 * fArr[9]) + (f * fArr[8]));
    }

    public k untransform(Matrix4 matrix4) {
        float[] fArr = matrix4.f2547a;
        float f = this.f4116x;
        float f5 = fArr[12];
        float f6 = f - f5;
        this.f4116x = f6;
        float f7 = this.f4117y - f5;
        this.f4117y = f7;
        float f8 = this.f4118z - f5;
        this.f4118z = f8;
        return set((fArr[2] * f8) + (fArr[1] * f7) + (fArr[0] * f6), (fArr[6] * f8) + (fArr[5] * f7) + (fArr[4] * f6), (f8 * fArr[10]) + (f7 * fArr[9]) + (f6 * fArr[8]));
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f4118z) + ((Float.floatToIntBits(this.f4117y) + ((Float.floatToIntBits(this.f4116x) + 31) * 31)) * 31);
    }

    public boolean isPerpendicular(k kVar, float f) {
        float fDot = dot(kVar);
        h hVar = d.f4101a;
        return Math.abs(fDot) <= f;
    }

    public k rotateRad(k kVar, float f) {
        Matrix4 matrix4 = tmpMat;
        if (f == 0.0f) {
            matrix4.a();
        } else {
            matrix4.getClass();
            f fVar = Matrix4.f2546c;
            fVar.getClass();
            fVar.b(kVar.f4116x, kVar.f4117y, kVar.f4118z, f);
            matrix4.b(fVar);
        }
        return mul(matrix4);
    }

    public k rotate(k kVar, float f) {
        Matrix4 matrix4 = tmpMat;
        if (f == 0.0f) {
            matrix4.a();
        } else {
            matrix4.getClass();
            f fVar = Matrix4.f2546c;
            fVar.getClass();
            matrix4.b(fVar.b(kVar.f4116x, kVar.f4117y, kVar.f4118z, f * 0.017453292f));
        }
        return mul(matrix4);
    }
}
