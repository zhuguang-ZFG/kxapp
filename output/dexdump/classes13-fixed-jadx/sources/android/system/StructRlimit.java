package android.system;

import android.annotation.SystemApi;
import libcore.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public final class StructRlimit {

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final long rlim_cur;
    public final long rlim_max;

    public StructRlimit(long rlim_cur, long rlim_max) {
        this.rlim_cur = rlim_cur;
        this.rlim_max = rlim_max;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
