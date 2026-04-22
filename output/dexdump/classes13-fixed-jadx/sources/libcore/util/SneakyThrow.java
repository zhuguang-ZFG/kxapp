package libcore.util;

import android.annotation.SystemApi;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public class SneakyThrow {
    private SneakyThrow() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void sneakyThrow(Throwable t) throws Throwable {
        sneakyThrow_(t);
    }

    private static <T extends Throwable> void sneakyThrow_(Throwable t) throws Throwable {
        throw t;
    }
}
