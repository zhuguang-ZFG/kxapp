package com.kvenjoy.drawsoft.lib.data;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public enum ContentAlign {
    Left,
    Center,
    Right,
    CenterContent,
    LeftTop,
    RightTop;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ContentAlign[] valuesCustom() {
        ContentAlign[] contentAlignArrValuesCustom = values();
        int length = contentAlignArrValuesCustom.length;
        ContentAlign[] contentAlignArr = new ContentAlign[length];
        System.arraycopy(contentAlignArrValuesCustom, 0, contentAlignArr, 0, length);
        return contentAlignArr;
    }

    @Override // java.lang.Enum
    public String toString() {
        return new String[]{"left_align", "center_align", "right_align", "each_line_center_align", "left_top_align", "right_top_align"}[ordinal()];
    }
}
