package com.kvenjoy.kdraw.gcode;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GcodeCommand {
    private final String command;
    private Integer commandNum;

    public GcodeCommand(String str) {
        this(str, -1);
    }

    public GcodeCommand(String str, int i5) {
        this.commandNum = -1;
        this.command = str;
        this.commandNum = Integer.valueOf(i5);
    }

    public int getCommandNumber() {
        return this.commandNum.intValue();
    }

    public String getCommandString() {
        return this.command;
    }

    public int length() {
        return this.command.length();
    }

    public String toString() {
        return getCommandString() + "(" + this.commandNum + ")";
    }
}
