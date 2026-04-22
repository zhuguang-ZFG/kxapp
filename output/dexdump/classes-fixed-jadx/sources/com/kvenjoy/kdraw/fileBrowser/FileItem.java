package com.kvenjoy.kdraw.fileBrowser;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FileItem {
    private static final float KB = 1024.0f;
    private static final float MB = 1048576.0f;
    private final File file;
    private final boolean parent;

    public FileItem(File file, boolean z5) {
        this.file = file;
        this.parent = z5;
    }

    private String format(float f) {
        return (Math.round(f * 10.0f) / 10.0f) + GcodePreprocessorUtils.EMPTY;
    }

    public static long getSize(File file) {
        try {
            return new FileInputStream(file).available();
        } catch (IOException e5) {
            e5.printStackTrace();
            return 0L;
        }
    }

    public File getFile() {
        return this.file;
    }

    public String getSuffix() {
        if (isDir()) {
            return null;
        }
        String name = this.file.getName();
        return name.substring(name.lastIndexOf(".") + 1);
    }

    public boolean isDir() {
        return this.file.isDirectory();
    }

    public boolean isParent() {
        return this.parent;
    }

    public String toString() {
        return this.parent ? "..." : this.file.getName();
    }

    public String getDesc() {
        long size = getSize(this.file);
        float f = size;
        if (f >= KB) {
            return f < MB ? androidx.activity.b.m(new StringBuilder(), format(f / KB), " KB") : androidx.activity.b.m(new StringBuilder(), format(f / MB), " MB");
        }
        return size + " B";
    }
}
