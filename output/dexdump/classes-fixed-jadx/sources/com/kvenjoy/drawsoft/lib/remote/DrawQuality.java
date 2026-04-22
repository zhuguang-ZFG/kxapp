package com.kvenjoy.drawsoft.lib.remote;

import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public enum DrawQuality {
    High,
    Medium,
    Low,
    VeryLow,
    Custom;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static DrawQuality[] valuesCustom() {
        DrawQuality[] drawQualityArrValuesCustom = values();
        int length = drawQualityArrValuesCustom.length;
        DrawQuality[] drawQualityArr = new DrawQuality[length];
        System.arraycopy(drawQualityArrValuesCustom, 0, drawQualityArr, 0, length);
        return drawQualityArr;
    }
}
