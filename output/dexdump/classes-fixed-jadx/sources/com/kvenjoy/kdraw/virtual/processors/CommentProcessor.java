package com.kvenjoy.kdraw.virtual.processors;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CommentProcessor extends PatternRemover {
    public CommentProcessor() {
        super(GcodePreprocessorUtils.COMMENT.pattern());
    }
}
