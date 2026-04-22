package com.kvenjoy.drawsoft.lib.remote.pck;

import com.kvenjoy.drawsoft.lib.data.KATMachineSettings;
import com.kvenjoy.drawsoft.lib.remote.MachineStatus;
import d4.b;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class RemoteMachine {
    public String name;
    public float progress;
    public KATMachineSettings settings = new KATMachineSettings();
    public MachineStatus status;
    public int type;
    public String uuid;
    public float versionCode;
    public boolean writeSettings;

    public String toString() {
        return this.name;
    }

    public void write(b bVar) {
        bVar.m(this.name);
        bVar.m(this.uuid);
        bVar.l(this.type);
        bVar.m(this.status.name());
        bVar.k(this.progress);
        bVar.f2962a.o(this.writeSettings ? (byte) 1 : (byte) 0);
        bVar.k(this.versionCode);
        if (this.writeSettings) {
            this.settings.write(bVar);
        }
    }

    public void read(b bVar) {
        boolean z5;
        this.name = bVar.f();
        this.uuid = bVar.f();
        this.type = bVar.e();
        this.status = MachineStatus.valueOf(bVar.f());
        this.progress = bVar.d();
        if (bVar.f2962a.d() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.writeSettings = z5;
        this.versionCode = bVar.d();
        if (this.writeSettings) {
            this.settings.read(bVar);
        }
    }
}
