package com.kvenjoy.kdraw.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.draw.items.Item;
import com.kvenjoy.kdraw.draw.items.PenItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CharPaintView extends SurfaceView implements SurfaceHolder.Callback {
    private static final int CHAR_COLOR = -2236963;
    private Bitmap background;
    private int backgroundColor;
    private Matrix backgroundMatrix;
    private float baseLine;
    private Canvas canvas;
    private String charValue;
    private boolean charVisible;
    private Item currentItem;
    private float density;
    private Typeface font;
    private final List<com.kvenjoy.drawsoft.lib.font.j> gcodePaths;
    private int height;
    private final SurfaceHolder holder;
    private final Paint paint;
    private int pathWidth;
    private final List<Path> paths;
    private final Rect rect;
    private float scale;
    private float translateX;
    private float translateY;
    private int width;

    public CharPaintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paths = new ArrayList();
        this.gcodePaths = new ArrayList();
        this.backgroundColor = -1;
        this.scale = 1.0f;
        this.rect = new Rect();
        this.pathWidth = 5;
        this.charVisible = true;
        SurfaceHolder holder = getHolder();
        this.holder = holder;
        holder.addCallback(this);
        setFocusable(true);
        this.paint = new Paint();
    }

    private void draw() {
        Canvas canvasLockCanvas;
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
        float f = this.scale;
        canvas.scale(f, f);
        this.canvas.drawColor(this.backgroundColor);
        this.paint.setPathEffect(null);
        if (this.density == 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            this.density = displayMetrics.density;
        }
        getDrawingRect(this.rect);
        this.paint.setColor(this.backgroundColor);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(10.0f);
        this.canvas.drawRect(this.rect, this.paint);
        Bitmap bitmap = this.background;
        if (bitmap != null) {
            this.canvas.drawBitmap(bitmap, this.backgroundMatrix, this.paint);
        }
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(3.0f);
        this.paint.setColor(-7829368);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        this.canvas.drawRect(0.0f, 0.0f, measuredWidth, measuredHeight, this.paint);
        this.paint.setPathEffect(new DashPathEffect(new float[]{1.0f, 5.0f}, 1.0f));
        this.canvas.drawLine(0.0f, 0.0f, measuredWidth, measuredHeight, this.paint);
        this.canvas.drawLine(measuredWidth, 0.0f, 0.0f, measuredHeight, this.paint);
        float f5 = measuredWidth / 2.0f;
        this.canvas.drawLine(f5, 0.0f, f5, measuredHeight, this.paint);
        float f6 = measuredHeight / 2.0f;
        this.canvas.drawLine(0.0f, f6, measuredWidth, f6, this.paint);
        this.baseLine = measuredHeight * 0.75f;
        this.paint.setStrokeWidth(5.0f);
        this.paint.setColor(-65536);
        Canvas canvas2 = this.canvas;
        float f7 = this.baseLine;
        canvas2.drawLine(0.0f, f7, measuredWidth, f7, this.paint);
        this.paint.setPathEffect(null);
        if (this.charValue != null) {
            float textPaint = setTextPaint(this.paint);
            if (this.charVisible) {
                this.canvas.drawText(this.charValue, (measuredWidth - textPaint) / 2.0f, this.baseLine, this.paint);
            } else {
                this.paint.getTextBounds(this.charValue, 0, 1, this.rect);
                Canvas canvas3 = this.canvas;
                String str = this.charValue;
                Rect rect = this.rect;
                canvas3.drawText(str, (-rect.left) + 10, (-rect.top) + 10, this.paint);
            }
        }
        this.paint.setPathEffect(null);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.pathWidth / this.scale);
        this.paint.setColor(-16777216);
        synchronized (this.paths) {
            for (int size = this.paths.size() - 1; size >= 0; size--) {
                this.canvas.drawPath(this.paths.get(size), this.paint);
            }
        }
        this.holder.unlockCanvasAndPost(this.canvas);
    }

    private float setTextPaint(Paint paint) {
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(CHAR_COLOR);
        paint.setTextSize((this.density * (this.charVisible ? 500.0f : 100.0f)) / 3.0f);
        Typeface typeface = this.font;
        if (typeface != null) {
            paint.setTypeface(typeface);
        }
        return paint.measureText(this.charValue);
    }

    public void changeStokeWidth(int i5) {
        this.pathWidth = i5;
        draw();
    }

    public void clear() {
        synchronized (this.paths) {
            this.paths.clear();
        }
        this.gcodePaths.clear();
        draw();
    }

    public List<com.kvenjoy.drawsoft.lib.font.j> getGcodeFontPaths() {
        ArrayList arrayListV = c.a.v(this.gcodePaths);
        c.a.q0(arrayListV, (-getMeasuredWidth()) / 2.0f, -this.baseLine);
        for (int i5 = 0; i5 < arrayListV.size(); i5++) {
            arrayListV.set(i5, com.kvenjoy.drawsoft.lib.font.j.r((com.kvenjoy.drawsoft.lib.font.j) arrayListV.get(i5), Constants.getFontSimple()));
        }
        return arrayListV;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x5 = (motionEvent.getX() - this.translateX) / this.scale;
        float y5 = (motionEvent.getY() - this.translateY) / this.scale;
        int action = motionEvent.getAction();
        if (action == 0) {
            PenItem penItem = new PenItem();
            this.currentItem = penItem;
            penItem.start(x5, y5);
            this.paths.add(this.currentItem.getPath());
            this.gcodePaths.add(this.currentItem.getGcodePath());
        } else if (action == 1) {
            this.currentItem.end();
            this.currentItem = null;
        } else if (action == 2) {
            this.currentItem.move(x5, y5);
        }
        draw();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i5) {
        this.backgroundColor = i5;
        draw();
    }

    public void setCharValue(String str) {
        this.charValue = str;
        draw();
    }

    public void setFont(String str) {
        if (str == null) {
            this.font = null;
        } else {
            try {
                this.font = Typeface.createFromFile(str);
            } catch (Exception unused) {
            }
        }
        draw();
    }

    public void setPath(com.kvenjoy.drawsoft.lib.font.j jVar) {
        clear();
        jVar.s(getMeasuredWidth() / 2.0f, this.baseLine);
        this.gcodePaths.add(jVar);
        this.paths.add(Utils.toPath2D(jVar, null));
        draw();
    }

    public void setReferBackground(Bitmap bitmap) {
        Bitmap bitmap2 = this.background;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.background = bitmap;
        if (bitmap != null) {
            this.backgroundMatrix = new Matrix();
            float fMin = Math.min(this.height / bitmap.getHeight(), this.width / bitmap.getWidth());
            this.backgroundMatrix.preScale(fMin, fMin);
            this.backgroundMatrix.postTranslate((this.width - (bitmap.getWidth() * fMin)) / 2.0f, (this.height - (bitmap.getHeight() * fMin)) / 2.0f);
        }
        draw();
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

    public void toggleCharVisible() {
        this.charVisible = !this.charVisible;
        draw();
    }

    public void undo() {
        if (this.paths.isEmpty()) {
            return;
        }
        this.paths.remove(r0.size() - 1);
        this.gcodePaths.remove(r0.size() - 1);
        draw();
    }
}
