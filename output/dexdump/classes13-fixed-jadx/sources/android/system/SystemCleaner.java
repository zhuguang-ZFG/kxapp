package android.system;

import java.lang.ref.Cleaner;
import jdk.internal.ref.CleanerFactory;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class SystemCleaner {
    private SystemCleaner() {
    }

    public static Cleaner cleaner() {
        return CleanerFactory.cleaner();
    }
}
