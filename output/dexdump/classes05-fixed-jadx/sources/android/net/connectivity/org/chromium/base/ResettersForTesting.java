package android.net.connectivity.org.chromium.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class ResettersForTesting {
    private static final LinkedHashSet<Runnable> sResetters = new LinkedHashSet<>();

    public static void register(Runnable runnable) {
        LinkedHashSet<Runnable> linkedHashSet = sResetters;
        synchronized (linkedHashSet) {
            linkedHashSet.add(runnable);
        }
    }

    public static void executeResetters() {
        ArrayList<Runnable> resetters;
        LinkedHashSet<Runnable> linkedHashSet = sResetters;
        synchronized (linkedHashSet) {
            resetters = new ArrayList<>(linkedHashSet);
            linkedHashSet.clear();
        }
        Collections.reverse(resetters);
        for (Runnable resetter : resetters) {
            resetter.run();
        }
    }
}
