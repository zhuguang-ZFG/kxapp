package com.kvenjoy.drawsoft.lib.data;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public enum LineAlign {
    LEFT,
    RIGHT,
    CENTER,
    TAB,
    NONE;

    private static String[] displayName;

    public static void setDisplayName(String[] strArr) {
        displayName = strArr;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static LineAlign[] valuesCustom() {
        LineAlign[] lineAlignArrValuesCustom = values();
        int length = lineAlignArrValuesCustom.length;
        LineAlign[] lineAlignArr = new LineAlign[length];
        System.arraycopy(lineAlignArrValuesCustom, 0, lineAlignArr, 0, length);
        return lineAlignArr;
    }

    @Override // java.lang.Enum
    public String toString() {
        String[] strArr = displayName;
        if (strArr != null) {
            return strArr[ordinal()];
        }
        int iOrdinal = ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? GcodePreprocessorUtils.EMPTY : "none" : "first_tab" : "first_center" : "first_right_align" : "first_left_align";
    }
}
