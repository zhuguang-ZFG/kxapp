package com.kvenjoy.drawsoft.lib.data;

import com.kvenjoy.drawsoft.lib.font.c;
import com.kvenjoy.drawsoft.lib.font.f;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class PageInfo implements Serializable {
    private static final long serialVersionUID = 1;
    public float bottomGap;
    public boolean disableTrans;
    public int[] endGap;
    public transient int endLineNumberOut;
    public transient boolean endWithNewPathOut;
    public int[] fontChance;
    public String[] fontPath;
    public float fontSize;
    public transient c[] fonts;
    public boolean isDefault;
    public float leftGap;
    public float leftGapMax;
    public boolean limitMaxWordSpace;
    public float lineGap;
    public float lineGapOffset;
    public float lineGapOffsetAdd;
    public int lineNum;
    public int lineNum2;
    public String name;
    public float pageHeight;
    public int pageRotateType;
    public float pageWidth;
    public float rightGap;
    public float rightGapMax;
    public float rotation;
    public boolean selfAdaptionNoNewLine;
    public int showPageGap;
    public int[] startGap;
    public float topGap;
    public float topGapMax;
    public float baseLine = 0.0f;
    public float space = a.f2507a.getFloat("letter_spacing", 1.0f);
    public ContentAlign contentAlign = ContentAlign.Center;
    public float alignOffsetX = 0.0f;
    public float alignOffsetY = 0.0f;
    public float alignOffsetXMax = 0.0f;
    public float alignOffsetYMax = 0.0f;
    public boolean selfAdaption = a.f2507a.getBoolean("auto_sheet_font_size", false);
    public int contentDir = 3;
    public int numShowPage = 1;
    public float[] wordSpace = {100.0f, 100.0f};

    public PageInfo() {
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public PageInfo m2clone() {
        PageInfo pageInfo = new PageInfo();
        pageInfo.name = this.name;
        pageInfo.pageWidth = this.pageWidth;
        pageInfo.pageHeight = this.pageHeight;
        pageInfo.leftGap = this.leftGap;
        pageInfo.rightGap = this.rightGap;
        pageInfo.topGap = this.topGap;
        pageInfo.bottomGap = this.bottomGap;
        pageInfo.lineGap = this.lineGap;
        pageInfo.lineNum = this.lineNum;
        pageInfo.fontSize = this.fontSize;
        String[] strArr = this.fontPath;
        if (strArr != null) {
            pageInfo.fontPath = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        int[] iArr = this.fontChance;
        if (iArr != null) {
            pageInfo.fontChance = Arrays.copyOf(iArr, iArr.length);
        }
        pageInfo.fonts = this.fonts;
        pageInfo.space = this.space;
        pageInfo.lineGapOffset = this.lineGapOffset;
        pageInfo.lineGapOffsetAdd = this.lineGapOffsetAdd;
        pageInfo.contentAlign = this.contentAlign;
        pageInfo.leftGapMax = this.leftGapMax;
        pageInfo.rightGapMax = this.rightGapMax;
        pageInfo.topGapMax = this.topGapMax;
        pageInfo.rotation = this.rotation;
        pageInfo.contentAlign = this.contentAlign;
        pageInfo.alignOffsetX = this.alignOffsetX;
        pageInfo.alignOffsetY = this.alignOffsetY;
        pageInfo.alignOffsetXMax = this.alignOffsetXMax;
        pageInfo.alignOffsetYMax = this.alignOffsetYMax;
        pageInfo.selfAdaption = this.selfAdaption;
        pageInfo.selfAdaptionNoNewLine = this.selfAdaptionNoNewLine;
        pageInfo.contentDir = this.contentDir;
        pageInfo.numShowPage = this.numShowPage;
        pageInfo.lineNum2 = this.lineNum2;
        pageInfo.pageRotateType = this.pageRotateType;
        pageInfo.startGap = this.startGap;
        pageInfo.endGap = this.endGap;
        pageInfo.wordSpace = this.wordSpace;
        pageInfo.limitMaxWordSpace = this.limitMaxWordSpace;
        return pageInfo;
    }

    public float getMaxSpaceSizePercent() {
        return this.wordSpace[1] / 100.0f;
    }

    public float getMinSpaceSizePercent() {
        return Math.max(0.0f, this.wordSpace[0] / 100.0f);
    }

    public float getSpaceSizePercent() {
        float fQ = f.q(this.wordSpace) / 100.0f;
        if (fQ <= 0.0f) {
            return 0.0f;
        }
        return fQ;
    }

    public String toString() {
        return this.name;
    }

    public PageInfo(String str, float f, float f5, float f6, float f7, float f8, float f9, int i5, float f10, boolean z5) {
        this.name = str;
        this.pageWidth = f;
        this.pageHeight = f5;
        this.leftGap = f6;
        this.rightGap = f7;
        this.topGap = f8;
        this.bottomGap = f9;
        this.lineNum = i5;
        this.fontSize = f10;
        this.isDefault = z5;
    }
}
