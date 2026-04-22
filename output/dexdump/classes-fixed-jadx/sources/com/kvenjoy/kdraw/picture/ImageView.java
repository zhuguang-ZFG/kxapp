package com.kvenjoy.kdraw.picture;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.BasicRenderView;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.picture.processor.ImageProcessor;
import java.util.ArrayList;
import java.util.List;
import o2.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ImageView extends BasicRenderView {
    private Bitmap bitmap;
    private List<j> paths;
    private ImageProcessor processor;
    private boolean selectPaths;
    private List<j> selectedPaths;
    private i selectedRect;
    private float selectedStartX;
    private float selectedStartY;

    public ImageView(Context context) {
        super(context);
        this.selectedPaths = new ArrayList();
        this.selectedRect = new i();
    }

    public ImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.selectedPaths = new ArrayList();
        this.selectedRect = new i();
    }

    private float direction(float[] fArr, float[] fArr2, float[] fArr3) {
        float f = fArr[0];
        float f5 = f - fArr3[0];
        float f6 = fArr[1];
        return ((f6 - fArr2[1]) * f5) - ((f - fArr2[0]) * (f6 - fArr3[1]));
    }

    private boolean judge(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        return direction(fArr3, fArr4, fArr) * direction(fArr3, fArr4, fArr2) < 0.0f && direction(fArr, fArr2, fArr3) * direction(fArr, fArr2, fArr4) < 0.0f;
    }

    private float[] screenToLocale(float f, float f5) {
        float f6 = f - this.translateX;
        float f7 = this.scale;
        return new float[]{f6 / f7, (f5 - this.translateY) / f7};
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public int getCurPage() {
        return 0;
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> getPagePaths(int i5) {
        return c.a.v(this.selectedPaths.isEmpty() ? this.paths : this.selectedPaths);
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public List<j> getPaths() {
        return applyPaths(getPagePaths(0), 0);
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public boolean hasPaths() {
        List<j> list = this.paths;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void onProcessFinished() {
        super.onProcessFinished();
        draw();
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.selectedStartX = this.preX;
            this.selectedStartY = this.preY;
        } else if (actionMasked == 1) {
            draw();
        }
        return true;
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void process() {
        super.process();
        ImageProcessor imageProcessor = this.processor;
        if (imageProcessor == null) {
            return;
        }
        this.paths = imageProcessor.process(this.bitmap);
        this.selectedPaths.clear();
        setSize(this.processor.getWidth(), this.processor.getHeight());
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void renderContent(Canvas canvas, Paint paint) {
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(com.kvenjoy.drawsoft.lib.font.f.m(0.5f) / this.scale);
        if (hasPaths()) {
            for (int i5 = 0; i5 < this.paths.size(); i5++) {
                if (this.selectedPaths.contains(this.paths.get(i5))) {
                    paint.setColor(-65536);
                } else {
                    paint.setColor(-16777216);
                }
                canvas.drawPath(Utils.toPath2D(this.paths.get(i5), null), paint);
            }
        }
        drawRuler(canvas, paint);
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(com.kvenjoy.drawsoft.lib.font.f.m(0.5f) / this.scale);
        if (this.preX == -1.0f || !this.selectPaths) {
            return;
        }
        i iVar = this.selectedRect;
        canvas.drawRect(iVar.f4110a, iVar.f4111b, iVar.f4112c, iVar.f4113d, paint);
    }

    public void setHandMode(boolean z5) {
        this.selectPaths = !z5;
    }

    public void setImage(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public void setProcessor(ImageProcessor imageProcessor) {
        this.processor = imageProcessor;
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public int totalPages() {
        return 0;
    }

    private void updateSelectedPaths() {
        if (this.selectedPaths.isEmpty()) {
            return;
        }
        i iVarH = c.a.H(this.selectedPaths);
        o2.j jVar = this.axesPos;
        float f = iVarH.f4110a;
        float f5 = iVarH.f4111b;
        jVar.f4114a = f;
        jVar.f4115c = f5;
        this.axes.setObjectBounds(iVarH);
        this.objectTranslateY = 0.0f;
        this.objectTranslateX = 0.0f;
    }

    @Override // com.kvenjoy.kdraw.BasicRenderView
    public void movingAction(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (!this.selectPaths) {
            super.movingAction(motionEvent);
            return;
        }
        if (this.paths == null) {
            return;
        }
        this.selectedRect.f4110a = Math.min(this.selectedStartX, x5);
        this.selectedRect.f4112c = Math.max(this.selectedStartX, x5);
        this.selectedRect.f4111b = Math.min(this.selectedStartY, y5);
        this.selectedRect.f4113d = Math.max(this.selectedStartY, y5);
        this.selectedPaths.clear();
        i iVar = this.selectedRect;
        float[] fArrScreenToLocale = screenToLocale(iVar.f4110a, iVar.f4111b);
        i iVar2 = this.selectedRect;
        float[] fArrScreenToLocale2 = screenToLocale(iVar2.f4112c, iVar2.f4113d);
        int i5 = 0;
        float f = fArrScreenToLocale[0];
        float f5 = fArrScreenToLocale[1];
        float f6 = fArrScreenToLocale2[0];
        float f7 = fArrScreenToLocale2[1];
        i iVar3 = this.selectedRect;
        iVar3.getClass();
        iVar3.f4110a = f;
        iVar3.f4111b = f5;
        iVar3.f4112c = f6;
        iVar3.f4113d = f7;
        float f8 = this.objectTranslateX;
        float f9 = this.objectTranslateY;
        float f10 = f + f8;
        float f11 = f5 + f9;
        float f12 = f6 + f8;
        float f13 = f7 + f9;
        float[] fArr = {f12, f11};
        float[] fArr2 = {f10, f13};
        int i6 = 6;
        float[] fArr3 = new float[6];
        float[] fArr4 = new float[6];
        for (j jVar : this.paths) {
            j.c cVarJ = jVar.j();
            while (!cVarJ.c()) {
                System.arraycopy(fArr3, i5, fArr4, i5, i6);
                byte b6 = cVarJ.b(fArr3);
                float f14 = fArr3[i5];
                float f15 = fArr3[1];
                if (!(f10 < f12 && f11 < f13 && f14 >= f10 && f14 < f12 && f15 >= f11 && f15 < f13)) {
                    float f16 = fArr3[i5];
                    float f17 = fArr3[1];
                    if (!(f10 < f12 && f11 < f13 && f16 >= f10 && f16 < f12 && f17 >= f11 && f17 < f13)) {
                        if (b6 == 1 && (judge(fArrScreenToLocale, fArrScreenToLocale2, fArr3, fArr4) || judge(fArr, fArr2, fArr3, fArr4))) {
                            this.selectedPaths.add(jVar);
                            break;
                        } else {
                            cVarJ.d();
                            i5 = 0;
                            i6 = 6;
                        }
                    }
                }
                this.selectedPaths.add(jVar);
                break;
            }
            i5 = 0;
            i6 = 6;
        }
        updateSelectedPaths();
        draw();
    }
}
