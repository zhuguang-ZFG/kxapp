package com.kvenjoy.kdraw.draw;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.Utils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PathView extends View {
    private static final int LINE_WIDTH = 3;
    private int bgColor;
    private Bitmap bitmap;
    private float fontSize;
    private Path gPath;
    private final Matrix matrix;
    private final Paint paint;
    private j path;

    public PathView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.matrix = new Matrix();
        this.bgColor = -1;
        this.paint = new Paint();
    }

    public void clear() {
        if (this.bitmap != null) {
            this.bitmap = null;
        }
        if (this.path != null) {
            this.path = null;
            this.gPath = null;
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.paint.setStrokeWidth(3.0f);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.paint.setColor(this.bgColor);
        float f = measuredWidth;
        float f5 = measuredHeight;
        canvas.drawRect(0.0f, 0.0f, f, f5, this.paint);
        j jVar = this.path;
        if (jVar == null) {
            if (this.bitmap != null) {
                this.matrix.setScale(getWidth() / this.bitmap.getWidth(), getHeight() / this.bitmap.getHeight());
                canvas.drawBitmap(this.bitmap, this.matrix, this.paint);
                return;
            }
            return;
        }
        if (this.gPath == null) {
            try {
                this.gPath = Utils.toPath2D(jVar, null, (f - 20.0f) / this.fontSize, f / 2.0f, (f5 / 4.0f) * 3.0f);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return;
            }
        }
        this.paint.setStrokeWidth(3.0f);
        this.paint.setColor(-16777216);
        this.paint.setStyle(Paint.Style.STROKE);
        canvas.drawPath(this.gPath, this.paint);
    }

    public void setBgColor(int i5) {
        this.bgColor = i5;
        invalidate();
    }

    public void setImage(Bitmap bitmap) {
        this.bitmap = bitmap;
        invalidate();
    }

    public void setPath(j jVar, int i5) {
        this.path = jVar;
        this.fontSize = i5;
        this.gPath = null;
        invalidate();
    }
}
