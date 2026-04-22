package com.kvenjoy.drawsoft.lib.remote.pck;

import d4.b;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public abstract class Pck {
    private int cmd;
    public p2.a fromClient;

    public Pck(int i5) {
        this.cmd = i5;
    }

    public void read(b bVar) {
        this.cmd = bVar.e();
    }

    public void write(b bVar) {
        bVar.l(this.cmd);
    }
}
