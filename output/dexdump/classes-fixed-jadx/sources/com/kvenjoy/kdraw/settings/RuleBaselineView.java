package com.kvenjoy.kdraw.settings;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import o2.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class RuleBaselineView extends View {
    private float ampLength;
    private final Paint paint;
    private final Path path;

    public RuleBaselineView(Context context) {
        this(context, null);
    }

    public RuleBaselineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RuleBaselineView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.paint = new Paint();
        this.path = new Path();
    }

    @Override // android.view.View
    public void onSizeChanged(int i5, int i6, int i7, int i8) {
    }

    public void setValues(float f) {
        this.ampLength = f;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.paint.setColor(Color.parseColor("#ff0099cc"));
        this.paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.paint);
        float height = getHeight() * 0.5f;
        this.paint.setColor(-16777216);
        this.paint.setStrokeWidth(com.kvenjoy.drawsoft.lib.font.f.m(0.2f));
        canvas.drawLine(0.0f, height, getWidth(), height, this.paint);
        float fM = com.kvenjoy.drawsoft.lib.font.f.m(2.0f);
        this.path.reset();
        for (int i5 = 0; i5 < getWidth(); i5++) {
            float f = i5;
            float width = (f / getWidth()) * this.ampLength;
            o2.h hVar = o2.d.f4101a;
            float height2 = ((getHeight() * 0.5f) - fM) * d.a.f4102a[((int) (width * 45.511112f)) & 16383];
            Path path = this.path;
            float f5 = height2 + height;
            if (i5 == 0) {
                path.moveTo(f, f5);
            } else {
                path.lineTo(f, f5);
            }
        }
        this.paint.setStrokeWidth(com.kvenjoy.drawsoft.lib.font.f.m(0.2f));
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setColor(-65536);
        canvas.drawPath(this.path, this.paint);
        this.paint.setColor(-1);
        this.paint.setTextSize(fM);
        this.paint.setStrokeWidth(1.0f);
        canvas.drawTextOnPath("文字文字文字文字文字文字文字文字文字文字", this.path, 0.0f, 0.0f, this.paint);
    }
}
