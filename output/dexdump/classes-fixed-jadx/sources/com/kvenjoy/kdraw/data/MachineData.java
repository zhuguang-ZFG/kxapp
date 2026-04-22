package com.kvenjoy.kdraw.data;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class MachineData {
    public boolean isDefault;
    public String name;
    public MachineType type;

    public MachineData(String str, MachineType machineType, boolean z5) {
        this.name = str;
        this.type = machineType;
        this.isDefault = z5;
    }

    public String toString() {
        return this.name;
    }
}
