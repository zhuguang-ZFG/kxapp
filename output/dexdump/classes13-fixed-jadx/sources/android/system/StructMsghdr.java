package android.system;

import java.net.SocketAddress;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class StructMsghdr {
    public StructCmsghdr[] msg_control;
    public int msg_flags;
    public final ByteBuffer[] msg_iov;
    public SocketAddress msg_name;

    public StructMsghdr(SocketAddress msg_name, ByteBuffer[] msg_iov, StructCmsghdr[] msg_control, int msg_flags) {
        this.msg_name = msg_name;
        this.msg_iov = msg_iov;
        this.msg_control = msg_control;
        this.msg_flags = msg_flags;
    }
}
