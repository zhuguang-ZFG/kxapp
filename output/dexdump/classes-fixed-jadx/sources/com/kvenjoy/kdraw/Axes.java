package com.kvenjoy.kdraw;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.kvenjoy.drawsoft.lib.data.AxesData;
import com.kvenjoy.drawsoft.lib.data.Position;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.imageMath.Point;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Axes {
    public final float[] axesPoints;
    public final int dragPointSize;
    private final float len;
    private o2.i objectBounds;
    private final float txtSize;
    public final Point position = new Point();
    private final AxesData data = ((AxesData) Storage.getStore(AxesData.class)).m1clone();

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.Axes$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$drawsoft$lib$data$Position;

        static {
            int[] iArr = new int[Position.valuesCustom().length];
            $SwitchMap$com$kvenjoy$drawsoft$lib$data$Position = iArr;
            try {
                iArr[Position.LeftUp.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$data$Position[Position.RightUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$data$Position[Position.LeftDown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$data$Position[Position.RightDown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kvenjoy$drawsoft$lib$data$Position[Position.CenterUp.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public Axes() {
        float fM = com.kvenjoy.drawsoft.lib.font.f.m(10.0f);
        this.len = fM;
        float fM2 = com.kvenjoy.drawsoft.lib.font.f.m(2.0f);
        this.axesPoints = new float[]{0.0f, 0.0f, fM, 0.0f, fM - fM2, -fM2, fM - fM2, fM2};
        this.txtSize = com.kvenjoy.drawsoft.lib.font.f.m(5.0f);
        this.dragPointSize = (int) com.kvenjoy.drawsoft.lib.font.f.m(3.0f);
    }

    private float[] transPoints(float[] fArr, float f, float f5, float f6, boolean z5, float f7, float f8) {
        Matrix matrix = new Matrix();
        if (z5) {
            matrix.postRotate(f, f7, f8);
            Point point = this.position;
            matrix.postTranslate(point.f2703x + f5, point.f2704y + f6);
        } else {
            Point point2 = this.position;
            matrix.postTranslate(point2.f2703x + f5, point2.f2704y + f6);
            matrix.postRotate(f, f7, f8);
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        matrix.mapPoints(fArrCopyOf);
        return fArrCopyOf;
    }

    public AxesData getData() {
        return this.data;
    }

    public o2.i getObjectBounds() {
        return this.objectBounds;
    }

    public void render(Canvas canvas, Paint paint, boolean z5) {
        float f;
        float f5;
        AxesData axesData = this.data;
        if (axesData == null) {
            f = 0.0f;
            f5 = -90.0f;
        } else if (axesData.revxy) {
            f = axesData.xAxeRev ? 90.0f : -90.0f;
            f5 = axesData.yAxeRev ? 180.0f : 0.0f;
        } else {
            float f6 = axesData.xAxeRev ? 180.0f : 0.0f;
            f5 = axesData.yAxeRev ? 90.0f : -90.0f;
            f = f6;
        }
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setTextSize(this.txtSize);
        float f7 = this.len * 0.5f;
        float f8 = this.txtSize;
        Point point = this.position;
        float[] fArrTransPoints = transPoints(new float[]{0.0f, 0.0f}, f, f7, f8, false, point.f2703x, point.f2704y);
        paint.setColor(-65536);
        canvas.drawText("X", fArrTransPoints[0], fArrTransPoints[1], paint);
        float f9 = this.len * 0.5f;
        float f10 = this.txtSize;
        Point point2 = this.position;
        float[] fArrTransPoints2 = transPoints(new float[]{0.0f, 0.0f}, f5, f9, f10, false, point2.f2703x, point2.f2704y);
        paint.setColor(-16776961);
        canvas.drawText("Y", fArrTransPoints2[0], fArrTransPoints2[1], paint);
        paint.setColor(-65536);
        float[] fArrTransPoints3 = transPoints(this.axesPoints, f, 0.0f, 0.0f, true, 0.0f, 0.0f);
        canvas.drawLine(fArrTransPoints3[0], fArrTransPoints3[1], fArrTransPoints3[2], fArrTransPoints3[3], paint);
        canvas.drawLine(fArrTransPoints3[2], fArrTransPoints3[3], fArrTransPoints3[4], fArrTransPoints3[5], paint);
        canvas.drawLine(fArrTransPoints3[2], fArrTransPoints3[3], fArrTransPoints3[6], fArrTransPoints3[7], paint);
        paint.setColor(-16776961);
        float[] fArrTransPoints4 = transPoints(this.axesPoints, f5, 0.0f, 0.0f, true, 0.0f, 0.0f);
        canvas.drawLine(fArrTransPoints4[0], fArrTransPoints4[1], fArrTransPoints4[2], fArrTransPoints4[3], paint);
        canvas.drawLine(fArrTransPoints4[2], fArrTransPoints4[3], fArrTransPoints4[4], fArrTransPoints4[5], paint);
        canvas.drawLine(fArrTransPoints4[2], fArrTransPoints4[3], fArrTransPoints4[6], fArrTransPoints4[7], paint);
        if (z5) {
            paint.setStyle(Paint.Style.STROKE);
            int i5 = this.dragPointSize / 2;
            Point point3 = this.position;
            canvas.drawCircle(point3.f2703x, point3.f2704y, i5, paint);
        }
    }

    public List<com.kvenjoy.drawsoft.lib.font.j> applyPaths(List<com.kvenjoy.drawsoft.lib.font.j> list) {
        Point point = this.position;
        c.a.q0(list, -point.f2703x, -point.f2704y);
        AxesData axesData = this.data;
        l2.c cVar = new l2.c(axesData.revxy, axesData.xAxeRev, axesData.yAxeRev);
        Iterator<com.kvenjoy.drawsoft.lib.font.j> it = list.iterator();
        while (it.hasNext()) {
            it.next().f2540g = cVar;
        }
        return list;
    }

    public void setObjectBounds(o2.i iVar) {
        Point point;
        float f;
        this.objectBounds = iVar;
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$drawsoft$lib$data$Position[this.data.pos.ordinal()];
        float f5 = 0.0f;
        if (i5 == 1) {
            this.position.set(0.0f, 0.0f);
            return;
        }
        if (i5 == 2) {
            point = this.position;
            f = iVar.f4112c - iVar.f4110a;
        } else {
            if (i5 == 3) {
                this.position.set(0.0f, iVar.f4113d - iVar.f4111b);
                return;
            }
            if (i5 == 4) {
                point = this.position;
                f = iVar.f4112c - iVar.f4110a;
                f5 = iVar.f4113d - iVar.f4111b;
            } else {
                if (i5 != 5) {
                    return;
                }
                point = this.position;
                f = (iVar.f4112c - iVar.f4110a) / 2.0f;
            }
        }
        point.set(f, f5);
    }
}
