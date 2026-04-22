package com.kvenjoy.kdraw.gcode.sender;

import android.text.TextUtils;
import com.kvenjoy.kdraw.gcode.GcodeCommand;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FileCommandsProvider extends CommandsProvider {
    private Queue<GcodeCommand> cacheList = new ArrayDeque();
    private BufferedReader commandReader;
    private int lineNumber;

    public FileCommandsProvider(File file) {
        this.commandReader = new BufferedReader(new FileReader(file));
        this.numTotal = file.length();
    }

    private void readLines() {
        if (this.cacheList.isEmpty()) {
            int i5 = 0;
            while (i5 < 10) {
                try {
                    String line = this.commandReader.readLine();
                    if (line == null) {
                        return;
                    }
                    String strTrim = line.trim();
                    if (!TextUtils.isEmpty(strTrim)) {
                        Queue<GcodeCommand> queue = this.cacheList;
                        int i6 = this.lineNumber + 1;
                        this.lineNumber = i6;
                        queue.add(new GcodeCommand(strTrim, i6));
                        i5++;
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                    return;
                }
            }
        }
    }

    @Override // com.kvenjoy.kdraw.gcode.sender.CommandsProvider
    public void destroy() {
        this.cacheList.clear();
        this.cacheList = null;
        try {
            this.commandReader.close();
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        this.commandReader = null;
    }

    @Override // com.kvenjoy.kdraw.gcode.sender.CommandsProvider
    public boolean hasCommands() {
        readLines();
        return !this.cacheList.isEmpty();
    }

    @Override // com.kvenjoy.kdraw.gcode.sender.CommandsProvider
    public GcodeCommand nextCommand() {
        GcodeCommand gcodeCommandPoll = this.cacheList.poll();
        if (gcodeCommandPoll != null) {
            this.numSent += (long) (gcodeCommandPoll.length() + 1);
        }
        return gcodeCommandPoll;
    }

    @Override // com.kvenjoy.kdraw.gcode.sender.CommandsProvider
    public GcodeCommand peekNextCommand() {
        readLines();
        return this.cacheList.peek();
    }
}
