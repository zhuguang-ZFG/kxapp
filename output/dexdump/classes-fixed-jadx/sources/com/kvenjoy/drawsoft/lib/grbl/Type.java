package com.kvenjoy.drawsoft.lib.grbl;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public enum Type {
    Servo,
    Stepper,
    Laser,
    Servo_bachin,
    Custom;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Type[] valuesCustom() {
        Type[] typeArrValuesCustom = values();
        int length = typeArrValuesCustom.length;
        Type[] typeArr = new Type[length];
        System.arraycopy(typeArrValuesCustom, 0, typeArr, 0, length);
        return typeArr;
    }

    @Override // java.lang.Enum
    public String toString() {
        int iOrdinal = ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? GcodePreprocessorUtils.EMPTY : "custom" : "pen_type_servo2" : "pen_type_laser" : "pen_type_stepper" : "pen_type_servo";
    }
}
