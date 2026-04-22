package com.kvenjoy.drawsoft.lib.data;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class FontsSetData {
    public float charsWidthAddLeft;
    public float charsWidthAddRight;
    public float randomY;
    public String chars = "，,.。";
    public float simple = 0.02f;
    public float baseLine = 1.0f;
    public float randomFirstPos = 0.0f;
    public float[] randomFontSize = {1.0f, 1.0f};
    public float[] randomSpace = {1.0f, 1.0f};
    public float[] randomRotate = {0.0f, 0.0f};
    public float[] randomXScale = {1.0f, 1.0f};
    public float[] randomYScale = {1.0f, 1.0f};
    public float angleStrength = a.f2507a.getFloat("angleStrength", 0.0f);
    public float lengthStrength = a.f2507a.getFloat("lengthStrength", 0.0f);
    public float skeletonStrength = a.f2507a.getFloat("skeletonStrength", 0.0f);
    public boolean enableTail = a.f2507a.getBoolean("tail", false);
    public int minTail = a.f2507a.getInteger("minTail", 0);
    public int maxTail = a.f2507a.getInteger("maxTail", 0);
    public float[] ampLength = {0.0f, 0.0f};
    public float[] ampStrength = {0.0f, 0.0f};
    public String[] offsetChars = new String[2];
    public float[] offsetValue = new float[2];

    public float[] getOffset(char c6) {
        float[] fArr = new float[4];
        int i5 = 0;
        boolean z5 = false;
        while (true) {
            String[] strArr = this.offsetChars;
            if (i5 >= strArr.length) {
                break;
            }
            if (strArr[i5].indexOf(c6) > -1) {
                fArr[i5] = this.offsetValue[i5];
                z5 = true;
            }
            i5++;
        }
        if (z5) {
            return fArr;
        }
        return null;
    }

    public boolean isSpecialChar(char c6) {
        String str = this.chars;
        return str != null && str.indexOf(c6) > -1;
    }
}
