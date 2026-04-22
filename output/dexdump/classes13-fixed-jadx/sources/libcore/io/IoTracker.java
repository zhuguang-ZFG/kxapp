package libcore.io;

import dalvik.system.BlockGuard;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class IoTracker {
    private boolean isOpen = true;
    private Mode mode = Mode.READ;
    private int opCount;
    private int totalByteCount;

    public enum Mode {
        READ,
        WRITE
    }

    public void trackIo(int byteCount) {
        int i = this.opCount + 1;
        this.opCount = i;
        int i2 = this.totalByteCount + byteCount;
        this.totalByteCount = i2;
        if (this.isOpen && i > 10 && i2 < 5120) {
            BlockGuard.getThreadPolicy().onUnbufferedIO();
            this.isOpen = false;
        }
    }

    public void trackIo(int byteCount, Mode mode) {
        if (this.mode != mode) {
            reset();
            this.mode = mode;
        }
        trackIo(byteCount);
    }

    public void reset() {
        this.opCount = 0;
        this.totalByteCount = 0;
    }
}
