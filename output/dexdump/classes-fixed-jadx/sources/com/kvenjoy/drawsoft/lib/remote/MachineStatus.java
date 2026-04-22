package com.kvenjoy.drawsoft.lib.remote;

import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public enum MachineStatus {
    Idle,
    Printing,
    Error,
    Paused,
    PendingPrint;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static MachineStatus[] valuesCustom() {
        MachineStatus[] machineStatusArrValuesCustom = values();
        int length = machineStatusArrValuesCustom.length;
        MachineStatus[] machineStatusArr = new MachineStatus[length];
        System.arraycopy(machineStatusArrValuesCustom, 0, machineStatusArr, 0, length);
        return machineStatusArr;
    }
}
