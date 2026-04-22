package com.kvenjoy.kdraw.imageMath;

import com.kvenjoy.drawsoft.lib.font.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public class Squiggle {
    private static int brightness(int i5) {
        int i6 = (i5 & 255) + 0;
        int i7 = i5 >> 8;
        return ((i6 + (i7 & 255)) + ((i7 >> 8) & 255)) / 3;
    }

    public static List<j> genernal(int[] iArr, int i5, int i6, float f, int i7, int i8, int i9, int i10, float f5) {
        ArrayList arrayList = new ArrayList();
        float f6 = i6 / i7;
        int i11 = 0;
        while (i11 < i6) {
            float f7 = i11;
            float f8 = 0.0f;
            float fSin = (((float) Math.sin(0.0f)) * 5.0f) + f7;
            j jVar = new j();
            jVar.l(0.0f, fSin);
            float f9 = 1.0f;
            float f10 = 0.0f;
            while (f9 < i5) {
                float fMax = Math.max(i9 - Math.max(brightness(iArr[(int) ((i11 * i5) + f9)]), i8), f8);
                f10 += fMax / f5;
                float f11 = f9;
                jVar.k(f11, (((float) Math.sin(f10)) * (fMax / f6) * i10) + f7);
                f9 = f11 + f;
                f8 = 0.0f;
            }
            arrayList.add(jVar);
            i11 += i7;
        }
        return arrayList;
    }
}
