package android.net;

import android.annotation.SystemApi;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@SystemApi
public class SocketLocalAddressChangedException extends Exception {
    public SocketLocalAddressChangedException() {
        super("The local address of the socket changed");
    }
}
