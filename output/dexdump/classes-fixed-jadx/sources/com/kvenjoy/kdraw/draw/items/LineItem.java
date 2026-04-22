package com.kvenjoy.kdraw.draw.items;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LineItem extends Item {
    @Override // com.kvenjoy.kdraw.draw.items.Item
    public void move(float f, float f5) {
        super.move(f, f5);
        this.path.reset();
        this.path.moveTo(this.startX, this.startY);
        this.path.lineTo(f, f5);
        this.gcodePath.o();
        this.gcodePath.l(this.startX, this.startY);
        this.gcodePath.k(f, f5);
    }
}
