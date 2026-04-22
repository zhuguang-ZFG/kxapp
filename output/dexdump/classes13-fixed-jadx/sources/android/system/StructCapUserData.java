package android.system;

import android.annotation.SystemApi;
import libcore.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public final class StructCapUserData {

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final int effective;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final int inheritable;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final int permitted;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public StructCapUserData(int effective, int permitted, int inheritable) {
        this.effective = effective;
        this.permitted = permitted;
        this.inheritable = inheritable;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
