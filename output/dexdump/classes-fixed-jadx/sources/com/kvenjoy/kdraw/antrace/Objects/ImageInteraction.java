package com.kvenjoy.kdraw.antrace.Objects;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.b;
import com.kvenjoy.kdraw.antrace.Utils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class ImageInteraction {
    protected static final int DRAG = 1;
    protected static final int DRAG_SELECTION = 5;
    protected static float HitRadius = 40.0f;
    protected static final float MinSize = 80.0f;
    protected static final int NONE = 0;
    protected static final int ZOOM = 2;
    protected static final int ZOOM_SELECTION = 4;
    protected ImageView m_imageView;
    protected Matrix m_imageToScreen = new Matrix();
    protected Matrix m_screenToImage = new Matrix();
    protected Bitmap m_bitmap = null;
    protected Paint m_paint = new Paint();
    protected int m_mode = 0;
    protected HitTestResult m_hitTest = HitTestResult.None;
    protected PointF m_start = new PointF();
    protected PointF m_last = new PointF();
    protected boolean m_isCropping = false;

    public enum HitTestResult {
        Top,
        Bottom,
        Left,
        Right,
        TopLeft,
        TopRight,
        BottomLeft,
        BottomRight,
        Inside,
        Outside,
        None
    }

    public ImageInteraction(ImageView imageView) {
        this.m_imageView = imageView;
        HitRadius = Utils.getDPI(imageView.getContext()) / 7.0f;
    }

    public float calculateScale() {
        return calculateScale(this.m_bitmap.getWidth(), this.m_bitmap.getHeight());
    }

    public float calculateScale(double d5, double d6) {
        return (float) Math.min(((double) this.m_imageView.getWidth()) / d5, ((double) this.m_imageView.getHeight()) / d6);
    }

    public PointF correctPoint(RectF rectF, PointF pointF) {
        if (rectF.contains(pointF.x, pointF.y)) {
            return pointF;
        }
        float f = pointF.x;
        float f5 = pointF.y;
        float f6 = rectF.top;
        if (f5 >= f6) {
            f6 = f5;
        }
        float f7 = rectF.bottom;
        if (f5 > f7) {
            f6 = f7;
        }
        float f8 = rectF.left;
        if (f >= f8) {
            f8 = f;
        }
        float f9 = rectF.right;
        if (f > f9) {
            f8 = f9;
        }
        return new PointF(f8, f6);
    }

    public float distance(PointF pointF, PointF pointF2) {
        float f = pointF2.y;
        float f5 = pointF.y;
        float f6 = (f - f5) * (f - f5);
        float f7 = pointF2.x;
        float f8 = pointF.x;
        return (float) Math.sqrt(b.g(f7, f8, f7 - f8, f6));
    }

    public abstract void draw(Canvas canvas);

    public void endCrop() {
        this.m_isCropping = false;
        this.m_imageView.invalidate();
    }

    public RectF generateRect(PointF pointF, float f, float f5) {
        float f6 = pointF.x;
        float f7 = f / 2.0f;
        float f8 = pointF.y;
        float f9 = f5 / 2.0f;
        return new RectF(f6 - f7, f8 - f9, f6 + f7, f8 + f9);
    }

    public abstract Bitmap getCroppedBitmap();

    public RectF getImageRect() {
        float[] fArr = new float[4];
        this.m_imageToScreen.mapPoints(fArr, new float[]{0.0f, 0.0f, this.m_bitmap.getWidth(), this.m_bitmap.getHeight()});
        return new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public void init() {
        this.m_imageToScreen.setTranslate(1.0f, 1.0f);
        this.m_imageView.setImageMatrix(this.m_imageToScreen);
        this.m_imageView.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public abstract boolean onTouch(View view, MotionEvent motionEvent);

    public void resetImagePosition() {
        this.m_imageToScreen.reset();
        this.m_imageToScreen.postTranslate((-this.m_bitmap.getWidth()) / 2.0f, (-this.m_bitmap.getHeight()) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        this.m_imageToScreen.postConcat(matrix);
        this.m_imageToScreen.postRotate(0.0f);
        double width = this.m_bitmap.getWidth();
        double height = this.m_bitmap.getHeight();
        this.m_imageToScreen.postTranslate(((float) width) / 2.0f, ((float) height) / 2.0f);
        float fCalculateScale = calculateScale();
        this.m_imageToScreen.postScale(fCalculateScale, fCalculateScale);
        double d5 = fCalculateScale;
        this.m_imageToScreen.postTranslate((this.m_imageView.getWidth() - ((float) (width * d5))) / 2.0f, (this.m_imageView.getHeight() - ((float) (height * d5))) / 2.0f);
        Matrix matrix2 = new Matrix();
        if (this.m_imageToScreen.invert(matrix2)) {
            this.m_screenToImage.set(matrix2);
        }
        this.m_imageView.setImageMatrix(this.m_imageToScreen);
    }

    public void setBitmap(Bitmap bitmap) {
        this.m_bitmap = bitmap;
        resetImagePosition();
    }

    public abstract void startCrop();

    public PointF toBitmap(PointF pointF) {
        float[] fArr = {pointF.x, pointF.y};
        float[] fArr2 = new float[2];
        this.m_screenToImage.mapPoints(fArr2, fArr);
        return new PointF(fArr2[0], fArr2[1]);
    }

    public PointF toScreen(PointF pointF) {
        float[] fArr = {pointF.x, pointF.y};
        float[] fArr2 = new float[2];
        this.m_imageToScreen.mapPoints(fArr2, fArr);
        return new PointF(fArr2[0], fArr2[1]);
    }
}
