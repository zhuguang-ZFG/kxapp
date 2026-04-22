package com.kvenjoy.kdraw.machine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ControllerView extends View {
    private Button button;
    private final Path centerPath;
    private Region centerRegion;
    private ClickListener clickListener;
    private final Path downPath;
    private Region downRegion;
    private final Path leftPath;
    private Region leftRegion;
    private boolean mDisable;
    private final Paint mPaint;
    private final Path rightPath;
    private Region rightRegion;
    private Region selectedRegion;
    private final Rect textBounds;
    private final Path upPath;
    private Region upRegion;

    public enum Button {
        Left,
        Right,
        Top,
        Bottom,
        Center
    }

    public interface ClickListener {
        void onClick(Button button);
    }

    public ControllerView(Context context) {
        this(context, null);
    }

    public ControllerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.centerPath = new Path();
        this.rightPath = new Path();
        this.downPath = new Path();
        this.leftPath = new Path();
        this.upPath = new Path();
        this.textBounds = new Rect();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(4.0f);
    }

    private float getOffsetAngle(float f, float f5, float f6, float f7) {
        float f8 = (180.0f - f) + f5;
        return (180.0f - f8) - ((float) (Math.asin((Math.sin((((double) f8) * 3.141592653589793d) / 180.0d) / ((double) f7)) * ((double) f6)) * 57.29577951308232d));
    }

    public void destroy() {
        this.clickListener = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.save();
        int i5 = this.mDisable ? -3355444 : -16737844;
        this.mPaint.setColor(this.selectedRegion == this.centerRegion ? -2256511 : i5);
        canvas.drawPath(this.centerPath, this.mPaint);
        this.mPaint.setColor(this.selectedRegion == this.rightRegion ? -2256511 : i5);
        canvas.drawPath(this.rightPath, this.mPaint);
        this.mPaint.setColor(this.selectedRegion == this.downRegion ? -2256511 : i5);
        canvas.drawPath(this.downPath, this.mPaint);
        this.mPaint.setColor(this.selectedRegion == this.leftRegion ? -2256511 : i5);
        canvas.drawPath(this.leftPath, this.mPaint);
        Paint paint = this.mPaint;
        if (this.selectedRegion == this.upRegion) {
            i5 = -2256511;
        }
        paint.setColor(i5);
        canvas.drawPath(this.upPath, this.mPaint);
        this.mPaint.setTextSize(com.kvenjoy.drawsoft.lib.font.f.m(3.0f));
        this.mPaint.setColor(-1);
        String string = getResources().getString(R.string.set_as_zero);
        this.mPaint.getTextBounds(string, 0, string.length(), this.textBounds);
        Rect rect = this.textBounds;
        canvas.drawText(string, (-this.textBounds.width()) / 2.0f, (rect.height() / 2.0f) + (-rect.bottom), this.mPaint);
        Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        canvas.restore();
        canvas.save();
        Rect bounds = this.rightRegion.getBounds();
        String string2 = getResources().getString(R.string.x_add);
        this.mPaint.getTextBounds(string2, 0, string2.length(), this.textBounds);
        float fWidth = ((bounds.width() - this.textBounds.width()) / 2.0f) + bounds.left;
        float f = bounds.top;
        float fHeight = bounds.height() - fontMetrics.bottom;
        float f5 = fontMetrics.top;
        canvas.drawText(string2, fWidth, (((fHeight + f5) / 2.0f) + f) - f5, this.mPaint);
        canvas.restore();
        canvas.save();
        Rect bounds2 = this.leftRegion.getBounds();
        String string3 = getResources().getString(R.string.x_sub);
        this.mPaint.getTextBounds(string3, 0, string3.length(), this.textBounds);
        float fWidth2 = ((bounds2.width() - this.textBounds.width()) / 2.0f) + bounds2.left;
        float f6 = bounds2.top;
        float fHeight2 = bounds2.height() - fontMetrics.bottom;
        float f7 = fontMetrics.top;
        canvas.drawText(string3, fWidth2, (((fHeight2 + f7) / 2.0f) + f6) - f7, this.mPaint);
        canvas.restore();
        canvas.save();
        Rect bounds3 = this.upRegion.getBounds();
        String string4 = getResources().getString(R.string.y_add);
        this.mPaint.getTextBounds(string4, 0, string4.length(), this.textBounds);
        float fWidth3 = ((bounds3.width() - this.textBounds.width()) / 2.0f) + bounds3.left;
        float f8 = bounds3.top;
        float fHeight3 = bounds3.height() - fontMetrics.bottom;
        float f9 = fontMetrics.top;
        canvas.drawText(string4, fWidth3, (((fHeight3 + f9) / 2.0f) + f8) - f9, this.mPaint);
        canvas.restore();
        canvas.save();
        Rect bounds4 = this.downRegion.getBounds();
        String string5 = getResources().getString(R.string.y_sub);
        this.mPaint.getTextBounds(string5, 0, string5.length(), this.textBounds);
        float fWidth4 = ((bounds4.width() - this.textBounds.width()) / 2.0f) + bounds4.left;
        float f10 = bounds4.top;
        float fHeight4 = bounds4.height() - fontMetrics.bottom;
        float f11 = fontMetrics.top;
        canvas.drawText(string5, fWidth4, (((fHeight4 + f11) / 2.0f) + f10) - f11, this.mPaint);
    }

    @Override // android.view.View
    public void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        float fMin = Math.min(i5, i6);
        this.centerPath.reset();
        float f = fMin / 4.0f;
        this.centerPath.addCircle(0.0f, 0.0f, f - (0.05f * fMin), Path.Direction.CW);
        float f5 = (-fMin) / 2.0f;
        float f6 = fMin / 2.0f;
        RectF rectF = new RectF(f5, f5, f6, f6);
        float f7 = -f;
        RectF rectF2 = new RectF(f7, f7, f, f);
        float offsetAngle = getOffsetAngle(10.0f, 0.0f, f, f6);
        this.rightPath.reset();
        float f8 = offsetAngle + 80.0f;
        this.rightPath.addArc(rectF, -40.0f, f8);
        this.rightPath.arcTo(rectF2, 40.0f, -80.0f);
        this.rightPath.close();
        this.downPath.reset();
        this.downPath.addArc(rectF, 50.0f, f8);
        this.downPath.arcTo(rectF2, 130.0f, -80.0f);
        this.downPath.close();
        this.leftPath.reset();
        this.leftPath.addArc(rectF, 140.0f, f8);
        this.leftPath.arcTo(rectF2, 220.0f, -80.0f);
        this.leftPath.close();
        this.upPath.reset();
        this.upPath.addArc(rectF, 230.0f, f8);
        this.upPath.arcTo(rectF2, 310.0f, -80.0f);
        this.upPath.close();
        Region region = new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        Region region2 = new Region();
        this.centerRegion = region2;
        region2.setPath(this.centerPath, region);
        Region region3 = new Region();
        this.leftRegion = region3;
        region3.setPath(this.leftPath, region);
        Region region4 = new Region();
        this.upRegion = region4;
        region4.setPath(this.upPath, region);
        Region region5 = new Region();
        this.downRegion = region5;
        region5.setPath(this.downPath, region);
        Region region6 = new Region();
        this.rightRegion = region6;
        region6.setPath(this.rightPath, region);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Button button;
        Button button2;
        if (this.mDisable) {
            return true;
        }
        int x5 = ((int) motionEvent.getX()) - (getWidth() / 2);
        int y5 = ((int) motionEvent.getY()) - (getHeight() / 2);
        int action = motionEvent.getAction();
        Region region = null;
        if (action == 0) {
            this.button = null;
            if (this.centerRegion.contains(x5, y5)) {
                region = this.centerRegion;
                button = Button.Center;
            } else if (this.upRegion.contains(x5, y5)) {
                region = this.upRegion;
                button = Button.Top;
            } else if (this.leftRegion.contains(x5, y5)) {
                region = this.leftRegion;
                button = Button.Left;
            } else if (this.rightRegion.contains(x5, y5)) {
                region = this.rightRegion;
                button = Button.Right;
            } else if (this.downRegion.contains(x5, y5)) {
                region = this.downRegion;
                button = Button.Bottom;
            }
            this.button = button;
        } else if (action == 1) {
            ClickListener clickListener = this.clickListener;
            if (clickListener != null && (button2 = this.button) != null) {
                clickListener.onClick(button2);
            }
        } else if (action == 2) {
        }
        if (region != this.selectedRegion) {
            this.selectedRegion = region;
            invalidate();
        }
        return true;
    }

    public void setClickListener(ClickListener clickListener) {
        this.clickListener = clickListener;
    }

    public void setDisable(boolean z5) {
        if (this.mDisable == z5) {
            return;
        }
        this.mDisable = z5;
        this.selectedRegion = null;
        invalidate();
    }
}
