package android.system;

import java.net.SocketAddress;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class VmSocketAddress extends SocketAddress {
    private int svmCid;
    private int svmPort;

    public VmSocketAddress(int svmPort, int svmCid) {
        this.svmPort = svmPort;
        this.svmCid = svmCid;
    }

    public int getSvmPort() {
        return this.svmPort;
    }

    public int getSvmCid() {
        return this.svmCid;
    }
}
