package com.kvenjoy.kdraw.teach;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.kvenjoy.drawsoft.lib.data.NoteData;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.font.f;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.BasicRenderView;
import com.kvenjoy.kdraw.LoseCharsHandler;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.note.NotePanel;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.List;
import l2.b;
import o2.d;
import o2.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class TeachView extends BasicRenderView {
    private int currentPage;
    private NoteData info;
    private final Path linePath;
    private final List<b> pageDatas;

    public TeachView(Context context) {
        super(context);
        this.linePath = new Path();
        this.pageDatas = new ArrayList();
    }

    public TeachView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.linePath = new Path();
        this.pageDatas = new ArrayList();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> applyPaths(List<j> list, int i5) {
        NoteData noteData = this.info;
        int i6 = noteData.pageRotateType;
        setRotation((i6 != 0 && !(i6 == 1 && i5 % 2 == 0) && (i6 != 2 || i5 % 2 == 0)) ? 0.0f : noteData.rotation);
        return super.applyPaths(list, i5);
    }

    public String getContent() {
        if (this.info.data == null) {
            return GcodePreprocessorUtils.EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        while (true) {
            String[][] strArr = this.info.data;
            if (i5 >= strArr.length) {
                return sb.toString();
            }
            String[] strArr2 = strArr[i5];
            if (!TextUtils.isEmpty(strArr2[0])) {
                sb.append(strArr2[0]);
            }
            if (!TextUtils.isEmpty(strArr2[1])) {
                sb.append(strArr2[1]);
            }
            i5++;
        }
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public int getCurPage() {
        return this.currentPage;
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> getPaths() {
        return applyPaths(getPagePaths(this.currentPage), this.currentPage);
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public boolean hasPaths() {
        return !this.pageDatas.isEmpty();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void onProcessFinished() {
        super.onProcessFinished();
        setPage(0);
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void process() {
        super.process();
        calculate();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void renderContent(Canvas canvas, Paint paint) {
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f.m(0.5f));
        canvas.drawPath(this.linePath, paint);
        renderPaths(canvas, paint);
        drawRuler(canvas, paint);
    }

    public void setData(NoteData noteData) {
        this.info = noteData;
        setSize(noteData.getWidth(), noteData.height);
        updateLines();
    }

    public void setPage(int i5) {
        this.currentPage = i5;
        int i6 = totalPages() - 1;
        h hVar = d.f4101a;
        if (i5 < 0) {
            i6 = 0;
        } else if (i5 <= i6) {
            i6 = i5;
        }
        this.currentPage = i6;
        NoteData noteData = this.info;
        int i7 = noteData.pageRotateType;
        setRotation((i7 != 0 && !(i7 == 1 && i5 % 2 == 0) && (i7 != 2 || i5 % 2 == 0)) ? 0.0f : noteData.rotation);
        draw();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public int totalPages() {
        return this.pageDatas.size();
    }

    public void updateLines() {
        if (this.info == null) {
            return;
        }
        this.linePath.reset();
        float fM = f.m(this.info.getWidth());
        float fM2 = f.m(this.info.height);
        this.linePath.moveTo(0.0f, 0.0f);
        this.linePath.addRect(new RectF(0.0f, 0.0f, fM, fM2), Path.Direction.CCW);
        int i5 = this.info.lines;
        if (i5 <= 0) {
            return;
        }
        float f = fM2 / i5;
        for (int i6 = 0; i6 <= this.info.lines; i6++) {
            float f5 = i6 * f;
            this.linePath.moveTo(0.0f, f5);
            this.linePath.lineTo(fM, f5);
        }
        for (int i7 = 1; i7 < this.info.numCols(); i7++) {
            float fM3 = f.m(this.info.getX(i7));
            this.linePath.moveTo(fM3, 0.0f);
            this.linePath.lineTo(fM3, fM2);
        }
    }

    public void calculate() {
        this.pageDatas.clear();
        if (this.info.data == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.pageDatas.add(new b(arrayList, null));
        List[] listArr = new List[this.info.numCols()];
        NoteData noteData = this.info;
        float f = noteData.height / noteData.lines;
        if (Float.isInfinite(f)) {
            return;
        }
        LoseCharsHandler.getInstance().startListen();
        int i5 = 0;
        int iMax = 0;
        while (true) {
            String[][] strArr = this.info.data;
            if (i5 >= strArr.length) {
                LoseCharsHandler.getInstance().stopListen();
                return;
            }
            String[] strArr2 = strArr[i5];
            int iMax2 = 0;
            for (int i6 = 0; i6 < strArr2.length; i6++) {
                if (TextUtils.isEmpty(strArr2[i6])) {
                    iMax2 = Math.max(iMax2, 1);
                } else {
                    NotePanel notePanel = new NotePanel();
                    PageInfo pageInfo = new PageInfo();
                    NoteData noteData2 = this.info;
                    pageInfo.pageWidth = noteData2.colWidths[i6];
                    pageInfo.pageHeight = noteData2.height;
                    pageInfo.lineNum = noteData2.lines;
                    pageInfo.fontChance = noteData2.fontChance;
                    pageInfo.fontPath = noteData2.fontPath;
                    pageInfo.fontSize = noteData2.fontSize;
                    pageInfo.space = noteData2.space;
                    pageInfo.contentDir = 3;
                    pageInfo.rightGap = 2.0f;
                    pageInfo.leftGap = 2.0f;
                    notePanel.setPageInfo(pageInfo);
                    notePanel.setContent(new StringBuffer(strArr2[i6]), this.info.format[i6]);
                    PageInfo pageInfoM2clone = pageInfo.m2clone();
                    NoteData noteData3 = this.info;
                    float f5 = iMax * f;
                    pageInfoM2clone.pageHeight = noteData3.height - f5;
                    pageInfoM2clone.lineNum = noteData3.lines - iMax;
                    notePanel.calculateAllPaths(pageInfoM2clone);
                    if (notePanel.totalPages() != 0) {
                        float fM = f.m(this.info.getX(i6));
                        float fM2 = f.m(f5);
                        List<j> pagePaths = notePanel.getPagePaths(0);
                        c.a.q0(pagePaths, fM, fM2);
                        arrayList.addAll(pagePaths);
                        iMax2 = Math.max(iMax2, notePanel.getPageDatas().get(0).f3811c);
                        if (notePanel.totalPages() > 1) {
                            listArr[i6] = notePanel.getPageDatas().subList(1, notePanel.totalPages());
                        } else {
                            listArr[i6] = null;
                        }
                    }
                }
            }
            iMax += iMax2;
            while (iMax >= this.info.lines) {
                int iMax3 = 0;
                for (List list : listArr) {
                    if (list != null) {
                        iMax3 = Math.max(list.size(), iMax3);
                    }
                }
                if (iMax3 > 0) {
                    iMax = 0;
                    for (int i7 = 0; i7 < iMax3; i7++) {
                        arrayList = new ArrayList();
                        this.pageDatas.add(new b(arrayList, null));
                        for (int i8 = 0; i8 < listArr.length; i8++) {
                            List list2 = listArr[i8];
                            if (list2 != null && i7 < list2.size()) {
                                float fM3 = f.m(this.info.getX(i8));
                                float fM4 = f.m(iMax * f);
                                List<j> list3 = ((b) listArr[i8].get(i7)).f3809a;
                                c.a.q0(list3, fM3, fM4);
                                arrayList.addAll(list3);
                            }
                        }
                        if (i7 == iMax3 - 1) {
                            for (int i9 = 0; i9 < listArr.length; i9++) {
                                List list4 = listArr[i9];
                                if (list4 != null && i7 < list4.size()) {
                                    iMax = Math.max(((b) listArr[i9].get(i7)).f3811c, iMax);
                                }
                            }
                        }
                    }
                    listArr = new List[this.info.numCols()];
                } else {
                    arrayList = new ArrayList();
                    this.pageDatas.add(new b(arrayList, null));
                    iMax = 0;
                }
            }
            i5++;
        }
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> getPagePaths(int i5) {
        return c.a.v(this.pageDatas.get(i5).f3809a);
    }

    private void renderPaths(Canvas canvas, Paint paint) {
        if (!hasPaths()) {
            return;
        }
        List<j> list = this.pageDatas.get(this.currentPage).f3809a;
        for (int i5 = 0; i5 < list.size(); i5++) {
            canvas.drawPath(Utils.toPath2D(list.get(i5), null), paint);
        }
    }
}
