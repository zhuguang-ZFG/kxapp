package com.kvenjoy.kdraw;

import android.graphics.Matrix;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class AndroidMatrix implements o2.b {
    private Matrix matrix;

    public AndroidMatrix() {
        this(new Matrix());
    }

    public AndroidMatrix(Matrix matrix) {
        this.matrix = matrix;
    }

    public AndroidMatrix(float[] fArr) {
        setValues(fArr);
    }

    @Override // o2.b
    public o2.b clone() {
        AndroidMatrix androidMatrix = new AndroidMatrix();
        androidMatrix.matrix = new Matrix(this.matrix);
        return androidMatrix;
    }

    public void getValues(double[] dArr) {
        int length = dArr.length;
        this.matrix.getValues(new float[length]);
        for (int i5 = 0; i5 < length; i5++) {
            dArr[i5] = r1[i5];
        }
    }

    @Override // o2.b
    public void mapPoints(float[] fArr) {
        this.matrix.mapPoints(fArr);
    }

    public void mapPoints(float[] fArr, int i5) {
        this.matrix.mapPoints(fArr, 0, fArr, 0, i5);
    }

    @Override // o2.b
    public void postConcat(o2.b bVar) {
        this.matrix.postConcat(((AndroidMatrix) bVar).matrix);
    }

    @Override // o2.b
    public void postRotate(float f) {
        this.matrix.postRotate(f);
    }

    @Override // o2.b
    public void postRotate(float f, float f5, float f6) {
        this.matrix.postRotate(f, f5, f6);
    }

    @Override // o2.b
    public void postScale(float f, float f5) {
        this.matrix.postScale(f, f5);
    }

    @Override // o2.b
    public void postTranslate(float f, float f5) {
        this.matrix.postTranslate(f, f5);
    }

    @Override // o2.b
    public void preConcat(o2.b bVar) {
        this.matrix.preConcat(((AndroidMatrix) bVar).matrix);
    }

    @Override // o2.b
    public void preRotate(float f) {
        this.matrix.preRotate(f);
    }

    @Override // o2.b
    public void preRotate(float f, float f5, float f6) {
        this.matrix.preRotate(f, f5, f6);
    }

    @Override // o2.b
    public void preScale(float f, float f5) {
        this.matrix.preScale(f, f5);
    }

    @Override // o2.b
    public void preSkew(float f, float f5) {
        this.matrix.preSkew(f, f5);
    }

    @Override // o2.b
    public void preTranslate(float f, float f5) {
        this.matrix.preTranslate(f, f5);
    }

    @Override // o2.b
    public void reset() {
        this.matrix.reset();
    }

    @Override // o2.b
    public void setValues(float[] fArr) {
        this.matrix.setValues(fArr);
    }
}
