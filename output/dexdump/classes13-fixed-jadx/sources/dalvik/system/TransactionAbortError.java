package dalvik.system;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
final class TransactionAbortError extends InternalError {
    private TransactionAbortError() {
    }

    private TransactionAbortError(String detailMessage) {
        super(detailMessage);
    }

    private TransactionAbortError(String message, Throwable cause) {
        super(message);
        initCause(cause);
    }

    private TransactionAbortError(Throwable cause) {
        this(cause == null ? null : cause.toString(), cause);
    }
}
