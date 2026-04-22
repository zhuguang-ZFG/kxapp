package com.kvenjoy.drawsoft.lib.data;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public enum Position {
    LeftUp,
    RightUp,
    LeftDown,
    RightDown,
    CenterUp;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Position[] valuesCustom() {
        Position[] positionArrValuesCustom = values();
        int length = positionArrValuesCustom.length;
        Position[] positionArr = new Position[length];
        System.arraycopy(positionArrValuesCustom, 0, positionArr, 0, length);
        return positionArr;
    }

    @Override // java.lang.Enum
    public String toString() {
        return new String[]{"左上(LeftUp)", "右上(RightUp)", "左下(LeftDown)", "右下(RightDown)", "中上(CenterUp)"}[ordinal()];
    }
}
