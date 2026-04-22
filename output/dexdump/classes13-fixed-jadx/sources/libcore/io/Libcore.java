package libcore.io;

import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class Libcore {
    public static volatile Os os;
    public static final Os rawOs;

    private Libcore() {
    }

    static {
        Linux linux = new Linux();
        rawOs = linux;
        os = new BlockGuardOs(linux);
    }

    public static Os getOs() {
        return os;
    }

    public static boolean compareAndSetOs(Os expect, Os update) {
        boolean result;
        Objects.requireNonNull(update);
        if (os != expect) {
            return false;
        }
        synchronized (Libcore.class) {
            result = os == expect;
            if (result) {
                os = update;
            }
        }
        return result;
    }
}
