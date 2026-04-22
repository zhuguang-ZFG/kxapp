package com.kvenjoy.kdraw.virtual.processors;

import com.kvenjoy.kdraw.virtual.model.GcodeState;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface ICommandProcessor {
    String getHelp();

    List<String> processCommand(String str, GcodeState gcodeState);
}
