package com.kvenjoy.kdraw.machine.connection;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface ConnectionListener {
    void connectCheckMachineType();

    void onDisconnected();

    void onReceiveMessage(String str);
}
