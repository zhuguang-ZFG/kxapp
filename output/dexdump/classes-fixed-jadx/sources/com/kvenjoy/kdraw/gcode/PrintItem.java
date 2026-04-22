package com.kvenjoy.kdraw.gcode;

import com.kvenjoy.drawsoft.lib.remote.FileStatus;
import java.io.File;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PrintItem {
    public boolean cloudFile;
    public File file;
    public FileStatus status = FileStatus.wait;

    public PrintItem(File file) {
        this.file = file;
    }

    public String toString() {
        return this.file.getName() + "（" + this.status + "）";
    }
}
