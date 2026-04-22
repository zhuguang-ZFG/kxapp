package com.kvenjoy.kdraw.virtual.processors;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.kvenjoy.kdraw.virtual.model.GcodeState;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CommandSplitter implements ICommandProcessor {
    Pattern GROUP_PATTERN = Pattern.compile("(.*?)([GgMmTt].*?)(?=[GgMmTt]|$)");

    @Override // com.kvenjoy.kdraw.virtual.processors.ICommandProcessor
    public String getHelp() {
        return GcodePreprocessorUtils.EMPTY;
    }

    @Override // com.kvenjoy.kdraw.virtual.processors.ICommandProcessor
    public List<String> processCommand(String str, GcodeState gcodeState) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = this.GROUP_PATTERN.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.group(0).trim());
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str);
        }
        return arrayList;
    }
}
