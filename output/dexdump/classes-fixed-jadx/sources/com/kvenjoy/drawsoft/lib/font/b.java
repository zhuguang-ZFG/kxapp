package com.kvenjoy.drawsoft.lib.font;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public enum b {
    /* JADX INFO: Fake field, exist only in values array */
    zh_cn_2500,
    en_default,
    /* JADX INFO: Fake field, exist only in values array */
    zh_cn_3500,
    none,
    /* JADX INFO: Fake field, exist only in values array */
    zh_cn_6900,
    /* JADX INFO: Fake field, exist only in values array */
    ko_kr,
    /* JADX INFO: Fake field, exist only in values array */
    zh_tw_3500,
    german;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static b[] valuesCustom() {
        b[] bVarArr = new b[8];
        System.arraycopy(values(), 0, bVarArr, 0, 8);
        return bVarArr;
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (this) {
            case zh_cn_2500:
                return "中文2500字库";
            case en_default:
                return "English";
            case zh_cn_3500:
                return "中文3500字库";
            case none:
                return "空白";
            case zh_cn_6900:
                return "中文6900字库";
            case ko_kr:
                return "韩文";
            case zh_tw_3500:
                return "中文繁体3500字";
            case german:
                return "德文";
            default:
                return "none";
        }
    }
}
