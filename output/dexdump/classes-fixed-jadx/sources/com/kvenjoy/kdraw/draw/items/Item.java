package com.kvenjoy.kdraw.draw.items;

import android.graphics.Path;
import com.kvenjoy.drawsoft.lib.font.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class Item {
    protected j gcodePath;
    protected Path path;
    protected float startX;
    protected float startY;

    public void end() {
    }

    public j getGcodePath() {
        return this.gcodePath;
    }

    public Path getPath() {
        return this.path;
    }

    public void move(float f, float f5) {
    }

    public void start(float f, float f5) {
        this.startX = f;
        this.startY = f5;
        this.path = new Path();
        this.gcodePath = new j();
        this.path.moveTo(f, f5);
        this.gcodePath.l(f, f5);
    }
}
