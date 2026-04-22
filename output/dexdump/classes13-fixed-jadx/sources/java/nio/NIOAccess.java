package java.nio;

import android.annotation.SystemApi;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public final class NIOAccess {
    private NIOAccess() {
    }

    public static long getBasePointer(Buffer b) {
        long address = b.address;
        if (address == 0) {
            return 0L;
        }
        return ((long) (b.position << b._elementSizeShift)) + address;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static Object getBaseArray(Buffer b) {
        if (b.hasArray()) {
            return b.array();
        }
        return null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static int getBaseArrayOffset(Buffer b) {
        if (b.hasArray()) {
            return (b.arrayOffset() + b.position) << b._elementSizeShift;
        }
        return 0;
    }
}
