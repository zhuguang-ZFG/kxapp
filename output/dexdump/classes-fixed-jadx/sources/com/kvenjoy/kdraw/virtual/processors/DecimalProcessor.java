package com.kvenjoy.kdraw.virtual.processors;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.kvenjoy.kdraw.virtual.model.GcodeState;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class DecimalProcessor implements ICommandProcessor {
    private final int numDecimals;

    public DecimalProcessor(int i5) {
        this.numDecimals = i5;
    }

    @Override // com.kvenjoy.kdraw.virtual.processors.ICommandProcessor
    public String getHelp() {
        return "DecimalProcessor help";
    }

    @Override // com.kvenjoy.kdraw.virtual.processors.ICommandProcessor
    public List<String> processCommand(String str, GcodeState gcodeState) {
        ArrayList arrayList = new ArrayList();
        int i5 = this.numDecimals;
        if (i5 > 0) {
            str = GcodePreprocessorUtils.truncateDecimals(i5, str);
        }
        arrayList.add(str);
        return arrayList;
    }
}
