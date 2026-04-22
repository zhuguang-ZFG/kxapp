package com.kvenjoy.kdraw.virtual.processors;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.kvenjoy.kdraw.virtual.model.GcodeState;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PatternRemover implements ICommandProcessor {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Pattern f2835p;

    public PatternRemover(String str) {
        this.f2835p = Pattern.compile(str);
    }

    @Override // com.kvenjoy.kdraw.virtual.processors.ICommandProcessor
    public String getHelp() {
        return GcodePreprocessorUtils.EMPTY;
    }

    @Override // com.kvenjoy.kdraw.virtual.processors.ICommandProcessor
    public List<String> processCommand(String str, GcodeState gcodeState) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f2835p.matcher(str).replaceAll(GcodePreprocessorUtils.EMPTY));
        return arrayList;
    }
}
