package com.kvenjoy.kdraw.font;

import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public enum FontLocation {
    Local,
    Cloud,
    Internet;

    @Override // java.lang.Enum
    public String toString() {
        int iOrdinal = ordinal();
        int i5 = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? -1 : R.string.internet : R.string.cloud : R.string.local;
        return i5 != -1 ? KDrawApp.getContext().getString(i5) : "unknown enum string";
    }
}
