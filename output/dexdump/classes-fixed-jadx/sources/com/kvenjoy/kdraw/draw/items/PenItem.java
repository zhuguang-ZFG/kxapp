package com.kvenjoy.kdraw.draw.items;

import android.graphics.Path;
import com.kvenjoy.drawsoft.lib.font.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PenItem extends Item {
    private static final float QUAD_DIST = 5.0f;
    private float lastX;
    private float lastY;

    @Override // com.kvenjoy.kdraw.draw.items.Item
    public void move(float f, float f5) {
        super.move(f, f5);
        float fAbs = Math.abs(f - this.lastX);
        float fAbs2 = Math.abs(f5 - this.lastY);
        if (fAbs >= QUAD_DIST || fAbs2 >= QUAD_DIST) {
            Path path = this.path;
            float f6 = this.lastX;
            float f7 = this.lastY;
            path.quadTo(f6, f7, (f6 + f) / 2.0f, (f7 + f5) / 2.0f);
            j jVar = this.gcodePath;
            float f8 = this.lastX;
            float f9 = this.lastY;
            jVar.e(f8, f9, f8, f9, (f8 + f) / 2.0f, (f9 + f5) / 2.0f);
        } else {
            this.path.lineTo(f, f5);
            this.gcodePath.k(f, f5);
        }
        this.lastX = f;
        this.lastY = f5;
    }

    @Override // com.kvenjoy.kdraw.draw.items.Item
    public void start(float f, float f5) {
        super.start(f, f5);
        this.lastX = f;
        this.lastY = f5;
    }
}
