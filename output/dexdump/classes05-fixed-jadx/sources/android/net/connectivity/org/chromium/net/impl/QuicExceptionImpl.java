package android.net.connectivity.org.chromium.net.impl;

import android.net.http.QuicException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class QuicExceptionImpl extends QuicException {
    private final NetworkExceptionImpl mNetworkException;
    private final int mQuicDetailedErrorCode;

    public QuicExceptionImpl(String message, int errorCode, int netErrorCode, int quicDetailedErrorCode) {
        super(message, null);
        this.mNetworkException = new NetworkExceptionImpl(message, errorCode, netErrorCode);
        this.mQuicDetailedErrorCode = quicDetailedErrorCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder b = new StringBuilder(this.mNetworkException.getMessage());
        b.append(", QuicDetailedErrorCode=").append(this.mQuicDetailedErrorCode);
        return b.toString();
    }

    @Override // android.net.http.NetworkException
    public int getErrorCode() {
        return this.mNetworkException.getErrorCode();
    }

    @Override // android.net.http.NetworkException
    public int getInternalErrorCode() {
        return this.mNetworkException.getInternalErrorCode();
    }

    @Override // android.net.http.NetworkException
    public boolean isImmediatelyRetryable() {
        return this.mNetworkException.isImmediatelyRetryable();
    }

    @Override // android.net.http.QuicException
    public int getQuicDetailedErrorCode() {
        return this.mQuicDetailedErrorCode;
    }
}
