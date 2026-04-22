package com.kvenjoy.drawsoft.lib.data;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import d4.b;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class NoteData {
    public int[] colWidths;
    public String[][] data;
    public int[] fontChance;
    public String[] fontPath;
    public float fontSize;
    public WordContentFormat[] format;
    public int height;
    public int lines;
    public int pageRotateType;
    public float rotation;
    public int softwareVersion;
    public float space = 1.0f;

    public static NoteData createDefault() {
        NoteData noteData = new NoteData();
        noteData.height = 297;
        noteData.lines = 30;
        noteData.colWidths = new int[]{60, 150};
        noteData.fontSize = 80.0f;
        noteData.format = new WordContentFormat[2];
        int i5 = 0;
        while (true) {
            WordContentFormat[] wordContentFormatArr = noteData.format;
            if (i5 >= wordContentFormatArr.length) {
                return noteData;
            }
            wordContentFormatArr[i5] = new WordContentFormat();
            i5++;
        }
    }

    public int getWidth() {
        int i5 = 0;
        for (int i6 : this.colWidths) {
            i5 += i6;
        }
        return i5;
    }

    public float getX(int i5) {
        float f = 0.0f;
        for (int i6 = 0; i6 < i5; i6++) {
            f += this.colWidths[i6];
        }
        return f;
    }

    public int numCols() {
        return this.colWidths.length;
    }

    public void read(b bVar) {
        if (this.softwareVersion < 170) {
            int iE = bVar.e();
            this.height = bVar.e();
            int iE2 = bVar.e();
            this.colWidths = new int[]{iE2, iE - iE2};
        } else {
            this.height = bVar.e();
            this.colWidths = new int[bVar.e()];
            int i5 = 0;
            while (true) {
                int[] iArr = this.colWidths;
                if (i5 >= iArr.length) {
                    break;
                }
                iArr[i5] = bVar.e();
                i5++;
            }
        }
        this.lines = bVar.e();
        this.fontPath = new String[bVar.e()];
        int i6 = 0;
        while (true) {
            String[] strArr = this.fontPath;
            if (i6 >= strArr.length) {
                break;
            }
            strArr[i6] = bVar.f();
            i6++;
        }
        this.fontChance = new int[bVar.e()];
        int i7 = 0;
        while (true) {
            int[] iArr2 = this.fontChance;
            if (i7 >= iArr2.length) {
                break;
            }
            iArr2[i7] = bVar.e();
            i7++;
        }
        this.fontSize = bVar.d();
        this.space = bVar.d();
        if (this.softwareVersion < 170) {
            WordContentFormat[] wordContentFormatArr = {new WordContentFormat(), new WordContentFormat()};
            this.format = wordContentFormatArr;
            wordContentFormatArr[0].read(bVar);
            this.format[1].read(bVar);
        } else {
            this.format = new WordContentFormat[bVar.e()];
            int i8 = 0;
            while (true) {
                WordContentFormat[] wordContentFormatArr2 = this.format;
                if (i8 >= wordContentFormatArr2.length) {
                    break;
                }
                wordContentFormatArr2[i8] = new WordContentFormat();
                this.format[i8].read(bVar);
                i8++;
            }
        }
        int iE3 = bVar.e();
        if (iE3 > 0) {
            this.data = (String[][]) Array.newInstance((Class<?>) String.class, iE3, bVar.e());
            for (int i9 = 0; i9 < this.data.length; i9++) {
                int i10 = 0;
                while (true) {
                    String[] strArr2 = this.data[i9];
                    if (i10 >= strArr2.length) {
                        break;
                    }
                    strArr2[i10] = bVar.f();
                    i10++;
                }
            }
        } else {
            this.data = null;
        }
        if (this.softwareVersion >= 171) {
            this.pageRotateType = bVar.e();
            this.rotation = bVar.d();
        }
    }

    public void setNumCols(int i5) {
        this.colWidths = Arrays.copyOf(this.colWidths, i5);
        this.format = (WordContentFormat[]) Arrays.copyOf(this.format, i5);
        int i6 = 0;
        while (true) {
            WordContentFormat[] wordContentFormatArr = this.format;
            if (i6 >= wordContentFormatArr.length) {
                break;
            }
            if (wordContentFormatArr[i6] == null) {
                wordContentFormatArr[i6] = new WordContentFormat();
            }
            i6++;
        }
        if (this.data == null) {
            return;
        }
        int i7 = 0;
        while (true) {
            String[][] strArr = this.data;
            if (i7 >= strArr.length) {
                return;
            }
            strArr[i7] = (String[]) Arrays.copyOf(strArr[i7], i5);
            for (int i8 = 0; i8 < i5; i8++) {
                String[] strArr2 = this.data[i7];
                if (strArr2[i8] == null) {
                    strArr2[i8] = GcodePreprocessorUtils.EMPTY;
                }
            }
            i7++;
        }
    }

    public void write(b bVar) {
        bVar.l(this.height);
        bVar.l(this.colWidths.length);
        for (int i5 : this.colWidths) {
            bVar.l(i5);
        }
        bVar.l(this.lines);
        bVar.l(this.fontPath.length);
        for (String str : this.fontPath) {
            bVar.m(str);
        }
        bVar.l(this.fontChance.length);
        for (int i6 : this.fontChance) {
            bVar.l(i6);
        }
        bVar.k(this.fontSize);
        bVar.k(this.space);
        bVar.l(this.format.length);
        for (WordContentFormat wordContentFormat : this.format) {
            wordContentFormat.write(bVar);
        }
        String[][] strArr = this.data;
        if (strArr == null) {
            bVar.l(0);
        } else {
            bVar.l(strArr.length);
            bVar.l(this.data[0].length);
            int i7 = 0;
            while (true) {
                String[][] strArr2 = this.data;
                if (i7 >= strArr2.length) {
                    break;
                }
                String[] strArr3 = strArr2[i7];
                for (String str2 : strArr3) {
                    bVar.m(str2);
                }
                i7++;
            }
        }
        bVar.l(this.pageRotateType);
        bVar.k(this.rotation);
    }
}
