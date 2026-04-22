package s3;

import java.io.InterruptedIOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends InterruptedIOException {
    public e() {
        super("Request aborted");
    }

    public e(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}
