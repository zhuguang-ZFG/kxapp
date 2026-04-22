package com.kvenjoy.kdraw.imageMath;

import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.svg.SVG;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SvgPathHandler implements SVG.PathInterface {
    private j path;

    public SvgPathHandler(j jVar) {
        this.path = jVar;
    }

    @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
    public void arcTo(float f, float f5, float f6, boolean z5, boolean z6, float f7, float f8) {
        this.path.b(f, f5, f6, z5, z6, f7, f8);
    }

    @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
    public void cubicTo(float f, float f5, float f6, float f7, float f8, float f9) {
        this.path.f(f, f5, f6, f7, f8, f9);
    }

    public j getPath() {
        return this.path;
    }

    @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
    public void lineTo(float f, float f5) {
        this.path.k(f, f5);
    }

    @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
    public void moveTo(float f, float f5) {
        this.path.l(f, f5);
    }

    @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
    public void close() {
        j jVar = this.path;
        int i5 = jVar.f2536b - 1;
        while (i5 >= 0 && jVar.f2538d[i5] != 0) {
            i5--;
        }
        float[] fArr = new float[6];
        j.c cVarJ = jVar.j();
        while (!cVarJ.c()) {
            if (i5 == 0) {
                cVarJ.b(fArr);
                jVar.k(fArr[0], fArr[1]);
                return;
            } else {
                i5--;
                cVarJ.d();
            }
        }
    }

    @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
    public void quadTo(float f, float f5, float f6, float f7) {
        j jVar = this.path;
        jVar.f(jVar.f2539e, jVar.f, f, f5, f6, f7);
    }
}
