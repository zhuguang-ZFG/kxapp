package com.kvenjoy.kdraw.virtual.model;

import com.kvenjoy.kdraw.virtual.model.UnitUtils;
import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Position extends k {
    private final UnitUtils.Units units;

    public Position() {
        this.units = UnitUtils.Units.UNKNOWN;
    }

    public Position(float f, float f5, float f6, UnitUtils.Units units) {
        super(f, f5, f6);
        this.units = units;
    }

    public Position(Position position) {
        this(position.f4116x, position.f4117y, position.f4118z, position.units);
    }

    @Override // o2.k
    public boolean equals(Object obj) {
        if (!(obj instanceof Position)) {
            return false;
        }
        Position position = (Position) obj;
        return this.f4116x == position.f4116x && this.f4117y == position.f4117y && this.f4118z == position.f4118z && this.units == position.units;
    }

    public Position getPositionIn(UnitUtils.Units units) {
        float fScaleUnits = UnitUtils.scaleUnits(this.units, units);
        return new Position(this.f4116x * fScaleUnits, this.f4117y * fScaleUnits, this.f4118z * fScaleUnits, units);
    }

    public UnitUtils.Units getUnits() {
        return this.units;
    }

    @Override // o2.k
    public int hashCode() {
        return 249 + super.hashCode();
    }
}
