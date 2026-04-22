package com.kvenjoy.kdraw.gcode.sender;

import com.kvenjoy.kdraw.gcode.GcodeCommand;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ListCommandsProvider extends CommandsProvider {
    private LinkedList<GcodeCommand> commands = new LinkedList<>();

    public ListCommandsProvider(File file) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        int i5 = 0;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                this.numTotal = this.commands.size();
                return;
            } else {
                i5++;
                this.commands.add(new GcodeCommand(line.trim(), i5));
            }
        }
    }

    public ListCommandsProvider(String... strArr) {
        int i5 = 0;
        while (i5 < strArr.length) {
            LinkedList<GcodeCommand> linkedList = this.commands;
            String str = strArr[i5];
            i5++;
            linkedList.add(new GcodeCommand(str, i5));
        }
        this.numTotal = this.commands.size();
    }

    @Override // com.kvenjoy.kdraw.gcode.sender.CommandsProvider
    public void destroy() {
        this.commands.clear();
        this.commands = null;
    }

    @Override // com.kvenjoy.kdraw.gcode.sender.CommandsProvider
    public boolean hasCommands() {
        return !this.commands.isEmpty();
    }

    @Override // com.kvenjoy.kdraw.gcode.sender.CommandsProvider
    public GcodeCommand nextCommand() {
        this.numSent++;
        return this.commands.pop();
    }

    @Override // com.kvenjoy.kdraw.gcode.sender.CommandsProvider
    public GcodeCommand peekNextCommand() {
        return this.commands.getFirst();
    }
}
