package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.NetError;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class BidirectionalStreamNetworkException extends NetworkExceptionImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public BidirectionalStreamNetworkException(String message, int errorCode, int cronetInternalErrorCode) {
        super(message, errorCode, cronetInternalErrorCode);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.NetworkExceptionImpl, android.net.http.NetworkException
    public boolean isImmediatelyRetryable() {
        switch (this.mCronetInternalErrorCode) {
            case NetError.ERR_QUIC_HANDSHAKE_FAILED /* -358 */:
            case NetError.ERR_HTTP2_PING_FAILED /* -352 */:
                return true;
            default:
                return super.isImmediatelyRetryable();
        }
    }
}
