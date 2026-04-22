package com.kvenjoy.kdraw.svg.text;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.kvenjoy.kdraw.svg.SVG;
import java.util.List;
import o2.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class ImageTextCreater implements TextCreater {
    protected int imageHeight;
    protected int imageWidth;
    protected int[] pixels;
    protected float scale = 1.0f;
    private final int FONT_SIZE = 100;

    @Override // com.kvenjoy.kdraw.svg.text.TextCreater
    public final /* synthetic */ void applyAnchor(List list, SVG.Style.TextAnchor textAnchor) {
        a.a(this, list, textAnchor);
    }

    @Override // com.kvenjoy.kdraw.svg.text.TextCreater
    public final /* synthetic */ void endText() {
        a.b(this);
    }

    @Override // com.kvenjoy.kdraw.svg.text.TextCreater
    public final /* synthetic */ void startText(String str, float f, b bVar) {
        a.c(this, str, f, bVar);
    }

    public Bitmap toImage(String str, float f, String str2, int i5) {
        this.scale = 100.0f / f;
        Paint paint = new Paint();
        paint.setTypeface(Typeface.create(str2, i5));
        paint.setTextSize(100.0f);
        this.imageWidth = (int) paint.measureText(str);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        int i6 = (int) (fontMetrics.bottom - fontMetrics.top);
        this.imageHeight = i6;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.imageWidth + 10, i6 + 10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), paint);
        paint.setColor(-16777216);
        canvas.drawText(str, 0.0f, (-fontMetrics.ascent) + 2.0f, paint);
        return bitmapCreateBitmap;
    }
}
