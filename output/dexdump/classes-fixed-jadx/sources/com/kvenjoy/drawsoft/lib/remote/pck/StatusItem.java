package com.kvenjoy.drawsoft.lib.remote.pck;

import com.kvenjoy.drawsoft.lib.remote.MachineStatus;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import d4.b;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class StatusItem {
    public float progress;
    public MachineStatus status;
    public String uuid = GcodePreprocessorUtils.EMPTY;

    public void read(b bVar) {
        this.status = MachineStatus.valueOf(bVar.f());
        this.uuid = bVar.f();
        this.progress = bVar.d();
    }

    public void write(b bVar) {
        bVar.m(this.status.name());
        bVar.m(this.uuid);
        bVar.k(this.progress);
    }
}
