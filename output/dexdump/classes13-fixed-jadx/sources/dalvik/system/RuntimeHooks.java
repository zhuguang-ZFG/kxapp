package dalvik.system;

import android.annotation.SystemApi;
import java.lang.Thread;
import java.util.Objects;
import java.util.TimeZone;
import java.util.function.Supplier;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public final class RuntimeHooks {
    private static Supplier<String> zoneIdSupplier;

    private RuntimeHooks() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setTimeZoneIdSupplier(Supplier<String> zoneIdSupplier2) {
        if (zoneIdSupplier != null) {
            throw new UnsupportedOperationException("zoneIdSupplier instance already set");
        }
        zoneIdSupplier = (Supplier) Objects.requireNonNull(zoneIdSupplier2);
        TimeZone.setDefault(null);
    }

    public static void clearTimeZoneIdSupplier() {
        zoneIdSupplier = null;
    }

    public static Supplier<String> getTimeZoneIdSupplier() {
        return zoneIdSupplier;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setUncaughtExceptionPreHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setUncaughtExceptionPreHandler(uncaughtExceptionHandler);
    }
}
