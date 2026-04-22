package o2;

import java.io.Serializable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j implements Serializable, l<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4114a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4115c;

    public j() {
    }

    public j(float f, float f5) {
        this.f4114a = f;
        this.f4115c = f5;
    }

    public j(j jVar) {
        this.f4114a = jVar.f4114a;
        this.f4115c = jVar.f4115c;
    }

    @Override // o2.l
    public final l cpy() {
        return new j(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return Float.floatToIntBits(this.f4114a) == Float.floatToIntBits(jVar.f4114a) && Float.floatToIntBits(this.f4115c) == Float.floatToIntBits(jVar.f4115c);
    }

    @Override // o2.l
    public final l scl(float f) {
        this.f4114a *= f;
        this.f4115c *= f;
        return this;
    }

    public final String toString() {
        return "[" + this.f4114a + ":" + this.f4115c + "]";
    }

    @Override // o2.l
    public final l add(l lVar) {
        j jVar = (j) lVar;
        this.f4114a += jVar.f4114a;
        this.f4115c += jVar.f4115c;
        return this;
    }

    @Override // o2.l
    public final float dst(l lVar) {
        j jVar = (j) lVar;
        float f = jVar.f4114a - this.f4114a;
        float f5 = jVar.f4115c - this.f4115c;
        return (float) Math.sqrt((f5 * f5) + (f * f));
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f4115c) + ((Float.floatToIntBits(this.f4114a) + 31) * 31);
    }

    @Override // o2.l
    public final l set(l lVar) {
        j jVar = (j) lVar;
        this.f4114a = jVar.f4114a;
        this.f4115c = jVar.f4115c;
        return this;
    }
}
