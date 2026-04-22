package com.kvenjoy.kdraw;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.kvenjoy.drawsoft.lib.data.AxesData;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.imageMath.Point;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class BasicRenderView extends SurfaceView implements SurfaceHolder.Callback {
    protected Axes axes;
    protected final o2.j axesPos;
    private Callback callback;
    private boolean draggingAxes;
    private SurfaceHolder holder;
    protected boolean isCanceled;
    private float minScale;
    protected float objectTranslateX;
    protected float objectTranslateY;
    protected float pageHeight;
    protected float pageWidth;
    protected Paint paint;
    private float preFingerDist;
    protected float preX;
    protected float preY;
    private ProcessTask processTask;
    protected float rotation;
    protected float scale;
    private int screenHeight;
    private int screenWidth;
    protected float translateX;
    protected float translateY;

    public interface Callback {
        void onEndFingerAction();

        void onFingerAction();

        void onProcessComplete();
    }

    public static class ProcessTask extends AsyncTask<Object, Object, Object> {
        TaskCallback callback;

        public ProcessTask(TaskCallback taskCallback) {
            this.callback = taskCallback;
        }

        @Override // android.os.AsyncTask
        public Object doInBackground(Object... objArr) {
            this.callback.process();
            return null;
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            this.callback.canceled();
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Object obj) {
            this.callback.finished();
        }
    }

    public interface TaskCallback {
        void canceled();

        void finished();

        void process();
    }

    public BasicRenderView(Context context) {
        super(context);
        this.paint = new Paint();
        this.axes = new Axes();
        this.scale = 1.0f;
        this.axesPos = new o2.j();
        init();
    }

    public BasicRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint();
        this.axes = new Axes();
        this.scale = 1.0f;
        this.axesPos = new o2.j();
        init();
    }

    private float getFingerDist(MotionEvent motionEvent) {
        float x5 = motionEvent.getX(1) - motionEvent.getX(0);
        float y5 = motionEvent.getY(1) - motionEvent.getY(0);
        return (float) Math.sqrt((y5 * y5) + (x5 * x5));
    }

    private void zoomAction(MotionEvent motionEvent) {
        float fingerDist = getFingerDist(motionEvent);
        if (this.preFingerDist == 0.0f) {
            this.preFingerDist = fingerDist;
        }
        if (Math.abs(fingerDist - this.preFingerDist) > 1.0f) {
            float f = fingerDist / this.preFingerDist;
            float f5 = this.scale * f;
            this.scale = f5;
            float f6 = this.minScale;
            if (f5 < f6) {
                this.scale = f6;
            }
            this.preFingerDist = fingerDist;
            float x5 = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            float y5 = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
            float f7 = 1.0f - f;
            this.translateX = (x5 * f7) + (this.translateX * f);
            this.translateY = (y5 * f7) + (this.translateY * f);
            this.preX = -1.0f;
            this.preY = -1.0f;
            Callback callback = this.callback;
            if (callback != null) {
                callback.onFingerAction();
            }
            draw();
        }
    }

    public void asyncProcess() {
        if (this.processTask != null) {
            return;
        }
        ProcessTask processTask = new ProcessTask(new TaskCallback() { // from class: com.kvenjoy.kdraw.BasicRenderView.1
            @Override // com.kvenjoy.kdraw.BasicRenderView.TaskCallback
            public void canceled() {
                BasicRenderView.this.canceled();
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.TaskCallback
            public void finished() {
                BasicRenderView.this.onProcessFinished();
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.TaskCallback
            public void process() {
                BasicRenderView.this.process();
            }
        });
        this.processTask = processTask;
        processTask.execute(new Object[0]);
        draw();
    }

    public void canceled() {
        this.isCanceled = true;
    }

    public void destroy() {
        ProcessTask processTask = this.processTask;
        if (processTask != null) {
            processTask.cancel(true);
            this.processTask = null;
        }
    }

    public void draw() {
        Canvas canvasLockCanvas = this.holder.lockCanvas();
        if (canvasLockCanvas == null) {
            return;
        }
        this.paint.setColor(-1);
        this.paint.setStyle(Paint.Style.FILL);
        canvasLockCanvas.drawRect(0.0f, 0.0f, this.screenWidth, this.screenHeight, this.paint);
        canvasLockCanvas.translate(this.translateX, this.translateY);
        float f = this.scale;
        canvasLockCanvas.scale(f, f);
        canvasLockCanvas.save();
        canvasLockCanvas.translate(this.objectTranslateX, this.objectTranslateY);
        canvasLockCanvas.rotate(this.rotation);
        this.paint.setStrokeWidth(com.kvenjoy.drawsoft.lib.font.f.m(0.5f) / this.scale);
        this.paint.setColor(-1828);
        this.paint.setStyle(Paint.Style.FILL);
        canvasLockCanvas.drawRect(0.0f, 0.0f, this.pageWidth, this.pageHeight, this.paint);
        if (this.processTask != null) {
            this.paint.setStyle(Paint.Style.FILL_AND_STROKE);
            this.paint.setColor(-16777216);
            this.paint.setTextSize(com.kvenjoy.drawsoft.lib.font.f.m(5.0f));
            String string = getResources().getString(R.string.waiting);
            this.paint.getTextBounds(string, 0, string.length(), new Rect());
            canvasLockCanvas.drawText(string, (this.pageWidth - r2.width()) / 2.0f, (this.pageHeight - r2.height()) / 2.0f, this.paint);
        } else {
            renderContent(canvasLockCanvas, this.paint);
        }
        canvasLockCanvas.restore();
        o2.j jVar = this.axesPos;
        canvasLockCanvas.translate(jVar.f4114a, jVar.f4115c);
        this.axes.render(canvasLockCanvas, this.paint, !((AxesData) Storage.getStore(AxesData.class)).lock);
        this.holder.unlockCanvasAndPost(canvasLockCanvas);
    }

    public void drawRuler(Canvas canvas, Paint paint) {
        paint.setStrokeWidth(com.kvenjoy.drawsoft.lib.font.f.m(0.3f) / this.scale);
        paint.setColor(Color.argb(128, 0, 0, 255));
        paint.setTextSize(com.kvenjoy.drawsoft.lib.font.f.m(3.0f));
        int iP = (int) com.kvenjoy.drawsoft.lib.font.f.p(this.pageWidth);
        float fM = com.kvenjoy.drawsoft.lib.font.f.m(1.0f);
        Rect rect = new Rect();
        for (int i5 = 1; i5 < iP; i5++) {
            float f = i5 * fM;
            int i6 = i5 % 10;
            canvas.drawLine(f, 0.0f, f, i6 == 0 ? fM * 5.0f : i5 % 5 == 0 ? fM * 3.0f : fM * 2.0f, paint);
            if (i6 == 0) {
                String str = (i5 / 10) + GcodePreprocessorUtils.EMPTY;
                paint.getTextBounds(str, 0, str.length(), rect);
                canvas.drawText(str, f - (rect.width() / 2.0f), (5.0f * fM) + rect.height(), paint);
            }
        }
        int iP2 = (int) com.kvenjoy.drawsoft.lib.font.f.p(this.pageHeight);
        for (int i7 = 1; i7 < iP2; i7++) {
            float f5 = i7 * fM;
            int i8 = i7 % 10;
            canvas.drawLine(0.0f, f5, i8 == 0 ? fM * 5.0f : i7 % 5 == 0 ? fM * 3.0f : fM * 2.0f, f5, paint);
            if (i8 == 0) {
                String str2 = (i7 / 10) + GcodePreprocessorUtils.EMPTY;
                paint.getTextBounds(str2, 0, str2.length(), rect);
                canvas.drawText(str2, fM * 5.0f, (rect.height() / 2.0f) + f5, paint);
            }
        }
    }

    public abstract int getCurPage();

    public abstract List<com.kvenjoy.drawsoft.lib.font.j> getPagePaths(int i5);

    public abstract List<com.kvenjoy.drawsoft.lib.font.j> getPaths();

    public abstract boolean hasPaths();

    public void init() {
        SurfaceHolder holder = getHolder();
        this.holder = holder;
        holder.addCallback(this);
        setFocusable(true);
    }

    public void movingAction(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (this.preX == -1.0f || this.preY == -1.0f) {
            this.preX = x5;
            this.preY = y5;
        }
        float f = x5 - this.preX;
        float f5 = y5 - this.preY;
        if (this.draggingAxes) {
            Point point = this.axes.position;
            float f6 = point.f2703x;
            float f7 = this.scale;
            point.set((f / f7) + f6, (f5 / f7) + point.f2704y);
        } else {
            this.translateX += f;
            this.translateY += f5;
        }
        this.preX = x5;
        this.preY = y5;
        Callback callback = this.callback;
        if (callback != null) {
            callback.onFingerAction();
        }
        draw();
    }

    public void onProcessFinished() {
        this.processTask = null;
        Callback callback = this.callback;
        if (callback != null) {
            callback.onProcessComplete();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.preX = motionEvent.getX();
            this.preY = motionEvent.getY();
            if (!((AxesData) Storage.getStore(AxesData.class)).lock) {
                Point point = this.axes.position;
                float f = point.f2703x;
                float f5 = this.scale;
                float f6 = (f * f5) + this.translateX;
                float f7 = (point.f2704y * f5) + this.translateY;
                float f8 = r8.dragPointSize / 2.0f;
                float f9 = this.preX;
                float f10 = (f9 - f6) * (f9 - f6);
                float f11 = this.preY;
                this.draggingAxes = Math.sqrt((double) androidx.activity.b.g(f11, f7, f11 - f7, f10)) <= ((double) f8);
            }
        } else if (actionMasked == 1) {
            this.preX = -1.0f;
            this.preY = -1.0f;
            this.draggingAxes = false;
            Callback callback = this.callback;
            if (callback != null) {
                callback.onEndFingerAction();
            }
        } else if (actionMasked == 2) {
            float pointerCount = motionEvent.getPointerCount();
            if (pointerCount == 1.0f) {
                movingAction(motionEvent);
            } else if (pointerCount == 2.0f) {
                zoomAction(motionEvent);
            }
        } else if (actionMasked == 5) {
            this.preFingerDist = getFingerDist(motionEvent);
        }
        return true;
    }

    public void process() {
        this.isCanceled = false;
    }

    public void renderContent(Canvas canvas, Paint paint) {
    }

    public void setListener(Callback callback) {
        this.callback = callback;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        float f5;
        float f6;
        this.rotation = f % 360.0f;
        if (f % 180.0f != 0.0f) {
            f5 = this.pageHeight;
            f6 = this.pageWidth;
        } else {
            f5 = this.pageWidth;
            f6 = this.pageHeight;
        }
        this.axes.setObjectBounds(new o2.i(0.0f, 0.0f, f5, f6));
        if (f == 0.0f) {
            this.objectTranslateY = 0.0f;
            this.objectTranslateX = 0.0f;
        } else {
            if (f == 90.0f) {
                this.objectTranslateX = f5;
                return;
            }
            if (f == 180.0f) {
                this.objectTranslateX = f5;
            } else if (f != 270.0f) {
                return;
            } else {
                this.objectTranslateX = 0.0f;
            }
            this.objectTranslateY = f6;
        }
    }

    public void setSize(float f, float f5) {
        this.pageWidth = com.kvenjoy.drawsoft.lib.font.f.m(f);
        float fM = com.kvenjoy.drawsoft.lib.font.f.m(f5);
        this.pageHeight = fM;
        this.axes.setObjectBounds(new o2.i(0.0f, 0.0f, this.pageWidth, fM));
        calculateScale();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i5, int i6, int i7) {
        this.screenWidth = i6;
        this.screenHeight = i7;
        calculateScale();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        calculateScale();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        destroy();
    }

    public abstract int totalPages();

    private void calculateScale() {
        float f;
        if (this.screenWidth == 0) {
            return;
        }
        float f5 = 0.0f;
        if (this.pageWidth > 0.0f) {
            o2.i objectBounds = this.axes.getObjectBounds();
            f5 = objectBounds.f4112c - objectBounds.f4110a;
            o2.i objectBounds2 = this.axes.getObjectBounds();
            f = objectBounds2.f4113d - objectBounds2.f4111b;
            float fMin = Math.min(this.screenWidth / f5, this.screenHeight / f);
            this.scale = 0.9f * fMin;
            this.minScale = fMin * 0.1f;
        } else {
            f = 0.0f;
        }
        float f6 = this.screenWidth;
        float f7 = this.scale;
        this.translateX = (f6 - (f5 * f7)) / 2.0f;
        this.translateY = (this.screenHeight - (f * f7)) / 2.0f;
        draw();
    }

    public List<com.kvenjoy.drawsoft.lib.font.j> applyPaths(List<com.kvenjoy.drawsoft.lib.font.j> list, int i5) {
        float f = this.rotation;
        if (f != 0.0f) {
            c.a.j0(list, f, 0.0f);
        }
        float f5 = this.objectTranslateX;
        o2.j jVar = this.axesPos;
        c.a.q0(list, f5 - jVar.f4114a, this.objectTranslateY - jVar.f4115c);
        List<com.kvenjoy.drawsoft.lib.font.j> listApplyPaths = this.axes.applyPaths(list);
        float dpi = (1.0f / KDrawApp.getInst().getDpi()) * 25.4f;
        c.a.k0(listApplyPaths, dpi, -dpi);
        return listApplyPaths;
    }
}
