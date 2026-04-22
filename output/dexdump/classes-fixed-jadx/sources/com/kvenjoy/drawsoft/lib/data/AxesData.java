package com.kvenjoy.drawsoft.lib.data;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class AxesData {
    public boolean manget;
    public boolean revxy = a.f2507a.getBoolean("axe_rev_xy", false);
    public boolean xAxeRev = a.f2507a.getBoolean("axe_reverse_x", false);
    public boolean yAxeRev = a.f2507a.getBoolean("axe_reverse_y", false);
    public Position pos = Position.valuesCustom()[a.f2507a.getInteger("axe_pos", 0)];
    public boolean lock = a.f2507a.getBoolean("axe_lock", false);

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AxesData m1clone() {
        AxesData axesData = new AxesData();
        axesData.revxy = this.revxy;
        axesData.xAxeRev = this.xAxeRev;
        axesData.yAxeRev = this.yAxeRev;
        axesData.pos = this.pos;
        axesData.manget = this.manget;
        axesData.lock = this.lock;
        return axesData;
    }

    public void reset() {
        this.revxy = a.f2507a.getBoolean("axe_rev_xy", false);
        this.xAxeRev = a.f2507a.getBoolean("axe_reverse_x", false);
        this.yAxeRev = a.f2507a.getBoolean("axe_reverse_y", false);
        this.pos = Position.valuesCustom()[a.f2507a.getInteger("axe_pos", 0)];
        this.lock = a.f2507a.getBoolean("axe_lock", false);
        this.manget = false;
    }
}
