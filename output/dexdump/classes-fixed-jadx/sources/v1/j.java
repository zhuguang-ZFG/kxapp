package v1;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import v1.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l[] f5282a = new l[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f5283b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f5284c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f5285d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f5286e = new Path();
    public final Path f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f5287g = new l();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f5288h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f5289i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f5290j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f5291k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5292l = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f5293a = new j();
    }

    public j() {
        for (int i5 = 0; i5 < 4; i5++) {
            this.f5282a[i5] = new l();
            this.f5283b[i5] = new Matrix();
            this.f5284c[i5] = new Matrix();
        }
    }

    public final boolean b(Path path, int i5) {
        Path path2 = this.f5291k;
        path2.reset();
        this.f5282a[i5].c(this.f5283b[i5], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    public final void a(i iVar, float f, RectF rectF, f.a aVar, Path path) {
        int i5;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        l[] lVarArr;
        float fCenterX;
        float f5;
        Path path2;
        float f6;
        float f7;
        float f8;
        j jVar = this;
        i iVar2 = iVar;
        RectF rectF2 = rectF;
        f.a aVar2 = aVar;
        Path path3 = path;
        path.rewind();
        Path path4 = jVar.f5286e;
        path4.rewind();
        Path path5 = jVar.f;
        path5.rewind();
        path5.addRect(rectF2, Path.Direction.CW);
        int i6 = 0;
        while (true) {
            i5 = 4;
            matrixArr = jVar.f5284c;
            fArr = jVar.f5288h;
            matrixArr2 = jVar.f5283b;
            lVarArr = jVar.f5282a;
            if (i6 >= 4) {
                break;
            }
            c cVar = i6 != 1 ? i6 != 2 ? i6 != 3 ? iVar2.f : iVar2.f5264e : iVar2.f5266h : iVar2.f5265g;
            v.a aVar3 = i6 != 1 ? i6 != 2 ? i6 != 3 ? iVar2.f5261b : iVar2.f5260a : iVar2.f5263d : iVar2.f5262c;
            l lVar = lVarArr[i6];
            aVar3.getClass();
            aVar3.h(f, cVar.a(rectF2), lVar);
            int i7 = i6 + 1;
            float f9 = i7 * 90;
            matrixArr2[i6].reset();
            PointF pointF = jVar.f5285d;
            if (i6 == 1) {
                f6 = rectF2.right;
            } else if (i6 != 2) {
                f7 = i6 != 3 ? rectF2.right : rectF2.left;
                f8 = rectF2.top;
                pointF.set(f7, f8);
                matrixArr2[i6].setTranslate(pointF.x, pointF.y);
                matrixArr2[i6].preRotate(f9);
                l lVar2 = lVarArr[i6];
                fArr[0] = lVar2.f5298c;
                fArr[1] = lVar2.f5299d;
                matrixArr2[i6].mapPoints(fArr);
                matrixArr[i6].reset();
                matrixArr[i6].setTranslate(fArr[0], fArr[1]);
                matrixArr[i6].preRotate(f9);
                rectF2 = rectF;
                i6 = i7;
            } else {
                f6 = rectF2.left;
            }
            f7 = f6;
            f8 = rectF2.bottom;
            pointF.set(f7, f8);
            matrixArr2[i6].setTranslate(pointF.x, pointF.y);
            matrixArr2[i6].preRotate(f9);
            l lVar22 = lVarArr[i6];
            fArr[0] = lVar22.f5298c;
            fArr[1] = lVar22.f5299d;
            matrixArr2[i6].mapPoints(fArr);
            matrixArr[i6].reset();
            matrixArr[i6].setTranslate(fArr[0], fArr[1]);
            matrixArr[i6].preRotate(f9);
            rectF2 = rectF;
            i6 = i7;
        }
        char c6 = 1;
        char c7 = 0;
        int i8 = 0;
        while (i8 < i5) {
            l lVar3 = lVarArr[i8];
            fArr[c7] = lVar3.f5296a;
            fArr[c6] = lVar3.f5297b;
            matrixArr2[i8].mapPoints(fArr);
            if (i8 == 0) {
                path3.moveTo(fArr[c7], fArr[c6]);
            } else {
                path3.lineTo(fArr[c7], fArr[c6]);
            }
            lVarArr[i8].c(matrixArr2[i8], path3);
            if (aVar2 != null) {
                l lVar4 = lVarArr[i8];
                Matrix matrix = matrixArr2[i8];
                f fVar = f.this;
                BitSet bitSet = fVar.f5223e;
                lVar4.getClass();
                bitSet.set(i8, false);
                lVar4.b(lVar4.f);
                fVar.f5221c[i8] = new k(new ArrayList(lVar4.f5302h), new Matrix(matrix));
            }
            int i9 = i8 + 1;
            int i10 = i9 % 4;
            l lVar5 = lVarArr[i8];
            fArr[0] = lVar5.f5298c;
            fArr[1] = lVar5.f5299d;
            matrixArr2[i8].mapPoints(fArr);
            l lVar6 = lVarArr[i10];
            float f10 = lVar6.f5296a;
            float[] fArr2 = jVar.f5289i;
            fArr2[0] = f10;
            fArr2[1] = lVar6.f5297b;
            matrixArr2[i10].mapPoints(fArr2);
            Path path6 = path4;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            l lVar7 = lVarArr[i8];
            fArr[0] = lVar7.f5298c;
            fArr[1] = lVar7.f5299d;
            matrixArr2[i8].mapPoints(fArr);
            if (i8 == 1 || i8 == 3) {
                fCenterX = rectF.centerX();
                f5 = fArr[0];
            } else {
                fCenterX = rectF.centerY();
                f5 = fArr[1];
            }
            float fAbs = Math.abs(fCenterX - f5);
            l lVar8 = jVar.f5287g;
            lVar8.e(0.0f, 270.0f, 0.0f);
            (i8 != 1 ? i8 != 2 ? i8 != 3 ? iVar2.f5268j : iVar2.f5267i : iVar2.f5270l : iVar2.f5269k).a(fMax, fAbs, f, lVar8);
            Path path7 = jVar.f5290j;
            path7.reset();
            lVar8.c(matrixArr[i8], path7);
            if (jVar.f5292l && (jVar.b(path7, i8) || jVar.b(path7, i10))) {
                path7.op(path7, path5, Path.Op.DIFFERENCE);
                fArr[0] = lVar8.f5296a;
                fArr[1] = lVar8.f5297b;
                matrixArr[i8].mapPoints(fArr);
                path2 = path6;
                path2.moveTo(fArr[0], fArr[1]);
                lVar8.c(matrixArr[i8], path2);
                aVar2 = aVar;
                path3 = path;
            } else {
                path2 = path6;
                path3 = path;
                lVar8.c(matrixArr[i8], path3);
                aVar2 = aVar;
            }
            if (aVar2 != null) {
                Matrix matrix2 = matrixArr[i8];
                f fVar2 = f.this;
                fVar2.f5223e.set(i8 + 4, false);
                lVar8.b(lVar8.f);
                fVar2.f5222d[i8] = new k(new ArrayList(lVar8.f5302h), new Matrix(matrix2));
            }
            jVar = this;
            iVar2 = iVar;
            path4 = path2;
            i8 = i9;
            c6 = 1;
            i5 = 4;
            c7 = 0;
        }
        Path path8 = path4;
        path.close();
        path8.close();
        if (path8.isEmpty()) {
            return;
        }
        path3.op(path8, Path.Op.UNION);
    }
}
