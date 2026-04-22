package com.kvenjoy.kdraw.draw.items;

import android.graphics.Path;
import o2.d;
import o2.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CircleItem extends Item {
    private float radius;

    @Override // com.kvenjoy.kdraw.draw.items.Item
    public void move(float f, float f5) {
        super.move(f, f5);
        float f6 = f - this.startX;
        float f7 = f5 - this.startY;
        this.radius = (float) Math.sqrt((f7 * f7) + (f6 * f6));
        this.path.reset();
        this.path.addCircle(this.startX, this.startY, this.radius, Path.Direction.CCW);
    }

    @Override // com.kvenjoy.kdraw.draw.items.Item
    public void end() {
        float f = this.radius;
        float f5 = 1.0f / (f / 10.0f);
        h hVar = d.f4101a;
        this.gcodePath.g(this.startX, this.startY, f, f, f5 < 1.0E-4f ? 1.0E-4f : f5 > 0.1f ? 0.1f : f5);
    }
}
