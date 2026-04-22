package com.kvenjoy.kdraw.draw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import androidx.activity.b;
import c.a;
import com.kvenjoy.drawsoft.lib.font.f;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.draw.items.CircleItem;
import com.kvenjoy.kdraw.draw.items.CorkscrewItem;
import com.kvenjoy.kdraw.draw.items.Item;
import com.kvenjoy.kdraw.draw.items.LineItem;
import com.kvenjoy.kdraw.draw.items.PenItem;
import com.kvenjoy.kdraw.draw.items.PolygonItem;
import com.kvenjoy.kdraw.draw.items.RectItem;
import com.kvenjoy.kdraw.draw.items.StarItem;
import com.kvenjoy.kdraw.draw.items.TriangleItem;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PaintView extends SurfaceView implements SurfaceHolder.Callback {
    public static final int DRAW_TYPE_CIRCLE = 2;
    public static final int DRAW_TYPE_CORK = 6;
    public static final int DRAW_TYPE_LINE = 7;
    public static final int DRAW_TYPE_PEN = 0;
    public static final int DRAW_TYPE_POLYGON = 4;
    public static final int DRAW_TYPE_RECT = 1;
    public static final int DRAW_TYPE_STAR = 5;
    public static final int DRAW_TYPE_TRI = 3;
    private static final int pathWidth = 5;
    private static final int ruleSize = 1;
    private static final int unitRule = 10;
    private final Rect bounds;
    private Canvas canvas;
    private Item currentItem;
    private float density;
    private int drawType;
    private final List<j> gcodePaths;
    private boolean handMode;
    private int height;
    private final SurfaceHolder holder;
    private Listener listener;
    private final Paint paint;
    private final List<Path> paths;
    private int polygonEdgeNum;
    private float preFingerDist;
    private float preX;
    private float preY;
    private final Rect rect;
    private float scale;
    private float translateX;
    private float translateY;
    private int width;

    public interface Listener {
        void onTouching(boolean z5);
    }

    public PaintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paths = new ArrayList();
        this.gcodePaths = new ArrayList();
        this.bounds = new Rect();
        this.scale = 1.0f;
        this.rect = new Rect();
        this.polygonEdgeNum = 5;
        SurfaceHolder holder = getHolder();
        this.holder = holder;
        holder.addCallback(this);
        setFocusable(true);
        this.paint = new Paint();
    }

    private String formatSize(float f) {
        float fRound = Math.round(f * 10.0f) / 10.0f;
        int i5 = (int) fRound;
        if (i5 == fRound) {
            return i5 + GcodePreprocessorUtils.EMPTY;
        }
        return fRound + GcodePreprocessorUtils.EMPTY;
    }

    private float getFingerDist(MotionEvent motionEvent) {
        float x5 = motionEvent.getX(1) - motionEvent.getX(0);
        float y5 = motionEvent.getY(1) - motionEvent.getY(0);
        return (float) Math.sqrt((y5 * y5) + (x5 * x5));
    }

    private void handAction(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.preX = motionEvent.getX();
            this.preY = motionEvent.getY();
            Listener listener = this.listener;
            if (listener != null) {
                listener.onTouching(true);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            this.preX = -1.0f;
            this.preY = -1.0f;
            Listener listener2 = this.listener;
            if (listener2 != null) {
                listener2.onTouching(false);
                return;
            }
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked != 5) {
                return;
            }
            this.preFingerDist = getFingerDist(motionEvent);
            return;
        }
        float pointerCount = motionEvent.getPointerCount();
        if (pointerCount == 1.0f) {
            movingAction(motionEvent);
        } else if (pointerCount == 2.0f) {
            zoomAction(motionEvent);
        }
    }

    private void movingAction(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (this.preX == -1.0f || this.preY == -1.0f) {
            this.preX = x5;
            this.preY = y5;
        }
        float f = x5 - this.preX;
        float f5 = y5 - this.preY;
        this.translateX += f;
        this.translateY += f5;
        this.preX = x5;
        this.preY = y5;
    }

    private void zoomAction(MotionEvent motionEvent) {
        float fingerDist = getFingerDist(motionEvent);
        if (this.preFingerDist == 0.0f) {
            this.preFingerDist = fingerDist;
        }
        if (Math.abs(fingerDist - this.preFingerDist) > 1.0f) {
            float f = fingerDist / this.preFingerDist;
            this.scale *= f;
            this.preFingerDist = fingerDist;
            float x5 = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            float y5 = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
            float f5 = 1.0f - f;
            this.translateX = (x5 * f5) + (this.translateX * f);
            this.translateY = (y5 * f5) + (this.translateY * f);
            this.preX = -1.0f;
            this.preY = -1.0f;
        }
    }

    public void clear() {
        synchronized (this.paths) {
            this.paths.clear();
        }
        this.gcodePaths.clear();
        draw();
    }

    public List<j> getGcodePaths() {
        ArrayList arrayListV = a.v(this.gcodePaths);
        float fP = f.p(1.0f);
        for (int i5 = 0; i5 < arrayListV.size(); i5++) {
            j jVar = (j) arrayListV.get(i5);
            jVar.s((-this.width) / 2.0f, (-this.height) / 2.0f);
            jVar.q(fP, -fP);
            arrayListV.set(i5, j.r(jVar, Constants.getFontSimple()));
        }
        return arrayListV;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0045. Please report as an issue. */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Item penItem;
        if (this.handMode) {
            handAction(motionEvent);
        } else {
            float x5 = (motionEvent.getX() - this.translateX) / this.scale;
            float y5 = (motionEvent.getY() - this.translateY) / this.scale;
            int action = motionEvent.getAction();
            if (action == 0) {
                switch (this.drawType) {
                    case 0:
                        penItem = new PenItem();
                        this.currentItem = penItem;
                        break;
                    case 1:
                        penItem = new RectItem();
                        this.currentItem = penItem;
                        break;
                    case 2:
                        penItem = new CircleItem();
                        this.currentItem = penItem;
                        break;
                    case 3:
                        penItem = new TriangleItem();
                        this.currentItem = penItem;
                        break;
                    case 4:
                        penItem = new PolygonItem(this.polygonEdgeNum);
                        this.currentItem = penItem;
                        break;
                    case 5:
                        penItem = new StarItem();
                        this.currentItem = penItem;
                        break;
                    case 6:
                        penItem = new CorkscrewItem();
                        this.currentItem = penItem;
                        break;
                    case 7:
                        penItem = new LineItem();
                        this.currentItem = penItem;
                        break;
                }
                this.currentItem.start(x5, y5);
                this.paths.add(this.currentItem.getPath());
                this.gcodePaths.add(this.currentItem.getGcodePath());
                Listener listener = this.listener;
                if (listener != null) {
                    listener.onTouching(true);
                }
            } else if (action == 1) {
                this.currentItem.end();
                this.currentItem = null;
                Listener listener2 = this.listener;
                if (listener2 != null) {
                    listener2.onTouching(false);
                }
            } else if (action == 2) {
                this.currentItem.move(x5, y5);
            }
        }
        draw();
        return true;
    }

    public void setDrawType(int i5) {
        this.drawType = i5;
        draw();
    }

    public void setHandMode(boolean z5) {
        this.handMode = z5;
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    public void setPolygonEdgeNum(int i5) {
        this.polygonEdgeNum = i5;
    }

    public void setScale(float f) {
        this.scale = f;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f5 = measuredWidth;
        this.translateX = (f5 - (f5 * f)) / 2.0f;
        float f6 = measuredHeight;
        this.translateY = (f6 - (f * f6)) / 2.0f;
        draw();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i5, int i6, int i7) {
        this.width = i6;
        this.height = i7;
        setScale(this.scale);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        draw();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public void undo() {
        if (this.paths.isEmpty()) {
            return;
        }
        this.paths.remove(r0.size() - 1);
        this.gcodePaths.remove(r0.size() - 1);
        draw();
    }

    private void draw() {
        Canvas canvasLockCanvas;
        float f;
        float f5;
        try {
            canvasLockCanvas = this.holder.lockCanvas();
            this.canvas = canvasLockCanvas;
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        if (canvasLockCanvas == null) {
            return;
        }
        canvasLockCanvas.translate(this.translateX, this.translateY);
        Canvas canvas = this.canvas;
        float f6 = this.scale;
        canvas.scale(f6, f6);
        this.canvas.drawColor(-1);
        this.paint.setPathEffect(null);
        if (this.density == 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            this.density = displayMetrics.density;
        }
        getDrawingRect(this.rect);
        this.paint.setColor(-1);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(10.0f);
        this.canvas.drawRect(this.rect, this.paint);
        this.paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.paint.setStrokeWidth(f.m(0.1f / this.scale));
        this.paint.setColor(getResources().getColor(R.color.colorRemark));
        this.paint.setTextSize(f.m(2.0f / this.scale));
        float fM = f.m(1.0f) / this.scale;
        int iRound = Math.round(f.m(10.0f));
        float f7 = this.translateX;
        float f8 = this.scale;
        float f9 = (-f7) / f8;
        Canvas canvas2 = this.canvas;
        int i5 = this.height;
        canvas2.drawLine(f9, i5 / 2.0f, (this.width - f7) / f8, i5 / 2.0f, this.paint);
        float f10 = this.translateY;
        float f11 = this.scale;
        float f12 = (-f10) / f11;
        Canvas canvas3 = this.canvas;
        int i6 = this.width;
        canvas3.drawLine(i6 / 2.0f, f12, i6 / 2.0f, (this.height - f10) / f11, this.paint);
        float f13 = 1.0f / this.scale;
        while (true) {
            float fAbs = Math.abs(this.translateX) + this.width;
            f = this.scale;
            f5 = iRound;
            if (f13 > (fAbs / f) / f5) {
                break;
            }
            float f14 = f13 * f5;
            float f15 = (this.width / 2.0f) + f14;
            float f16 = f12 + fM;
            this.canvas.drawLine(f15, f12, f15, f16, this.paint);
            float f17 = (this.width / 2.0f) - f14;
            this.canvas.drawLine(f17, f12, f17, f16, this.paint);
            String strM = b.m(new StringBuilder(), formatSize(f13), "cm");
            this.paint.getTextBounds(strM, 0, strM.length(), this.bounds);
            this.canvas.drawText(strM, f15 - (this.bounds.width() / 2.0f), f16 + this.bounds.height(), this.paint);
            String strM2 = b.m(new StringBuilder(), formatSize(-f13), "cm");
            this.paint.getTextBounds(strM2, 0, strM2.length(), this.bounds);
            this.canvas.drawText(strM2, f17 - (this.bounds.width() / 2.0f), f16 + this.bounds.height(), this.paint);
            f13 += 1.0f / this.scale;
        }
        float f18 = 1.0f / f;
        while (f18 <= ((Math.abs(this.translateY) + this.height) / this.scale) / f5) {
            float f19 = f18 * f5;
            float f20 = (this.height / 2.0f) + f19;
            float f21 = f9 + fM;
            this.canvas.drawLine(f9, f20, f21, f20, this.paint);
            float f22 = (this.height / 2.0f) - f19;
            this.canvas.drawLine(f9, f22, f21, f22, this.paint);
            String strM3 = b.m(new StringBuilder(), formatSize(f18), "cm");
            this.paint.getTextBounds(strM3, 0, strM3.length(), this.bounds);
            float f23 = f21 + 1.0f;
            this.canvas.drawText(strM3, f23, (this.bounds.height() / 2.0f) + f20, this.paint);
            String strM4 = b.m(new StringBuilder(), formatSize(-f18), "cm");
            this.paint.getTextBounds(strM4, 0, strM4.length(), this.bounds);
            this.canvas.drawText(strM4, f23, (this.bounds.height() / 2.0f) + f22, this.paint);
            f18 += 1.0f / this.scale;
        }
        this.paint.setPathEffect(null);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(5.0f / this.scale);
        this.paint.setColor(-16777216);
        synchronized (this.paths) {
            int size = this.paths.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    this.canvas.drawPath(this.paths.get(size), this.paint);
                }
            }
        }
        this.holder.unlockCanvasAndPost(this.canvas);
    }
}
