package com.kvenjoy.kdraw;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class AlarmTicker {
    private final long delay;
    private long lastTickTime;

    public AlarmTicker(long j5) {
        this.delay = j5;
    }

    public final boolean needTick(long j5) {
        if (j5 - this.lastTickTime < this.delay) {
            return false;
        }
        this.lastTickTime = j5;
        return true;
    }

    public abstract void tick();
}
