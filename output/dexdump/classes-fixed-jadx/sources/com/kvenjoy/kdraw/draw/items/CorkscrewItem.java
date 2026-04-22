package com.kvenjoy.kdraw.draw.items;

import android.graphics.Matrix;
import com.kvenjoy.kdraw.AndroidMatrix;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CorkscrewItem extends Item {
    private float initRotate = Float.NaN;

    @Override // com.kvenjoy.kdraw.draw.items.Item
    public void move(float f, float f5) {
        super.move(f, f5);
        float fAtan2 = (float) Math.atan2(f5 - this.startY, f - this.startX);
        if (Float.isNaN(this.initRotate)) {
            this.initRotate = fAtan2;
        }
        this.path.reset();
        this.path.moveTo(this.startX, this.startY);
        this.gcodePath.o();
        this.gcodePath.l(this.startX, this.startY);
        float f6 = 0.0f;
        for (float f7 = 0.0f; f7 <= 18.849556f; f7 += 0.01f) {
            int i5 = (int) (f7 / 6.2831855f);
            float f8 = (f7 - (i5 * 6.2831855f)) / 6.2831855f;
            int i6 = 0;
            float f9 = 0.0f;
            while (i6 < i5) {
                i6++;
                f9 += i6 * 10.0f;
            }
            f6 = (f8 * 10.0f * (i5 + 1)) + f9;
            double d5 = f7;
            double d6 = f6;
            float fCos = ((float) (Math.cos(d5) * d6)) + this.startX;
            float fSin = ((float) (Math.sin(d5) * d6)) + this.startY;
            this.path.lineTo(fCos, fSin);
            this.gcodePath.k(fCos, fSin);
        }
        float f10 = f - this.startX;
        float f11 = f5 - this.startY;
        float fSqrt = (float) (Math.sqrt((f11 * f11) + (f10 * f10)) / ((double) f6));
        float f12 = (float) (((double) (fAtan2 - this.initRotate)) * 57.29577951308232d);
        Matrix matrix = new Matrix();
        matrix.postScale(fSqrt, fSqrt, this.startX, this.startY);
        matrix.postRotate(f12, this.startX, this.startY);
        this.path.transform(matrix);
        this.gcodePath.a(new AndroidMatrix(matrix));
    }
}
