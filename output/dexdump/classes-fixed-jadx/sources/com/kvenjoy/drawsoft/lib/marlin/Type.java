package com.kvenjoy.drawsoft.lib.marlin;

import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public enum Type {
    Servo,
    Stepper,
    EStepper,
    Fan,
    Custom;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Type[] valuesCustom() {
        Type[] typeArrValuesCustom = values();
        int length = typeArrValuesCustom.length;
        Type[] typeArr = new Type[length];
        System.arraycopy(typeArrValuesCustom, 0, typeArr, 0, length);
        return typeArr;
    }
}
