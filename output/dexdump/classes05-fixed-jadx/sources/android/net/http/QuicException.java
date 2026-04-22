package android.net.http;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public abstract class QuicException extends NetworkException {
    protected QuicException(String message, Throwable cause) {
        super(message, cause);
    }

    public int getQuicDetailedErrorCode() {
        return -1;
    }
}
