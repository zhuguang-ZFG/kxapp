package com.kvenjoy.kdraw.gcode.sender;

import com.kvenjoy.kdraw.gcode.GcodeCommand;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class CommandsProvider {
    protected long numSent;
    protected long numTotal;

    public abstract void destroy();

    public float getProgress() {
        return this.numSent / this.numTotal;
    }

    public abstract boolean hasCommands();

    public abstract GcodeCommand nextCommand();

    public abstract GcodeCommand peekNextCommand();
}
