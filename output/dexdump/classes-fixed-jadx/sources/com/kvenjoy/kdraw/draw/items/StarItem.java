package com.kvenjoy.kdraw.draw.items;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class StarItem extends PolygonItem {
    public StarItem() {
        this.edge = 10;
    }

    @Override // com.kvenjoy.kdraw.draw.items.PolygonItem
    public float getVertexX(int i5, double d5) {
        if (i5 % 2 == 0) {
            d5 /= 2.0d;
        }
        return super.getVertexX(i5, d5);
    }

    @Override // com.kvenjoy.kdraw.draw.items.PolygonItem
    public float getVertexY(int i5, double d5) {
        if (i5 % 2 == 0) {
            d5 /= 2.0d;
        }
        return super.getVertexY(i5, d5);
    }
}
