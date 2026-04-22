package com.kvenjoy.drawsoft.lib.remote;

import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public enum FileStatus {
    wait,
    drawing,
    finished,
    error,
    uploading,
    uploadFailed,
    uploadSuccess,
    lastDraw;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static FileStatus[] valuesCustom() {
        FileStatus[] fileStatusArrValuesCustom = values();
        int length = fileStatusArrValuesCustom.length;
        FileStatus[] fileStatusArr = new FileStatus[length];
        System.arraycopy(fileStatusArrValuesCustom, 0, fileStatusArr, 0, length);
        return fileStatusArr;
    }

    @Override // java.lang.Enum
    public String toString() {
        return new String[]{"waiting", "writing", "finished", "manager_authority", "uploading", "upload_failed", "upload_done", "last_write"}[ordinal()];
    }
}
