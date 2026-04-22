package com.kvenjoy.drawsoft.lib.remote.pck;

import d4.b;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class TogglePrintPck extends Pck {
    public String uuid;

    public TogglePrintPck(int i5) {
        super(i5);
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void read(b bVar) {
        super.read(bVar);
        this.uuid = bVar.f();
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void write(b bVar) {
        super.write(bVar);
        bVar.m(this.uuid);
    }
}
