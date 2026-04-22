package android.net.connectivity.org.chromium.base.library_loader;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class ProcessInitException extends RuntimeException {
    public ProcessInitException(int errorCode) {
        super("errorCode=" + errorCode);
    }

    public ProcessInitException(int errorCode, Throwable failureCause) {
        super("errorCode=" + errorCode, failureCause);
    }
}
