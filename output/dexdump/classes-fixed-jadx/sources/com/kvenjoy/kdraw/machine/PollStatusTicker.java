package com.kvenjoy.kdraw.machine;

import com.kvenjoy.kdraw.AlarmTicker;
import com.kvenjoy.kdraw.machine.machines.Machine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PollStatusTicker extends AlarmTicker {
    private final Machine machine;
    private int outstandingPolls;

    public PollStatusTicker(Machine machine) {
        super(1000L);
        this.machine = machine;
    }

    public void reset() {
        this.outstandingPolls = 0;
    }

    @Override // com.kvenjoy.kdraw.AlarmTicker
    public void tick() {
        if (this.machine.isConnected()) {
            int i5 = this.outstandingPolls;
            if (i5 == 0) {
                this.outstandingPolls = i5 + 1;
                this.machine.requestStatus();
                return;
            }
            int i6 = i5 + 1;
            this.outstandingPolls = i6;
            if (i6 >= 10) {
                this.machine.closeConnection();
            }
        }
    }
}
