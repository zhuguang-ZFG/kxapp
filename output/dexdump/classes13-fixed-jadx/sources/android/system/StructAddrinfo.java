package android.system;

import java.net.InetAddress;
import libcore.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class StructAddrinfo {
    public InetAddress ai_addr;
    public int ai_family;
    public int ai_flags;
    public StructAddrinfo ai_next;
    public int ai_protocol;
    public int ai_socktype;

    public String toString() {
        return Objects.toString(this);
    }
}
