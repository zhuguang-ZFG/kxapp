package com.kvenjoy.drawsoft.lib.data;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public enum Unit {
    mm,
    inch;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Unit[] valuesCustom() {
        Unit[] unitArrValuesCustom = values();
        int length = unitArrValuesCustom.length;
        Unit[] unitArr = new Unit[length];
        System.arraycopy(unitArrValuesCustom, 0, unitArr, 0, length);
        return unitArr;
    }
}
