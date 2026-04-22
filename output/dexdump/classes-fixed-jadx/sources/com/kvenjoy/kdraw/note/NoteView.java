package com.kvenjoy.kdraw.note;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.WordContentFormat;
import com.kvenjoy.drawsoft.lib.font.f;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.BasicRenderView;
import com.kvenjoy.kdraw.LoseCharsHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NoteView extends BasicRenderView {
    private StringBuffer content;
    private int currentPage;
    private WordContentFormat format;
    private final List<l2.b> pageDatas;
    private PageInfo pageInfo;
    private final List<NotePanel> panels;
    private int showPageGap;

    public NoteView(Context context) {
        super(context);
        this.panels = new ArrayList();
        this.content = new StringBuffer();
        this.format = new WordContentFormat();
        this.pageDatas = new ArrayList();
    }

    public NoteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.panels = new ArrayList();
        this.content = new StringBuffer();
        this.format = new WordContentFormat();
        this.pageDatas = new ArrayList();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> applyPaths(List<j> list, int i5) {
        PageInfo pageInfo = this.pageInfo;
        int i6 = pageInfo.pageRotateType;
        setRotation((i6 != 0 && !(i6 == 1 && i5 % 2 == 0) && (i6 != 2 || i5 % 2 == 0)) ? 0.0f : pageInfo.rotation);
        return super.applyPaths(list, i5);
    }

    public String getContent() {
        return this.content.toString();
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
        setPage(this.currentPage);
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void renderContent(Canvas canvas, Paint paint) {
        canvas.save();
        paint.setStyle(Paint.Style.STROKE);
        for (int i5 = 0; i5 < this.panels.size(); i5++) {
            this.panels.get(i5).renderContent(canvas, paint);
            canvas.translate(f.m(this.pageInfo.pageWidth + this.showPageGap), 0.0f);
        }
        canvas.restore();
        renderPaths(canvas, paint);
        drawRuler(canvas, paint);
    }

    public void renderPaths(Canvas canvas, Paint paint) {
        canvas.save();
        for (int i5 = 0; i5 < this.panels.size(); i5++) {
            this.panels.get(i5).renderPaths(canvas, paint);
            canvas.translate(f.m(this.pageInfo.pageWidth + this.showPageGap), 0.0f);
        }
        canvas.restore();
    }

    public void setContent(StringBuffer stringBuffer, WordContentFormat wordContentFormat) {
        this.content = stringBuffer;
        this.format = wordContentFormat;
    }

    public void setPage(int i5) {
        this.currentPage = i5;
        int size = this.panels.size() * i5;
        for (int i6 = 0; i6 < this.panels.size(); i6++) {
            NotePanel notePanel = this.panels.get(i6);
            int i7 = size + i6;
            if (i7 < this.pageDatas.size()) {
                notePanel.setContent(this.pageDatas.get(i7));
            } else {
                notePanel.clearPaths();
            }
            notePanel.setPage(0);
        }
        PageInfo pageInfo = this.pageInfo;
        int i8 = pageInfo.pageRotateType;
        setRotation((i8 != 0 && !(i8 == 1 && i5 % 2 == 0) && (i8 != 2 || i5 % 2 == 0)) ? 0.0f : pageInfo.rotation);
        draw();
    }

    public void setPageInfo(PageInfo pageInfo, int i5, int i6) {
        this.pageInfo = pageInfo;
        this.showPageGap = i6;
        setSize((pageInfo.pageWidth * i5) + ((i5 - 1) * i6), pageInfo.pageHeight);
        setRotation(pageInfo.rotation);
        if (this.panels.size() < i5) {
            while (this.panels.size() < i5) {
                this.panels.add(new NotePanel());
            }
        } else if (this.panels.size() > i5) {
            while (this.panels.size() > i5) {
                this.panels.remove(r5.size() - 1).destroy();
            }
        }
        Iterator<NotePanel> it = this.panels.iterator();
        while (it.hasNext()) {
            it.next().setPageInfo(pageInfo.m2clone());
        }
        draw();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public int totalPages() {
        return Math.round(this.pageDatas.size() / this.panels.size());
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> getPagePaths(int i5) {
        int i6;
        ArrayList arrayList = new ArrayList();
        float fM = f.m(this.pageInfo.pageWidth + this.showPageGap);
        int size = this.panels.size() * i5;
        float f = 0.0f;
        for (int i7 = 0; i7 < this.panels.size() && (i6 = size + i7) < this.pageDatas.size(); i7++) {
            ArrayList arrayListV = c.a.v(this.pageDatas.get(i6).f3809a);
            c.a.q0(arrayListV, f, 0.0f);
            arrayList.addAll(arrayListV);
            f += fM;
        }
        return arrayList;
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void destroy() {
        super.destroy();
        Iterator<NotePanel> it = this.panels.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.panels.clear();
        for (l2.b bVar : this.pageDatas) {
            bVar.f3809a.clear();
            bVar.f3810b.clear();
        }
        this.pageDatas.clear();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void process() {
        super.process();
        for (l2.b bVar : this.pageDatas) {
            bVar.f3809a.clear();
            bVar.f3810b.clear();
        }
        this.pageDatas.clear();
        if (this.panels.isEmpty()) {
            return;
        }
        LoseCharsHandler.getInstance().startListen();
        NotePanel notePanel = this.panels.get(0);
        notePanel.setContent(this.content, this.format);
        notePanel.calculateAllPaths();
        this.pageDatas.addAll(notePanel.getPageDatas());
        LoseCharsHandler.getInstance().stopListen();
    }
}
