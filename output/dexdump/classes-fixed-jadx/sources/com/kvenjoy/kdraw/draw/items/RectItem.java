package com.kvenjoy.kdraw.draw.items;

import android.graphics.Path;
import com.kvenjoy.drawsoft.lib.font.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class RectItem extends Item {
    @Override // com.kvenjoy.kdraw.draw.items.Item
    public void move(float f, float f5) {
        float f6;
        float f7;
        float f8;
        float f9;
        super.move(f, f5);
        this.path.reset();
        float f10 = this.startX;
        if (f >= f10) {
            f7 = f;
            f6 = f10;
        } else {
            f6 = f;
            f7 = f10;
        }
        float f11 = this.startY;
        if (f5 >= f11) {
            f9 = f5;
            f8 = f11;
        } else {
            f8 = f5;
            f9 = f11;
        }
        this.path.addRect(f6, f8, f7, f9, Path.Direction.CW);
        this.gcodePath.o();
        j jVar = this.gcodePath;
        float f12 = this.startX;
        float f13 = this.startY;
        jVar.l(f12, f13);
        float f14 = (f - f12) + f12;
        jVar.k(f14, f13);
        float f15 = (f5 - f13) + f13;
        jVar.k(f14, f15);
        jVar.k(f12, f15);
        jVar.k(f12, f13);
    }
}
