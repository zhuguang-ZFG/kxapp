package com.kvenjoy.kdraw.note;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.kvenjoy.drawsoft.lib.data.LineAlign;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.WordContentFormat;
import com.kvenjoy.drawsoft.lib.font.f;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o2.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NotePanel {
    private int curPage;
    private float pageHeight;
    private PageInfo pageInfo;
    private float pageWidth;
    private final List<j> notePaths = new ArrayList();
    private final Path linePath = new Path();
    private WordContentFormat contentSet = new WordContentFormat();
    private StringBuffer content = new StringBuffer();
    private final List<l2.b> pageDatas = new ArrayList();

    private void renderPaths(Canvas canvas, Paint paint, Path path) {
        paint.setStrokeWidth(f.m(0.5f));
        canvas.drawPath(path, paint);
    }

    private void renderPaths(Canvas canvas, Paint paint, List<j> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        paint.setStrokeWidth(f.m(0.5f));
        Iterator<j> it = list.iterator();
        while (it.hasNext()) {
            try {
                canvas.drawPath(Utils.toPath2D(it.next(), null), paint);
            } catch (Exception unused) {
            }
        }
    }

    public void calculateAllPaths() {
        calculateAllPaths(null);
    }

    public void clearPaths() {
        this.notePaths.clear();
        this.pageDatas.clear();
    }

    public void destroy() {
        clearPaths();
    }

    public String getContent() {
        return this.content.toString();
    }

    public List<l2.b> getPageDatas() {
        return this.pageDatas;
    }

    public void renderContent(Canvas canvas, Paint paint) {
        paint.setColor(-16777216);
        synchronized (this.linePath) {
            renderPaths(canvas, paint, this.linePath);
        }
    }

    public void renderPaths(Canvas canvas, Paint paint) {
        synchronized (this.notePaths) {
            renderPaths(canvas, paint, this.notePaths);
        }
    }

    public void setContent(StringBuffer stringBuffer, WordContentFormat wordContentFormat) {
        this.content = stringBuffer;
        this.contentSet = wordContentFormat;
    }

    public void setContent(l2.b bVar) {
        this.pageDatas.clear();
        this.pageDatas.add(bVar);
    }

    public void setDir(int i5) {
        this.pageInfo.contentDir = i5;
        updateLines();
    }

    public void setPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
        setSize(pageInfo.pageWidth, pageInfo.pageHeight);
        setDir(pageInfo.contentDir);
    }

    public void setSize(float f, float f5) {
        this.pageWidth = f.m(f);
        this.pageHeight = f.m(f5);
    }

    public int totalPages() {
        return this.pageDatas.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x032b A[LOOP:2: B:135:0x028d->B:180:0x032b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0349 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void calculateAllPaths(PageInfo pageInfo) {
        float fM;
        float f;
        StringBuffer stringBuffer;
        int i5;
        int i6;
        boolean z5;
        float f5;
        boolean z6;
        PageInfo pageInfo2;
        StringBuffer stringBuffer2;
        int i7;
        int iG;
        float f6;
        float f7;
        PageInfo pageInfo3 = this.pageInfo;
        int i8 = 1;
        if (pageInfo3.contentDir == 3) {
            String string = this.content.toString();
            WordContentFormat wordContentFormat = this.contentSet;
            ArrayList arrayList = f.f2523a;
            if (string == null || string.length() == 0) {
                fM = 0.0f;
            } else {
                int iIndexOf = string.indexOf("\n");
                String strSubstring = iIndexOf == -1 ? string : string.substring(0, iIndexOf);
                if (wordContentFormat.firstLineAlign == LineAlign.NONE) {
                    wordContentFormat.firstLineEndIndex = -1;
                } else {
                    if (iIndexOf == -1) {
                        iIndexOf = string.length();
                    }
                    wordContentFormat.firstLineEndIndex = iIndexOf;
                }
                ArrayList arrayList2 = new ArrayList();
                PageInfo pageInfoM2clone = pageInfo3.m2clone();
                pageInfoM2clone.leftGap = 0.0f;
                pageInfoM2clone.topGap = 0.0f;
                pageInfoM2clone.rightGap = 0.0f;
                pageInfoM2clone.bottomGap = 0.0f;
                f.e(strSubstring, pageInfoM2clone, arrayList2);
                i iVarH = c.a.H(arrayList2);
                float fM2 = f.m((pageInfo3.pageWidth - pageInfo3.leftGap) - pageInfo3.rightGap);
                float f8 = iVarH.f4112c;
                float f9 = iVarH.f4110a;
                float fM3 = f.m(pageInfo3.space) + Math.max(0.0f, f9) + (f8 - f9);
                int i9 = f.a()[wordContentFormat.firstLineAlign.ordinal()];
                if (i9 == 2) {
                    fM = ((fM2 - f.m(f.r(pageInfo3.startGap))) - fM3) - f.m(f.r(pageInfo3.endGap));
                } else if (i9 == 3) {
                    fM = ((fM2 - f.m(f.r(pageInfo3.endGap))) - fM3) / 2.0f;
                } else if (i9 == 4) {
                    String string2 = f.o(strSubstring, wordContentFormat.gpNum, true).toString();
                    if (string2.length() != 0) {
                        arrayList2.clear();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= string2.length()) {
                                break;
                            }
                            int i11 = i10 + 1;
                            char cCharAt = string2.charAt(i10);
                            if (cCharAt != ' ' && cCharAt != '\t') {
                                i10 = i11;
                                break;
                            }
                            i10 = i11;
                        }
                        f.e(string2.substring(0, i10), pageInfoM2clone, arrayList2);
                        fM = c.a.H(arrayList2).f4110a - iVarH.f4110a;
                    }
                }
            }
        } else {
            String string3 = this.content.toString();
            WordContentFormat wordContentFormat2 = this.contentSet;
            ArrayList arrayList3 = f.f2523a;
            if (string3 != null && string3.length() != 0) {
                int iIndexOf2 = string3.indexOf("\n");
                String strSubstring2 = iIndexOf2 == -1 ? string3 : string3.substring(0, iIndexOf2);
                if (wordContentFormat2.firstLineAlign == LineAlign.NONE) {
                    wordContentFormat2.firstLineEndIndex = -1;
                } else {
                    if (iIndexOf2 == -1) {
                        iIndexOf2 = string3.length();
                    }
                    wordContentFormat2.firstLineEndIndex = iIndexOf2;
                }
                ArrayList arrayList4 = new ArrayList();
                PageInfo pageInfoM2clone2 = pageInfo3.m2clone();
                pageInfoM2clone2.leftGap = 0.0f;
                pageInfoM2clone2.topGap = 0.0f;
                pageInfoM2clone2.rightGap = 0.0f;
                pageInfoM2clone2.bottomGap = 0.0f;
                synchronized (f.class) {
                    f.g(strSubstring2, pageInfoM2clone2, arrayList4, null, 0.0f, 2, -1);
                }
                i iVarH2 = c.a.H(arrayList4);
                float fM4 = f.m((pageInfo3.pageHeight - pageInfo3.topGap) - pageInfo3.bottomGap);
                float f10 = iVarH2.f4113d;
                float f11 = iVarH2.f4111b;
                float fM5 = f.m(pageInfo3.space) + Math.max(0.0f, f11) + (f10 - f11);
                int i12 = f.a()[wordContentFormat2.firstLineAlign.ordinal()];
                if (i12 == 2) {
                    f = (fM4 - fM5) - 1.0f;
                } else if (i12 == 3) {
                    f = (fM4 - fM5) / 2.0f;
                } else if (i12 == 4) {
                    String string4 = f.o(strSubstring2, wordContentFormat2.gpNum, true).toString();
                    if (string4.length() != 0) {
                        arrayList4.clear();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= string4.length()) {
                                break;
                            }
                            int i14 = i13 + 1;
                            char cCharAt2 = string4.charAt(i13);
                            if (cCharAt2 != ' ' && cCharAt2 != '\t') {
                                i13 = i14;
                                break;
                            }
                            i13 = i14;
                        }
                        f.h(string4.substring(0, i13), pageInfoM2clone2, arrayList4);
                        fM = c.a.H(arrayList4).f4111b - iVarH2.f4111b;
                    }
                }
                fM = f;
            }
            fM = 0.0f;
        }
        if (this.contentSet.autoGp) {
            String string5 = this.content.toString();
            WordContentFormat wordContentFormat3 = this.contentSet;
            stringBuffer = f.o(string5, wordContentFormat3.gpNum, wordContentFormat3.firstLineAlign == LineAlign.NONE);
        } else {
            stringBuffer = new StringBuffer(this.content);
        }
        int i15 = 0;
        while (true) {
            int iIndexOf3 = stringBuffer.indexOf("\n", i15);
            if (iIndexOf3 == -1) {
                break;
            }
            int i16 = iIndexOf3 - 1;
            if (i16 < 0 || i16 >= stringBuffer.length()) {
                i15 = iIndexOf3 + 1;
            } else {
                char cCharAt3 = stringBuffer.charAt(i16);
                if (Character.isSpaceChar(cCharAt3) || cCharAt3 == '\r') {
                    stringBuffer.replace(i16, i16 + 1, GcodePreprocessorUtils.EMPTY);
                } else if (cCharAt3 == '\t') {
                    stringBuffer.replace(i16, i16 + 1, GcodePreprocessorUtils.EMPTY);
                } else {
                    i15 = iIndexOf3 + 1;
                }
            }
        }
        this.pageDatas.clear();
        int length = stringBuffer.length();
        PageInfo pageInfo4 = this.pageInfo;
        int i17 = pageInfo4.contentDir;
        float f12 = i17 != 1 ? i17 != 2 ? i17 != 3 ? 0.0f : pageInfo4.bottomGap : pageInfo4.leftGap : pageInfo4.rightGap;
        int i18 = pageInfo4.lineNum2;
        int i19 = pageInfo4.lineNum;
        if (i18 > i19) {
            i6 = i18;
            i5 = i19;
            z5 = false;
        } else {
            i5 = i18;
            i6 = i19;
            z5 = true;
        }
        if (i18 > 0) {
            if (i17 == 3) {
                f6 = pageInfo4.pageHeight - pageInfo4.topGap;
                f7 = pageInfo4.bottomGap;
            } else {
                f6 = pageInfo4.pageWidth - pageInfo4.leftGap;
                f7 = pageInfo4.rightGap;
            }
            f5 = ((f6 - f7) - (pageInfo4.lineGapOffset * (i6 + 1))) / i6;
            z6 = true;
        } else {
            f5 = 0.0f;
            z6 = false;
        }
        float f13 = fM;
        int i20 = 0;
        int i21 = 0;
        PageInfo pageInfo5 = pageInfo;
        while (i20 < length) {
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            String strSubstring3 = stringBuffer.substring(i20);
            PageInfo pageInfo6 = this.pageInfo;
            if (pageInfo5 != null) {
                pageInfo2 = null;
            } else {
                pageInfo2 = pageInfo5;
                pageInfo5 = pageInfo6;
            }
            if (z6) {
                if ((i21 % 2 == 0) ^ z5) {
                    pageInfo6.lineNum = i5;
                    float f14 = ((i6 - i5) * f5) + f12;
                    stringBuffer2 = stringBuffer;
                    int i22 = pageInfo6.contentDir;
                    if (i22 == i8) {
                        pageInfo6.rightGap = f14;
                    } else if (i22 == 2) {
                        pageInfo6.leftGap = f14;
                    } else if (i22 == 3) {
                        pageInfo6.bottomGap = f14;
                    }
                } else {
                    stringBuffer2 = stringBuffer;
                    pageInfo6.lineNum = i6;
                    int i23 = pageInfo6.contentDir;
                    if (i23 == 1) {
                        pageInfo6.rightGap = f12;
                    } else if (i23 == 2) {
                        pageInfo6.leftGap = f12;
                    } else if (i23 == 3) {
                        pageInfo6.bottomGap = f12;
                    }
                    i7 = pageInfo6.contentDir;
                    if (i7 != 3) {
                        iG = f.f(strSubstring3, pageInfo5, arrayList5, arrayList6, i21 == 0 ? f13 : 0.0f, this.contentSet.firstLineEndIndex);
                    } else {
                        iG = f.g(strSubstring3, pageInfo5, arrayList5, arrayList6, i21 == 0 ? f13 : 0.0f, i7, this.contentSet.firstLineEndIndex);
                    }
                    if (iG > 0) {
                        return;
                    }
                    i20 += iG;
                    i21++;
                    l2.b bVar = new l2.b(arrayList5, arrayList6);
                    bVar.f3811c = pageInfo5.endLineNumberOut;
                    this.pageDatas.add(bVar);
                    pageInfo5 = pageInfo2;
                    stringBuffer = stringBuffer2;
                    i8 = 1;
                    f13 = 0.0f;
                }
            } else {
                stringBuffer2 = stringBuffer;
            }
            i7 = pageInfo6.contentDir;
            if (i7 != 3) {
            }
            if (iG > 0) {
            }
        }
    }

    public List<j> getPagePaths(int i5) {
        return this.pageDatas.get(i5).f3809a;
    }

    public void setPage(int i5) {
        this.curPage = i5;
        this.notePaths.clear();
        if (i5 < this.pageDatas.size()) {
            this.notePaths.addAll(this.pageDatas.get(i5).f3809a);
        }
        updateLines();
    }

    public void updateLines() {
        if (this.pageInfo == null) {
            return;
        }
        this.linePath.reset();
        this.linePath.moveTo(0.0f, 0.0f);
        this.linePath.addRect(0.0f, 0.0f, this.pageWidth, this.pageHeight, Path.Direction.CCW);
        if (this.curPage <= this.pageDatas.size() - 1) {
            Iterator<j> it = this.pageDatas.get(this.curPage).f3810b.iterator();
            while (it.hasNext()) {
                Utils.toPath2D(it.next(), this.linePath);
            }
        }
    }
}
