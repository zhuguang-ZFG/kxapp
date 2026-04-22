package com.kvenjoy.kdraw.antrace.Objects;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.kvenjoy.kdraw.antrace.Objects.ImageInteraction;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PerspectiveInteraction extends ImageInteraction {
    private PointF m_leftBottom;
    private PointF m_leftTop;
    private PointF m_rightBottom;
    private PointF m_rightTop;

    public PerspectiveInteraction(ImageView imageView) {
        super(imageView);
        this.m_leftTop = new PointF();
        this.m_rightTop = new PointF();
        this.m_leftBottom = new PointF();
        this.m_rightBottom = new PointF();
    }

    private PointF getLeftBottom() {
        return toBitmap(this.m_leftBottom);
    }

    private PointF getLeftTop() {
        return toBitmap(this.m_leftTop);
    }

    private PointF getRightBottom() {
        return toBitmap(this.m_rightBottom);
    }

    private PointF getRightTop() {
        return toBitmap(this.m_rightTop);
    }

    private ImageInteraction.HitTestResult hitTest(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        PointF pointF = this.m_leftTop;
        float f = ImageInteraction.HitRadius;
        if (generateRect(pointF, f, f).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.TopLeft;
        }
        PointF pointF2 = this.m_rightBottom;
        float f5 = ImageInteraction.HitRadius;
        if (generateRect(pointF2, f5, f5).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.BottomRight;
        }
        PointF pointF3 = this.m_leftBottom;
        float f6 = ImageInteraction.HitRadius;
        if (generateRect(pointF3, f6, f6).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.BottomLeft;
        }
        PointF pointF4 = this.m_rightTop;
        float f7 = ImageInteraction.HitRadius;
        return generateRect(pointF4, f7, f7).contains(x5, y5) ? ImageInteraction.HitTestResult.TopRight : ImageInteraction.HitTestResult.Outside;
    }

    private void restrictSelection(ImageInteraction.HitTestResult hitTestResult) {
        RectF imageRect = getImageRect();
        if (hitTestResult == ImageInteraction.HitTestResult.TopLeft) {
            this.m_leftTop = correctPoint(imageRect, this.m_leftTop);
        }
        if (hitTestResult == ImageInteraction.HitTestResult.TopRight) {
            this.m_rightTop = correctPoint(imageRect, this.m_rightTop);
        }
        if (hitTestResult == ImageInteraction.HitTestResult.BottomRight) {
            this.m_rightBottom = correctPoint(imageRect, this.m_rightBottom);
        }
        if (hitTestResult == ImageInteraction.HitTestResult.BottomLeft) {
            this.m_leftBottom = correctPoint(imageRect, this.m_leftBottom);
        }
    }

    @Override // com.kvenjoy.kdraw.antrace.Objects.ImageInteraction
    public void draw(Canvas canvas) {
        if (this.m_isCropping) {
            PointF pointF = this.m_leftTop;
            float f = pointF.x;
            float f5 = pointF.y;
            PointF pointF2 = this.m_rightTop;
            float f6 = pointF2.x;
            float f7 = pointF2.y;
            PointF pointF3 = this.m_rightBottom;
            float f8 = pointF3.x;
            float f9 = pointF3.y;
            PointF pointF4 = this.m_leftBottom;
            float f10 = pointF4.x;
            float f11 = pointF4.y;
            this.m_paint.setColor(Color.argb(255, 255, 255, 0));
            this.m_paint.setStyle(Paint.Style.STROKE);
            this.m_paint.setStrokeWidth(2.0f);
            this.m_paint.setAntiAlias(true);
            canvas.drawLines(new float[]{f, f5, f6, f7, f6, f7, f8, f9, f8, f9, f10, f11, f10, f11, f, f5}, this.m_paint);
            PointF pointF5 = this.m_leftTop;
            canvas.drawCircle(pointF5.x, pointF5.y, 8.0f, this.m_paint);
            PointF pointF6 = this.m_rightTop;
            canvas.drawCircle(pointF6.x, pointF6.y, 8.0f, this.m_paint);
            PointF pointF7 = this.m_rightBottom;
            canvas.drawCircle(pointF7.x, pointF7.y, 8.0f, this.m_paint);
            PointF pointF8 = this.m_leftBottom;
            canvas.drawCircle(pointF8.x, pointF8.y, 8.0f, this.m_paint);
        }
    }

    @Override // com.kvenjoy.kdraw.antrace.Objects.ImageInteraction
    public Bitmap getCroppedBitmap() {
        Matrix matrix = new Matrix();
        float fDistance = distance(getLeftBottom(), getRightBottom());
        float fDistance2 = distance(getRightTop(), getLeftTop());
        float fDistance3 = distance(getLeftBottom(), getLeftTop());
        float fDistance4 = distance(getRightTop(), getRightBottom());
        float fMax = Math.max(fDistance, fDistance2);
        float fMax2 = Math.max(fDistance3, fDistance4);
        float[] fArr = {0.0f, 0.0f, fMax, 0.0f, fMax, fMax2, 0.0f, fMax2};
        float[] fArr2 = {getLeftTop().x, getLeftTop().y, getRightTop().x, getRightTop().y, getRightBottom().x, getRightBottom().y, getLeftBottom().x, getLeftBottom().y};
        float f = fArr2[0];
        float f5 = fArr2[1];
        float f6 = f;
        float f7 = f5;
        for (int i5 = 0; i5 < 4; i5++) {
            int i6 = i5 * 2;
            float f8 = fArr2[i6];
            if (f8 > f) {
                f = f8;
            }
            if (f8 < f6) {
                f6 = f8;
            }
            float f9 = fArr2[i6 + 1];
            if (f9 < f7) {
                f7 = f9;
            }
            if (f9 > f5) {
                f5 = f9;
            }
        }
        Bitmap bitmapCreateBitmap = null;
        try {
            float f10 = f7;
            float f11 = f6;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.m_bitmap, (int) f6, (int) f7, (int) (f - f6), (int) (f5 - f7), matrix, true);
            matrix.setPolyToPoly(new float[]{getLeftTop().x - f11, getLeftTop().y - f10, getRightTop().x - f11, getRightTop().y - f10, getRightBottom().x - f11, getRightBottom().y - f10, getLeftBottom().x - f11, getLeftBottom().y - f10}, 0, fArr, 0, 4);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight(), matrix, true);
            float[] fArr3 = new float[8];
            matrix.mapPoints(fArr3, new float[]{0.0f, 0.0f, bitmapCreateBitmap.getWidth(), 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), 0.0f, bitmapCreateBitmap.getHeight()});
            matrix.reset();
            float f12 = fArr3[0];
            float f13 = fArr3[1];
            for (int i7 = 1; i7 < 4; i7++) {
                int i8 = i7 * 2;
                float f14 = fArr3[i8];
                if (f12 > f14) {
                    f12 = f14;
                }
                float f15 = fArr3[i8 + 1];
                if (f13 > f15) {
                    f13 = f15;
                }
            }
            return Bitmap.createBitmap(bitmapCreateBitmap, ((int) f12) * (-1), ((int) f13) * (-1), (int) fMax, (int) fMax2, matrix, true);
        } catch (OutOfMemoryError unused) {
            return bitmapCreateBitmap;
        }
    }

    @Override // com.kvenjoy.kdraw.antrace.Objects.ImageInteraction
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                int iAbs = (int) Math.abs(motionEvent.getX() - this.m_start.x);
                int iAbs2 = (int) Math.abs(motionEvent.getY() - this.m_start.y);
                if (iAbs < 8 && iAbs2 < 8) {
                    this.m_imageView.performClick();
                }
            } else if (action != 2) {
                if (action == 6) {
                }
            } else if (this.m_mode == 5) {
                if (this.m_hitTest == ImageInteraction.HitTestResult.TopLeft) {
                    PointF pointF = this.m_leftTop;
                    pointF.x = (motionEvent.getX() - this.m_last.x) + pointF.x;
                    PointF pointF2 = this.m_leftTop;
                    pointF2.y = (motionEvent.getY() - this.m_last.y) + pointF2.y;
                }
                if (this.m_hitTest == ImageInteraction.HitTestResult.TopRight) {
                    PointF pointF3 = this.m_rightTop;
                    pointF3.x = (motionEvent.getX() - this.m_last.x) + pointF3.x;
                    PointF pointF4 = this.m_rightTop;
                    pointF4.y = (motionEvent.getY() - this.m_last.y) + pointF4.y;
                }
                if (this.m_hitTest == ImageInteraction.HitTestResult.BottomLeft) {
                    PointF pointF5 = this.m_leftBottom;
                    pointF5.x = (motionEvent.getX() - this.m_last.x) + pointF5.x;
                    PointF pointF6 = this.m_leftBottom;
                    pointF6.y = (motionEvent.getY() - this.m_last.y) + pointF6.y;
                }
                if (this.m_hitTest == ImageInteraction.HitTestResult.BottomRight) {
                    PointF pointF7 = this.m_rightBottom;
                    pointF7.x = (motionEvent.getX() - this.m_last.x) + pointF7.x;
                    PointF pointF8 = this.m_rightBottom;
                    pointF8.y = (motionEvent.getY() - this.m_last.y) + pointF8.y;
                }
                restrictSelection(this.m_hitTest);
                this.m_last.set(motionEvent.getX(), motionEvent.getY());
            }
            this.m_mode = 0;
            this.m_hitTest = ImageInteraction.HitTestResult.None;
        } else {
            this.m_start.set(motionEvent.getX(), motionEvent.getY());
            this.m_last.set(motionEvent.getX(), motionEvent.getY());
            ImageInteraction.HitTestResult hitTestResultHitTest = hitTest(motionEvent);
            this.m_hitTest = hitTestResultHitTest;
            if (hitTestResultHitTest != ImageInteraction.HitTestResult.Outside) {
                this.m_mode = 5;
            }
        }
        this.m_imageView.invalidate();
        return true;
    }

    @Override // com.kvenjoy.kdraw.antrace.Objects.ImageInteraction
    public void startCrop() {
        this.m_isCropping = true;
        float width = this.m_bitmap.getWidth();
        float height = this.m_bitmap.getHeight();
        float f = width / 8.0f;
        float f5 = height / 8.0f;
        this.m_leftTop = toScreen(new PointF(f, f5));
        float f6 = height - f5;
        this.m_leftBottom = toScreen(new PointF(f, f6));
        float f7 = width - f;
        this.m_rightBottom = toScreen(new PointF(f7, f6));
        this.m_rightTop = toScreen(new PointF(f7, f5));
        this.m_imageView.invalidate();
    }
}
