package com.kvenjoy.kdraw.draw.items;

import android.graphics.Matrix;
import android.graphics.Path;
import com.kvenjoy.kdraw.AndroidMatrix;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PolygonItem extends Item {
    protected int edge;
    private float initRotate;
    private float stepAngle;

    public PolygonItem() {
        this(3);
    }

    public PolygonItem(int i5) {
        this.initRotate = Float.NaN;
        this.stepAngle = Float.NaN;
        this.edge = i5;
    }

    public float getVertexX(int i5, double d5) {
        return (float) ((Math.cos(this.stepAngle * i5) * d5) + ((double) this.startX));
    }

    public float getVertexY(int i5, double d5) {
        return (float) ((Math.sin(this.stepAngle * i5) * d5) + ((double) this.startY));
    }

    @Override // com.kvenjoy.kdraw.draw.items.Item
    public void move(float f, float f5) {
        super.move(f, f5);
        this.path.reset();
        this.gcodePath.o();
        float f6 = f - this.startX;
        float f7 = f5 - this.startY;
        double dSqrt = Math.sqrt((f7 * f7) + (f6 * f6));
        if (Float.isNaN(this.stepAngle)) {
            this.stepAngle = 6.2831855f / this.edge;
        }
        for (int i5 = 0; i5 < this.edge; i5++) {
            float vertexX = getVertexX(i5, dSqrt);
            float vertexY = getVertexY(i5, dSqrt);
            Path path = this.path;
            if (i5 == 0) {
                path.moveTo(vertexX, vertexY);
                this.gcodePath.l(vertexX, vertexY);
            } else {
                path.lineTo(vertexX, vertexY);
                this.gcodePath.k(vertexX, vertexY);
            }
        }
        float vertexX2 = getVertexX(0, dSqrt);
        float vertexY2 = getVertexY(0, dSqrt);
        this.path.lineTo(vertexX2, vertexY2);
        this.gcodePath.k(vertexX2, vertexY2);
        float fAtan2 = (float) Math.atan2(f5 - this.startY, f - this.startX);
        if (Float.isNaN(this.initRotate)) {
            this.initRotate = fAtan2;
        }
        float f8 = (float) (((double) (fAtan2 - this.initRotate)) * 57.29577951308232d);
        Matrix matrix = new Matrix();
        matrix.postRotate(f8, this.startX, this.startY);
        this.path.transform(matrix);
        this.gcodePath.a(new AndroidMatrix(matrix));
    }
}
