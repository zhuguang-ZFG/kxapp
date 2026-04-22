package com.alibaba.sdk.android.oss;

import androidx.activity.b;
import com.alibaba.sdk.android.oss.common.OSSLog;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ClientException extends Exception {
    private Boolean canceled;

    public ClientException() {
        this.canceled = Boolean.FALSE;
    }

    public ClientException(String str) {
        super(b.k("[ErrorMessage]: ", str));
        this.canceled = Boolean.FALSE;
    }

    public ClientException(String str, Throwable th) {
        this(str, th, Boolean.FALSE);
    }

    public ClientException(Throwable th) {
        super(th);
        this.canceled = Boolean.FALSE;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (getCause() == null) {
            return message;
        }
        return getCause().getMessage() + "\n" + message;
    }

    public Boolean isCanceledException() {
        return this.canceled;
    }

    public ClientException(String str, Throwable th, Boolean bool) {
        super(b.k("[ErrorMessage]: ", str), th);
        this.canceled = bool;
        OSSLog.logThrowable2Local(this);
    }
}
