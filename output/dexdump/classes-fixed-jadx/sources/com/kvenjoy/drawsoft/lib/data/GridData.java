package com.kvenjoy.drawsoft.lib.data;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class GridData {
    public static final transient int TYPE_GRID = 1;
    public static final transient int TYPE_WRITE = 0;
    public int cols;
    public float colsGap;
    public float contentHeight;
    public float contentWidth;
    public boolean ignorePun;
    public boolean isDefault;
    public float leftGap;
    public String name;
    public PageInfo pageInfo;
    public int rows;
    public float rowsGap;
    public float topGap;
    public int type;

    public String toString() {
        return this.name;
    }
}
