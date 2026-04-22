package com.kvenjoy.kdraw.virtual.processors;

import com.kvenjoy.kdraw.virtual.GcodeParserException;
import com.kvenjoy.kdraw.virtual.model.GcodeState;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CommandLengthProcessor implements ICommandProcessor {
    private final int length;

    public CommandLengthProcessor(int i5) {
        this.length = i5;
    }

    @Override // com.kvenjoy.kdraw.virtual.processors.ICommandProcessor
    public String getHelp() {
        return "CommandLengthProcessor help";
    }

    @Override // com.kvenjoy.kdraw.virtual.processors.ICommandProcessor
    public List<String> processCommand(String str, GcodeState gcodeState) throws GcodeParserException {
        if (str.length() <= this.length) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            return arrayList;
        }
        throw new GcodeParserException("Command '" + str + "' is longer than " + this.length + " characters.");
    }
}
