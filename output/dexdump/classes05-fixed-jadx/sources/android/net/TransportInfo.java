package android.net;

import android.annotation.SystemApi;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public interface TransportInfo {
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    default TransportInfo makeCopy(long redactions) {
        return this;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    default long getApplicableRedactions() {
        return 0L;
    }
}
