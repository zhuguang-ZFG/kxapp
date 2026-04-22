package libcore.io;

import java.io.FileDescriptor;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class AsynchronousCloseMonitor {
    public static native void signalBlockedThreads(FileDescriptor fileDescriptor);

    private AsynchronousCloseMonitor() {
    }
}
