package android.system;

import android.annotation.SystemApi;
import libcore.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public final class StructCapUserHeader {
    public final int pid;
    public int version;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public StructCapUserHeader(int version, int pid) {
        this.version = version;
        this.pid = pid;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
