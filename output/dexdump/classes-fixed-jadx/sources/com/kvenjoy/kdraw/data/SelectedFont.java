package com.kvenjoy.kdraw.data;

import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class SelectedFont {
    public String fileName;
    public FontLevel level;

    public SelectedFont(String str, FontLevel fontLevel) {
        this.fileName = str;
        this.level = fontLevel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.fileName, ((SelectedFont) obj).fileName);
    }

    public int hashCode() {
        return Objects.hash(this.fileName, this.level);
    }
}
