package com.kvenjoy.kdraw.data;

import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.drawsoft.lib.font.d;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class Settings {
    public String cloudOssuid;
    public String cloudPassword;
    public String cloudUsername;
    public String endGcode;
    public SelectedFont[] selectedFonts;
    public boolean singleStep;
    public String startGcode;
    public boolean autoSetZero = true;
    public float nearDst = 0.3f;
    public float offsetX = com.kvenjoy.drawsoft.lib.data.a.f2507a.getFloat("offset_x", 0.0f);
    public float offsetY = com.kvenjoy.drawsoft.lib.data.a.f2507a.getFloat("offset_y", 0.0f);
    public boolean notAutoReturn = false;
    public boolean doneSound = true;
    public boolean keepScreenOn = false;
    public int jogDistance = 10;

    public static Settings getInst() {
        return (Settings) Storage.getStore(Settings.class);
    }

    public void addSelectedFont(String str) {
        SelectedFont selectedFont = new SelectedFont(str, FontLevel.Primary);
        if (this.selectedFonts == null) {
            this.selectedFonts = new SelectedFont[]{selectedFont};
            return;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(this.selectedFonts));
        if (arrayList.contains(selectedFont)) {
            return;
        }
        arrayList.add(selectedFont);
        SelectedFont[] selectedFontArr = new SelectedFont[arrayList.size()];
        this.selectedFonts = selectedFontArr;
        arrayList.toArray(selectedFontArr);
    }

    public void applyFontToPage(PageInfo pageInfo) {
        SelectedFont[] selectedFontArr = this.selectedFonts;
        if (selectedFontArr == null) {
            return;
        }
        pageInfo.fontPath = new String[selectedFontArr.length];
        pageInfo.fontChance = new int[selectedFontArr.length];
        int i5 = 0;
        while (true) {
            SelectedFont[] selectedFontArr2 = this.selectedFonts;
            if (i5 >= selectedFontArr2.length) {
                return;
            }
            SelectedFont selectedFont = selectedFontArr2[i5];
            pageInfo.fontPath[i5] = selectedFont.fileName;
            pageInfo.fontChance[i5] = selectedFont.level.ordinal();
            i5++;
        }
    }

    public void changeSelectedFontLevel(String str, FontLevel fontLevel) {
        SelectedFont[] selectedFontArr = this.selectedFonts;
        if (selectedFontArr == null) {
            return;
        }
        for (SelectedFont selectedFont : selectedFontArr) {
            if (selectedFont.fileName.equals(str)) {
                selectedFont.level = fontLevel;
                return;
            }
        }
    }

    public FontLevel getSelectedFontLevel(String str) {
        SelectedFont[] selectedFontArr = this.selectedFonts;
        if (selectedFontArr == null) {
            return null;
        }
        for (SelectedFont selectedFont : selectedFontArr) {
            if (selectedFont.fileName.equals(str)) {
                return selectedFont.level;
            }
        }
        return null;
    }

    public boolean isFontSelected(String str) {
        SelectedFont[] selectedFontArr = this.selectedFonts;
        if (selectedFontArr == null) {
            return false;
        }
        for (SelectedFont selectedFont : selectedFontArr) {
            if (selectedFont.fileName.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void removeSelectedFont(String str) {
        if (this.selectedFonts == null) {
            return;
        }
        int i5 = 0;
        while (true) {
            SelectedFont[] selectedFontArr = this.selectedFonts;
            if (i5 >= selectedFontArr.length) {
                i5 = -1;
                break;
            } else if (selectedFontArr[i5].fileName.equals(str)) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 != -1) {
            ArrayList arrayList = new ArrayList(Arrays.asList(this.selectedFonts));
            arrayList.remove(i5);
            if (arrayList.isEmpty()) {
                this.selectedFonts = null;
                return;
            }
            SelectedFont[] selectedFontArr2 = new SelectedFont[arrayList.size()];
            this.selectedFonts = selectedFontArr2;
            arrayList.toArray(selectedFontArr2);
        }
    }

    public void store() {
        Storage.flashStore(Settings.class);
    }

    public boolean checkFontAvailable() {
        String str;
        SelectedFont[] selectedFontArr = this.selectedFonts;
        if (selectedFontArr == null) {
            return false;
        }
        for (SelectedFont selectedFont : selectedFontArr) {
            if (!new File(k2.b.f3558a.getGcodeFontsPath(), selectedFont.fileName).exists() || d.b(selectedFont.fileName) == null) {
                str = selectedFont.fileName;
                break;
            }
        }
        str = null;
        if (str == null) {
            return true;
        }
        removeSelectedFont(str);
        return checkFontAvailable();
    }
}
