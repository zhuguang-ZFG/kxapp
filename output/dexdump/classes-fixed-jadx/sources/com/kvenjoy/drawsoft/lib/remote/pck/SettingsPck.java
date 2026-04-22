package com.kvenjoy.drawsoft.lib.remote.pck;

import com.kvenjoy.drawsoft.lib.data.KATMachineSettings;
import d4.b;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class SettingsPck extends UUIDPck {
    public boolean needHomeX;
    public KATMachineSettings settings;

    public SettingsPck(int i5) {
        super(i5);
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void read(b bVar) {
        boolean z5;
        super.read(bVar);
        if (bVar.f2962a.d() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.needHomeX = z5;
        KATMachineSettings kATMachineSettings = new KATMachineSettings();
        this.settings = kATMachineSettings;
        kATMachineSettings.read(bVar);
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void write(b bVar) {
        super.write(bVar);
        bVar.f2962a.o(this.needHomeX ? (byte) 1 : (byte) 0);
        this.settings.write(bVar);
    }
}
