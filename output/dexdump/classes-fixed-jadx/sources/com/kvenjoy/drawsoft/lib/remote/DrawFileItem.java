package com.kvenjoy.drawsoft.lib.remote;

import java.io.File;
import java.text.MessageFormat;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class DrawFileItem {
    public File file;
    public boolean inMachine;
    public FileStatus status;

    public DrawFileItem(File file) {
        this.status = FileStatus.wait;
        this.file = file;
    }

    public DrawFileItem(File file, boolean z5) {
        this(file);
        this.inMachine = z5;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public DrawFileItem m4clone() {
        return new DrawFileItem(new File(this.file.getPath()));
    }

    public String toString() {
        return MessageFormat.format("{0}({1})", this.file.getName(), this.status.toString());
    }
}
