package android.net.connectivity.org.chromium.net.impl;

import android.net.http.NetworkException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class NetworkExceptionImpl extends NetworkException {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected final int mCronetInternalErrorCode;
    protected final int mErrorCode;

    public NetworkExceptionImpl(String message, int errorCode, int cronetInternalErrorCode) {
        super(message, null);
        this.mErrorCode = errorCode;
        this.mCronetInternalErrorCode = cronetInternalErrorCode;
    }

    @Override // android.net.http.NetworkException
    public int getErrorCode() {
        return this.mErrorCode;
    }

    @Override // android.net.http.NetworkException
    public int getInternalErrorCode() {
        return this.mCronetInternalErrorCode;
    }

    @Override // android.net.http.NetworkException
    public boolean isImmediatelyRetryable() {
        switch (this.mErrorCode) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
                return true;
            case 7:
            default:
                return false;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder b = new StringBuilder(super.getMessage());
        b.append(", ErrorCode=").append(this.mErrorCode);
        if (this.mCronetInternalErrorCode != 0) {
            b.append(", InternalErrorCode=").append(this.mCronetInternalErrorCode);
        }
        b.append(", Retryable=").append(isImmediatelyRetryable());
        return b.toString();
    }
}
