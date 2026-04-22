package com.kvenjoy.kdraw.antrace.Objects;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.kvenjoy.kdraw.antrace.Objects.ImageInteraction;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class RegularInteraction extends ImageInteraction {
    private PointF m_leftTop;
    private PointF m_size;

    public RegularInteraction(ImageView imageView) {
        super(imageView);
        this.m_leftTop = new PointF(0.0f, 0.0f);
        this.m_size = new PointF(0.0f, 0.0f);
    }

    private void adjustSelection(boolean z5) {
        restrictToRect(0.0f, 0.0f, this.m_imageView.getWidth(), this.m_imageView.getHeight(), true);
        float[] fArr = {0.0f, 0.0f};
        float[] fArr2 = {0.0f, 0.0f};
        float[] fArr3 = new float[2];
        float[] fArr4 = new float[2];
        if (this.m_bitmap != null) {
            fArr2[0] = r4.getWidth();
            fArr2[1] = r4.getHeight();
        }
        this.m_imageToScreen.mapPoints(fArr3, fArr);
        this.m_imageToScreen.mapPoints(fArr4, fArr2);
        restrictToRect(fArr3[0], fArr3[1], fArr4[0], fArr4[1], z5);
    }

    private void dragBottom(PointF pointF, RectF rectF) {
        if (Math.abs(pointF.y - this.m_last.y) < 0.001d) {
            return;
        }
        this.m_size.y += restrictBottom(pointF.y - this.m_last.y, rectF);
    }

    private void dragBottomLeft(PointF pointF, RectF rectF) {
        dragBottom(pointF, rectF);
        dragLeft(pointF, rectF);
    }

    private void dragBottomRight(PointF pointF, RectF rectF) {
        dragBottom(pointF, rectF);
        dragRight(pointF, rectF);
    }

    private void dragLeft(PointF pointF, RectF rectF) {
        if (Math.abs(pointF.x - this.m_last.x) < 0.001d) {
            return;
        }
        float fRestrictLeft = restrictLeft(pointF.x - this.m_last.x, rectF);
        this.m_leftTop.x += fRestrictLeft;
        this.m_size.x -= fRestrictLeft;
    }

    private void dragRight(PointF pointF, RectF rectF) {
        if (Math.abs(pointF.x - this.m_last.x) < 0.001d) {
            return;
        }
        this.m_size.x += restrictRight(pointF.x - this.m_last.x, rectF);
    }

    private void dragSelection(MotionEvent motionEvent) {
        float x5 = motionEvent.getX() - this.m_last.x;
        float y5 = motionEvent.getY() - this.m_last.y;
        PointF pointF = this.m_leftTop;
        pointF.x += x5;
        pointF.y += y5;
    }

    private void dragTop(PointF pointF, RectF rectF) {
        if (Math.abs(pointF.y - this.m_last.y) < 0.001d) {
            return;
        }
        float fRestrictTop = restrictTop(pointF.y - this.m_last.y, rectF);
        this.m_leftTop.y += fRestrictTop;
        this.m_size.y -= fRestrictTop;
    }

    private void dragTopLeft(PointF pointF, RectF rectF) {
        dragTop(pointF, rectF);
        dragLeft(pointF, rectF);
    }

    private void dragTopRight(PointF pointF, RectF rectF) {
        dragTop(pointF, rectF);
        dragRight(pointF, rectF);
    }

    private ImageInteraction.HitTestResult hitTest(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        PointF pointF = this.m_leftTop;
        float f = ImageInteraction.HitRadius;
        if (generateRect(pointF, f, f).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.TopLeft;
        }
        PointF pointF2 = this.m_leftTop;
        float f5 = pointF2.x;
        PointF pointF3 = this.m_size;
        PointF pointF4 = new PointF(f5 + pointF3.x, pointF2.y + pointF3.y);
        float f6 = ImageInteraction.HitRadius;
        if (generateRect(pointF4, f6, f6).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.BottomRight;
        }
        PointF pointF5 = this.m_leftTop;
        PointF pointF6 = new PointF(pointF5.x, pointF5.y + this.m_size.y);
        float f7 = ImageInteraction.HitRadius;
        if (generateRect(pointF6, f7, f7).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.BottomLeft;
        }
        PointF pointF7 = this.m_leftTop;
        PointF pointF8 = new PointF(pointF7.x + this.m_size.x, pointF7.y);
        float f8 = ImageInteraction.HitRadius;
        if (generateRect(pointF8, f8, f8).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.TopRight;
        }
        PointF pointF9 = this.m_leftTop;
        if (generateRect(new PointF((this.m_size.x / 2.0f) + pointF9.x, pointF9.y), this.m_size.x, ImageInteraction.HitRadius).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.Top;
        }
        PointF pointF10 = this.m_leftTop;
        if (generateRect(new PointF(pointF10.x, (this.m_size.y / 2.0f) + pointF10.y), ImageInteraction.HitRadius, this.m_size.y).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.Left;
        }
        PointF pointF11 = this.m_leftTop;
        float f9 = pointF11.x;
        PointF pointF12 = this.m_size;
        if (generateRect(new PointF(f9 + pointF12.x, (pointF12.y / 2.0f) + pointF11.y), ImageInteraction.HitRadius, this.m_size.y).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.Right;
        }
        PointF pointF13 = this.m_leftTop;
        float f10 = pointF13.x;
        PointF pointF14 = this.m_size;
        if (generateRect(new PointF((pointF14.x / 2.0f) + f10, pointF13.y + pointF14.y), this.m_size.x, ImageInteraction.HitRadius).contains(x5, y5)) {
            return ImageInteraction.HitTestResult.Bottom;
        }
        PointF pointF15 = this.m_leftTop;
        float f11 = pointF15.x;
        float f12 = pointF15.y;
        PointF pointF16 = this.m_size;
        return new RectF(f11, f12, pointF16.x + f11, pointF16.y + f12).contains(x5, y5) ? ImageInteraction.HitTestResult.Inside : ImageInteraction.HitTestResult.Outside;
    }

    private float restrictBottom(float f, RectF rectF) {
        float f5 = this.m_leftTop.y;
        float f6 = this.m_size.y;
        float f7 = f5 + f6 + f;
        float f8 = rectF.bottom;
        if (f7 > f8) {
            f += ((f8 - f6) - f5) - f;
        }
        return f6 + f < 80.0f ? 80.0f - f6 : f;
    }

    private float restrictLeft(float f, RectF rectF) {
        float f5 = this.m_leftTop.x;
        float f6 = f5 + f;
        float f7 = rectF.left;
        if (f6 < f7) {
            f += (f7 - f5) - f;
        }
        float f8 = this.m_size.x;
        return f8 - f < 80.0f ? f8 - 80.0f : f;
    }

    private float restrictRight(float f, RectF rectF) {
        float f5 = this.m_leftTop.x;
        float f6 = this.m_size.x;
        float f7 = f5 + f6 + f;
        float f8 = rectF.right;
        if (f7 > f8) {
            f += ((f8 - f6) - f5) - f;
        }
        return f6 + f < 80.0f ? 80.0f - f6 : f;
    }

    private void restrictToRect(float f, float f5, float f6, float f7, boolean z5) {
        PointF pointF = this.m_leftTop;
        if (pointF.x < f) {
            pointF.x = f;
        }
        if (pointF.y < f5) {
            pointF.y = f5;
        }
        float f8 = pointF.y;
        PointF pointF2 = this.m_size;
        float f9 = pointF2.y;
        if (f8 + f9 > f7) {
            if (z5) {
                pointF.y = f7 - f9;
            } else {
                pointF2.y = f7 - f8;
            }
        }
        float f10 = pointF.x;
        float f11 = pointF2.x;
        if (f10 + f11 > f6) {
            if (z5) {
                pointF.x = f6 - f11;
            } else {
                pointF2.x = f6 - f10;
            }
        }
    }

    private float restrictTop(float f, RectF rectF) {
        float f5 = this.m_leftTop.y;
        float f6 = f5 + f;
        float f7 = rectF.top;
        if (f6 < f7) {
            f += (f7 - f5) - f;
        }
        float f8 = this.m_size.y;
        return f8 - f < 80.0f ? f8 - 80.0f : f;
    }

    @Override // com.kvenjoy.kdraw.antrace.Objects.ImageInteraction
    public void draw(Canvas canvas) {
        if (this.m_isCropping) {
            int iArgb = Color.argb(64, 0, 0, 0);
            Paint paint = new Paint();
            paint.setColor(iArgb);
            paint.setStyle(Paint.Style.FILL);
            int width = this.m_imageView.getWidth();
            int height = this.m_imageView.getHeight();
            PointF pointF = this.m_leftTop;
            float f = pointF.x;
            PointF pointF2 = this.m_size;
            float f5 = pointF.y;
            float[] fArr = {f + pointF2.x, pointF2.y + f5};
            float f6 = width;
            canvas.drawRect(0.0f, 0.0f, f6, f5, paint);
            float f7 = height;
            canvas.drawRect(0.0f, fArr[1], f6, f7, paint);
            PointF pointF3 = this.m_leftTop;
            canvas.drawRect(0.0f, pointF3.y, pointF3.x, fArr[1], paint);
            canvas.drawRect(fArr[0], this.m_leftTop.y, f7, fArr[1], paint);
            Paint paint2 = new Paint();
            paint2.setColor(Color.argb(255, 255, 255, 0));
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(2.0f);
            PointF pointF4 = this.m_leftTop;
            float f8 = pointF4.x;
            float f9 = pointF4.y;
            PointF pointF5 = this.m_size;
            canvas.drawRect(f8 + 1.0f, f9 + 1.0f, (f8 + pointF5.x) - 1.0f, (f9 + pointF5.y) - 1.0f, paint2);
        }
    }

    @Override // com.kvenjoy.kdraw.antrace.Objects.ImageInteraction
    public Bitmap getCroppedBitmap() {
        try {
            RectF imageSelection = getImageSelection(1.0f);
            Rect rect = new Rect(Math.round(imageSelection.left), Math.round(imageSelection.top), Math.round(imageSelection.right), Math.round(imageSelection.bottom));
            return Bitmap.createBitmap(this.m_bitmap, rect.left, rect.top, rect.width(), rect.height());
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    public RectF getImageSelection(float f) {
        PointF pointF = this.m_leftTop;
        float f5 = pointF.x;
        float f6 = pointF.y;
        float[] fArr = {f5, f6};
        PointF pointF2 = this.m_size;
        float[] fArr2 = {f5 + pointF2.x, f6 + pointF2.y};
        float[] fArr3 = new float[2];
        float[] fArr4 = new float[2];
        Matrix matrix = new Matrix();
        matrix.set(this.m_screenToImage);
        matrix.postScale(f, f);
        matrix.mapPoints(fArr3, fArr);
        matrix.mapPoints(fArr4, fArr2);
        return new RectF(fArr3[0], fArr3[1], fArr4[0], fArr4[1]);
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
                PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
                RectF imageRect = getImageRect();
                ImageInteraction.HitTestResult hitTestResult = this.m_hitTest;
                if (hitTestResult == ImageInteraction.HitTestResult.Inside) {
                    dragSelection(motionEvent);
                } else if (hitTestResult == ImageInteraction.HitTestResult.TopLeft) {
                    dragTopLeft(pointF, imageRect);
                } else if (hitTestResult == ImageInteraction.HitTestResult.TopRight) {
                    dragTopRight(pointF, imageRect);
                } else if (hitTestResult == ImageInteraction.HitTestResult.BottomLeft) {
                    dragBottomLeft(pointF, imageRect);
                } else if (hitTestResult == ImageInteraction.HitTestResult.BottomRight) {
                    dragBottomRight(pointF, imageRect);
                } else if (hitTestResult == ImageInteraction.HitTestResult.Left) {
                    dragLeft(pointF, imageRect);
                } else if (hitTestResult == ImageInteraction.HitTestResult.Top) {
                    dragTop(pointF, imageRect);
                } else if (hitTestResult == ImageInteraction.HitTestResult.Bottom) {
                    dragBottom(pointF, imageRect);
                } else if (hitTestResult == ImageInteraction.HitTestResult.Right) {
                    dragRight(pointF, imageRect);
                }
                adjustSelection(true);
                this.m_last.set(motionEvent.getX(), motionEvent.getY());
            }
            this.m_mode = 0;
            this.m_hitTest = ImageInteraction.HitTestResult.None;
        } else {
            this.m_hitTest = hitTest(motionEvent);
            this.m_start.set(motionEvent.getX(), motionEvent.getY());
            this.m_last.set(motionEvent.getX(), motionEvent.getY());
            if (this.m_hitTest != ImageInteraction.HitTestResult.Outside) {
                this.m_mode = 5;
            }
        }
        this.m_imageView.setImageMatrix(this.m_imageToScreen);
        this.m_imageView.invalidate();
        return true;
    }

    @Override // com.kvenjoy.kdraw.antrace.Objects.ImageInteraction
    public void startCrop() {
        RectF rectF = new RectF();
        rectF.left = this.m_bitmap.getWidth() / 8;
        rectF.top = this.m_bitmap.getHeight() / 8;
        rectF.right = (this.m_bitmap.getWidth() * 7) / 8;
        float height = (this.m_bitmap.getHeight() * 7) / 8;
        rectF.bottom = height;
        float[] fArr = {rectF.left, rectF.top};
        float[] fArr2 = {rectF.right, height};
        float[] fArr3 = new float[2];
        float[] fArr4 = new float[2];
        this.m_imageToScreen.mapPoints(fArr3, fArr);
        this.m_imageToScreen.mapPoints(fArr4, fArr2);
        this.m_leftTop = new PointF(fArr3[0], fArr3[1]);
        this.m_size = new PointF(fArr4[0] - fArr3[0], fArr4[1] - fArr3[1]);
        this.m_isCropping = true;
        this.m_imageView.invalidate();
    }
}
