package com.kvenjoy.kdraw.grid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.kvenjoy.drawsoft.lib.data.FontsSetData;
import com.kvenjoy.drawsoft.lib.data.GridData;
import com.kvenjoy.drawsoft.lib.data.LineAlign;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.BasicRenderView;
import com.kvenjoy.kdraw.LoseCharsHandler;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.data.GridTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o2.h;
import o2.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GridView extends BasicRenderView {
    private String content;
    private String[][] contentGrid;
    private int curPage;
    private GridData gridData;
    private final Map<Integer, l2.a> lineInfos;
    private final Map<Integer, Integer> lineOffset;
    private final List<Integer> notDisplayedList;
    private final List<List<j>> pagePaths;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.grid.GridView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$drawsoft$lib$data$LineAlign;

        static {
            int[] iArr = new int[LineAlign.valuesCustom().length];
            $SwitchMap$com$kvenjoy$drawsoft$lib$data$LineAlign = iArr;
            try {
                iArr[LineAlign.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$data$LineAlign[LineAlign.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$data$LineAlign[LineAlign.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$data$LineAlign[LineAlign.CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$data$LineAlign[LineAlign.TAB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public GridView(Context context) {
        super(context);
        this.pagePaths = new ArrayList();
        this.lineInfos = new HashMap();
        this.lineOffset = new HashMap();
        this.notDisplayedList = new ArrayList();
    }

    public GridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.pagePaths = new ArrayList();
        this.lineInfos = new HashMap();
        this.lineOffset = new HashMap();
        this.notDisplayedList = new ArrayList();
    }

    private void renderLines(Canvas canvas, Paint paint) {
        float fM = com.kvenjoy.drawsoft.lib.font.f.m(this.gridData.contentWidth);
        float fM2 = com.kvenjoy.drawsoft.lib.font.f.m(this.gridData.contentHeight);
        float fM3 = com.kvenjoy.drawsoft.lib.font.f.m(this.gridData.rowsGap);
        float fM4 = com.kvenjoy.drawsoft.lib.font.f.m(this.gridData.colsGap);
        GridData gridData = this.gridData;
        float f = (fM - ((r4 - 1) * fM4)) / gridData.cols;
        float f5 = (fM2 - ((r1 - 1) * fM3)) / gridData.rows;
        paint.setColor(-65536);
        paint.setTextSize(com.kvenjoy.drawsoft.lib.font.f.m(5.0f));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawText("格子宽度(mm)：" + com.kvenjoy.drawsoft.lib.font.f.p(f) + "，格子高度(mm)：" + com.kvenjoy.drawsoft.lib.font.f.p(f5), 0.0f, -50.0f, paint);
        float fM5 = com.kvenjoy.drawsoft.lib.font.f.m(this.gridData.leftGap);
        float fM6 = com.kvenjoy.drawsoft.lib.font.f.m(this.gridData.topGap);
        int i5 = 0;
        while (i5 < this.gridData.rows) {
            float f6 = fM5;
            int i6 = 0;
            while (i6 < this.gridData.cols) {
                paint.setColor(-16777216);
                paint.setStyle(Paint.Style.STROKE);
                float f7 = f6 + f;
                float f8 = fM6 + f5;
                int i7 = i6;
                int i8 = i5;
                canvas.drawRect(f6, fM6, f7, f8, paint);
                if (isNotDisplayed(i7, i8)) {
                    paint.setColor(-65536);
                    paint.setStyle(Paint.Style.FILL);
                    canvas.drawRect(f6, fM6, f7, f8, paint);
                }
                f6 = f + fM4 + f6;
                i6 = i7 + 1;
                i5 = i8;
            }
            fM6 = f5 + fM3 + fM6;
            i5++;
        }
    }

    private void renderPaths(Canvas canvas, Paint paint) {
        if (this.pagePaths.isEmpty()) {
            return;
        }
        List<j> list = this.pagePaths.get(this.curPage);
        for (int i5 = 0; i5 < list.size(); i5++) {
            canvas.drawPath(Utils.toPath2D(list.get(i5), null), paint);
        }
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> applyPaths(List<j> list, int i5) {
        PageInfo pageInfo = this.gridData.pageInfo;
        int i6 = pageInfo.pageRotateType;
        setRotation((i6 != 0 && !(i6 == 1 && i5 % 2 == 0) && (i6 != 2 || i5 % 2 == 0)) ? 0.0f : pageInfo.rotation);
        return super.applyPaths(list, i5);
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void canceled() {
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public int getCurPage() {
        return this.curPage;
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> getPagePaths(int i5) {
        return c.a.v(this.pagePaths.get(i5));
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> getPaths() {
        return applyPaths(getPagePaths(this.curPage), this.curPage);
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public boolean hasPaths() {
        return !this.pagePaths.isEmpty();
    }

    public boolean isNotDisplayed(int i5, int i6) {
        return this.notDisplayedList.contains(Integer.valueOf((i6 * this.gridData.cols) + i5));
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void onProcessFinished() {
        super.onProcessFinished();
        setPage(0);
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void renderContent(Canvas canvas, Paint paint) {
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(com.kvenjoy.drawsoft.lib.font.f.m(0.5f));
        if (this.gridData != null) {
            renderLines(canvas, paint);
        }
        paint.setStyle(Paint.Style.STROKE);
        renderPaths(canvas, paint);
        drawRuler(canvas, paint);
    }

    public void setContent(String str) {
        Map<Integer, Integer> map;
        int length;
        String strSubstring = str;
        this.lineOffset.clear();
        GridTemplate gridTemplate = (GridTemplate) Storage.getStore(GridTemplate.class);
        if (gridTemplate.contentFormat.autoGp) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : strSubstring.split("\n")) {
                int length2 = str2.length();
                char[] charArray = str2.toCharArray();
                int i5 = 0;
                while (i5 < length2 && charArray[i5] <= ' ') {
                    i5++;
                }
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(str2.substring(i5));
            }
            int i6 = 0;
            while (true) {
                int iIndexOf = strSubstring.indexOf("\n", i6);
                int i7 = iIndexOf + 1;
                this.lineOffset.put(Integer.valueOf(i7), Integer.valueOf(gridTemplate.contentFormat.gpNum));
                if (iIndexOf == -1) {
                    break;
                } else {
                    i6 = i7;
                }
            }
            this.content = sb.toString();
        } else {
            this.content = strSubstring;
        }
        int iIndexOf2 = strSubstring.indexOf("\n");
        if (iIndexOf2 != -1) {
            strSubstring = strSubstring.substring(0, iIndexOf2);
        }
        int i8 = AnonymousClass1.$SwitchMap$com$kvenjoy$drawsoft$lib$data$LineAlign[gridTemplate.contentFormat.firstLineAlign.ordinal()];
        if (i8 == 1 || i8 == 2) {
            this.lineOffset.put(0, 0);
            return;
        }
        if (i8 == 3) {
            map = this.lineOffset;
            length = this.gridData.cols - strSubstring.length();
        } else {
            if (i8 != 4) {
                if (i8 != 5) {
                    return;
                }
                this.lineOffset.put(0, Integer.valueOf(gridTemplate.contentFormat.gpNum));
                return;
            }
            map = this.lineOffset;
            length = (this.gridData.cols - strSubstring.length()) / 2;
        }
        map.put(0, Integer.valueOf(length));
    }

    public void setContent(String[][] strArr) {
        this.contentGrid = strArr;
    }

    public void setGridData(GridData gridData) {
        this.gridData = gridData;
        setSize(gridData.contentWidth, gridData.contentHeight);
    }

    public void setPage(int i5) {
        this.curPage = i5;
        int i6 = totalPages() - 1;
        h hVar = o2.d.f4101a;
        if (i5 < 0) {
            i5 = 0;
        } else if (i5 > i6) {
            i5 = i6;
        }
        this.curPage = i5;
        draw();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public int totalPages() {
        return this.pagePaths.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f3, code lost:
    
        r2 = (r12.rows * r1) + r3;
        r10.put(java.lang.Integer.valueOf(r2), new l2.a(r2, r14, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0108, code lost:
    
        if (r9 != r6.length()) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010e, code lost:
    
        if (r8 != r12.cols) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0114, code lost:
    
        if (r9 >= r6.length()) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0116, code lost:
    
        r0 = r6.charAt(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0120, code lost:
    
        if (com.kvenjoy.drawsoft.lib.font.f.j(r0, "。，、：,？！》）》）”…") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0124, code lost:
    
        if (r12.ignorePun != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0126, code lost:
    
        r4 = r12;
        r0 = r18;
        r33 = r17;
        r34 = r15;
        r2 = com.kvenjoy.drawsoft.lib.font.f.d(r0, r11, r0, r23, (r16 + r15) + r24, r7 + r25, r34, r33, r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0144, code lost:
    
        if (r2 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0146, code lost:
    
        r5.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0149, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x014c, code lost:
    
        r4 = r12;
        r34 = r15;
        r33 = r17;
        r0 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0157, code lost:
    
        if (r9 >= r6.length()) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015f, code lost:
    
        if (r6.charAt(r9) != '\n') goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0164, code lost:
    
        r4 = r12;
        r34 = r15;
        r33 = r17;
        r0 = r18;
     */
    @Override // com.kvenjoy.kdraw.BasicRenderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void process() {
        PageInfo pageInfo;
        float f;
        int i5;
        GridView gridView;
        Map<Integer, Integer> map;
        int i6;
        GridData gridData;
        float f5;
        float f6;
        float f7;
        int i7;
        float f8;
        float f9;
        float f10;
        int i8;
        float f11;
        GridView gridView2;
        GridView gridView3 = this;
        super.process();
        gridView3.pagePaths.clear();
        LoseCharsHandler.getInstance().startListen();
        if (gridView3.gridData.type == 0 && !TextUtils.isEmpty(gridView3.content)) {
            gridView3.lineInfos.clear();
            int i9 = 0;
            int i10 = 0;
            while (true) {
                ArrayList arrayList = new ArrayList();
                String str = gridView3.content;
                GridData gridData2 = gridView3.gridData;
                Map<Integer, Integer> map2 = gridView3.lineOffset;
                int i11 = i9 + 1;
                Map<Integer, l2.a> map3 = gridView3.lineInfos;
                ArrayList arrayList2 = com.kvenjoy.drawsoft.lib.font.f.f2523a;
                PageInfo pageInfo2 = gridData2.pageInfo;
                com.kvenjoy.drawsoft.lib.font.f.k(pageInfo2);
                float fM = com.kvenjoy.drawsoft.lib.font.f.m(gridData2.contentWidth);
                float fM2 = com.kvenjoy.drawsoft.lib.font.f.m(gridData2.contentHeight);
                float fM3 = com.kvenjoy.drawsoft.lib.font.f.m(gridData2.rowsGap);
                float fM4 = com.kvenjoy.drawsoft.lib.font.f.m(gridData2.colsGap);
                float f12 = (fM - ((r14 - 1) * fM4)) / gridData2.cols;
                float f13 = (fM2 - ((r12 - 1) * fM3)) / gridData2.rows;
                float fMin = Math.min(f12, f13);
                float f14 = pageInfo2.fontSize;
                float fM5 = com.kvenjoy.drawsoft.lib.font.f.m(gridData2.leftGap);
                float fM6 = com.kvenjoy.drawsoft.lib.font.f.m(gridData2.topGap);
                FontsSetData fontsSetData = (FontsSetData) Storage.getStore(FontsSetData.class);
                GridData gridData3 = gridData2;
                int i12 = 0;
                while (true) {
                    GridData gridData4 = gridData2;
                    if (i12 < gridData3.rows) {
                        int iIntValue = map2.containsKey(Integer.valueOf(i10)) ? map2.get(Integer.valueOf(i10)).intValue() : -1;
                        float f15 = (f13 / 2.0f) + ((f13 + fM3) * i12);
                        float f16 = 0.0f;
                        map = map2;
                        i5 = i11;
                        float f17 = f14;
                        float f18 = f13;
                        int i13 = 0;
                        int i14 = 0;
                        i6 = i10;
                        while (true) {
                            if (i13 >= gridData3.cols || i6 == str.length()) {
                                break;
                            }
                            int i15 = iIntValue - 1;
                            if (iIntValue > 0) {
                                i7 = i6;
                                f8 = f12;
                                f9 = f18;
                                f10 = f17;
                                gridView2 = this;
                            } else {
                                i7 = i6 + 1;
                                char cCharAt = str.charAt(i6);
                                if (cCharAt == '\n') {
                                    i6 = i7;
                                    break;
                                }
                                f8 = f12;
                                f9 = f18;
                                f10 = f17;
                                if (i13 != gridData3.cols - 1 || !com.kvenjoy.drawsoft.lib.font.f.j(cCharAt, "“《（") || gridData3.ignorePun) {
                                    i8 = i14;
                                    f11 = (f8 / 2.0f) + ((f8 + fM4) * i13);
                                    gridView2 = this;
                                    j jVarD = com.kvenjoy.drawsoft.lib.font.f.d(cCharAt, pageInfo2, f10, fMin, f11 + fM5, f15 + fM6, f8, f9, fontsSetData);
                                    if (jVarD != null) {
                                        arrayList.add(jVarD);
                                    }
                                } else {
                                    if (i7 == str.length()) {
                                        break;
                                    }
                                    gridView2 = this;
                                    f11 = (f8 / 2.0f) + ((f8 + fM4) * i13);
                                    float f19 = f15 + fM6;
                                    i8 = i14;
                                    j jVarD2 = com.kvenjoy.drawsoft.lib.font.f.d(str.charAt(i7), pageInfo2, f10, fMin, f11 + fM5, f19, f8, f9, fontsSetData);
                                    if (jVarD2 != null) {
                                        arrayList.add(jVarD2);
                                    }
                                    j jVarD3 = com.kvenjoy.drawsoft.lib.font.f.d(str.charAt(i7 - 1), pageInfo2, f10, fMin, (f11 - (f8 / 3.0f)) + fM5, f19, f8, f9, fontsSetData);
                                    if (jVarD3 != null) {
                                        arrayList.add(jVarD3);
                                    }
                                    i7++;
                                }
                                i14 = i8 + 1;
                                f16 = f11;
                            }
                            i13++;
                            f17 = f10;
                            gridData3 = gridData4;
                            f18 = f9;
                            f12 = f8;
                            i6 = i7;
                            iIntValue = i15;
                        }
                    } else {
                        i5 = i11;
                        if (i10 < str.length()) {
                            gridView = gridView3;
                        }
                    }
                    i12++;
                    f14 = f7;
                    gridData3 = gridData;
                    i10 = i6;
                    gridData2 = gridData4;
                    map2 = map;
                    i11 = i5;
                    f13 = f6;
                    f12 = f5;
                    gridView3 = this;
                }
                i10 = -1;
                gridView = this;
                gridView.pagePaths.add(arrayList);
                if (i10 == -1) {
                    break;
                }
                gridView3 = gridView;
                i9 = i5;
            }
        } else if (gridView3.gridData.type == 1 && gridView3.contentGrid != null) {
            gridView3.notDisplayedList.clear();
            ArrayList arrayList3 = new ArrayList();
            String[][] strArr = gridView3.contentGrid;
            GridData gridData5 = gridView3.gridData;
            List<Integer> list = gridView3.notDisplayedList;
            ArrayList arrayList4 = com.kvenjoy.drawsoft.lib.font.f.f2523a;
            float fM7 = com.kvenjoy.drawsoft.lib.font.f.m(gridData5.contentWidth);
            float fM8 = com.kvenjoy.drawsoft.lib.font.f.m(gridData5.contentHeight);
            float fM9 = com.kvenjoy.drawsoft.lib.font.f.m(gridData5.rowsGap);
            float fM10 = com.kvenjoy.drawsoft.lib.font.f.m(gridData5.colsGap);
            float f20 = (fM7 - ((r10 - 1) * fM10)) / gridData5.cols;
            float f21 = (fM8 - ((r10 - 1) * fM9)) / gridData5.rows;
            float fM11 = com.kvenjoy.drawsoft.lib.font.f.m(gridData5.leftGap);
            float fM12 = com.kvenjoy.drawsoft.lib.font.f.m(gridData5.topGap);
            PageInfo pageInfoM2clone = gridData5.pageInfo.m2clone();
            pageInfoM2clone.pageWidth = com.kvenjoy.drawsoft.lib.font.f.p(f20);
            float fP = com.kvenjoy.drawsoft.lib.font.f.p(f21);
            pageInfoM2clone.pageHeight = fP;
            pageInfoM2clone.lineGap = Math.min(pageInfoM2clone.pageWidth, fP);
            String[][] strArr2 = strArr;
            GridView gridView4 = gridView3;
            int i16 = 0;
            while (i16 < strArr2.length) {
                String[] strArr3 = strArr2[i16];
                String[][] strArr4 = strArr;
                int i17 = 0;
                while (i17 < strArr3.length) {
                    String str2 = strArr3[i17];
                    int i18 = r2.c.f4753a;
                    if (str2 == null || str2.length() == 0) {
                        pageInfo = pageInfoM2clone;
                        f = f20;
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        int iE = com.kvenjoy.drawsoft.lib.font.f.e(str2, pageInfoM2clone, arrayList5);
                        pageInfo = pageInfoM2clone;
                        i iVarH = c.a.H(arrayList5);
                        f = f20;
                        c.a.q0(arrayList5, ((f20 - iVarH.f4112c) / 2.0f) + ((f20 + fM10) * i17) + fM11, (((f21 - iVarH.f4113d) - iVarH.f4111b) / 2.0f) + ((f21 + fM9) * i16) + fM12);
                        arrayList3.addAll(arrayList5);
                        if (iE != str2.length()) {
                            list.add(Integer.valueOf((strArr3.length * i16) + i17));
                        }
                    }
                    i17++;
                    gridView4 = this;
                    strArr2 = strArr4;
                    pageInfoM2clone = pageInfo;
                    f20 = f;
                }
                i16++;
                strArr = strArr4;
            }
            gridView4.pagePaths.add(arrayList3);
        }
        LoseCharsHandler.getInstance().stopListen();
    }
}
