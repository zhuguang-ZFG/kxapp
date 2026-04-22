package com.kvenjoy.kdraw.virtual;

import com.kvenjoy.kdraw.virtual.model.GcodeState;
import com.kvenjoy.kdraw.virtual.model.PointSegment;
import com.kvenjoy.kdraw.virtual.processors.ICommandProcessor;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface IGcodeParser {
    List<PointSegment> addCommand(String str);

    List<PointSegment> addCommand(String str, int i5);

    void addCommandProcessor(ICommandProcessor iCommandProcessor);

    GcodeState getCurrentState();

    int numCommandProcessors();

    List<String> preprocessCommand(String str);

    void resetCommandProcessors();
}
