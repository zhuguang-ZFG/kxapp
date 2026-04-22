package dalvik.system;

import android.annotation.SystemApi;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public class AppSpecializationHooks {
    private AppSpecializationHooks() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void handleCompatChangesBeforeBindingApplication() {
        com.android.i18n.system.AppSpecializationHooks.handleCompatChangesBeforeBindingApplication();
    }
}
