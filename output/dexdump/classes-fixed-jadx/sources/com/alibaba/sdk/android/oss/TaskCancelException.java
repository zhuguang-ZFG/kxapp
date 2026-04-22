package com.alibaba.sdk.android.oss;

import androidx.activity.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class TaskCancelException extends Exception {
    public TaskCancelException() {
    }

    public TaskCancelException(Throwable th) {
        super(th);
    }

    public TaskCancelException(String str) {
        super(b.k("[ErrorMessage]: ", str));
    }
}
